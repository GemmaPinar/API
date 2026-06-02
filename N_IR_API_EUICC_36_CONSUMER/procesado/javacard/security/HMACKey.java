
package javacard.security;


public interface HMACKey extends SecretKey{

    /*****************************************************************************************************************/
    /* Metodo        : setKey.                                                                                       */
    /* Descripcion   : Establece los datos de clave.                                                                 */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de inicializacion de la clave                               */
    /*  kOff         : offset dentro de keydata para comenzar                                                        */
    /*  kLen				 : Longitud de los datos de inicializacion de la clave																					 */		
    /*****************************************************************************************************************/
    public void setKey(byte[] keyData, short kOff, short kLen) throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;

    /*****************************************************************************************************************/
    /* Metodo        : getKey.                                                                                       */
    /* Descripcion   : Devuelve los datos de la clave                                                                */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de inicializacion de la clave                               */
    /*  kOff         : offset dentro de keydata para comenzar                                                        */
    /* Retorna       : Longitud en bytes de los datos de la clave devuelta.                                          */
    /*****************************************************************************************************************/
    public byte getKey(byte[] keyData, short kOff) throws CryptoException;

}

