package javacard.security;

/*********************************************************************************************************************
 * Description : Esta interfaz es la base para las implementaciones de las claves privadas y publicas de los         *
 *               algoritmos EC. La implementacion de la clave privada EC debe tambien implementar los metodos del    *
 *               interfaz ECPrivateKey. La implementacion de la clave publica EC debe tambien implementar los        *
 *               metodos del interfaz ECPublicKey.                                                                   *
 *********************************************************************************************************************/

public interface ECKey {

    /*****************************************************************************************************************
     * Method        : setFieldFP.                                                                                   *
     * Description   : Establece el valor del parametro del campo especificado para claves del tipo                  *
     *                 TYPE_EC_FP_PRIVATE o TYPE_EC_FP_PUBLIC.                                                       *
     * Params			:																							 *
	 * @param buffer	: buffer de entrada																			 *
	 * @param offset	: offset dentro del buffer de entrada                                                        *
	 * @param length	: longitud en bytes del valor del parametro                                                  *
     *****************************************************************************************************************/
    public void setFieldFP(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setFieldF2M.                                                                                  *
     * Description   : Envia el valor del parametro del campo especificado para claves del tipo TYPE_EC_F2M_PRIVATE  *
     *                 o TYPE_EC_F2M_PUBLIC en el caso donde el polinomio es trinomial                               *
     * Params	     :                                                                                               *
	 * @param e1																									 *
	 * @param e2																									 *
	 * @param e3																									 *
     *****************************************************************************************************************/
    public void setFieldF2M(short e1, short e2, short e3)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setFieldF2M.                                                                                  *
     * Description   : Envia el valor del parametro del campo especificado para claves del tipo TYPE_EC_F2M_PRIVATE  *
     *                 o TYPE_EC_F2M_PUBLIC en el caso donde el polinomio es trinomial                               *
     * Params		 :                                                                                               *
	 * @param e																										 *
     *****************************************************************************************************************/
    public void setFieldF2M(short e)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setA.                                                                                         *
     * Description   : Envia el primer coeficiente de la curva de la clave.                                          *
     * Params		 :                                                                                               *
	 * @param buffer : buffer de entrada                                                                             *
	 * @param offset : offset dentro del buffer de entrada                                                           *
	 * @param length : longitud en bytes del valor del coeficiente                                                   *
     *****************************************************************************************************************/
    public void setA(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setB.                                                                                         *
     * Description   : Envia el segundo coeficiente de la curva de la clave.                                         *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de entrada                                                                             *
	 * @param offset : offset dentro del buffer de entrada                                                           *
	 * @param length : longitud en bytes del valor del coeficiente                                                   *
     *****************************************************************************************************************/
    public void setB(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setG.                                                                                         *
     * Description   : Envia el punto fijo de la curva.                                                              *
     * Params		 :                                                                                               *
	 * @param buffer : buffer de entrada                                                                             *
	 * @param offset : offset dentro del buffer de entrada                                                           *
	 * @param length : longitud en bytes del punto especificado                                                      *
     *****************************************************************************************************************/
    public void setG(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setR.                                                                                         *
     * Description   : Envia el orden del punto fijado G de la curva.                                                *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de entrada                                                                             *
	 * @param offset : offset dentro del buffer de entrada                                                           *
	 * @param length : longitud en bytes del orden                                                                   *
     *****************************************************************************************************************/
    public void setR(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : setK.                                                                                         *
     * Description   : Envia el cofactor del orden del punto fijado G de la curva.                                   *
     * Params	     :                                                                                               *
	 * @param K		 : valor del cofactor                                                                            *
     *****************************************************************************************************************/
    public void setK(short K);


    /*****************************************************************************************************************
     * Method        : getField.                                                                                     *
     * Description   : Devuelve el valor del parametro del campo especificado.                                       *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de salida                                                                              *
	 * @param offset : offset dentro del buffer de salida                                                            *
	 * @return		 : La longitud en bytes del parametro                                                            *
     *****************************************************************************************************************/
    public short getField(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : getA.                                                                                         *
     * Description   : Devuelve el primer coeficiente de la curva de la clave.                                       *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de salida                                                                              *
	 * @param offset : offset dentro del buffer de salida                                                            *
	 * @return		 : La longitud en bytes del coeficiente                                                          * 
     *****************************************************************************************************************/
    public short getA(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : getB.                                                                                         *
     * Description   : Devuelve el segundo coeficiente de la curva de la clave.                                      *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de salida                                                                              *
	 * @param offset : offset dentro del buffer de salida                                                            *
	 * @return		 : La longitud en bytes del coeficiente                                                          * 
     *****************************************************************************************************************/
    public short getB(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : getG.                                                                                         *
     * Description   : Devuelve el punto fijo de la curva.                                                           *
     * Params	     :                                                                                               *
	 * @param buffer : buffer de salida                                                                              *
	 * @param offset : offset dentro del buffer de salida                                                            *
	 * @return		 : La longitud en bytes del punto especificado                                                   *
     *****************************************************************************************************************/
    public short getG(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : getR.                                                                                         *
     * Description   : Devuelve el orden del punto fijo de la curva.                                                 *
     * Parametros    :                                                                                               *
	 * @param buffer : buffer de salida                                                                              *
	 * @param offset : offset dentro del buffer de salida                                                            *
	 * @return		 : La longitud en bytes del orden                                                                *
     *****************************************************************************************************************/
    public short getR(byte[] buffer, short offset)throws CryptoException;


    /*****************************************************************************************************************
     * Method        : getK.                                                                                         *
     * Description   : Devuelve el cofactor del orden del punto fijo G de la curva.                                  *
	 * @return		 : El valor del cofactor                                                                         * 
     *****************************************************************************************************************/
    public short getK()throws CryptoException;

// Version 3.0.5
//#if $ant:JC_305 == true
	/**
     * Copies the domain parameters from the specified <CODE>ECKey</CODE> instance into
     * the domain parameters of <code>this</code> object instance.
     * <p>
     * This method should only be used when a separate set of parameters is required.
     * It is better to share the domain parameters using the
     * {@link KeyBuilder#buildKeyWithSharedDomain(byte, byte, Key, boolean)} method
     * when the value of the domain parameters remains constant in time.
     * 
     * @param ecKey
     *        a key or domain parameter object from which the domain parameters will be copied
     * @throws CryptoException
     *         with the following reason codes:
     *         <ul>
     *         <li><CODE>CryptoException.ILLEGAL_VALUE</CODE> if the parameters could not be assigned because the given
     *         key is null, not of the correct size, or if some or all of the domain parameters are not valid</li>
     *         <li><CODE>CryptoException.UNINITIALIZED_KEY</CODE> if the domain parameters are not all present</li>
     *         </ul>
     */
    void copyDomainParametersFrom(ECKey ecKey) throws CryptoException;
//#endif	
}