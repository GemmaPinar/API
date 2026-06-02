
package javacard.framework.service;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz define las funciones de un servicio de seguridad generico. Extiende el interfaz base  */
/*               Service y define metodos para requerir el estado actual de seguridad.                               */
/*               La implementacion de un servicio de seguridad debe extender de la clase BasicService e implementar  */
/*               este interfaz.                                                                                      */
/*********************************************************************************************************************/
public interface SecurityService extends Service{

    //El identificador principal para el proveedor de la aplicacion
    public static final short PRINCIPAL_APP_PROVIDER			= (short)3;

    //El identificador principal para el emisor de la tarjeta
    public static final short PRINCIPAL_CARD_ISSUER				= (short)2;

    //El identificador principal para el cardholder
    public static final short PRINCIPAL_CARDHOLDER				= (short)1;

    //Propiedad de seguridad que suministra confidencialidad de entrada a traves de la encriptacion de los comandos
    //entrantes
    public static final byte PROPERTY_INPUT_CONFIDENTIALITY		= (byte)1;

    //Propiedad de seguridad que suministra confidencialidad de salida a traves de la encriptacion de la respuesta de
    //salida
    public static final byte PROPERTY_OUTPUT_CONFIDENTIALITY	= (byte)4;

    //Propiedad de seguridad que suministra confidencialidad de entrada a traves de la comprobacion de la firma MAC de
    //los comandos entrantes
    public static final byte PROPERTY_INPUT_INTEGRITY			= (byte)2;

    //Propiedad de seguridad que suministra confidencialidad de salida a traves de la comprobacion de la firma MAC de
    //la omandos salientes
    public static final byte PROPERTY_OUTPUT_INTEGRITY			= (byte)8;
    
    
    

    /*****************************************************************************************************************/
    /* Metodo        : isAuthenticated.                                                                              */
    /* Descripcion   : Comprueba si el principal especificado esta autenticado actualmente.                          */
    /* Parametros    :                                                                                               */
    /*  principal    : un indicador del principal que necesita ser autenticado                                       */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si el principal esperado esta autenticado                                                     */
    /*****************************************************************************************************************/
     public boolean isAuthenticated(short principal)throws ServiceException;

    /*****************************************************************************************************************/
    /* Metodo        : isChannelSecure.                                                                              */
    /* Descripcion   : Comprueba si se ha establecido un canal seguro entre la tarjeta y el host para la sesion      */
    /*                 actual que garantice las propiedades indicadas                                                */
    /* Parametros    :                                                                                               */
    /*  properties   : las propiedades indicadas                                                                     */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si las propiedades solicitadas son verdaderas, false en caso contrario                        */
    /*****************************************************************************************************************/
     public boolean isChannelSecure(byte properties)throws ServiceException;

    /*****************************************************************************************************************/
    /* Metodo        : isCommandSecure.                                                                              */
    /* Descripcion   : Comprueba si esta en uso un canal seguro entre la tarjeta y el host para el comando actual    */
    /*                 que garantice las propiedades indicadas. El resultado solo es correcto despues del            */
    /*                 pre-procesado del comando. Para propiedades en datos entrantes, el resultado se garantiza     */
    /*                 correcto; para datos salientes, el resultado refleja las espectativas del sofware cliente,    */
    /*                 sin ninguna garantia.                                                                         */
    /* Parametros    :                                                                                               */
    /*  properties   : las propiedades indicadas.                                                                    */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si las propiedades solicitadas son verdaderas, false en caso contrario.                       */
    /*****************************************************************************************************************/
     public boolean isCommandSecure(byte properties)throws ServiceException;

}
