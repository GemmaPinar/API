
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa una excepcion relacionada con la clase APDU.                                  */
/*               La clase APDU puede lanzar instancias de la clase APDUException pertenecientes al JCRE.             */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class APDUException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static APDUException systemInstance;


    //Codigos de excepcion utilizados por la clase APDU para lanzar APDUException.

    //Este codigo de razon es usado para indicar que un metodo no
    //puede ser invocado en el estado actual de la clase APDU.
    public static final short ILLEGAL_USE       = (short)1;

    //Este codigo de razon es usado por el metodo APDU.sendBytes para
    //indicar que la suma del parametro offset del buffer y el parametro
    //longitud excede el tamano del buffer de comunicaciones que encapsula
    //la clase APDU.
    public static final short BUFFER_BOUNDS     = (short)2;

    //Este codigo de razon es usado por el metodo APDU.setOutgoingLength
    //indicar que el parametro longitud es mayor de 256.
    public static final short BAD_LENGTH        = (short)3;

    //Este codigo de razon indica que un error irrecuparable ha ocurrido
    //en la capa de transmision de I/O.
    public static final short IO_ERROR          = (short)4;

    //Este codigo de razon indica que durante el protocolo T=0, el CAD
    //no ha devuelto un GET_RESPONSE en respuesta a un 61xx para enviar
    //datos adicionales. La transferencia de salida ha sido abortado.
    //Ningun byte de datos mas o status pueden ser enviados a el CAD.
    public static final short NO_T0_GETRESPONSE = (short)0xAA;

    //Codigo de razon que indica que durante el protocolo T=0, el CAD no
    //reenvio el mismo comando APDU con la longitud correcta en respuesta
    //a una respuesta de estado <6Cxx> para solicitar el reenvio del
    //comando con la longitud especificada.
    public static final short NO_T0_REISSUE		=(short)0xAC;

    //Este codigo de razon indica que durante el protocolo T=1, el CAD
    //devuelve un ABORT S-block y aborta la transmision de datos. La
    //transferencia de datos entrantes o salientes ha sido abortada.
    //No mas datos podran ser recibidos desde el CAD. No mas datos o
    //status bytes pueden ser enviados a el CAD.
    public static final short T1_IFD_ABORT      = (short)0xAB;



    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public APDUException(short reason) {

    	super(reason);
    }
    

    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase del JCRE con la razon especificada.                          */
    /* Parametros    :                                                                                               */
    /*  reason       : codigo de razon.                                                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) {

    	systemInstance.setReason(reason);
	    throw systemInstance;
    }
}

