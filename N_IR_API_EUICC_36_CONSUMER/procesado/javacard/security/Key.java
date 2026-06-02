
package javacard.security;

/*********************************************************************************************************************
 * Description : Este interfaz es la base para todas las claves. Un objeto Key establece su estado inicializado a    *
 *               true solo cuando todos los parametros del objeto Key han sido establecidos al menos una vez desde   *
 *               el momento en que el estado inicializado fue establecido a false.                                   *
**********************************************************************************************************************/
public interface Key{

    /*****************************************************************************************************************
     * Method		 : isInitialized.																				 *
     * Description   : Devuelve el estado de inicializacion de la clave.                                             *
	 * @return		 : TRUE si la clave ha sido inicializada.                                                        *
	 * /*****************************************************************************************************************/
    public boolean isInitialized();


    /*****************************************************************************************************************/
    /* Method        : clearKey.                                                                                     */
    /* Description   : Limpia la clave y establece el estado de inicializacion a FALSE.                              */
    /*****************************************************************************************************************/
    public void clearKey();


    /*****************************************************************************************************************
     * Method        : getType.                                                                                      *
     * Description   : Devuelve el tipo de clave.                                                                    *
	 * @return		 : Devuelve el tipo de clave.                                                                    *
	 * /*****************************************************************************************************************/
    public byte getType();


    /*****************************************************************************************************************
    * Method       : getSize.                                                                                      *
    * Description   : Devuelve el tamano de la clave en numero de bits.                                             *
	* @return		: Devuelve el tamano de la clave en numero de bits.                                             * 
    *****************************************************************************************************************/
    public short getSize();

}

