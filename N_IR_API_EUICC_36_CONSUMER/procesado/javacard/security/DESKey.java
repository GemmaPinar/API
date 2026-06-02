
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz contiene una clave de 16/24/32 byte para calculos AES basados en el algoritmo Rijndael*/
/*               Cuando los datos de la clave se envian, la clave esta inicializa y preparada para su uso.           */
/*********************************************************************************************************************/

public interface DESKey extends SecretKey{

    /*****************************************************************************************************************/
    /* Metodo        : setKey.                                                                                       */
    /* Descripcion   : Establece los datos de clave.                                                                 */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de inicializacion de la clave                               */
    /*  kOff         : offset dentro de keydata para comenzar                                                        */
    /*****************************************************************************************************************/
    public void setKey(byte[] keyData, short kOff) throws CryptoException, NullPointerException,
                                                            ArrayIndexOutOfBoundsException;

    /*****************************************************************************************************************/
    /* Metodo        : getKey.                                                                                       */
    /* Descripcion   : Devuelve los datos de la clave                                                                */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de inicializacion de la clave                               */
    /*  kOff         : offset dentro de keydata para comenzar                                                        */
    /* Retorna       : Longitud en bytes de los datos de la clave devuelta.                                          */
    /*****************************************************************************************************************/
    public byte getKey(byte[] keyData, short kOff);

}

