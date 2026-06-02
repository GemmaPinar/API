
package javacard.framework.service;

import javacard.framework.*;
import mmar.nativojc.*;


/*********************************************************************************************************************/
/* Descripcion : Esta clase deberia usarse como base para la implementacion de servicios. Proporciona una            */
/*               implementacion por defecto de los metodos definidos en el interfaz Service, y define un conjunto de */
/*               metodos de ayuda que manejan el buffer APDU para habilitar operaciones entre diferentes servicios.  */
/*               Esta clase utiliza el estado del procesado de APDU para asegurar la validez de las distintas        */
/*               operaciones de ayuda. Espera y mantiene el formato de datos CSF en el buffer APDU, de acuerdo con   */
/*               los distintos estados de procesado APDU.                                                            */
/*               Cuando el buffer APDU esta en los estados Init e Init Ready, Los metodos de ayuda permiten acceso de*/
/*               entrada a los metodos; selanzaran flags de error si se intenta acceso de salida. A la inversa,      */
/*               cuando el buffer APDU esta en el estado Output, los intentos de acceso a la entrada provocan        */
/*               excepciones.                                                                                        */
/*               Si las partes de encabezamiento mantenidas por los metodos de ayuda de BasicService se modifican    */
/*               directamente en el buffer APDU y el formato del buffer no se mentiene, se pueden presentar          */
/*               resultados inesperados.                                                                             */
/*********************************************************************************************************************/
public class BasicService implements Service {

    

    /*****************************************************************************************************************/
    /* Descripcion   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
     public BasicService(){

     }

    /*****************************************************************************************************************/
    /* Metodo        : processDataIn.                                                                                */
    /* Descripcion   : Este metodo es una implementacion por defecto y simplemente devuelve false sin ejecucion ni   */
    /*                 procesado                                                                                     */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : FALSE                                                                                         */
    /*****************************************************************************************************************/
    public boolean processDataIn(APDU apdu) {

        return(false);
    }

    /*****************************************************************************************************************/
    /* Metodo        : processCommand.                                                                               */
    /* Descripcion   : Este metodo es una implementacion por defecto y simplemente devuelve false sin ejecucion ni   */
    /*                 procesado.                                                                                    */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : FALSE                                                                                         */
    /*****************************************************************************************************************/
    public boolean processCommand(APDU apdu) {

        return(false);
    }

    /*****************************************************************************************************************/
    /* Metodo        : processDataOut.                                                                               */
    /* Descripcion   : Este metodo es una implementacion por defecto y simplemente devuelve false sin ejecucion ni   */
    /*                 procesado                                                                                     */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : FALSE                                                                                         */
    /*****************************************************************************************************************/
    public boolean processDataOut(APDU apdu) {

        return(false);
    }

    /*****************************************************************************************************************/
    /* Metodo        : receiveInData.                                                                                */
    /* Descripcion   : Recibe los datos de entrada para el comando del objeto APDU si la entrada no ha sido recibida */
    /*                 aun. Todos los datos de entrada deben entrar en el buffer APDU a partir del byte de offset 5. */
    /*                 Cuando se invoca, el objeto APDU debe estar bien en el estado STATE_INITIAL con el buffer APDU*/
    /*                 en el formato Init o en el estado STATE_FULL_INCOMING con el buffer APDU en el formato Input  */
    /*                 Ready.                                                                                        */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : la longitud de los datos entrantes recibidos y presentes en el buffer APDU                    */
    /*****************************************************************************************************************/
    public short receiveInData(APDU apdu)throws ServiceException {

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();
        
        // Si el estado no se corresponde con el inicial o full_incoming se lanzara excepcion
        if((estado != APDU.STATE_INITIAL) && (estado != APDU.STATE_FULL_INCOMING)){

            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_IN_COMMAND);
        }
        
       	// Invocamos el metodo el metodo que recoge los datos del comando si los hubiera
       	// Solo si el estado es STATE_INITIAL
       	if(estado == APDU.STATE_INITIAL){
       		
       			return ((short)apdu.setIncomingAndReceive());			 		
       	}
             	
       	
       	// Si el estado es STATE_FULL_INCOMING devolvemos el tamano de los datos recicbidos
       	// Cambio para la version 8.0.1. Si el tamano de vuelta es superior a 0x7F tenemos un problema
       	// con la extension de signo, y devolvemos un numero negativo. Hay que eliminar la parte alta.
       	//return((short)((apdu.getBuffer())[ISO7816.OFFSET_LC]));
       	return((short)(((short)((apdu.getBuffer())[ISO7816.OFFSET_LC])) & (short)0x00FF));
       	
    }
    
    /*****************************************************************************************************************/
    /* Metodo        : setProcessed.                                                                                 */
    /* Descripcion   : Pasa el estado de proceso del comando en el objeto APDU a procesado. Esto se hace pasando al  */
    /*                 objeto APDU al modo salida invocando al metodo APDU.setOutgoing. Si el objeto APDU estaba ya  */
    /*                 en ese modo, setProcessed no hara nada.                                                       */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /*****************************************************************************************************************/
    public void setProcessed(APDU apdu)throws ServiceException {

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();
        
        // Si el estado es de error, lanzamos excepcion
        if(estado <= APDU.STATE_ERROR_NO_T0_GETRESPONSE){
        	
            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_OUT_COMMAND);
        }

        // Si el estado es inferior al de outgoing, invocaremos el metodo setOutgoing
        if(estado < APDU.STATE_OUTGOING){

						// Invocamos el metodo setOutgoing y el estado pasa a ser outgoing
            apdu.setOutgoing();
      	}
        
        return;
    }

    /*****************************************************************************************************************/
    /* Metodo        : isProcessed.                                                                                  */
    /* Descripcion   : Comprueba si el comando del objeto APDU ha sido procesado. Esto se hace comprobando si el     */
    /*                 objeto APDU se ha pasado al modo salida mediante la invocacion del metodo APDU.setOutgoing.   */
    /* parametros    :                                                                                               */
    /* apdu          : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si el comando ha sido procesado o si el objeto APDU no es accesible                           */
    /*  FALSE        : De cualquier otra forma                                                                       */
    /*****************************************************************************************************************/
    public boolean isProcessed(APDU apdu) {

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();
        
        // Si el estado es superior a STATE_OUTGOING o el objeto no esta accesible devolvemos true
        if((estado >= APDU.STATE_OUTGOING) || (estado <= APDU.STATE_ERROR_NO_T0_GETRESPONSE)){

           return true;
        }
        else{

            return false;
      	}

    }

    /*****************************************************************************************************************/
    /* Metodo        : setOutputLength.                                                                              */
    /* Descripcion   : Establece la longitud de salida de la respuesta al comando del objeto APDU. Este metodo puede */
    /*                 llamarse sin tener en cuenta el estado actual del proceso APDU.                               */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /*  length       : numero de bytes de la respuesta al comando.                                                   */
    /*****************************************************************************************************************/
    public void setOutputLength(APDU apdu, short length)throws ServiceException {

        // Si la longitud es superior a 256 debemos lanzar excepcion
        // Cambio para la version 8.0.1. A parte de comprobar que el valor no se mayor de 256, habria que 
        // comprobar que el valor no es negativo.
      	//if(length > (short)256){
      	if((length > (short)256) || (length < (short)0)){

            ServiceException.throwIt(ServiceException.ILLEGAL_PARAM);
        }

				// Fijamos la longitud de salida al valor que nos han pasado como parametro
        byte[] buffer = apdu.getBuffer();

        buffer[ISO7816.OFFSET_LC] = (byte)length;

        return;

    }

    /*****************************************************************************************************************/
    /* Metodo        : getOutputLength.                                                                              */
    /* Descripcion   : Devuelve la longitud de salida de la respuesta al comando del objeto APDU. Este metodo solo   */
    /*                 puede llamarse si el estado de proceso del objeto APDU es procesado.                          */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : un valor en el rango:0 a 256(incluidos), que representa el numero de bytes a ser devueltos    */
    /*                 por este comando.                                                                             */
    /*****************************************************************************************************************/
    public short getOutputLength(APDU apdu)throws ServiceException {

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();
        
        // Si el estado es inferior a STATE_OUTGOING, debemos lanzar excepcion
        if(estado < APDU.STATE_OUTGOING){

            // Lanzamos excepcion
            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_OUT_COMMAND);
        }
        
        // Obtenemos el tamano del bloque de salida para el objeto APDU pasado como parametro 
        byte[] buffer = apdu.getBuffer();

        // Cambio para la version 8.0.1. Cuando devolvemos el valor del campo Lc, tenemos que tener en
        // cuenta que puede ser mayor de 0x7F, en este caso a extender a short se convierte en un numero 
        // negativo, por tanto hay que eliminar la parte alta.
        //return((short)buffer[ISO7816.OFFSET_LC]);
        return((short)((short)buffer[ISO7816.OFFSET_LC] & (short)0x00FF));
        
    }

    /*****************************************************************************************************************/
    /* Metodo        : setStatusWord.                                                                                */
    /* Descripcion   : Envia el estado de la respuesta del comando del objeto APDU. Este metodo se puede llamar en   */
    /*                 cualquier estado del objeto APDU del comando actual.                                          */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /*  sw           : respuesta de estado del comando.                                                              */
    /*****************************************************************************************************************/
    public void setStatusWord(APDU apdu, short sw) {

        //CODIFICAR InternalNativo
        InternalNativoJavaCard.setStatusWord(sw);

        return;
    }

    /*****************************************************************************************************************/
    /* Metodo        : getStatusWord.                                                                                */
    /* Descripcion   : Devuelve la respuesta de estado del comando.                                                  */
    /* Parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : respuesta de estado de este comando.                                                          */
    /*****************************************************************************************************************/
    public short getStatusWord(APDU apdu)throws ServiceException {

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();

        // Si el estado es inferior a STATE_OUTGOING, debemos lanzar excepcion
        if(estado < APDU.STATE_OUTGOING){

            // Lanzamos excepcion
            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_OUT_COMMAND);
        }
        
        // Metodo nativo que obtiene el status del objeto APDU
        return(InternalNativoJavaCard.getStatusWord());
        
    }

    /*****************************************************************************************************************/
    /* Metodo        : fail.                                                                                         */
    /* Descripcion   : Envia el estado del proceso del comando actual en el objeto APDU a procesado, e indica que el */
    /*                 proceso ha fallado.                                                                           */
    /* Parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /*  sw           : respuesta de estado del comando.                                                              */
    /* Retorna       : TRUE.                                                                                         */
    /*****************************************************************************************************************/
    public boolean fail(APDU apdu, short sw)throws ServiceException {


        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();

        // Si el estado es erroneo lanzaremos excepcion
        if(estado < (short)APDU.STATE_INITIAL){

            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_OUT_COMMAND);
        }

        // Si el estado es inferior a STATE_OUTGOING, debemos invocar al metodo setOutgoing
        if(estado < APDU.STATE_OUTGOING){

            // Invocamos el metodo setOutgoing del objeto APDU
            apdu.setOutgoing();
        }

        // Segun el API la longitud de salida debe ser 0
        setOutputLength(apdu, (short)0);

        // LLamamos a un metodo nativo que fija el status de la respuesta
        InternalNativoJavaCard.setStatusWord(sw);

        return true;
    }

    /*****************************************************************************************************************/
    /* Metodo        : succeed.                                                                                      */
    /* Descripcion   : Envia el estado del proceso del comando actual en el objeto APDU a procesado, e indica que el */
    /*                 proceso ha finalizado.Envia 0x9000 como respuesta de estado. La longitud de salida de la      */
    /*                 respuesta debe enviarse separadamente.                                                        */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : TRUE.                                                                                         */
    /*****************************************************************************************************************/
    public boolean succeed(APDU apdu)throws ServiceException {

				// Invocamos este metodo para detectar si hay error y poner en estado outgoing
        setProcessed(apdu);

				// Fijamos el status al valor 0x9000 para indicar que se realzado con exito
        InternalNativoJavaCard.setStatusWord((short)0x9000);
        
        return true;
    }

    /*****************************************************************************************************************/
    /* Metodo        : succeedWithStatusWord.                                                                        */
    /* Descripcion   : Envia el estado del proceso del comando actual en el objeto APDU a procesado, e indica que el */
    /*                 proceso ha finalizado parcialmente.Envia la respuesta de estado al valor especificado. La     */
    /*                 longitud de salida de la respuesta debe enviarse separadamente.                               */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /*  sw           : respuesta de estado del comando.                                                              */
    /* Retorna       : TRUE.                                                                                         */
    /*****************************************************************************************************************/
    public boolean succeedWithStatusWord(APDU apdu, short sw)throws ServiceException {

       	// Invocamos este metodo para detectar si hay error y poner en estado outgoing
        setProcessed(apdu);

				// Fijamos el status a un valor pasado como parametro
        InternalNativoJavaCard.setStatusWord(sw);
        
        return true;
    }

    /*****************************************************************************************************************/
    /* Metodo        : getCLA.                                                                                       */
    /* Descripcion   : Devuelve el byte de clase para el comando del objeto APDU.                                    */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : El valor del byte CLA.                                                                        */
    /*****************************************************************************************************************/
    public byte getCLA(APDU apdu){

        byte[] buffer = apdu.getBuffer();

        return ((byte)buffer[ISO7816.OFFSET_CLA]);
        
        // Posibilidad de utilizar un nativo para que sea mucho mas rapido
        // return(InternalNativo.obtenerByteComando(ISO7816.OFFSET_CLA));
    }

    /*****************************************************************************************************************/
    /* Metodo        : getINS.                                                                                       */
    /* Descripcion   : Devuelve el byte de instruccion para el comando del objeto APDU.                              */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : El valor del byte INS.                                                                        */
    /*****************************************************************************************************************/
    public byte getINS(APDU apdu){

        byte[] buffer = apdu.getBuffer();

        return ((byte)buffer[ISO7816.OFFSET_INS]);
        
        // Posibilidad de utilizar un nativo para que sea mucho mas rapido
        // return(InternalNativo.obtenerByteComando(ISO7816.OFFSET_INS));
    }

    /*****************************************************************************************************************/
    /* Metodo        : getP1.                                                                                        */
    /* Descripcion   : Devuelve el primer byte de parametro para el comando del objeto APDU. Cuandose invoca, el     */
    /*                 objeto APDU debe estar en el estado STATE_INITIAL O STATE_FULL_INCOMING.                      */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : El valor del byte P1.                                                                         */
    /*****************************************************************************************************************/
    public byte getP1(APDU apdu)throws ServiceException{

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();

        // Si el estado es erroneo lanzaremos excepcion
        if((estado != (short)APDU.STATE_INITIAL) && (estado != (short)APDU.STATE_FULL_INCOMING)){

            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_IN_COMMAND);
        }

      	byte[] buffer = apdu.getBuffer();

     		return ((byte)buffer[ISO7816.OFFSET_P1]);
            
       	// Posibilidad de utilizar un nativo para que sea mucho mas rapido
        // return(InternalNativo.obtenerByteComando(ISO7816.OFFSET_P1));
        
    }

    /*****************************************************************************************************************/
    /* Metodo        : getP2.                                                                                        */
    /* Descripcion   : Devuelve el segundo byte de parametro para el comando del objeto APDU. Cuando se invoca, el   */
    /*                 objeto APDU debe estar en el estado STATE_INITIAL O STATE_FULL_INCOMING.                      */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera procesado.                                       */
    /* Retorna       : El valor del byte P2.                                                                         */
    /*****************************************************************************************************************/
    public byte getP2(APDU apdu)throws ServiceException{

        // Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();

        // Si el estado es erroneo lanzaremos excepcion
        if((estado != (short)APDU.STATE_INITIAL) && (estado != (short)APDU.STATE_FULL_INCOMING)){

            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_IN_COMMAND);
        }

      	byte[] buffer = apdu.getBuffer();

     		return ((byte)buffer[ISO7816.OFFSET_P2]);
            
       	// Posibilidad de utilizar un nativo para que sea mucho mas rapido
        // return(InternalNativo.obtenerByteComando(ISO7816.OFFSET_P2));
        
    }

    /*****************************************************************************************************************/
    /* Metodo        : selectingApplet.                                                                              */
    /* Descripcion   : Este metodo se utiliza para determinar si el comando del objeto APDU es el comando de applet  */
    /*                 SELECT FILE que selecciona el applet actual                                                   */
    /* parametros    : Ninguno                                                                                       */
    /* Retorna       : TRUE si el comando applet SELECT FILE esta siendo procesado.                                  */
    /*****************************************************************************************************************/
    public boolean selectingApplet(){

        return(InternalNativoJavaCard.getSelecting());
    }

}