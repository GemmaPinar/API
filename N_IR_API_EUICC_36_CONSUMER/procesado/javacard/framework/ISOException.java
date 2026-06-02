
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa una excepcion que encapsula en su codigo de razon los status bytes de         */
/*               respuesta de un comando.                                                                            */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class ISOException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static ISOException systemInstance;



    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /* sw            : Respuesta de estado definida en ISO7816-4.                                                    */
    /*****************************************************************************************************************/
    public ISOException(short sw) {

    	super(sw);
	}


    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase del JCRE con la razon especificada.                          */
    /* Parametros    :                                                                                               */
    /* sw            : Respuesta de estado definida en ISO7816-4.                                                    */
    /*****************************************************************************************************************/
    public static void throwIt(short sw) {

    	systemInstance.setReason(sw);
	    throw systemInstance;
    }
}

