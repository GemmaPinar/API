
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Se utiliza para verificar firmas en datos firmados usando el algoritmo RSA. Puede tambien ser usado */
/*                por la clase javacardx.crypto.Cipher para encriptar/desencriptar.                                  */
/*********************************************************************************************************************/
public abstract interface RSAPublicKey extends PublicKey{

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
    /* Descripcion   : Establece el valor del exponente publico de la clave.                                         */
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
    /* Descripcion   : Devuelve el valor del exponente publico de la clave.                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del exponente.                           */
    /* Retorna       : Longitud en bytes del valor del exponente publico devuelto.                                   */
    /*****************************************************************************************************************/
    public short getExponent(byte[] buffer, short offset);

}

