
package javacard.framework.service;

import javacard.framework.*;


/*********************************************************************************************************************/
/* Descripcion : Esta clase representa una excepcion relacionada con la estructura de los servicios.                 */
/*               Las clases de la estructura de servicios lanzan instancias de ServiceException pertenecientes al    */
/*               JCRE.                                                                                               */
/*********************************************************************************************************************/
public class ServiceException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static ServiceException systemInstance;


    /*****************************************************************************************************************/
    /* Codigos de excepcion utilizados para lanzar ServiceException.                                                 */
    /*****************************************************************************************************************/

    //Este codigo de razon se usa para indicar que un paramtro de entrada no esta permitido
    public static final short ILLEGAL_PARAM					=(short)1;

    //Este codigo de razon se usa para indicar que una tabla de dispatch esta llena
    public static final short DISPATCH_TABLE_FULL			=(short)2;

    //Este codigo de razon es usado para indicar que los datos entrantes de un comando en el objeto APDU no entran en
    //el buffer APDU
    public static final short COMMAND_DATA_TOO_LONG			=(short)3;

    //Este codigo de razon es usado para indicar que el comando del objeto APDU no puede ser accedido para el
    //procesado de entrada
    public static final short CANNOT_ACCESS_IN_COMMAND		=(short)4;

    //Este codigo de razon es usado para indicar que el comando del objeto APDU no puede ser accedido para el
    //procesado de salida
    public static final short CANNOT_ACCESS_OUT_COMMAND		=(short)5;

    //Este codigo de razon es usado para indicar que el comando del objeto APDU se ha procesado completamente
    public static final short COMMAND_IS_FINISHED			=(short)6;

    //Este codigo de razon es uasdo por la clase RMIService para indicar que un metodo remoto devolvio un objeto remoto
    //que no fue exportado
    public static final short REMOTE_OBJECT_NOT_EXPORTED	=(short)7;
    

    
    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public ServiceException(short reason) {

    	super(reason);
    }
    

    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase perteneciente al JCRE con la razon especificada.             */
    /* Parametros    :                                                                                               */
    /*  reason       : codigo de razon de la excepcion.                                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) {

    	systemInstance.setReason(reason);
	    throw systemInstance;
    }
}
