
package javacard.security;

import  javacard.framework.CardRuntimeException;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa todas las excepciones relacionadas con el subsistema criptografico Java Card. */
/*               Estas instancias de excepcion son JCRE Entry Point Objects y pueden ser accedidos desde cualquier   */
/*               contexto de applet. Las referencias a estos objetos no pueden ser almacenadas en variables de clase */
/*               o variables de instancia o componentes de arrays.                                                   */
/*********************************************************************************************************************/
public class CryptoException extends CardRuntimeException {

    //Instancia de la clase de excepcion perteneciente al JCRE.
    private static CryptoException systemInstance;
    

    //Este codigo de razon se usa para indicar que uno o mas parametros
    //de entrada estan fuera del rango permitido.
    public static final short ILLEGAL_VALUE     = 1;

    //Este codigo de razon se usa para indicar que una clave no esta inicializada.
    public static final short UNINITIALIZED_KEY = 2;

    //Este codigo de razon se usa para indicar que el algoritmo solicitado o el
    //tipo de clave no esta soportado.
    public static final short NO_SUCH_ALGORITHM = 3;

    //Este codigo de razon se usa para indicar que el objeto Signature o Cipher
    //no ha sido correctamente inicializado para la operacion solicitada.
    public static final short INVALID_INIT      = 4;

    //Este codigo de razon se usa para indicar que el algoritmo signature o Cipher
    //no rellena y no aline correctamente el mensaje entrante.
    public static final short ILLEGAL_USE       = 5;



    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  reason       : Codigo de razon con el que se crea la excepcion.                                              */
    /*****************************************************************************************************************/
    public CryptoException(short reason) {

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

