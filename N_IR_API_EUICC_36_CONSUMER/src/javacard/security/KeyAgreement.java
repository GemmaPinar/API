
package javacard.security;


/*********************************************************************************************************************/
/* Description : Esta clase es la clase base para los algoritmos de claves acordadas tales como Diffie-Hellman y EC  */
/*               Diffie-Hellman. Las implementaciones de este tipo de algoritmos deben extender esta clase e         */
/*               implemenar todos sus metodos abstractos. Una perdida de alimentacion o el reseteo de la tarjeta     */
/*               provocara una reinicializacion del objeto KeyAgreement a su estado previo a la llamada al metodo    */
/*               init().                                                                                             */
/*********************************************************************************************************************/
public abstract class KeyAgreement {


    //Codigos de los algoritmos
    public static final byte ALG_EC_SVDP_DH     = 1;
    public static final byte ALG_EC_SVDP_DHC    = 2;
		
    // Constantes version 3.0
    public static final byte ALG_EC_SVDP_DH_KDF     = 1;
    public static final byte ALG_EC_SVDP_DHC_KDF    = 2;
    public static final byte ALG_EC_SVDP_DH_PLAIN   = 3;
    public static final byte ALG_EC_SVDP_DHC_PLAIN  = 4;
	
// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte ALG_EC_PACE_GM = 5;
	public static final byte ALG_EC_SVDP_DH_PLAIN_XY = 6;
	public static final byte ALG_DH_PLAIN = 7;
//#endif	


    /*****************************************************************************************************************
     * Method        : Constructor protegido.                                                                        *
     * Description   : Construye una instancia de KeyAgreement.                                                      *
     *****************************************************************************************************************/
    protected KeyAgreement(){

    }


    /****************************************************************************************************************************
	 * Method					: getInstance.																					*
	 * Description				: Crea una instancia del objeto KeyAgreement del algoritmo selecccionado.						*
	 * @param algorithm			: algoritmo deseado																				*
	 * @param externalAccess	: si este parametro es true indica que la instancia sera compartida entre multiples instancias	*
	 *							de applets y que la instancia de KeyAgreement tambien sera accedida cuando el propietario de	*
	 *							la instancia de KeyAgreement no sea el applet actualmente seleccionado. Ademas, si es true,		*
	 *							la implementacion no debe reservar espacio transitorio para datos internos del tipo				*
	 *							 CLEAR_ON_DESELECT.																				*
	 * @return					: La instancia del objeto KeyAgreement del algoritmo solicitado.								*
	 * @throws javacard.security.CryptoException	*
	 * **************************************************************************************************************************/
	public static final KeyAgreement getInstance(byte algorithm, boolean externalAccess) throws CryptoException {
		
		KeyAgreement instancia = null;
		
//ALG_EC_SVDP_DH
//#if $ant:EC_ALG_KEYAGREEMENT == true		

		if ((algorithm == ALG_EC_SVDP_DH) || (algorithm == ALG_EC_SVDP_DH_KDF)) {
			
			instancia = (KeyAgreement) new EC_SVDP_DH_KDF(algorithm);
			
		} else if ((algorithm == ALG_EC_SVDP_DHC) || (algorithm == ALG_EC_SVDP_DHC_KDF)) {

			instancia = (KeyAgreement) new EC_SVDP_DHC_KDF(algorithm);
			
		} else if (algorithm == ALG_EC_SVDP_DH_PLAIN) {

			instancia = (KeyAgreement) new EC_SVDP_DH_PLAIN(algorithm);
			
		} else if (algorithm == ALG_EC_SVDP_DHC_PLAIN) {

			instancia = (KeyAgreement) new EC_SVDP_DHC_PLAIN(algorithm);
			
		} 

//EC_ALG_KEYAGREEMENT_305		 
//#.if $ant:EC_ALG_KEYAGREEMENT_305 == true
		
		else if (algorithm == ALG_EC_PACE_GM) {

			instancia = (KeyAgreement) new EC_PACE_GM(algorithm);
			
		} else if (algorithm == ALG_EC_SVDP_DH_PLAIN_XY) {

			instancia = (KeyAgreement) new EC_SVDP_DH_PLAIN_XY(algorithm);
			
		} else if (algorithm == ALG_DH_PLAIN) {

			instancia = (KeyAgreement) new EC_DH_PLAIN(algorithm);
			
		} 

//#.endif
		
		else {
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}

//#else
		CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		
//#endif
		return instancia;		
	}


    /****************************************************************************************************************/
    /**																												*
	 * Method        : init                                                                                         *
     * Description   : Inicializa el objeto con la clave privada dada.                                              *
     * Params		 :																									*
     *																												*
	 * @param privKey																								*
	 ****************************************************************************************************************/
    public abstract void init(PrivateKey privKey)throws CryptoException;


    /*****************************************************************************************************************
     * Method       : getAlgorithm                                                                                  *
     * Description  : Obtiene el algoritmo KeyAgreement.                                                            *
	 * @return		: Codigo del algoritmo.                                                                         *
	 *****************************************************************************************************************/
    public abstract byte getAlgorithm();


    /*****************************************************************************************************************
     * Method        : generateSecret.                                                                               *
     * Description   : Genera los datos secretos para el algoritmo solicitado usando el PrivateKey especificado en   *
     *                 la inicializacion y los datos de la clave publia pasada.                                      *
     * Params				:                                                                                        *
	 * @param publicData	: buffer que mantiene los datos publicos de la segunda parte.                            *
	 * @param publicOffset	: offset dentro de publicData a partir del cual comienzan los datos.                     *
	 * @param publicLength	: longitud en bytes de los datos publicos.                                               *
	 * @param secret		: buffer que mantiene los datos secretos de salida.                                      *
	 * @param secretOffset	: buffer que mantiene los datos secretos de salida.                                      *
	 * @return				: longitud en bytes de los datos secretos.												 *
	 *****************************************************************************************************************/
    public abstract short generateSecret(byte[] publicData, short publicOffset, short publicLength, byte[] secret,
                                         short secretOffset)throws CryptoException;


}
