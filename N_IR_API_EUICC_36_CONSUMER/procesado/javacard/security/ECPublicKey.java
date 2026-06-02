package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Esta interfaz se usa para verificcar firmas en datos firmados usando el algoritmo ECDSA y para      */
/*               generar secretos compartidos usando el algoritmo ECDH. Una implementacion de este interfaz debe     */
/*               tambien implementar los metodos del interfaz ECKey.                                                 */
/*********************************************************************************************************************/

public interface ECPublicKey extends PublicKey, ECKey {


    /*****************************************************************************************************************/
    /* Metodo        : setW.                                                                                         */
    /* Descripcion   : Envia el punto de la curva que incluye la clave publica.                                      */
    /* Parametros    :                                                                                               */
    /*  buffer       : buffer de entrada                                                                             */
    /*  offset       : offset dentro del buffer de entrada                                                           */
    /*  lenght       : longitud en bytes del punto especificado                                                      */
    /*****************************************************************************************************************/
    public void setW(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getW.                                                                                         */
    /* Descripcion   : Devuelve el punto de la curva que incluye la clave publica.                                   */
    /* Parametros    :                                                                                               */
    /*  buffer       : buffer de salida                                                                              */
    /*  offset       : offset dentro del buffer de salida                                                            */
    /* Retorna       : La longitud en bytes del valor secreto                                                        */
    /*****************************************************************************************************************/
    public short getW(byte[] buffer, short offset)throws CryptoException;



}
