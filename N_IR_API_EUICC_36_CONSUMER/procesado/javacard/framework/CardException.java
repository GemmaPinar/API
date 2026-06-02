
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Esta clase define un campo reason y dos metodos accesores getReason() y setReason().                */
/*               El campo reason encapsula la causa de excepcion in Java Card.                                       */
/*               Todas las excepciones chequeadas en Java Card deben extender de esta clase.                         */
/*********************************************************************************************************************/
public class CardException extends Exception {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static CardException systemInstance;

    //Campo con la razon de la excepcion.
    private short[] fieldReason;
    
    

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que caracterizar la excepcion.                                         */
    /*****************************************************************************************************************/
    public CardException(short reason) {

        fieldReason = JCSystem.makeTransientShortArray((short)1, (byte)JCSystem.CLEAR_ON_RESET);
		fieldReason[0] = reason;
    }


    /*****************************************************************************************************************/
    /* Metodo        : getReason.                                                                                    */
    /* Descripcion   : Devuelve el codigo de excepcion.                                                              */
    /* Retorna       : Codigo de razon.                                                                              */
    /*****************************************************************************************************************/
    public short getReason() {

    	return(fieldReason[0]);
    }
    

    /*****************************************************************************************************************/
    /* Metodo        : setReason.                                                                                    */
    /* Descripcion   : Establece el codigo de excepcion.                                                             */
    /* Retorna       : Codigo de razon.                                                                              */
    /*****************************************************************************************************************/
    public void setReason(short reason) {

    	fieldReason[0] = reason;
    }
    

    /*****************************************************************************************************************/
    /* Metodo        : throwIt.                                                                                      */
    /* Descripcion   : Lanza la CardException del sistema con el codigo de razon indicado.                           */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que caracterizar la excepcion.                                         */
    /*****************************************************************************************************************/
    public static void throwIt(short reason) throws CardException {

    	systemInstance.setReason(reason);
	    throw systemInstance;
    }
}

