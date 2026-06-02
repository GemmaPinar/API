
package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz se usa para verificar las firmas en datos firmados usando el algoritmo DSA. La        */
/*               implementacion de este interfaz debe tambien implementar los metodos del interfaz DSAKey.           */
/*********************************************************************************************************************/
public interface DSAPublicKey extends PublicKey,DSAKey{

    /*****************************************************************************************************************/
    /* Metodo        : setY.                                                                                         */
    /* Descripcion   : Establece los datos de la clave.                                                              */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de entrada.                                                                        */
    /*  offset       : offset dentro de buffer en el cual comienza el valor clave.                                   */
    /*  length       : longitud del valor clave.                                                                     */
    /*****************************************************************************************************************/
    public void setY(byte[] buffer, short offset, short length) throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : getY.                                                                                         */
    /* Descripcion   : Devuelve los datos de clave.                                                                  */
    /* Parametros    :                                                                                               */
    /*  buffer       : byte array de salida.                                                                         */
    /*  offset       : offset dentro de buffer en el cual comienza el valor clave.                                   */
    /* Retorna       : longitud en bytes del valor clave devuelto.                                                   */
    /*****************************************************************************************************************/
    public short getY(byte[] buffer, short offset);
}

