
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa todas las excepciones relacionadas con la clase JCSystem. Tambien se lanza por*/
/*               los metodos javacard.framework.Applet.register() y por el constructor de la clase AID.              */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class SystemException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static SystemException systemInstance;
    

    //SystemException codigos de razon.

    //Este codigo de excepcion se usa para indicar que uno o mas parametros
    //de entrada estan fuera de rango.
    public static final short ILLEGAL_VALUE			= (short) 0x0001;

    //Este codigo de razon se usa por los metodo JCSystem.makeTransient..()
    //para indicar que no hay espacio volatil suficiente para el objeto requerido.
    public static final short NO_TRANSIENT_SPACE	= (short) 0x0002;

    //Este codigo de rezon se usa para indicar que la solicitud de crear un objeto
    //transitorio no esta permitido en el contexto de applet actual.
    public static final short ILLEGAL_TRANSIENT		= (short) 0x0003;

    //Este codigo de razon se usa por el metodo javacard.framework.Applet.register()
    //para indicar que el parametro AID de entrada no tiene un valor de AID legal.
    public static final short ILLEGAL_AID			= (short) 0x0004;

    //Este codigo de razon se usa para indicar que no hay recursos suficiente para
    //atender la peticion solicitada, como por ejemplo, crear un objeto en memoria.
    public static final short NO_RESOURCE			= (short) 0x0005;

    //Este codigo de razon se usa para indicar que la funcion solicitada no esta
    //permitida.
    public static final short ILLEGAL_USE			= (short) 0x0006;



    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public SystemException(short reason) {

    	super(reason);
    }


    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase del JCRE con la razon especificada.                          */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason)throws SystemException {

    	systemInstance.setReason(reason);
    	throw systemInstance;
    }
}

