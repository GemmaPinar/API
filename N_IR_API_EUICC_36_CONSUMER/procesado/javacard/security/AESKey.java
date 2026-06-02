
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz contiene una clave de 16/24/32 byte para calculos AES basados en el algoritmo Rijndael*/
/*               Cuando los datos de la clave se envian, la clave esta inicializada y preparada para su uso.         */
/*********************************************************************************************************************/

public interface AESKey extends SecretKey{

    /*****************************************************************************************************************/
    /* Metodo        : setKey.                                                                                       */
    /* Descripcion   : Envia los datos de clave. La longitud de los datos de la clave de entrada es 16/24/32 bytes.  */
    /*                 El formato de los datos es big-endian con alineacion derecha(el bit menos significativo es el */
    /*                 bit menos significativo del ultimo byte).Los datos de la clave de entrada se copian con la    */
    /*                 representacion interna.                                                                       */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de inicializacion de la clave                               */
    /*  kOff         : Offset dentro del byte array pasado donde comienzan los datos                                 */
    /*****************************************************************************************************************/
    public void setKey(byte[] keyData, short kOff) throws CryptoException,NullPointerException,
                                                          ArrayIndexOutOfBoundsException;

    /*****************************************************************************************************************/
    /* Metodo        : getKey.                                                                                       */
    /* Descripcion   : Obtiene los datos de clave. La longitud de los datos de la clave de salida es 16/24/32 bytes. */
    /*                 El formato de los datos es big-endian con alineacion derecha(el bit menos significativo es el */
    /*                 bit menos significativo del ultimo byte).Los datos de la clave de entrada se copian con la    */
    /*                 representacion interna.                                                                       */
    /* Parametros    :                                                                                               */
    /*  keydata      : byte array que contiene los datos de la clave a devolver.                                     */
    /*  kOff         : Offset dentro del byte array pasado donde comienzan los datos.                                */
    /* Retorna       : La longitud en bytes de los datos de la clave devuelta.                                       */
    /*****************************************************************************************************************/
    public byte getKey(byte[] keyData, short kOff)throws CryptoException;

}

