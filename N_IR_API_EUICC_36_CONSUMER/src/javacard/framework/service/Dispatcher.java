
package javacard.framework.service;

import mmar.nativojc.*;
import javacard.framework.*;
import java.lang.*;


/*********************************************************************************************************************/
/* Descripcion : Clase usada para construir una aplicacion agregando varios servicios. El objeto de esta clase       */
/*               mantiene un registro de los objetos Service. Un servicio se cataloga por el tipo de proceso que     */
/*               esta ejecutando.                                                                                    */
/*********************************************************************************************************************/
public class Dispatcher {

    //Numero maximo de servicios que se pueden registrar
    private short maxNumServ;
    //Numero de servicios registrados
    private short contadorServRegister;
    // Array para almacenar los servicios
    private byte[] arrayServ; 
    

    //Identifica la fase principal del proceso del comando
    public static final byte PROCESS_COMMAND		= (byte)0x02;

    //Identifica la fase de entrada de datos
    public static final byte PROCESS_INPUT_DATA		= (byte)0x01;

    //Identifica la fase del proceso nulo
    public static final byte  PROCESS_NONE			= (byte)0x00;

    //Identifica la fase de salida datos
    public static final byte  PROCESS_OUTPUT_DATA	= (byte)0x03;

    /*****************************************************************************************************************/
    /* Descripcion   : Constructor. Crea un objeto Dispatcher con un numero maximo de servicios designados           */
    /* Parametros    :                                                                                               */
    /*  maxServices  : numero maximo de servicios que se pueden registrar                                            */
    /*****************************************************************************************************************/
    public Dispatcher(short maxServices)throws ServiceException{

        // Si el numero maximo de servicios es negativo lanzaremos excepcion
        if( maxServices < (short)0 ){

            ServiceException.throwIt(ServiceException.ILLEGAL_PARAM);
        }
        
        // Creamos un array que contiene los servicios registrados
        // Cada campo del array los trataremos como 3 bytes: 2 para la referencia y 1 para la fase
        arrayServ = new byte[(short)(maxServices * 3)];
        
        // Almacenamos en un campo el numero maximo de servicios que se pueden registrar
        maxNumServ = maxServices;
        
        // Inicializamos a 0 el contador de servicios registrados
        contadorServRegister = (short)0;
     }

    /*****************************************************************************************************************/
    /* Metodo        : addService.                                                                                   */
    /* Descripcion   : Atomicamente anade el servicio especificado al registro del dispatcher para la fase de        */
    /*                 proceso especificada. Los servicios son invocados en el orden en que son anadidos al registro */
    /*                 durante el proceso de esa fase. Si el servicio pasado ya esta registrado en esa fase, no se   */
    /*                 hace nada                                                                                     */
    /* parametros    :                                                                                               */
    /*  service      : servicio a ser anadido al objeto                                                              */
    /*  phase        : fase del proceso asociada con el servicio                                                     */
    /*****************************************************************************************************************/
    public void addService(Service service, byte phase)throws ServiceException {

        // Comprobamos que la fase y el objeto service pasados como parametros son correctos
        if((phase < Dispatcher.PROCESS_NONE) || (phase > Dispatcher.PROCESS_OUTPUT_DATA) ||
                 (service == null)){

            // En el caso de que se cumpla cualquiera de las premisas anteriores lanzamos excepcion
            ServiceException.throwIt(ServiceException.ILLEGAL_PARAM);
        }

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(service);

	// Anadimos un servicio a la tabal de servicios
	byte resultado = InternalNativoJavaCard.addService(service, phase, arrayServ);
				
        // Nativo que registra una servicio para una determinada fase
        // Si se ha ejecutado correctamente incrementamos el contador
        if(resultado == (byte)0){
        		
        		// Incrementamos el contador de servicios registrados
        		contadorServRegister++;
        		
        		return;
        		
       	}
       	else if(resultado == (byte)1){
       	       			
							// En caso de que se haya alcanzado el limite de servicios registrados, lanzamos excepcion
            	ServiceException.throwIt(ServiceException.DISPATCH_TABLE_FULL);            	        		
      	}
      	
      	return;
        

    }

    /*****************************************************************************************************************/
    /* Metodo        : removeService.                                                                                */
    /* Descripcion   : Atomicamente elimina el servicio especificado para la fase del proceso especificada desde el  */
    /*                 registro del dispatcher. Despues de la eliminacion, el hueco dejado en el registro esta       */
    /*                 disponible. Si el servicio pasado no esta en el registro para la fase especificada, no se     */
    /*                 hace nada.                                                                                    */
    /* parametros    :                                                                                               */
    /*  service      : servicio a ser eliminado desde el dispatcher                                                  */
    /*  phase        : fase del proceso asociada con el servicio                                                     */
    /*****************************************************************************************************************/
    public void removeService(Service service, byte phase)throws ServiceException {

        // Comprobamos que la fase y el objeto service pasados como parametros son correctos
        if((phase < Dispatcher.PROCESS_NONE) || (phase > Dispatcher.PROCESS_OUTPUT_DATA) ||
                 (service == null)){

            // En el caso de que se cumpla cualquiera de las premisas anteriores lanzamos excepcion
            ServiceException.throwIt(ServiceException.ILLEGAL_PARAM);
        }

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(service);

        // Invocamos un metodo nativo que borra un servicio del registro
        // Si el metodo nativo se ejecuta correctamente decrementamos el contador de servicios
        if(InternalNativoJavaCard.removeService(service, phase, arrayServ)){
        
		        // Decrementamos el contador de servicios registrados
		        contadorServRegister--;
		}    
    }

    /*****************************************************************************************************************/
    /* Metodo        : dispatch.                                                                                     */
    /* Descripcion   : Maneja el procesado del comando dentro del objeto APDU. Este metodo se llama cuando solo se   */
    /*                 necesita el procesado parcial usando los servicios registrados o cuando la respuesta APDU que */
    /*                 sigue a un error durante el procesado necesita ser controlada                                 */
    /* parametros    :                                                                                               */
    /*  command      : objeto APDU que contiene el comando que sera procesado.                                       */
    /*  phase        : fase del proceso a ejecutar primero.                                                          */
    /* Retorna       : Una excepcion que ocurrio durante el procesado del comando, o null si el comando no pudo ser  */
    /*                 procesado.                                                                                    */
    /*****************************************************************************************************************/
    public Exception dispatch(APDU command, byte phase)throws ServiceException {

 				Service	servicio;	
 				short	i; 		
 				byte	estado;		
              
        // Obtenemos la fase a partir de la cual debemos empezar la ejecucion
        switch (phase){
        	
   							

   							case Dispatcher.PROCESS_INPUT_DATA:
   							
   									try{
   							
   											// Ejecutamos los servicios registrados para esta fase
   											//ejecucionMetodoFase( Dispatcher.PROCESS_INPUT_DATA, command);
   											
   											// Bucle que recorre la tabla de servicios
   											for(i=0;i<contadorServRegister;i++){
   												
   													// Obtenemos el servicio asociado a dicha fase
   													servicio = (Service)InternalNativoJavaCard.obtenerServicio(arrayServ, i, phase);
   													
   													// Si no se encuentra ningun servicio asociado a dicha fase, el metodo
   													// nativo devuelve null
   													if(servicio == null){
   														
   															break;
   													}   													
   													
   													// Si al ejecutar el metodo processDataIn para este servicio devuelve true,
   													// esta fase ha terminado
   													if(servicio.processDataIn(command)){
   														
   															break;
   													}
   											}
   											
   											// Incrementamos el parametro phase para que se ejecute correctamente la
   											// fase siguiente
   											phase++;
   											
   										}
   										
   										catch(Exception e){
   											
   											return (e);
   										}
   											
   							case Dispatcher.PROCESS_COMMAND:
   							
   									try{
   							
   											// Ejecutamos los servicios registrados para esta fase
   											//ejecucionMetodoFase( Dispatcher.PROCESS_COMMAND, command);	
   											
   											// Bucle que recorre la tabla de servicios
   											for(i=0;i<contadorServRegister;i++){
   												
   													// Obtenemos el servicio asociado a dicha fase
   													servicio = (Service)InternalNativoJavaCard.obtenerServicio(arrayServ, i, phase);
   													
   													// Si no se encuentra ningun servicio asociado a dicha fase, el metodo
   													// nativo devuelve null
   													if(servicio == null){
   														
   															break;
   													}   													
   													
   													// Si al ejecutar el metodo processDataIn para este servicio devuelve true,
   													// esta fase ha terminado
   													if(servicio.processCommand(command)){
   														
   															break;
   													}
   											}
   											
   											// Incrementamos el parametro phase para que se ejecute correctamente la
   											// fase siguiente
   											phase++;
   											
   										}
   										
   										catch(Exception e){
   											
   											return (e);
   										}				
   											
   							case Dispatcher.PROCESS_OUTPUT_DATA:
   							
   									try{
   							
   											// Ejecutamos los servicios registrados para esta fase
   											//ejecucionMetodoFase( Dispatcher.PROCESS_OUTPUT_DATA, command);
   											
   											//Obtener el estado del objeto apdu
   											estado = command.getCurrentState();
   											
   											//Comprobar que el objeto APDU esta en estado APDU.STATE_OUTGOING
   											if(estado != APDU.STATE_OUTGOING){
   												
   												return((Exception)null);
   											}
   											
   											// Bucle que recorre la tabla de servicios
   											for(i=0;i<contadorServRegister;i++){
   												
   													// Obtenemos el servicio asociado a dicha fase
   													servicio = (Service)InternalNativoJavaCard.obtenerServicio(arrayServ, i, phase);
   													
   													// Si no se encuentra ningun servicio asociado a dicha fase, el metodo
   													// nativo devuelve null
   													if(servicio == null){
   														
   															break;
   													}   													
   													
   													// Si al ejecutar el metodo processDataIn para este servicio devuelve true,
   													// esta fase ha terminado
   													if(servicio.processDataOut(command)){
   														
   															break;
   													}
   											}	
   										}
   										
   										catch(Exception e){
   											
   											return (e);
   										}	
   										
   										//Obtener el estado del objeto apdu
   										estado = command.getCurrentState();	
   											
   										// Obtenemos el estado del objeto APDU
   										if( estado >= APDU.STATE_OUTGOING ){
   												
   											byte[] buffer = command.getBuffer();
   											
   											if (estado == APDU.STATE_OUTGOING){
   												
   												command.setOutgoingLength(buffer[ISO7816.OFFSET_LC]);
   											}
   												
   											command.sendBytes(ISO7816.OFFSET_CDATA, buffer[ISO7816.OFFSET_LC]); 
   											// Aqui seria mejor poner el codigo del metodo, ya qu eno es nativo, 
   											// para evitar el cambio de frame en la VM	
											  short status = Util.getShort(buffer, ISO7816.OFFSET_P1);
            									
            								// lanzamos ISOException
            								ISOException.throwIt(status);
            							}
            								
            							//Si no se ha podido procesar el comando devolvemos null
            							break;
            								
            						
   							case Dispatcher.PROCESS_NONE:    				
   							
   											// NO hacemos nada
   											   							
   							default:
   							
   											// Si no ninguna fase de las anteriores lanzamos excepcion
   											ServiceException.throwIt(ServiceException.ILLEGAL_PARAM);
   			
    		}
    		
			// Devolvemos null en el caso de que el comando no se haya procesado por completo
            return((Exception)null);
     					

  	}

    /*****************************************************************************************************************/
    /* Metodo        : process.                                                                                      */
    /* Descripcion   : Maneja el procesado completo del comando dentro del objeto APDU. Este metodo se llama para    */
    /*                 ceder el procesado completo del comando APDU entrante a los servicios configurados.           */
    /* parametros    :                                                                                               */
    /*  command      : objeto APDU que contiene el comando que sera procesado.                                       */
    /*****************************************************************************************************************/
    public void process(APDU command)throws ISOException {

		Exception excepcion = null;

        	try{
        
        		// Invocamos el metodo dispatch como indica el API
        		excepcion = this.dispatch(command, Dispatcher.PROCESS_INPUT_DATA);
        		
        	}
        		
        	catch (	ServiceException e){
        		
        		ISOException.throwIt(ISO7816.SW_UNKNOWN);
        	}
        	
        	// Si la referencia devuelta por el metodo dispatch es nula lanzo excepcion
        	if(excepcion == null){
        		
        		// Lanzamos excepcion
        		ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);	        			
        	}
        	else{
        	
        		ISOException.throwIt(ISO7816.SW_UNKNOWN);      		        		
    		}
	}
	
}