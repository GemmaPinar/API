
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa una excepcion de usuario.                                                     */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class UserException extends CardException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static UserException systemInstance;


    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public UserException() {

    	super((short) 0);
    }


    /*****************************************************************************************************************/
    /* Metodo        : Constructor especifico.                                                                       */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public UserException(short reason) {

    	super(reason);
    }


    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase perteneciente al JCRE con la razon especificada.             */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) throws UserException {

    	systemInstance.setReason(reason);
	    throw systemInstance;
    }
}

