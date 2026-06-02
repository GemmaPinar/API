
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz se usa para firmar datos usando el algoritmo RSA en su forma CRT.Puede tambien        */
/*               utilizarse por la clase javacardx.crypto.Cipher para encriptar/desencriptar mensajes.               */
/*********************************************************************************************************************/
public abstract interface RSAPrivateCrtKey extends PrivateKey{

    /*****************************************************************************************************************/
    /* Metodo        : setP.                                                                                         */
    /* Descripcion   : Establece el valor del parametro P.                                                           */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /*  length       : longitud del parametro                                                                        */
    /*****************************************************************************************************************/
    public void setP(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setQ.                                                                                         */
    /* Descripcion   : Establece el valor del parametro Q.                                                           */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /*  length       : longitud del parametro                                                                        */
    /*****************************************************************************************************************/
    public void setQ(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setDP1.                                                                                       */
    /* Descripcion   : Establece el valor del parametro DP1.                                                         */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro.                           */
    /*  length       : longitud del parametro.                                                                       */
    /*****************************************************************************************************************/
    public void setDP1(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setDQ1.                                                                                       */
    /* Descripcion   : Establece el valor del parametro DQ1.                                                         */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro.                           */
    /*  length       : longitud del parametro.                                                                       */
    /*****************************************************************************************************************/
    public void setDQ1(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setPQ.                                                                                        */
    /* Descripcion   : Establece el valor del parametro PQ.                                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro.                           */
    /*  length       : longitud del parametro.                                                                       */
    /*****************************************************************************************************************/
    public void setPQ(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getP.                                                                                         */
    /* Descripcion   : Devuelve el valor del parametro P.                                                            */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro.                           */
    /* Retorna       : Longitud en bytes del valor del parametro P devuelto.                                         */
    /*****************************************************************************************************************/
    public short getP(byte[] buffer, short offset);


    /*****************************************************************************************************************/
    /* Metodo        : getQ.                                                                                         */
    /* Descripcion   : Devuelve el valor del parametro Q.                                                            */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /* Retorna       : Longitud en bytes del valor del parametro Q devuelto.                                         */
    /*****************************************************************************************************************/
    public short getQ(byte[] buffer, short offset);


    /*****************************************************************************************************************/
    /* Metodo        : getDP1.                                                                                       */
    /* Descripcion   : Devuelve el valor del parametro DP1.                                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /* Retorna       : Longitud en bytes del valor del parametro DP1 devuelto.                                       */
    /*****************************************************************************************************************/
    public short getDP1(byte[] buffer, short offset);


    /*****************************************************************************************************************/
    /* Metodo        : getDQ1.                                                                                       */
    /* Descripcion   : Devuelve el valor del parametro DQ1.                                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /* Retorna       : Longitud en bytes del valor del parametro DQ1 devuelto.                                       */
    /*****************************************************************************************************************/
    public short getDQ1(byte[] buffer, short offset);


    /*****************************************************************************************************************/
    /* Metodo        : getPQ.                                                                                        */
    /* Descripcion   : Devuelve el valor del parametro PQ.                                                           */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro                            */
    /* Retorna       : Longitud en bytes del valor del parametro PQ devuelto.                                        */
    /*****************************************************************************************************************/
    public short getPQ(byte[] buffer, short offset);

}

