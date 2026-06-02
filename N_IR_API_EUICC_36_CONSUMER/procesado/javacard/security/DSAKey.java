
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz es la base para los algoritmos DSA, tanto para implentaciones declaves privadas como  */
/*               publicas. Una implementacion de una clave privada debe tambien implementar los metodos del interfaz */
/*               DSAPrivateKey.Una implementacion de una clave publica debe tambien implementar los metodos del      */
/*               interfaz DSAPublicKey.                                                                              */
/*********************************************************************************************************************/
public  interface DSAKey{

    /*****************************************************************************************************************/
    /* Metodo        : setP.                                                                                         */
    /* Descripcion   : Establece el valor primo de la clave.                                                         */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro primo                      */
    /*  length       : longitud del valor primo de la clave                                                          */
    /*****************************************************************************************************************/
    public void setP(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setQ.                                                                                         */
    /* Descripcion   : Establece el valor sub-primo de la clave.                                                     */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro sub-primo                  */
    /*  length       : longitud del valor sub-primo de la clave                                                      */
    /*****************************************************************************************************************/
    public void setQ(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setG.                                                                                         */
    /* Descripcion   : Establece el valor base de la clave.                                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro base                       */
    /*  length       : longitud del valor base de la clave                                                           */
    /*****************************************************************************************************************/
    public void setG(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getP.                                                                                         */
    /* Descripcion   : Devuelve el valor primo de la clave.                                                          */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro primo                      */
    /* Retorna       : longitud en bytes del valor del parametro primo devuelto                                      */
    /*****************************************************************************************************************/
    public short getP(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getQ.                                                                                         */
    /* Descripcion   : Devuelve el valor sub-primo de la clave.                                                      */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro sub-primo                  */
    /* Retorna       : longitud en bytes del valor del parametro sub-primo devuelto                                  */
    /*****************************************************************************************************************/
    public short getQ(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getG.                                                                                         */
    /* Descripcion   : Devuelve el valor base de la clave.                                                           */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida                                                                          */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del parametro base                       */
    /* Retorna       : longitud en bytes del valor del parametro base devuelto                                       */
    /*****************************************************************************************************************/
    public short getG(byte[] buffer, short offset);

}

