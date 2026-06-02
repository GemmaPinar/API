package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Esta interfaz se usa para generar firmas en datos usando el algoritmo ECDSA y para generar secretos */
/*               compartidos usando el algoritmo ECDH. Una implementacion de este interfaz de be tambien implementar */
/*               los metodos del interfaz ECKey                                                                      */
/*********************************************************************************************************************/

public interface ECPrivateKey extends PrivateKey, ECKey {


    /*****************************************************************************************************************/
    /* Metodo        : setS.                                                                                         */
    /* Descripcion   : Envia el valor de la clave secreta.                                                           */
    /* Parametros    :                                                                                               */
    /*  buffer       : buffer de entrada                                                                             */
    /*  offset       : offset dentro del buffer de entrada                                                           */
    /*  lenght       : longitud en bytes del valor de la clave                                                       */
    /*****************************************************************************************************************/
    public void setS(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getS.                                                                                         */
    /* Descripcion   : Devuelve el valor de la clave secreta.                                                        */
    /* Parametros    :                                                                                               */
    /*  buffer       : buffer de salida                                                                              */
    /*  offset       : offset dentro del buffer de salida                                                            */
    /* Retorna       : La longitud en bytes del valor secreto                                                        */
    /*****************************************************************************************************************/
    public short getS(byte[] buffer, short offset)throws CryptoException;



}
