
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz se usa para firmar los datos usando el algoritmo DSA. La implementacion de este       */
/*               interfaz debe tambien implementar los metodos del interfaz DSAKey.                                  */
/*********************************************************************************************************************/
public interface DSAPrivateKey extends PrivateKey,DSAKey{

    /*****************************************************************************************************************/
    /* Metodo        : setX.                                                                                         */
    /* Descripcion   : Establece los datos de la clave.                                                              */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor del modulo.                              */
    /*  length       : longitud del modulo.                                                                          */
    /*****************************************************************************************************************/
    public void setX(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getX.                                                                                         */
    /* Descripcion   : Devuelve los datos de clave.                                                                  */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor clave.                                   */
    /* Retorna       : longitud en bytes del valor clave devuelto.                                                   */
    /*****************************************************************************************************************/
    public short getX(byte[] buffer, short offset);

}

