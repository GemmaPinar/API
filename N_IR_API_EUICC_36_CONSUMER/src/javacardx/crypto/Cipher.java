package javacardx.crypto;

import javacard.security.CryptoException;
import javacard.security.Key;

// Version 3.0.5
//#if $ant:JC_305 == true
import javacardx.crypto.AEADCipher;
import mmar.nativojc.*;
import javacard.framework.*;
//#endif

/**
 * ******************************************************************************************************************
 */
/* Descripcion : Esta clase es la base para los algoritmos de cifrado.                                               */
/**
 * ******************************************************************************************************************
 */
public abstract class Cipher {

    //Tipos de algoritmos para realizar los cifrados
	public static final byte ALG_DES_CBC_NOPAD = (byte) 0x01;

	public static final byte ALG_DES_CBC_ISO9797_M1 = (byte) 0x02;

	public static final byte ALG_DES_CBC_ISO9797_M2 = (byte) 0x03;

	public static final byte ALG_DES_CBC_PKCS5 = (byte) 0x04;

	public static final byte ALG_DES_ECB_NOPAD = (byte) 0x05;

	public static final byte ALG_DES_ECB_ISO9797_M1 = (byte) 0x06;

	public static final byte ALG_DES_ECB_ISO9797_M2 = (byte) 0x07;

	public static final byte ALG_DES_ECB_PKCS5 = (byte) 0x08;

	public static final byte ALG_RSA_ISO14888 = (byte) 0x09;

	public static final byte ALG_RSA_PKCS1 = (byte) 0x0A;

	public static final byte ALG_RSA_ISO9796 = (byte) 0x0B;

	public static final byte ALG_RSA_NOPAD = (byte) 0x0C;

	public static final byte ALG_AES_BLOCK_128_CBC_NOPAD = (byte) 0x0D;

	public static final byte ALG_AES_BLOCK_128_ECB_NOPAD = (byte) 0x0E;

	public static final byte ALG_RSA_PKCS1_OAEP = (byte) 0x0F;

	//Utilizado en el metodo init() para indicar que se van a descifrar los datos
	public static final byte MODE_DECRYPT = (byte) 0x01;

	//Utilizado en el metodo init() para indicar que se van a cifrar los datos
	public static final byte MODE_ENCRYPT = (byte) 0x02;

    // Constantes version 2.2.2
	public static final byte ALG_KOREAN_SEED_ECB_NOPAD = 16;
	public static final byte ALG_KOREAN_SEED_CBC_NOPAD = 17;

    // Constantes version 3.0
	public static final byte ALG_AES_BLOCK_192_CBC_NOPAD = 18;
	public static final byte ALG_AES_BLOCK_192_ECB_NOPAD = 19;
	public static final byte ALG_AES_BLOCK_256_CBC_NOPAD = 20;
	public static final byte ALG_AES_BLOCK_256_ECB_NOPAD = 21;
	public static final byte ALG_AES_CBC_ISO9797_M1 = 22;
	public static final byte ALG_AES_CBC_ISO9797_M2 = 23;
	public static final byte ALG_AES_CBC_PKCS5 = 24;
	public static final byte ALG_AES_ECB_ISO9797_M1 = 25;
	public static final byte ALG_AES_ECB_ISO9797_M2 = 26;
	public static final byte ALG_AES_ECB_PKCS5 = 27;

// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte CIPHER_AES_CBC = 1;
	public static final byte CIPHER_AES_ECB = 2;
	public static final byte CIPHER_DES_CBC = 3;
	public static final byte CIPHER_DES_ECB = 4;
	public static final byte CIPHER_KOREAN_SEED_CBC = 5;
	public static final byte CIPHER_KOREAN_SEED_ECB = 6;
	public static final byte CIPHER_RSA = 7;
	//public static final byte CIPHER_AES_CTR = (byte) 0x08; //Se mete en JC3.1
	// Padding algorithm choices for the cipher algorithms in the
	// Signature.getInstance method as well as Cipher.getInstance method.
	public static final byte PAD_NULL = 0;
	public static final byte PAD_NOPAD = 1;
	public static final byte PAD_ISO9797_M1 = 2;
	public static final byte PAD_ISO9797_M2 = 3;
	public static final byte PAD_ISO9797_1_M1_ALG3 = 4;
	public static final byte PAD_ISO9797_1_M2_ALG3 = 5;
	public static final byte PAD_PKCS5 = 6;
	public static final byte PAD_PKCS1 = 7;
	public static final byte PAD_PKCS1_PSS = 8;
	public static final byte PAD_PKCS1_OAEP = 9;
	public static final byte PAD_ISO9796 = 10;
	public static final byte PAD_ISO9796_MR = 11;
	public static final byte PAD_RFC2409 = 12;
	public static final byte PAD_PKCS1_OAEP_SHA224 = 13;
	public static final byte PAD_PKCS1_OAEP_SHA256 = 14;
	public static final byte PAD_PKCS1_OAEP_SHA384 = 15;
	public static final byte PAD_PKCS1_OAEP_SHA512 = 16;
	public static final byte PAD_PKCS1_OAEP_SHA3_224 = 17;
	public static final byte PAD_PKCS1_OAEP_SHA3_256 = 18;
	public static final byte PAD_PKCS1_OAEP_SHA3_384 = 19;
	public static final byte PAD_PKCS1_OAEP_SHA3_512 = 20;
	public static final byte ALG_AES_CTR = (byte) 0xF0;
//#endif	

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo        : Constructor.                                                                                  */
	/* Parametros    : Ninguno.                                                                                      */
	/**
	 * **************************************************************************************************************
	 */
	protected Cipher() {

	}

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : getInstance.                                                                               */
	/* Descripcion      : Crea un objeto Cipher del algoritmo seleccionado.                                          */
	/* Parametros       :                                                                                            */
	/*  algorithm       : el algoritmo seleccionado para crear el objeto.                                            */
	/*  externalAccess  : si es true indica que la instancia sera compartida entre multiples instancias de applet    */
	/*                    y la instancia sera accedida cuando el poseedor de la instancia no es el applet actualmente*/
	/*                    seleccionado.                                                                              */
	/* Retorna          : El objeto Cipher creado.                                                                   */
	/**
	 * **************************************************************************************************************
	 */
	public static final Cipher getInstance(byte algorithm, boolean externalAccess) throws CryptoException {

		Cipher instancia = null;
		byte type = CIPHER_DES_CBC;
		byte padding = PAD_NOPAD;

		switch (algorithm) {
//DES_CBC_NOPAD
//#if $ant:DES_CBC_NOPAD == true
			case ALG_DES_CBC_NOPAD:
				type = CIPHER_DES_CBC;
				padding = PAD_NOPAD;
				break;
//#endif
//DES_ECB_NOPAD
//#if $ant:DES_ECB_NOPAD == true
			case ALG_DES_ECB_NOPAD:
				type = CIPHER_DES_ECB;
				padding = PAD_NOPAD;
				break;
//#endif
//DES_CBC_ISO9797_M1
//#if $ant:DES_CBC_ISO9797_M1 == true
			case ALG_DES_CBC_ISO9797_M1:
				type = CIPHER_DES_CBC;
				padding = PAD_ISO9797_M1; 
				break;
//#endif
//DES_CBC_ISO9797_M2
//#if $ant:DES_CBC_ISO9797_M2 == true
			case ALG_DES_CBC_ISO9797_M2:
				type = CIPHER_DES_CBC;
				padding = PAD_ISO9797_M2;
				break;
//#endif
//DES_ECB_ISO9797_M1
//#if $ant:DES_ECB_ISO9797_M1 == true
			case ALG_DES_ECB_ISO9797_M1:
				type = CIPHER_DES_ECB;
				padding = PAD_ISO9797_M1;
				break;
//#endif
//DES_ECB_ISO9797_M2
//#if $ant:DES_ECB_ISO9797_M2 == true
			case ALG_DES_ECB_ISO9797_M2:
				type = CIPHER_DES_ECB;
				padding = PAD_ISO9797_M2;
				break;
//#endif
//AES_BLOCK_128_CBC_NOPAD
//#if $ant:AES_BLOCK_128_CBC_NOPAD == true
			case ALG_AES_BLOCK_128_CBC_NOPAD:
				type = CIPHER_AES_CBC;
				padding = PAD_NOPAD; 
				break;
//#endif
//AES_BLOCK_128_ECB_NOPAD
//#if $ant:AES_BLOCK_128_ECB_NOPAD == true
			case ALG_AES_BLOCK_128_ECB_NOPAD:
				type = CIPHER_AES_ECB;
				padding = PAD_NOPAD;
				break;
//#endif
//AES_CBC_PKCS5
//#if $ant:AES_CBC_PKCS5 == true
			case ALG_AES_CBC_PKCS5:
				type = CIPHER_AES_CBC;
				padding = PAD_PKCS5;
				break;
//#endif
//AES_ECB_PKCS5
//#if $ant:AES_ECB_PKCS5 == true
			case ALG_AES_ECB_PKCS5:
				type = CIPHER_AES_ECB;
				padding = PAD_PKCS5;
				break;
//#endif
//AES_CBC_ISO9797_M1
//#if $ant:AES_CBC_ISO9797_M1 == true
			case ALG_AES_CBC_ISO9797_M1:
				type = CIPHER_AES_CBC;
				padding = PAD_ISO9797_M1;
				break;
//#endif
//AES_CBC_ISO9797_M2
//#if $ant:AES_CBC_ISO9797_M2 == true
			case ALG_AES_CBC_ISO9797_M2:
				type = CIPHER_AES_CBC;
				padding = PAD_ISO9797_M2;
				break;
//#endif
//AES_ECB_ISO9797_M1
//#if $ant:AES_ECB_ISO9797_M1 == true
			case ALG_AES_ECB_ISO9797_M1:
				type = CIPHER_AES_ECB;
				padding = PAD_ISO9797_M1;
				break;
//#endif
//AES_ECB_ISO9797_M2
//#if $ant:AES_ECB_ISO9797_M2 == true
			case ALG_AES_ECB_ISO9797_M2:
				type = CIPHER_AES_ECB;
				padding = PAD_ISO9797_M2;
				break;
//#endif
//DES_CBC_PKCS5
//#if $ant:DES_CBC_PKCS5 == true
			case ALG_DES_CBC_PKCS5:
				type = CIPHER_DES_CBC;
				padding = PAD_PKCS5;
				break;
//#endif
//DES_ECB_PKCS5
//#if $ant:DES_ECB_PKCS5 == true
			case ALG_DES_ECB_PKCS5:
				type = CIPHER_DES_ECB;
				padding = PAD_PKCS5;
				break;
//#endif
//RSA_PKCS1
//#if $ant:RSA_PKCS1 == true
			case ALG_RSA_PKCS1:
				type = CIPHER_RSA;
				padding = PAD_PKCS1;
				break;
//#endif
//RSA_NOPAD
//#if $ant:RSA_NOPAD == true
			case ALG_RSA_NOPAD:
				type = CIPHER_RSA;
				padding = PAD_NOPAD;
				break;
//#endif
//RSA_OAEP
//#if $ant:RSA_OAEP == true
			case ALG_RSA_PKCS1_OAEP:
				type = CIPHER_RSA;
				padding = PAD_PKCS1_OAEP;
				break;
//#endif			
// Version 3.0.5
//#if $ant:JC_305 == true
//AES_GCM
//#.if $ant:AES_GCM == true
			case AEADCipher.ALG_AES_GCM:
				type = AEADCipher.CIPHER_AES_GCM;
				padding = PAD_NULL;
				break;
//#.endif
//AES_CCM
//#.if $ant:AES_CCM == true
			case AEADCipher.ALG_AES_CCM:
				type = AEADCipher.CIPHER_AES_CCM;
				padding = PAD_NULL;
				break;
//#.endif
//AES_CTR
//#.if $ant:AES_CTR == true
			case ALG_AES_CTR:
				type = 0x08;
				padding = PAD_NOPAD;
				break;
//#.endif
//#endif
			default:

				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		
		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(algorithm, type, padding, (byte)0, (byte)0x50) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}

		switch(type){
// Version 3.0.5
//#if $ant:JC_305 == true			
			case CIPHER_DES_CBC:
			case CIPHER_DES_ECB:
				instancia = new NormalCipherDES(algorithm, type, padding);
				break;
//AES
//#.if $ant:AES == true					
			case CIPHER_AES_CBC:
			case CIPHER_AES_ECB:
				instancia = new NormalCipherAES(algorithm, type, padding);
				break;
//#.endif				
//AES_GCM
//#.if $ant:AES_GCM == true
			case AEADCipher.CIPHER_AES_GCM:
				instancia = new NormalCipherAEAD(algorithm, type, padding);
				break;
//#.endif
//AES_CCM
//#.if $ant:AES_CCM == true
			case AEADCipher.CIPHER_AES_CCM:
				instancia = new NormalCipherAEAD(algorithm, type, padding);
				break;
//#.endif
//AES_CTR
//#.if $ant:AES_CTR == true
			//case CIPHER_AES_CTR:
			case 0x08: //Constant value CIPHER_AES_CTR will be added in JC 3.1
				instancia = new NormalCipherAES(algorithm, type, padding);
				break;
//#.endif
//RSA
//#.if $ant:RSA == true				
			case CIPHER_RSA:
				instancia = new NormalCipherRSA(algorithm, padding);
				break;
//#.endif				
//#else	
			case CIPHER_DES_CBC:
			case CIPHER_DES_ECB:
				instancia = new NormalCipherDES(algorithm);
				break;
//AES
//#.if $ant:AES == true					
			case CIPHER_AES_CBC:
			case CIPHER_AES_ECB:
				instancia = new NormalCipherAES(algorithm);
				break;
//#.endif	
//RSA
//#.if $ant:RSA == true
			case CIPHER_RSA:
				instancia = new NormalCipherRSA(algorithm);
				break;
//#.endif
//#endif
		}

		return ((Cipher)instancia);
	}

// Version 3.0.5
//#if $ant:JC_305 == true
	/**
	 * Creates a <code>Cipher</code> object instance with the selected of the
	 * selected raw cipher algorithm and padding algorithm.
	 * <p>
	 * Note:
	 * <ul>
	 * <li><em>When the padding algorithm is built into the cipher algorithm use
	 * the <code>PAD_NULL</code> choice for the padding algorithm.</em>
	 * </ul>
	 *
	 * @param cipherAlgorithm the desired cipher algorithm. Valid codes listed
	 * in <code>CIPHER_*</code> constants in this class.g.
	 * {@link #CIPHER_AES_CBC CIPHER_AES_CBC}.
	 * @param paddingAlgorithm the desired padding algorithm. Valid codes listed
	 * in <code>PAD_*</code> constants in this class e.g.
	 * {@link #PAD_NULL PAD_NULL}.
	 * @param externalAccess <code>true</code> indicates that the instance will
	 * be shared among multiple applet instances and that the
	 * <code>Cipher</code> instance will also be accessed (via a
	 * <code>Shareable</code> interface) when the owner of the
	 * <code>Cipher</code> instance is not the currently selected applet. If
	 * <code>true</code> the implementation must not allocate CLEAR_ON_DESELECT
	 * transient space for internal data.
	 * @return the <code>Cipher</code> object instance of the requested
	 * algorithm
	 * @exception CryptoException with the following reason codes:
	 * <ul>
	 * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if cipher algorithm or
	 * padding algorithm or their combination or the requested shared access
	 * mode is not supported.
	 * </ul>
	 * @since 3.0.4
	 * @see #getInstance(byte, boolean)
	 * @see #getCipherAlgorithm()
	 * @see #getPaddingAlgorithm()
	 */
	public static final Cipher getInstance(byte cipherAlgorithm,
			byte paddingAlgorithm,
			boolean externalAccess)
			throws CryptoException {
		Cipher instancia = null;
		
		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(cipherAlgorithm, paddingAlgorithm, (byte)0, (byte)0, (byte)0x60) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}

		switch (cipherAlgorithm) {

			case CIPHER_DES_CBC: {
				switch (paddingAlgorithm) {
//#.if $ant:DES_CBC_NOPAD == true	
					case PAD_NOPAD: {
						instancia = new NormalCipherDES(ALG_DES_CBC_NOPAD, CIPHER_DES_CBC, PAD_NOPAD);
						break;
					}
//#.endif
//#.if $ant:DES_CBC_ISO9797_M1 == true	
					case PAD_ISO9797_M1: {
						instancia = new NormalCipherDES(ALG_DES_CBC_ISO9797_M1, CIPHER_DES_CBC, PAD_ISO9797_M1);
						break;
					}
//#.endif
//#.if $ant:DES_CBC_ISO9797_M2 == true	
					case PAD_ISO9797_M2: {
					    instancia = new NormalCipherDES(ALG_DES_CBC_ISO9797_M2, CIPHER_DES_CBC, PAD_ISO9797_M2);
						break;
					}
//#.endif
//#.if $ant:DES_CBC_PKCS5 == true	
					case PAD_PKCS5: {
						instancia = new NormalCipherDES(ALG_DES_CBC_PKCS5, CIPHER_DES_CBC, PAD_PKCS5);
						break;
					}
//#.endif
					default: {
						break;
					}
				}
				break;
			}
				
			case CIPHER_DES_ECB: {
				switch (paddingAlgorithm) {
//#.if $ant:DES_ECB_NOPAD == true
					case PAD_NOPAD: {
						instancia = new NormalCipherDES(ALG_DES_ECB_NOPAD, CIPHER_DES_ECB, PAD_NOPAD);
						break;
					}
//#.endif
//#.if $ant:DES_ECB_ISO9797_M1 == true
					case PAD_ISO9797_M1: {
						instancia = new NormalCipherDES(ALG_DES_ECB_ISO9797_M1, CIPHER_DES_ECB, PAD_ISO9797_M1);
						break;
					}
//#.endif
//#.if $ant:DES_ECB_ISO9797_M2 == true
					case PAD_ISO9797_M2: {
						instancia = new NormalCipherDES(ALG_DES_ECB_ISO9797_M2, CIPHER_DES_ECB, PAD_ISO9797_M2);
						break;
					}
//#.endif
//#.if $ant:DES_ECB_NOPAD == true
					case PAD_PKCS5: {
						instancia = new NormalCipherDES(ALG_DES_ECB_PKCS5, CIPHER_DES_ECB, PAD_PKCS5);
						break;
					}
//#.endif
					default : {
						break;
					}
				}
				break;
			}		
		
			case CIPHER_AES_CBC: {
				switch (paddingAlgorithm) {
//#.if $ant:AES_BLOCK_128_CBC_NOPAD == true	
					case PAD_NOPAD: {
					    instancia = new NormalCipherAES(ALG_AES_BLOCK_128_CBC_NOPAD, CIPHER_AES_CBC, PAD_NOPAD);
						break;
					}
//#.endif
//#.if $ant:AES_CBC_ISO9797_M1 == true	
					case PAD_ISO9797_M1: {
						instancia = new NormalCipherAES(ALG_AES_CBC_ISO9797_M1, CIPHER_AES_CBC, PAD_ISO9797_M1);
						break;
					}
//#.endif
//#.if $ant:AES_CBC_ISO9797_M2 == true	
					case PAD_ISO9797_M2: {
						instancia = new NormalCipherAES(ALG_AES_CBC_ISO9797_M2, CIPHER_AES_CBC, PAD_ISO9797_M2);
						break;
					}
//#.endif
//#.if $ant:AES_CBC_PKCS5 == true	
					case PAD_PKCS5: {
						instancia = new NormalCipherAES(ALG_AES_CBC_PKCS5, CIPHER_AES_CBC, PAD_PKCS5);
						break;
					}
//#.endif
					default: {
						break;
					}
				}
				break;
			}
			
			case CIPHER_AES_ECB: {
				switch (paddingAlgorithm) {
//#.if $ant:AES_BLOCK_128_ECB_NOPAD == true	
					case PAD_NOPAD: {
					    instancia = new NormalCipherAES(ALG_AES_BLOCK_128_ECB_NOPAD, CIPHER_AES_ECB, PAD_NOPAD);
						break;
					}
//#.endif
//#.if $ant:AES_ECB_ISO9797_M1 == true	
					case PAD_ISO9797_M1: {
						instancia = new NormalCipherAES(ALG_AES_ECB_ISO9797_M1, CIPHER_AES_ECB, PAD_ISO9797_M1);
						break;
					}
//#.endif
//#.if $ant:AES_ECB_ISO9797_M2 == true	
					case PAD_ISO9797_M2: {
						instancia = new NormalCipherAES(ALG_AES_ECB_ISO9797_M2, CIPHER_AES_ECB, PAD_ISO9797_M2);
						break;
					}
//#.endif
//#.if $ant:AES_ECB_PKCS5 == true	
					case PAD_PKCS5: {
						instancia = new NormalCipherAES(ALG_AES_ECB_PKCS5, CIPHER_AES_ECB, PAD_PKCS5);
						break;
					}
//#.endif
					default: {
						break;
					}
				}
				break;
			}
			
//#.if $ant:AES_CTR == true	
			case 0x08: { //CIPHER_AES_CTR
				switch (paddingAlgorithm) {
					case PAD_NOPAD: {
						instancia = new NormalCipherAES(ALG_AES_CTR, (byte)0x08, PAD_NOPAD);
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
//#.endif
			
//#.if $ant:AES_GCM == true	
			case AEADCipher.CIPHER_AES_GCM:{
				switch (paddingAlgorithm) {
					case PAD_NULL: {
						instancia = new NormalCipherAEAD(AEADCipher.ALG_AES_GCM, AEADCipher.CIPHER_AES_GCM, PAD_NULL);
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
//#.endif

		
			case CIPHER_RSA: {
				switch (paddingAlgorithm) {
//#.if $ant:RSA_NOPAD == true	
					case PAD_NOPAD: {
						instancia = new NormalCipherRSA(ALG_RSA_NOPAD, PAD_NOPAD);
						break;
					}
//#.endif
//#.if $ant:RSA_PKCS1 == true	
					case PAD_PKCS1: {
					    instancia = new NormalCipherRSA(ALG_RSA_PKCS1, PAD_PKCS1);
						break;
					}
//#.endif
//#.if $ant:RSA_OAEP == true	
					case PAD_PKCS1_OAEP: {
						instancia = new NormalCipherRSA(ALG_RSA_PKCS1_OAEP, PAD_PKCS1_OAEP);
						break;
					}
					case PAD_PKCS1_OAEP_SHA224: {
						instancia = new NormalCipherRSA(ALG_RSA_PKCS1_OAEP, PAD_PKCS1_OAEP_SHA224);
						break;
					}
					case PAD_PKCS1_OAEP_SHA256: {
						instancia = new NormalCipherRSA(ALG_RSA_PKCS1_OAEP, PAD_PKCS1_OAEP_SHA256);
						break;
					}
					case PAD_PKCS1_OAEP_SHA384: {
						instancia = new NormalCipherRSA(ALG_RSA_PKCS1_OAEP, PAD_PKCS1_OAEP_SHA384);
						break;
					}
					case PAD_PKCS1_OAEP_SHA512: {
						instancia = new NormalCipherRSA(ALG_RSA_PKCS1_OAEP, PAD_PKCS1_OAEP_SHA512);
						break;
					}
//#.endif
					default: {
						break;
					}
				}
				break;
			}
			
//            case ALG_AES_CCM:{
//                switch(paddingAlgorithm){
//                    case PAD_NOPAD: {
//                        if (Options.CIPHER_ALG_AES_CCM){
//                            instance = new AES128CCMCipher();
//                        }
//                        break;
//                    }
//                    default:{
//                        break;
//                    }
//                }
//                break;
//            } 
						
			default: {
				break;
			}
		}
		if (instancia == null) {
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		return (Cipher)instancia;
	}
//#endif	

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : init.                                                                                      */
	/* Descripcion      : Inicializa el objeto Cipher con la clave indicada en el parametro. Este metodo debera      */
	/*                    ser utilizado por los algoritmos que no necesiten parametros de inicializacion o utilicen  */
	/*                    los valores por defecto.                                                                   */
	/* Parametros       :                                                                                            */
	/*  theKey          : objeto Key para firmar o verificar                                                         */
	/*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
	/**
	 * **************************************************************************************************************
	 */
	public abstract void init(Key theKey, byte theMode) throws CryptoException;

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : init.                                                                                      */
	/* Descripcion      : Inicializa el objeto Cipher con la clave indicada en el parametro y los parametros         */
	/*                    especificados.                                                                             */
	/* Parametros       :                                                                                            */
	/*  theKey          : objeto Key para firmar o verificar                                                         */
	/*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
	/*  bArray          : byte array que contiene la informacion de inicializacion del algoritmo especificado        */
	/*  bOff            : offset dentro de bArray donde comienza la informacion                                      */
	/*  bLen            : longitud en bytes de los datos del algorimo especificado                                   */
	/**
	 * **************************************************************************************************************
	 */
	public abstract void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException;

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : getAlgorithm.                                                                              */
	/* Descripcion      : Obtiene el algoritmo Cipher.                                                               */
	/* Parametros       : Ninguno.                                                                                   */
	/* Retorna          : codigo del algoritmo.                                                                      */
	/**
	 * **************************************************************************************************************
	 */
	public abstract byte getAlgorithm();

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : doFinal.                                                                                   */
	/* Descripcion      : Genera el cifrado o el descifrado de todos o los ultimos datos de entrada.                 */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
	/*  inLength        : bytes a firmar.                                                                            */
	/*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
	/*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
	/* Retorna          : numero de bytes de salida en outBuff.                                                      */
	/**
	 * **************************************************************************************************************
	 */
	public abstract short doFinal(byte[] inBuff, short inOffset, short inLength,
			byte[] outBuff, short outOffset) throws CryptoException;

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo           : update.                                                                                    */
	/* Descripcion      : Acumula el cifrado o el descifrado de los datos de entrada.                                */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
	/*  inLength        : bytes a firmar.                                                                            */
	/*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
	/*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
	/* Retorna          : numero de bytes de salida en outBuff.                                                      */
	/**
	 * **************************************************************************************************************
	 */
	public abstract short update(byte[] inBuff, short inOffset, short inLength,
			byte[] outBuff, short outOffset) throws CryptoException;

// Version 3.0.5
//#if $ant:JC_305 == true
	/**
	 * Gets the raw cipher algorithm. Pre-defined codes listed in
	 * {@code CIPHER_*} constants in this class e.g.
	 * {@link #CIPHER_AES_CBC CIPHER_AES_CBC}.
	 *
	 * @return the raw cipher algorithm code defined above; if the algorithm is
	 * not one of the pre-defined algorithms, <code>0</code> is returned.
	 *
	 * @since 3.0.5
	 */
	public abstract byte getCipherAlgorithm();

	/**
	 * Gets the padding algorithm. Pre-defined codes listed in {@code PAD_*}
	 * constants in this class e.g. {@link #PAD_NULL PAD_NULL}.
	 *
	 * @return the padding algorithm code defined in the {@code Cipher} class;
	 * if the algorithm is not one of the pre-defined algorithms, {@code 0} is
	 * returned.
	 *
	 * @since 3.0.5
	 */
	public abstract byte getPaddingAlgorithm();

	/**
	 * The {@code OneShot} class is a specialization of the {@code Cipher} class
	 * intended to support efficient one-shot ciphering and deciphering
	 * operations that may avoid persistent memory writes entirely. The
	 * {@code OneShot} class uses a delegation model where calls are delegated
	 * to an instance of a {@code Cipher}-implementing class configured for
	 * one-shot use.
	 * <p />
	 * Note:
	 * <ul>
	 * <li><em>Instances of </em>{@code OneShot}<em> are JCRE owned temporary
	 * Entry Point Object instances and references to these temporary objects
	 * cannot be stored in class variables or instance variables or array
	 * components. See Runtime Environment Specification, Java Card Platform,
	 * Classic Edition, section 6.2.1 for details.</em></li>
	 * <li><em>The platform must support at least one instance of
	 * </em>{@code OneShot}<em>. Support for several </em>{@code OneShot}<em>
	 * instances is platform dependent. To guarantee application code
	 * portability, acquiring/opening and then releasing/closing
	 * </em>{@code OneShot}<em> instances should be performed within tight
	 * {@code try-catch-finally} blocks (as illustrated in the code sample
	 * below) in order to avoid unnecessarily keeping hold of instances and to
	 * prevent interleaving invocations - hence enforcing the <b>One-Shot</b>
	 * usage pattern. Additionally, any local variable holding a reference to a
	 * </em>{@code OneShot}<em> instance should be set to {@code null} once the
	 * instance is closed in order to prevent further use attempts.</em></li>
	 * <li><em>Upon return from any {@code Applet} entry point method, back to
	 * the JCRE, and on tear or card reset events any {@code OneShot} instances
	 * in use are released back to the JCRE.</em>
	 * <li><em>The internal state associated with an instance of
	 * </em>{@code OneShot}<em> must be bound to the initial calling context
	 * (owner context) as to preclude use/calls on that instance from other
	 * contexts.</em></li>
	 * <li><em>Unless otherwise specified, after an instance of
	 * </em>{@code OneShot}<em> is released back to the JCRE, calls to any of
	 * the instance methods of the </em>{@code OneShot}<em> class results in an
	 * </em>{@code CryptoException}<em> being thrown with reason code
	 * </em>{@code CryptoException.ILLEGAL_USE}<em>.</em></li>
	 * </ul>
	 * <p>
	 * The following code shows a typical usage pattern for the {@code OneShot}
	 * class.
	 * <pre>
	 * ...
	 * Cipher.OneShot enc = null;
	 * try {
	 *     enc = Cipher.OneShot.open(Cipher.CIPHER_RSA, Cipher.PAD_PKCS1);
	 *     enc.init(someRSAKey, Cipher.MODE_ENCRYPT);
	 *     enc.doFinal(someInData, (short) 0, (short) someInData.length, encData, (short) 0);
	 * } catch (CryptoException ce) {
	 *     // Handle exception
	 * } finally {
	 *     if (enc != null) {
	 *         enc.close();
	 *         enc = null;
	 *     }
	 * }
	 * ...
	 * </pre>
	 *
	 * @since 3.0.5
	 */
	public static final class OneShot extends Cipher {

		// Constante que indica el indice dentro de la tabla de excepciones
		private static final byte  	SECURITY_EXCEPTION	= (byte)0x06;
		private static final short JCRE_ENTRY_POINT_TEMPORAL = (short)0x0381;

		private static OneShot systemInstance = null;
		private static boolean[] opened;

		private Object[] actualInstance;

		private static boolean isClosed(){
			return (!opened[(short)0]);
		}

		private boolean isActualClosed(){
			return (actualInstance[(short)0] == null);
		}

		private boolean checkContext(){
			short previousCtx = InternalNativoJavaCard.getPreviousContext();
			return ((previousCtx == (byte)0) || (previousCtx == InternalNativoJavaCard.getContextoByObject(actualInstance[(short)0])));
		}

		private void setActual(Cipher actual, short context){
			InternalNativoJavaCard.setContext(actualInstance, context);
			actualInstance[(short)0] = actual;
			opened[(short)0] = true;
			return;
		}
		/**
		 * Protected Constructor
		 */
		private OneShot() {
	        //actualInstance = JCSystem.makeTransientObjectArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
			actualInstance = JCSystem.makeTransientObjectArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_RESET);
		}

		/**
		 * Opens/acquires a JCRE owned temporary Entry Point Object instance of
		 * {@code OneShot} with the selected cipher algorithm and padding
		 * algorithm.
		 * <p>
		 * Note:
		 * <ul>
		 * <li><em>When the padding algorithm is built into the cipher algorithm
		 * use the {@code PAD_NULL} choice for the padding algorithm.</em>
		 * </ul>
		 *
		 * @param cipherAlgorithm the desired cipher algorithm. Valid codes
		 * listed in {@code CIPHER_*} constants in this class.g.
		 * {@link #CIPHER_AES_CBC CIPHER_AES_CBC}.
		 * @param paddingAlgorithm the desired padding algorithm. Valid codes
		 * listed in {@code PAD_*} constants in the Cipher class e.g.
		 * {@link javacardx.crypto.Cipher#PAD_NULL PAD_NULL}.
		 * @return the {@code OneShot} object instance of the requested
		 * algorithm.
		 * @throws CryptoException with the following reason codes:
		 * <ul>
		 * <li>{@code CryptoException.NO_SUCH_ALGORITHM} if the requested cipher
		 * algorithm or padding algorithm or their combination is not
		 * supported.</li>
		 * </ul>
		 * @throws javacard.framework.SystemException with the following reason
		 * codes:
		 * <ul>
		 * <li>{@code SystemException.NO_RESOURCE} if sufficient resources are
		 * not available.</li>
		 * </ul>
		 */
		public static final OneShot open(byte cipherAlgorithm,
				byte paddingAlgorithm)
				throws CryptoException {
			if(systemInstance == null){
				systemInstance = new OneShot();
				InternalNativoJavaCard.setContext(systemInstance, JCRE_ENTRY_POINT_TEMPORAL);
			}
			if(opened == null){
				opened = JCSystem.makeTransientBooleanArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
				InternalNativoJavaCard.setContext(opened, JCRE_ENTRY_POINT_TEMPORAL);
			}
			if(isClosed()){
				//short currentContext = InternalNativoJavaCard.getCurrentFrameContext();
				//InternalNativoJavaCard.setContext(systemInstance, currentContext);
				systemInstance.setActual(Cipher.getInstance(cipherAlgorithm, paddingAlgorithm, false), JCRE_ENTRY_POINT_TEMPORAL);
			}
			else{
				SystemException.throwIt(SystemException.NO_RESOURCE);
			}
			return systemInstance;
//			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
//			return null;
		}

		/**
		 * Closes and releases this JCRE owned temporary instance of the
		 * {@code OneShot} object for reuse. If this method is called again this
		 * method does nothing.
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		public void close() {
			if(isClosed() || isActualClosed()){
			return;
		}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}

			actualInstance[(short)0] = null;
			opened[(short)0] = false;

			if(JCSystem.isObjectDeletionSupported()){
				JCSystem.requestObjectDeletion();
			}

//			return;
		}

		/**
		 * Always throws a {@code CryptoException}. This method is not supported
		 * by {@code OneShot}.
		 *
		 * @param inBuff the input buffer of data to be encrypted/decrypted
		 * @param inOffset the offset into the input buffer at which to begin
		 * encryption/decryption
		 * @param inLength the byte length to be encrypted/decrypted
		 * @param outBuff the output buffer, may be the same as the input buffer
		 * @param outOffset the offset into the output buffer where the
		 * resulting ciphertext/plaintext begins
		 * @return number of bytes output in <code>outBuff</code>
		 * @throws CryptoException with the following reason codes:
		 * <ul>
		 * <li>{@code CryptoException.ILLEGAL_USE} always.</li>
		 * </ul>
		 */
		@Override
		public short update(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset)
				throws CryptoException {
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			return (short) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public void init(Key theKey, byte theMode) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			((Cipher)actualInstance[(short)0]).init(theKey, theMode);
			return;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			((Cipher)actualInstance[(short)0]).init(theKey, theMode, bArray, bOff, bLen);
			return;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public byte getAlgorithm() {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Cipher)actualInstance[(short)0]).getAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public byte getCipherAlgorithm() {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Cipher)actualInstance[(short)0]).getCipherAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public byte getPaddingAlgorithm() {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Cipher)actualInstance[(short)0]).getPaddingAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Cipher)actualInstance[(short)0]).doFinal(inBuff, inOffset, inLength, outBuff, outOffset);
//			return (short) 0;
		}
	}
//#endif	
}
