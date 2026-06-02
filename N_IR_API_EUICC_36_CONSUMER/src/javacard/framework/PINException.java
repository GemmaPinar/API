
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa todas las excepciones relacionadas con la clase OwnerPIN.                     */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class PINException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE
    private static PINException systemInstance;
    

    //PINException codigos de razon.

    //Este codigo de razon se usa para indicar que uno o mas parametros de
    //entrada estan fuera de rango.
    public static final short ILLEGAL_VALUE = (short)1;
// Version 3.0.5
//#if $ant:JC_305 == true
    public static final short ILLEGAL_STATE = 2;	
//#endif


    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public PINException(short reason) {

	    super(reason);
    }


    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase del JCRE con la razon especificada.                          */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) {

	    systemInstance.setReason(reason);
    	throw systemInstance;
    }
}
