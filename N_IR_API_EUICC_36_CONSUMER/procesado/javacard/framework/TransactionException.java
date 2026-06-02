
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa una excepcione en el subsistema de transacciones.                             */
/*               La clase JCSystem y los servicios de transacciones lanzan instancias de esta clase pertenecientes   */
/*               al JCRE.
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class TransactionException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static TransactionException systemInstance;


    //TransactionException codigos de razon.

    //Este codigo de rezon se usa por el metodo JCSystem.beginTransaction para indicar
    //que una transaccion ya esta en progreso.
    public static final short IN_PROGRESS      = (short) 0x0001;

    //Este codigo de rezon es usado por los metodos JCSystem.abortTransaction y
    //JCSystem.commintTransaction cuando una transaccion no esta en progreso.
    public static final short NOT_IN_PROGRESS  = (short) 0x0002;

    //Este codigo de razon se usa durante un transaccion para indicar que el commit
    //buffer esta lleno.
    public static final short BUFFER_FULL      = (short) 0x0003;

    //Este codigo de razon se usa durante una transaccion para indicar
    //un problema interno fatal del JCRE.
    public static final short INTERNAL_FAILURE = (short) 0x0004;
    
    // Constante para la version 3.0
    public static final short ILLEGAL_USE = (short) 0x0005;



    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public TransactionException(short reason) {

    	super(reason);
    }


    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la instancia de esta clase perteneciente al JCRE con la razon especificada.             */
    /* Parametros    :                                                                                               */
    /*  reason       : codigo de razon.                                                                              */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) {

	    systemInstance.setReason(reason);
    	throw systemInstance;
    }
}

