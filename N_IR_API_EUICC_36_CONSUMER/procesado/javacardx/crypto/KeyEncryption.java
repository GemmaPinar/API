
package javacardx.crypto;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz define los metodos usados para acceder a los datos de las claves de cifrado para la   */
/*               implementacion de una clave.                                                                        */
/*********************************************************************************************************************/
public interface KeyEncryption {

    /*****************************************************************************************************************/
    /* Metodo           : setKeyCipher.                                                                              */
    /* Descripcion      : Pone el objeto Cipher que va a ser usado para descifrar los datos de la clave de entrada   */
    /*                    y los parametros de la clave en los metodos set.                                           */
    /* Parametros       :                                                                                            */
    /*  keyCipher       : objeto Cipher de desencriptacion para desencriptar los datos clave de entrada.El parametro */
    /*                    null indica que no se necesita desencriptar.                                               */
    /*****************************************************************************************************************/
    public void setKeyCipher(Cipher keyCipher);


    /*****************************************************************************************************************/
    /* Metodo           : getKeyCipher.                                                                              */
    /* Descripcion      : Devuelve el objeto Cipher que va a ser usado para descifrar los datos de la clave de       */
    /*                    entrada y los parametros de la clave en los metodos set.                                   */
    /* Parametros       : Ninguno.                                                                                   */
    /* Retorna          : KeyCipher, el objeto Cipher que va a ser usado para descifrar los datos de la clave de     */
    /*                    entrada y los parametros de la clave en los metodos set.                                   */
    /*****************************************************************************************************************/
    public Cipher getKeyCipher();

}

