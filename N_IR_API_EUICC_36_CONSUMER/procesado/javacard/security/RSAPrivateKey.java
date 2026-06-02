
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : La clase RSAPrivateKey se utiliza para firmar datos usando el algoritmo RSA en su forma             */
/*               modulo/exponente.Puede tambien ser usado por la clase javacardx.crypto.Cipher para                  */
/*               encriptar/desencriptar.                                                                             */
/*********************************************************************************************************************/
public interface RSAPrivateKey extends PrivateKey{

    /*****************************************************************************************************************/
    /* Metodo        : setModulus.                                                                                   */
    /* Descripcion   : Establece el valor del modulo de la clave.                                                    */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del modulo.                              */
    /*  length       : longitud del modulo.                                                                          */
    /*****************************************************************************************************************/
    public void setModulus(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setExponent.                                                                                  */
    /* Descripcion   : Establece el valor del exponent privado de la clave.                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del exponente.                           */
    /*  length       : longitud del exponente.                                                                       */
    /*****************************************************************************************************************/
    public void setExponent(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getModulus.                                                                                   */
    /* Descripcion   : Devuelve el valor del modulo de la clave.                                                     */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del modulo.                              */
    /* Retorna       : Longitud en bytes del valor del modulo devuelto.                                              */
    /*****************************************************************************************************************/
    public short getModulus(byte[] buffer, short offset);


    /*****************************************************************************************************************/
    /* Metodo        : getExponent.                                                                                  */
    /* Descripcion   : Devuelve el valor del exponente privado de la clave.                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del exponente.                           */
    /* Retorna       : Longitud en bytes del valor del exponente privado devuelto.                                   */
    /*****************************************************************************************************************/
    public short getExponent(byte[] buffer, short offset);

}

