package javacard.security;
// Version 3.0.5
//#if $ant:JC_305 == true

import javacardx.crypto.Cipher;
import mmar.nativojc.*;

//#endif
//import javacard.framework.JCSystem;
import javacard.framework.*;

/**
 * Esta clase es la base para los algoritmos de firma. Las implementaciones de
 * los algoritmos Signature deben extender esta clase e implementar todos sus
 * metodos abstractos.
 */
public abstract class Signature {

	//Tipos de algoritmos para realizar las firmas
	public static final byte ALG_DES_MAC4_NOPAD = (byte) 1;

	public static final byte ALG_DES_MAC8_NOPAD = (byte) 2;

	public static final byte ALG_DES_MAC4_ISO9797_M1 = (byte) 3;

	public static final byte ALG_DES_MAC8_ISO9797_M1 = (byte) 4;

	public static final byte ALG_DES_MAC4_ISO9797_M2 = (byte) 5;

	public static final byte ALG_DES_MAC8_ISO9797_M2 = (byte) 6;

	public static final byte ALG_DES_MAC4_PKCS5 = (byte) 7;

	public static final byte ALG_DES_MAC8_PKCS5 = (byte) 8;

	public static final byte ALG_RSA_SHA_ISO9796 = (byte) 9;

	public static final byte ALG_RSA_SHA_PKCS1 = (byte) 10;

	public static final byte ALG_RSA_MD5_PKCS1 = (byte) 11;

	public static final byte ALG_RSA_RIPEMD160_ISO9796 = (byte) 12;

	public static final byte ALG_RSA_RIPEMD160_PKCS1 = (byte) 13;

	public static final byte ALG_DSA_SHA = (byte) 14;

	public static final byte ALG_RSA_SHA_RFC2409 = (byte) 15;

	public static final byte ALG_RSA_MD5_RFC2409 = (byte) 16;

	public static final byte ALG_ECDSA_SHA = (byte) 17;

	public static final byte ALG_AES_MAC_128_NOPAD = (byte) 18;

	public static final byte ALG_DES_MAC4_ISO9797_1_M2_ALG3 = (byte) 19;

	public static final byte ALG_DES_MAC8_ISO9797_1_M2_ALG3 = (byte) 20;

	public static final byte ALG_RSA_SHA_PKCS1_PSS = (byte) 21;

	public static final byte ALG_RSA_MD5_PKCS1_PSS = (byte) 22;

	public static final byte ALG_RSA_RIPEMD160_PKCS1_PSS = (byte) 23;

	//Utilizado en el metodo init() para indicar que se van a firmar los datos
	public static final byte MODE_SIGN = (byte) 1;

	//Utilizado en el metodo init() para indicar que se va a verificar la firma de los datos
	public static final byte MODE_VERIFY = (byte) 2;

    // Constantes version 2.2.2
	public static final byte ALG_HMAC_SHA1 = 24;
	public static final byte ALG_HMAC_SHA_256 = 25;
	public static final byte ALG_HMAC_SHA_384 = 26;
	public static final byte ALG_HMAC_SHA_512 = 27;
	public static final byte ALG_HMAC_MD5 = 28;
	public static final byte ALG_HMAC_RIPEMD160 = 29;
	public static final byte ALG_RSA_SHA_ISO9796_MR = 30;
	public static final byte ALG_RSA_RIPEMD160_ISO9796_MR = 31;
	public static final byte ALG_KOREAN_SEED_MAC_NOPAD = 32;

	// Constantes version 3.0
	public static final byte ALG_ECDSA_SHA_256 = 33;
	public static final byte ALG_ECDSA_SHA_384 = 34;
	public static final byte ALG_AES_MAC_192_NOPAD = 35;
	public static final byte ALG_AES_MAC_256_NOPAD = 36;
	public static final byte ALG_ECDSA_SHA_224 = 37;
	public static final byte ALG_ECDSA_SHA_512 = 38;

	public static final byte ALG_RSA_SHA_224_PKCS1 = 39;
	public static final byte ALG_RSA_SHA_256_PKCS1 = 40;
	public static final byte ALG_RSA_SHA_384_PKCS1 = 41;
	public static final byte ALG_RSA_SHA_512_PKCS1 = 42;
	public static final byte ALG_RSA_SHA_224_PKCS1_PSS = 43;
	public static final byte ALG_RSA_SHA_256_PKCS1_PSS = 44;
	public static final byte ALG_RSA_SHA_384_PKCS1_PSS = 45;
	public static final byte ALG_RSA_SHA_512_PKCS1_PSS = 46;

// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte ALG_AES_CMAC_128 = 49;
	public static final byte ALG_DES_MAC4_ISO9797_1_M1_ALG3 = 47;
	public static final byte ALG_DES_MAC8_ISO9797_1_M1_ALG3 = 48;
	// Cipher algorithm choices for the Signature scheme in the getInstance method
	public static final byte SIG_CIPHER_DES_MAC4 = 1;
	public static final byte SIG_CIPHER_DES_MAC8 = 2;
	public static final byte SIG_CIPHER_RSA = 3;
	public static final byte SIG_CIPHER_DSA = 4;
	public static final byte SIG_CIPHER_ECDSA = 5;
	public static final byte SIG_CIPHER_ECDSA_PLAIN = 9;
	public static final byte SIG_CIPHER_AES_MAC128 = 6;
	public static final byte SIG_CIPHER_AES_CMAC128 = 10;
	public static final byte SIG_CIPHER_HMAC = 7;
	public static final byte SIG_CIPHER_KOREAN_SEED_MAC = 8;
//#endif
	private static final short SIZE_BD_ECDSA_SHA1 = 121; //116 + 2 + 3 - ST
	private static final short SIZE_BD_ECDSA_SHA224_256 = 181; //176 + 2 + 3 - IFX
	private static final short SIZE_BD_ECDSA_SHA384_512 = 341; //336 + 2 + 3 - IFX
	private static final short SIZE_BD_HMAC_MD5 = 293; //288 + 2 + 3 - IFX-ST-TMC
	private static final short SIZE_BD_HMAC_SHA1 = 309; //304 + 2 + 3 - TMC
	private static final short SIZE_BD_HMAC_256 = 381; //376 + 2 + 3 - IFX
	private static final short SIZE_BD_HMAC_384_512 = 733; //728 + 2 + 3 - IFX
	
	private static final short SIZE_BD_RSA_MD5_SHA_224_256 = 258;
	private static final short SIZE_BD_RSA_384_512 = 330;
        
	private static final short SIG_LENGTH_MD5 = 16;
	private static final short SIG_LENGTH_SHA1 = 20;
	private static final short SIG_LENGTH_SHA256 = 32;
        private static final short SIG_LENGTH_SHA384 = 48;
        private static final short SIG_LENGTH_SHA512 = 64;

	/**
	 * Constructor
	 *
	 */
	protected Signature() {

	}

	/**
	 * Descripcion : Crea un objeto Signature del algoritmo seleccionado.
	 * Parametros : algorithm : el algoritmo seleccionado para crear el objeto.
	 * externalAccess : si es true indica que la instancia sera compartida entre
	 * multiples instancias de applet y la instancia sera accedida cuando el
	 * poseedor de la instancia no es el applet actualmente seleccionado.
	 *
	 * @param algorithm
	 * @param externalAccess
	 * @return El objeto Signature creado.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.NO_SUCH_ALGORITHM si el algoritmo pedido o el modo
	 * de acceso no esta soportado.
	 * </ul>
	 */
	public static final Signature getInstance(byte algorithm, boolean externalAccess) throws CryptoException {

		Signature instancia = null;
		byte type = SIG_CIPHER_DES_MAC4;
		byte padding = 1;//Cipher.PAD_NOPAD;
		byte digest = 0;
		short sigLength = SIG_LENGTH_MD5;
		short size = SIZE_BD_HMAC_SHA1;
                
		switch (algorithm) {

//DES_MAC4_NOPAD
//#if $ant:DES_MAC4_NOPAD == true
			case ALG_DES_MAC4_NOPAD:	
				type = SIG_CIPHER_DES_MAC4;
				padding = 1;//Cipher.PAD_NOPAD;
				break;
//#endif
//DES_MAC8_NOPAD
//#if $ant:DES_MAC8_NOPAD == true
			case ALG_DES_MAC8_NOPAD:
				type = SIG_CIPHER_DES_MAC8;	
				padding = 1;//Cipher.PAD_NOPAD;
				break;
//#endif
//DES_MAC4_ISO9797_M1
//#if $ant:DES_MAC4_ISO9797_M1 == true
			case ALG_DES_MAC4_ISO9797_M1:
				type = SIG_CIPHER_DES_MAC4;
				padding = 2;//Cipher.PAD_ISO9797_M1;				
				break;
//#endif
//DES_MAC8_ISO9797_M1
//#if $ant:DES_MAC8_ISO9797_M1 == true
			case ALG_DES_MAC8_ISO9797_M1:
				type = SIG_CIPHER_DES_MAC8;
				padding = 2;//Cipher.PAD_ISO9797_M1;				
				break;
//#endif
//DES_MAC4_ISO9797_M2
//#if $ant:DES_MAC4_ISO9797_M2 == true
			case ALG_DES_MAC4_ISO9797_M2:
				type = SIG_CIPHER_DES_MAC4;
				padding = 3;//Cipher.PAD_ISO9797_M2;
				break;
//#endif
//DES_MAC8_ISO9797_M2
//#if $ant:DES_MAC8_ISO9797_M2 == true
			case ALG_DES_MAC8_ISO9797_M2:
				type = SIG_CIPHER_DES_MAC8;
				padding = 3;//Cipher.PAD_ISO9797_M2;
				break;
//#endif
//AES_MAC_128_NOPAD
//#if $ant:AES_MAC_128_NOPAD == true
			case ALG_AES_MAC_128_NOPAD:
				type = SIG_CIPHER_AES_MAC128;	
				padding = 1;//Cipher.PAD_NOPAD;
				break;
//#endif
//AES_CMAC_128
//#if $ant:AES_CMAC_128 == true
			case ALG_AES_CMAC_128:
				type = SIG_CIPHER_AES_CMAC128;
				padding = 3;//Cipher.PAD_ISO9797_M2;
				break;
//#endif
						
//DES_MAC4_ISO9797_1_M2_ALG3
//#if $ant:DES_MAC4_ISO9797_1_M2_ALG3 == true
			case ALG_DES_MAC4_ISO9797_1_M2_ALG3:
				type = SIG_CIPHER_DES_MAC4;
				padding = 5;//Cipher.PAD_ISO9797_1_M2_ALG3;				
				break;
//#endif
//DES_MAC8_ISO9797_1_M2_ALG3
//#if $ant:DES_MAC8_ISO9797_1_M2_ALG3 == true
			case ALG_DES_MAC8_ISO9797_1_M2_ALG3:
				type = SIG_CIPHER_DES_MAC8;
				padding = 5;//Cipher.PAD_ISO9797_1_M2_ALG3;				
				break;
//#endif
//DES_MAC4_PKCS5
//#if $ant:DES_MAC4_PKCS5 == true
			case ALG_DES_MAC4_PKCS5:
				type = SIG_CIPHER_DES_MAC4;
				padding = 6;//Cipher.PAD_PKCS5;				
				break;
//#endif
//DES_MAC8_PKCS5
//#if $ant:DES_MAC8_PKCS5 == true
			case ALG_DES_MAC8_PKCS5:
				type = SIG_CIPHER_DES_MAC8;
				padding = 6;//Cipher.PAD_PKCS5;				
				break;
//#endif
//RSA_SHA_PKCS1
//#if $ant:RSA_SHA_PKCS1 == true
			case ALG_RSA_SHA_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_RSA_MD5_SHA_224_256;				
				break;
//#endif
//RSA_MD5_PKCS1
//#if $ant:RSA_MD5_PKCS1 == true
			case ALG_RSA_MD5_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_MD5;
				size = SIZE_BD_RSA_MD5_SHA_224_256;				
				break;
//#endif
//RSA_SHA_224_PKCS1
//#if $ant:RSA_SHA_224_PKCS1 == true
			case ALG_RSA_SHA_224_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_SHA_224;
				size = SIZE_BD_RSA_MD5_SHA_224_256;
				break;
//#endif
//RSA_SHA_256_PKCS1
//#if $ant:RSA_SHA_256_PKCS1 == true
			case ALG_RSA_SHA_256_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_SHA_256;
				size = SIZE_BD_RSA_MD5_SHA_224_256;
				break;
//#endif
//RSA_SHA_384_PKCS1
//#if $ant:RSA_SHA_384_PKCS1 == true
			case ALG_RSA_SHA_384_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_SHA_384;
				size = SIZE_BD_RSA_384_512;                        
				break;
//#endif
//RSA_SHA_512_PKCS1
//#if $ant:RSA_SHA_512_PKCS1 == true
			case ALG_RSA_SHA_512_PKCS1:
				type = SIG_CIPHER_RSA;
				padding = 7;//Cipher.PAD_PKCS1;
				digest = MessageDigest.ALG_SHA_512;
				size = SIZE_BD_RSA_384_512;		
				break;
//#endif                
//RSA_MD5_PKCS1_PSS
//#if $ant:RSA_MD5_PKCS1_PSS == true
			case ALG_RSA_MD5_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_MD5;
				size = SIZE_BD_RSA_MD5_SHA_224_256 + 2;          
				break;
//#endif
//RSA_SHA_PKCS1_PSS
//#if $ant:RSA_SHA_PKCS1_PSS == true
			case ALG_RSA_SHA_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_RSA_MD5_SHA_224_256 +2;                            
				break;
//#endif
//RSA_SHA_224_PKCS1_PSS
//#if $ant:RSA_SHA_224_PKCS1_PSS == true
			case ALG_RSA_SHA_224_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_SHA_224;
				size = SIZE_BD_RSA_MD5_SHA_224_256 + 2;                                 
				break;
//#endif
//RSA_SHA_256_PKCS1_PSS
//#if $ant:RSA_SHA_256_PKCS1_PSS == true
			case ALG_RSA_SHA_256_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_SHA_256;
				size = SIZE_BD_RSA_MD5_SHA_224_256 + 2;
				break;
//#endif
//RSA_SHA_384_PKCS1_PSS
//#if $ant:RSA_SHA_384_PKCS1_PSS == true
			case ALG_RSA_SHA_384_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_SHA_384;
				size = SIZE_BD_RSA_384_512 +10;
				break;
//#endif
//RSA_SHA_512_PKCS1_PSS
//#if $ant:RSA_SHA_512_PKCS1_PSS == true
			case ALG_RSA_SHA_512_PKCS1_PSS:
				type = SIG_CIPHER_RSA;
				padding = 8;//Cipher.PAD_PKCS1_PSS;
				digest = MessageDigest.ALG_SHA_512;
				size = SIZE_BD_RSA_384_512 +10;                                
				break;
//#endif
//RSA_SHA_ISO9796
//#if $ant:RSA_SHA_ISO9796 == true
			case ALG_RSA_SHA_ISO9796:
				type = SIG_CIPHER_RSA;
				padding = 10;//Cipher.PAD_ISO9796;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_RSA_MD5_SHA_224_256;
				break;
//#endif
//ALG_RSA_SHA_RFC2409
//#if $ant:RSA_SHA_RFC2409 == true
			case ALG_RSA_SHA_RFC2409:
				type = SIG_CIPHER_RSA;
				padding = 12;//Cipher.PAD_RFC2409;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_RSA_MD5_SHA_224_256;          
				break;
//#endif
//ALG_RSA_MD5_RFC2409
//#if $ant:RSA_MD5_RFC2409 == true
			case ALG_RSA_MD5_RFC2409:
				type = SIG_CIPHER_RSA;
				padding = 12;//Cipher.PAD_RFC2409;
				digest = MessageDigest.ALG_MD5;
				size = SIZE_BD_RSA_MD5_SHA_224_256;                           
				break;
//#endif
//HMAC_SHA1
//#if $ant:HMAC_SHA1 == true
			case ALG_HMAC_SHA1:
				type = SIG_CIPHER_HMAC;
				digest = MessageDigest.ALG_SHA;
				sigLength = SIG_LENGTH_SHA1;
				size = SIZE_BD_HMAC_SHA1;		
				break;
//#endif
//HMAC_SHA_256
//#if $ant:HMAC_SHA_256 == true
			case ALG_HMAC_SHA_256:
				type = SIG_CIPHER_HMAC;
				digest = MessageDigest.ALG_SHA_256;
				sigLength = SIG_LENGTH_SHA256;
				size = SIZE_BD_HMAC_256;                                
				break;
//#endif
//HMAC_SHA_384
//#if $ant:HMAC_SHA_384 == true
			case ALG_HMAC_SHA_384:
				type = SIG_CIPHER_HMAC;
				digest = MessageDigest.ALG_SHA_384;
				sigLength = SIG_LENGTH_SHA384;
				size = SIZE_BD_HMAC_384_512;                              
				break;
//#endif
//HMAC_SHA_512
//#if $ant:HMAC_SHA_512 == true
			case ALG_HMAC_SHA_512:
				type = SIG_CIPHER_HMAC;
				digest = MessageDigest.ALG_SHA_512;
				sigLength = SIG_LENGTH_SHA512;
				size = SIZE_BD_HMAC_384_512;                              
				break;
//#endif
//HMAC_MD5
//#if $ant:HMAC_MD5 == true
			case ALG_HMAC_MD5:
				type = SIG_CIPHER_HMAC;
				digest = MessageDigest.ALG_MD5;
				sigLength = SIG_LENGTH_MD5;
				size = SIZE_BD_HMAC_MD5;				
				break;
//#endif
//RSA_SHA_ISO9796_MR
//#if $ant:RSA_SHA_ISO9796_MR == true
			case ALG_RSA_SHA_ISO9796_MR:
				type = SIG_CIPHER_RSA;
				padding = 11;//Cipher.PAD_ISO9796_MR;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_RSA_MD5_SHA_224_256 +1; 
				break;
//#endif
				
//ALG_ECDSA_SHA
//#if $ant:ECDSA_SHA == true
			case ALG_ECDSA_SHA :
				type = SIG_CIPHER_ECDSA;
				digest = MessageDigest.ALG_SHA;
				size = SIZE_BD_ECDSA_SHA1;            
				break;
//#endif

//ALG_ECDSA_SHA_224
//#if $ant:ECDSA_SHA_224 == true
			case ALG_ECDSA_SHA_224 :
				type = SIG_CIPHER_ECDSA;
				digest = MessageDigest.ALG_SHA_224;
				size = SIZE_BD_ECDSA_SHA224_256;               
				break;
//#endif

//ALG_ECDSA_SHA_256
//#if $ant:ECDSA_SHA_256 == true
			case ALG_ECDSA_SHA_256 :
				type = SIG_CIPHER_ECDSA;
				digest = MessageDigest.ALG_SHA_256;
				size = SIZE_BD_ECDSA_SHA224_256; 
				break;
//#endif

//ALG_ECDSA_SHA_384
//#if $ant:ECDSA_SHA_384 == true
			case ALG_ECDSA_SHA_384 :
				type = SIG_CIPHER_ECDSA;
				digest = MessageDigest.ALG_SHA_384;
				size = SIZE_BD_ECDSA_SHA384_512; 
				break;
//#endif

//ALG_ECDSA_SHA_512
//#if $ant:ECDSA_SHA_512 == true
			case ALG_ECDSA_SHA_512 :
				type = SIG_CIPHER_ECDSA;
				digest = MessageDigest.ALG_SHA_512;
				size = SIZE_BD_ECDSA_SHA384_512;
				break;
//#endif
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		
		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(algorithm, type, padding, digest, (byte)0x10) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		
		switch (type){

// Version 3.0.5
//#if $ant:JC_305 == true
			case SIG_CIPHER_DES_MAC4:
			case SIG_CIPHER_DES_MAC8:
				instancia = new NormalSignatureDES(algorithm, type, padding);
				((NormalSignatureDES) instancia).longitudFirma = (short) (type * 4);
				break;

//RSA
//#.if $ant:RSA == true
			case SIG_CIPHER_RSA:
				switch (padding){
					case Cipher.PAD_PKCS1:
					case Cipher.PAD_ISO9796:
					case Cipher.PAD_RFC2409:
						instancia = new NormalSignatureRSA(algorithm, digest, padding);
						break;
					case Cipher.PAD_ISO9796_MR:
						instancia = new RSA_SHA_ISO9796_MR(algorithm);
						break;
					case Cipher.PAD_PKCS1_PSS:
						instancia = new NormalSignatureRSA_PSS(algorithm, digest,padding);
						break;  
					default:
						CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				}
				((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray(size, JCSystem.CLEAR_ON_RESET);
				break;
//#.endif

//ECC
//#.if $ant:ECC == true
			case SIG_CIPHER_ECDSA:
				instancia = new NormalSignatureECDSA(algorithm, digest, type, padding, size);
				break;
//#.endif

//AES
//#.if $ant:AES == true
			case SIG_CIPHER_AES_MAC128:
				instancia = new NormalSignatureAES(algorithm, type, padding);
				break;
//#.endif 

//#.if $ant:AES_CMAC_128 == true
			case SIG_CIPHER_AES_CMAC128:
				instancia = new NormalSignatureAES(algorithm, type, padding);
				break;
//#.endif

//HMAC
//#.if $ant:HMAC == true
			case SIG_CIPHER_HMAC:
				instancia = new NormalSignatureHMAC(algorithm, digest, size, sigLength);
				break; 
//#.endif 
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);

//#else
			case SIG_CIPHER_DES_MAC4:
			case SIG_CIPHER_DES_MAC8:
				instancia = new NormalSignatureDES(algorithm);
				((NormalSignatureDES) instancia).longitudFirma = (short)(type * 4);
				break;

//RSA
//#.if $ant:RSA == true
			case SIG_CIPHER_RSA:
				switch(padding){
					case Cipher.PAD_PKCS1:
					case Cipher.PAD_ISO9796:
					case Cipher.PAD_RFC2409:
						instancia = new NormalSignatureRSA(algorithm);
							break;
					case Cipher.PAD_ISO9796_MR:
						instancia = new RSA_SHA_ISO9796_MR(algorithm);
						break;
					case Cipher.PAD_PKCS1_PSS:
						instancia = new NormalSignatureRSA_PSS(algorithm);
						break;
					default:
						CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);                                    
				}
				((NormalSignatureRSA) instancia).bufferDatos = JCSystem.makeTransientByteArray(size, JCSystem.CLEAR_ON_RESET);
				break;
//#.endif

//ECC
//#.if $ant:ECC == true
			case SIG_CIPHER_ECDSA:
				instancia = new NormalSignatureECDSA(algorithm, size);
				break;
//#.endif

//AES
//#.if $ant:AES == true
			case SIG_CIPHER_AES_MAC128:
				instancia = new NormalSignatureAES(algorithm);
				break;
//#.endif

//HMAC
//#.if $ant:HMAC == true 
			case SIG_CIPHER_HMAC:
				instancia = new NormalSignatureHMAC(algorithm, size, sigLength);
				break;
//#.endif 

			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);

//#endif
		}
		return (Signature)(instancia);
	}

// Version 3.0.5
//#if $ant:JC_305 == true	
	/**
	 * Creates a <code>Signature</code> object instance with the selected
	 * message digest algorithm, cipher algorithm and padding algorithm.
	 * <p>
	 * Note:
	 * <ul>
	 * <li><em>Note that the cipher algorithms listed in the Signature class
	 * include some choices not available directly as a Cipher - e.g
	 * <code>DSA</code>.</em>
	 * <li><em>When there is no discrete message digest algorithm, use the
	 * <code>MessageDigest.ALG_NULL</code> choice for the message digest
	 * algorithm.</em>
	 * <li><em>When the padding algorithm is built into the cipher algorithm use
	 * the <code>PAD_NULL</code> choice for the padding algorithm.</em>
	 * </ul>
	 *
	 * @param messageDigestAlgorithm the desired message digest algorithm. Valid
	 * codes listed in <code>ALG_*</code> constants in the MessageDigest class
	 * e.g. {@link javacard.security.MessageDigest#ALG_NULL ALG_NULL}.
	 * @param cipherAlgorithm the desired cipher algorithm. Valid codes listed
	 * in <code>SIG_CIPHER_*</code> constants in this class e.g.
	 * {@link #SIG_CIPHER_DES_MAC4 SIG_CIPHER_DES_MAC4}.
	 * @param paddingAlgorithm the desired padding algorithm. Valid codes listed
	 * in <code>PAD_*</code> constants in the Cipher class e.g.
	 * {@link javacardx.crypto.Cipher#PAD_NULL PAD_NULL}.
	 * @param externalAccess <code>true</code> indicates that the instance will
	 * be shared among multiple applet instances and that the
	 * <code>Signature</code> instance will also be accessed (via a
	 * <code>Shareable</code> interface) when the owner of the
	 * <code>Signature</code> instance is not the currently selected applet. If
	 * <code>true</code> the implementation must not allocate CLEAR_ON_DESELECT
	 * transient space for internal data.
	 * @return the <code>Signature</code> object instance of the requested
	 * algorithm
	 * @exception CryptoException with the following reason codes:
	 * <ul>
	 * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested
	 * message digest algorithm or cipher algorithm or padding algorithm or
	 * their combination or the requested shared access mode is not supported.
	 * </ul>
	 * @since 3.0.4
	 * @see #getInstance(byte, boolean)
	 * @see #getMessageDigestAlgorithm
	 * @see #getCipherAlgorithm
	 * @see #getPaddingAlgorithm
	 */
	public static final Signature getInstance(byte messageDigestAlgorithm,
			byte cipherAlgorithm,
			byte paddingAlgorithm,
			boolean externalAccess)
			throws CryptoException {
		Signature instancia = null;
		
		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(cipherAlgorithm, paddingAlgorithm, messageDigestAlgorithm, (byte)0, (byte)0x20) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}

		switch (messageDigestAlgorithm) {
			case MessageDigest.ALG_NULL: {
				switch (cipherAlgorithm) {
					case SIG_CIPHER_DES_MAC4: {
						switch (paddingAlgorithm) {
//#.if $ant:DES_MAC4_NOPAD == true 
							case Cipher.PAD_NOPAD: {
								instancia = new NormalSignatureDES(ALG_DES_MAC4_NOPAD, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC4_ISO9797_M1 == true 
							case Cipher.PAD_ISO9797_M1: {
								instancia = new NormalSignatureDES(ALG_DES_MAC4_ISO9797_M1, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC4_ISO9797_M2 == true 
							case Cipher.PAD_ISO9797_M2: {
								instancia = new NormalSignatureDES(ALG_DES_MAC4_ISO9797_M2, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC4_ISO9797_1_M2_ALG3 == true 
							case Cipher.PAD_ISO9797_1_M2_ALG3: {
								instancia = new NormalSignatureDES(ALG_DES_MAC4_ISO9797_1_M2_ALG3, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC4_PKCS5 == true 
							case Cipher.PAD_PKCS5: {
								instancia = new NormalSignatureDES(ALG_DES_MAC4_PKCS5, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					case SIG_CIPHER_DES_MAC8: {
						switch (paddingAlgorithm) {
//#.if $ant:DES_MAC8_NOPAD == true 
							case Cipher.PAD_NOPAD: {
								instancia = new NormalSignatureDES(ALG_DES_MAC8_NOPAD, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC8_ISO9797_M1 == true 
							case Cipher.PAD_ISO9797_M1: {
								instancia = new NormalSignatureDES(ALG_DES_MAC8_ISO9797_M1, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC8_ISO9797_M2 == true
							case  Cipher.PAD_ISO9797_M2: {	
                                instancia = new NormalSignatureDES(ALG_DES_MAC8_ISO9797_M2, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC8_ISO9797_1_M2_ALG3 == true 
							case Cipher.PAD_ISO9797_1_M2_ALG3: {
								instancia = new NormalSignatureDES(ALG_DES_MAC8_ISO9797_1_M2_ALG3, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif
//#.if $ant:DES_MAC8_PKCS5 == true 
							case Cipher.PAD_PKCS5: {
								instancia = new NormalSignatureDES(ALG_DES_MAC8_PKCS5, cipherAlgorithm, paddingAlgorithm);
								((NormalSignatureDES) instancia).longitudFirma = (short)(cipherAlgorithm * 4);
								break;
							}
//#.endif

							default: {
								break;
							}
						}
						break;
					}
					
					case SIG_CIPHER_AES_MAC128: {
						switch (paddingAlgorithm) {
//#.if $ant:AES_MAC_128_NOPAD == true
							case Cipher.PAD_NOPAD: {
								instancia = new NormalSignatureAES(ALG_AES_MAC_128_NOPAD, cipherAlgorithm, paddingAlgorithm);															
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}

                    case SIG_CIPHER_AES_CMAC128: {
                        switch (paddingAlgorithm){
//#.if $ant:AES_CMAC_128 == true
                            case Cipher.PAD_ISO9797_M2: {
								instancia = new NormalSignatureAES(ALG_AES_CMAC_128, cipherAlgorithm, paddingAlgorithm);
                                break;
                            }
//#.endif
                            default:{
                                break;
                            }
                        }
                        break;
                    } 

					
					default: {
						break;
					}

				}
				break;
			}
			case MessageDigest.ALG_SHA: {
				switch (cipherAlgorithm) {
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {

//#.if $ant:RSA_SHA_PKCS1 == true
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_PKCS1, MessageDigest.ALG_SHA, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_SHA_PKCS1_PSS, MessageDigest.ALG_SHA, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_ISO9796 == true 
							case Cipher.PAD_ISO9796: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_ISO9796, MessageDigest.ALG_SHA, Cipher.PAD_ISO9796);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif							
//#.if $ant:RSA_SHA_ISO9796_MR == true							
							case Cipher.PAD_ISO9796_MR: {
								instancia = new RSA_SHA_ISO9796_MR(ALG_RSA_SHA_ISO9796_MR);	
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +1), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif	
//#.if $ant:RSA_SHA_RFC2409 == true 
							case Cipher.PAD_RFC2409: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_RFC2409, MessageDigest.ALG_SHA, Cipher.PAD_RFC2409);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							
							default: {
								break;
							}
						}
						break;
					}
					
//#.if $ant:HMAC_SHA1 == true 
					case SIG_CIPHER_HMAC: {
						instancia = new NormalSignatureHMAC(ALG_HMAC_SHA1, MessageDigest.ALG_SHA, SIZE_BD_HMAC_SHA1, SIG_LENGTH_SHA1);
						break;
					}
//#.endif

					case SIG_CIPHER_ECDSA:{
						switch (paddingAlgorithm){
//#.if $ant:ECDSA_SHA == true 
							case Cipher.PAD_NULL:{
								instancia = new NormalSignatureECDSA(ALG_ECDSA_SHA, MessageDigest.ALG_SHA, SIG_CIPHER_ECDSA, Cipher.PAD_NULL, SIZE_BD_ECDSA_SHA1);
								break;
							}
//#.endif
							default:{
								break;
							}
						}
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
			case MessageDigest.ALG_SHA_224: { 
				switch (cipherAlgorithm) {
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {
//#.if $ant:RSA_SHA_224_PKCS1 == true 
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_224_PKCS1, MessageDigest.ALG_SHA_224, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_224_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_SHA_224_PKCS1_PSS, MessageDigest.ALG_SHA_224, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					case SIG_CIPHER_ECDSA:{
						switch (paddingAlgorithm){
//#.if $ant:ECDSA_SHA_224 == true 
							case Cipher.PAD_NULL:{
								instancia = new NormalSignatureECDSA(ALG_ECDSA_SHA_224, MessageDigest.ALG_SHA_224, SIG_CIPHER_ECDSA, Cipher.PAD_NULL, SIZE_BD_ECDSA_SHA224_256);
								break;
							}
//#.endif
							default:{
								break;
							}
						}
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
			case MessageDigest.ALG_SHA_256: {
				switch (cipherAlgorithm) {

//#.if $ant:ECDSA_SHA == true	
					case SIG_CIPHER_ECDSA: {
						switch (paddingAlgorithm) {
							case Cipher.PAD_NULL:
								instancia = new NormalSignatureECDSA(ALG_ECDSA_SHA_256, MessageDigest.ALG_SHA_256, SIG_CIPHER_ECDSA, Cipher.PAD_NULL, SIZE_BD_ECDSA_SHA224_256);								
								break;
								
							default :
								break;
						}
						break;
					}
//#.endif
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {
//#.if $ant:RSA_SHA_256_PKCS1 == true 
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_256_PKCS1, MessageDigest.ALG_SHA_256, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_256_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_SHA_256_PKCS1_PSS, MessageDigest.ALG_SHA_256, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					
//#.if $ant:HMAC_SHA_256 == true 
					case SIG_CIPHER_HMAC: {
						instancia = new NormalSignatureHMAC(ALG_HMAC_SHA_256, MessageDigest.ALG_SHA_256, SIZE_BD_HMAC_256, SIG_LENGTH_SHA256);
						break;
					}
//#.endif
						
					default:
						break;
				}
				break;
			}
			case MessageDigest.ALG_SHA_384: {
				switch (cipherAlgorithm) {
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {
//#.if $ant:RSA_SHA_384_PKCS1 == true 
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_384_PKCS1, MessageDigest.ALG_SHA_384, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_384_512), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_384_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_SHA_384_PKCS1_PSS, MessageDigest.ALG_SHA_384, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_384_512 + 10), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					
//#.if $ant:HMAC_SHA_384 == true 
					case SIG_CIPHER_HMAC: {
						instancia = new NormalSignatureHMAC(ALG_HMAC_SHA_384, MessageDigest.ALG_SHA_384, SIZE_BD_HMAC_384_512, SIG_LENGTH_SHA384);
						break;
					}
//#.endif
					
					case SIG_CIPHER_ECDSA:{
						switch (paddingAlgorithm){
//#.if $ant:ECDSA_SHA_384 == true 
							case Cipher.PAD_NULL:{
								instancia = new NormalSignatureECDSA(ALG_ECDSA_SHA_384, MessageDigest.ALG_SHA_384, SIG_CIPHER_ECDSA, Cipher.PAD_NULL, SIZE_BD_ECDSA_SHA384_512);
								break;
							}
//#.endif
							default:{
								break;
							}
						}
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
			case MessageDigest.ALG_SHA_512: {
				switch (cipherAlgorithm) {
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {
//#.if $ant:RSA_SHA_512_PKCS1 == true 
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_SHA_512_PKCS1, MessageDigest.ALG_SHA_512, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_384_512), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_SHA_512_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_SHA_512_PKCS1_PSS, MessageDigest.ALG_SHA_512, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_384_512 + 10), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					
//#.if $ant:HMAC_SHA_512 == true 
					case SIG_CIPHER_HMAC: {
						instancia = new NormalSignatureHMAC(ALG_HMAC_SHA_512, MessageDigest.ALG_SHA_512, SIZE_BD_HMAC_384_512, SIG_LENGTH_SHA512);
						break;
					}
//#.endif
					case SIG_CIPHER_ECDSA:{
						switch (paddingAlgorithm){
//#.if $ant:ECDSA_SHA_512 == true 
							case Cipher.PAD_NULL:{
								instancia = new NormalSignatureECDSA(ALG_ECDSA_SHA_512, MessageDigest.ALG_SHA_512, SIG_CIPHER_ECDSA, Cipher.PAD_NULL, SIZE_BD_ECDSA_SHA384_512);
								break;
							}
//#.endif
							default:{
								break;
							}
						}
						break;
					}
					default: {
						break;
					}
				}
				break;
			}
			case MessageDigest.ALG_MD5: {
				switch (cipherAlgorithm) {
					case SIG_CIPHER_RSA: {
						switch (paddingAlgorithm) {
//#.if $ant:RSA_MD5_PKCS1 == true 
							case Cipher.PAD_PKCS1: {
								instancia = new NormalSignatureRSA(ALG_RSA_MD5_PKCS1, MessageDigest.ALG_MD5, Cipher.PAD_PKCS1);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_MD5_PKCS1_PSS == true 
							case Cipher.PAD_PKCS1_PSS: {
								instancia = new NormalSignatureRSA_PSS(ALG_RSA_MD5_PKCS1_PSS, MessageDigest.ALG_MD5, Cipher.PAD_PKCS1_PSS);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256 +2), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
//#.if $ant:RSA_MD5_RFC2409 == true 
							case Cipher.PAD_RFC2409: {
								instancia = new NormalSignatureRSA(ALG_RSA_MD5_RFC2409, MessageDigest.ALG_MD5, Cipher.PAD_RFC2409);		
								((NormalSignatureRSA)instancia).bufferDatos = JCSystem.makeTransientByteArray((short)(SIZE_BD_RSA_MD5_SHA_224_256), JCSystem.CLEAR_ON_RESET);
								break;
							}
//#.endif
							default: {
								break;
							}
						}
						break;
					}
					
//#.if $ant:HMAC_MD5 == true 
					case SIG_CIPHER_HMAC: {
						instancia = new NormalSignatureHMAC(ALG_HMAC_MD5, MessageDigest.ALG_MD5, SIZE_BD_HMAC_MD5, SIG_LENGTH_MD5);
						break;
					}
//#.endif
					default: {
						break;
					}
				}
				break;
			}
			default: {
				break;
			}
		}
		if (instancia == null) {
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		return (Signature)instancia;
	}
//#endif
	

	/**
	 * Inicializa el objeto Signature con la clave indicada en el parametro.
	 * Este metodo debera ser utilizado por los algoritmos que no necesiten
	 * parametros de inicializacion o utilicen los valores por defecto.<br>
	 * NOTA: para las claves DES y AES tipo CBC, el valor de la semilla sera 0
	 * por defecto.
	 *
	 * @param theKey objeto Key para firmar o verificar.
	 * @param theMode modo de la firma:<ul> <li> MODE_SIGN. <li> MODE_VERIFY.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.ILLEGAL_VALUE si: <ul>
	 * <li> El modo no esta soportado
	 * <li> La clave es inconsistente con el modo o con la implementacion
	 * <code>Signature</code> </ul>
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * </ul>
	 */
	public abstract void init(Key theKey, byte theMode) throws CryptoException;

	/**
	 * Inicializa el objeto Signature con la clave indicada en el parametro y
	 * los parametros especificados.<br>
	 *
	 * NOTA: <ul>
	 * <li> Para clave DES <code>bLen</code> tiene que ser 8
	 * <li> Para clave AES <code>bLen</code> tiene que ser 16
	 * <li> RSA, DSA y ECDSA lanzan CryptoException.ILLEGAL_VALUE
	 * </ul>
	 *
	 * @param theKey objeto Key para firmar o verificar.
	 * @param theMode modo: <ul> <li> MODE_SIGN. <li> MODE_VERIFY. </ul>
	 * @param bArray byte array que contiene la informacion de inicializacion
	 * del algoritmo especificado.
	 * @param bOff offset dentro de bArray donde comienza la informacion.
	 * @param bLen longitud en bytes de los datos del algorimo especificado.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.ILLEGAL_VALUE si: <ul>
	 * <li> El modo no esta soportado
	 * <li> La clave es inconsistente con el modo o con la implementacion
	 * <code>Signature</code>
	 * <li> El array de byte no esta soportado por el algoritmo (NO ES CBC)
	 * <li> <code>bLen</code> es inconsistente con el algoritmo
	 * </ul>
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * </ul>
	 */
	public abstract void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException;

	/**
	 * Obtiene el algoritmo Signature.
	 *
	 * @return codigo del algoritmo.
	 */
	public abstract byte getAlgorithm();

	/**
	 * Devuelve la longitud de los datos firmados.
	 *
	 * @return longitud en bytes de los datos firmados.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no
	 * esta inicializado.
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * </ul>
	 */
	public abstract short getLength() throws CryptoException;

	/**
	 * Acumula la firma de los datos de entrada.
	 *
	 * Este metodo necesita almacenamiento temporal para resultado intermedios.
	 * Ademas, si la longitud de los datos de entrada no estan alineados al
	 * tamno de bloque entonces sera necesario un espacio adicional para
	 * almecenar las entradas parciales. Esto puede provocar un consumo de
	 * recursos, por lo que bajara el rendimiento.<br>
	 * Este metodo solo se deberia usar si no estan disponibles todos los datos
	 * en un array, ya que si estuvieran es mas eficiente utilizar
	 * <code>sign()</code> o <code>sign()</code>
	 *
	 * <br>NOTA: si <code>inLength</code> es 0, el metodo no hace nada.
	 *
	 * @param inBuff buffer de entrada para los datos a firmar.
	 * @param inOffset offset dentro de inBuffer a partir del cual estan los
	 * datos.
	 * @param inLength bytes a firmar.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no
	 * esta inicializado.
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * </ul>
	 */
	public abstract void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException;

	/**
	 * Genera la firma de todos o los ultimos datos de entrada.
	 *
	 * <br>NOTA: al realizar la operacion resetea el vector de semilla.
	 *
	 * @param inBuff buffer de entrada para los datos a firmar.
	 * @param inOffset offset dentro de inBuffer a partir del cual estan los
	 * datos a firmar.
	 * @param inLength bytes a firmar.
	 * @param sigBuff buffer de salida para guardar los datos firmados.
	 * @param sigOffset offset dentro de sigBuffer a partir del cual estan los
	 * datos firmados.
	 *
	 * @return Numero de bytes de salida cifrada en <code>sigBuff</code>.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no
	 * esta inicializado.
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * <li> CryptoException.ILLEGAL_USE si ocurre: <ul>
	 * <li> Si el algoritmo de <code>Signature</code> no hace padding y la
	 * cadena a firmar no esta alineada.
	 * <li> Si el algoritmo de <code>Signature</code> no hace padding y no hay
	 * entrada en <code>inBuff</code> o via <code>update()</code>.
	 * </ul>
	 * </ul>
	 */
	public abstract short sign(byte[] inBuff, short inOffset, short inLength,
			byte[] sigBuff, short sigOffset) throws CryptoException;

	/**
	 * Verifica la firma de todos o los ultimos datos de entrada contra la firma
	 * pasada en el buffer <code>sigBuff</code>.
	 *
	 * <br>NOTA: al realizar la operacion resetea el vector de semilla.
	 *
	 * @param inBuff buffer de entrada para los datos a firmar.
	 * @param inOffset offset dentro de inBuffer a partir del cual estan los
	 * datos a firmar.
	 * @param inLength bytes a firmar.
	 * @param sigBuff buffer de salida para guardar los datos firmados.
	 * @param sigOffset offset dentro de sigBuffer a partir del cual estan los
	 * datos firmados.
	 * @param sigLength numero de bytes de la firma.
	 *
	 * @return TRUE si la firma se verifica, FALSE de otra forma.
	 *
	 * @exception CryptoException con el siguiente codigo de razon:<ul>
	 * <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no
	 * esta inicializado.
	 * <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no
	 * esta inicializada
	 * <li> CryptoException.ILLEGAL_USE si ocurre: <ul>
	 * <li> Si el algoritmo de <code>Signature</code> no hace padding y la
	 * cadena a firmar no esta alineada.
	 * <li> Si el algoritmo de <code>Signature</code> no hace padding y no hay
	 * entrada en <code>inBuff</code> o via <code>update()</code>.
	 * </ul>
	 * </ul>
	 */
	public abstract boolean verify(byte[] inBuff, short inOffset, short inLength,
			byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException;

// Version 3.0.5
//#if $ant:JC_305 == true
	/**
	 * This method initializes the starting hash value in place of the default
	 * value used by the <code>Signature</code> class. The starting hash value
	 * represents the previously computed hash (using the same algorithm) of the
	 * first part of the message. The remaining bytes of the message must be
	 * presented to this <code>Signature</code> object via the
	 * <code>update</code> and <code>sign</code> or <code>verify</code> methods
	 * to generate or verify the signature.
	 * <p>
	 * Note:
	 * <ul>
	 * <li><em>The maximum allowed value of the byte length of the first part of
	 * the message is algorithm specific</em>
	 * <li><em>This method throws an exception if the underlying signature
	 * algorithm does not compute a distinct message digest value prior to
	 * applying cryptographic primitives. These algorithms throw exception -
	 * DES, triple DES, AES, HMAC and KOREAN SEED.</em>
	 * </ul>
	 *
	 * @param initialDigestBuf input buffer containing the starting hash value
	 * representing the previously computed hash (using the same algorithm) of
	 * first part of the message
	 * @param initialDigestOffset offset into <code>initialDigestBuf</code>
	 * array where the starting digest value data begins
	 * @param initialDigestLength the length of data in
	 * <code>initialDigestBuf</code> array.
	 * @param digestedMsgLenBuf the byte array containing the number of bytes in
	 * the first part of the message that has previously been hashed to obtain
	 * the specified starting digest value
	 * @param digestedMsgLenOffset the offset within
	 * <CODE>digestedMsgLenBuf</CODE> where the digested length begins(the bytes
	 * starting at this offset for <CODE>digestedMsgLenLength</CODE> bytes are
	 * concatenated to form the actual digested message length value)
	 * @param digestedMsgLenLength byte length of the digested length
	 * @exception CryptoException with the following reason codes:
	 * <ul>
	 * <li><code>CryptoException.ILLEGAL_VALUE</code> if the parameter
	 * <code>initialDigestLength</code> is not equal to the intermediate hash
	 * value size of the algorithm or if the number of bytes in the first part
	 * of the message that has previously been hashed is 0 or not a multiple of
	 * the algorithm's block size or greater than the maximum length supported
	 * by the algorithm (see <CODE>ALG_*</CODE> algorithm descriptions
	 * {@link javacard.security.MessageDigest#ALG_SHA MessageDigest.ALG_SHA}).
	 * <li><code>CryptoException.ILLEGAL_USE</code> if the Signature algorithm
	 * does not compute a distinct message digest value prior to applying
	 * cryptographic primitives or if this <code>Signature</code> algorithm
	 * includes message recovery functionality.
	 * </ul>
	 * @since 3.0.4
	 */
	public abstract void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset,
			short initialDigestLength, byte[] digestedMsgLenBuf, short digestedMsgLenOffset, short digestedMsgLenLength)
			throws CryptoException;

	/**
	 * Gets the message digest algorithm. Pre-defined codes listed in
	 * {@code ALG_*} constants in the MessageDigest class e.g.
	 * {@link javacard.security.MessageDigest#ALG_NULL ALG_NULL}.
	 *
	 * @return the message digest algorithm code defined in the
	 * {@code MessageDigest} class; if the algorithm is not one of the
	 * pre-defined algorithms, {@code 0} is returned.
	 *
	 * @since 3.0.5
	 */
	public abstract byte getMessageDigestAlgorithm();

	/**
	 * Gets the cipher algorithm. Pre-defined codes listed in
	 * {@code SIG_CIPHER_*} constants in this class e.g.
	 * {@link #SIG_CIPHER_DES_MAC4 SIG_CIPHER_DES_MAC4}.
	 *
	 * @return the cipher algorithm code defined above; if the algorithm is not
	 * one of the pre-defined algorithms, <code>0</code> is returned.
	 *
	 * @since 3.0.5
	 */
	public abstract byte getCipherAlgorithm();

	/**
	 * Gets the padding algorithm. Pre-defined codes listed in {@code PAD_*}
	 * constants in the {@code Cipher} class e.g.
	 * {@link javacardx.crypto.Cipher#PAD_NULL PAD_NULL}.
	 *
	 * @return the padding algorithm code defined in the {@code Cipher} class;
	 * if the algorithm is not one of the pre-defined algorithms, {@code 0} is
	 * returned.
	 *
	 * @since 3.0.5
	 */
	public abstract byte getPaddingAlgorithm();

	/**
	 * Generates the signature of the precomputed hash data.
	 * <p>
	 * A call to this method also resets this <code>Signature</code> object to
	 * the state it was in when previously initialized via a call to
	 * <code>init()</code>. That is, the object is reset and available to sign
	 * another precomputed hash.
	 * <p>
	 * Note:
	 * <ul>
	 * <li><em>This method throws an exception if the underlying signature
	 * algorithm does not compute a distinct message digest value prior to
	 * applying cryptographic primitives. These algorithms throw exception -
	 * DES, triple DES, AES, HMAC and KOREAN SEED.</em>
	 * <li><em>Any data previously accumulated from previous calls to the
	 * <code>update</code> method are discarded.</em>
	 * </ul>
	 * <p>
	 * The hash and output buffer data may overlap.
	 * <p />
	 * In addition to returning a {@code short} result, this method sets the
	 * result in an internal state which can be rechecked using assertion
	 * methods of the {@link javacardx.security.SensitiveResult SensitiveResult}
	 * class, if supported by the platform.
	 *
	 * @param hashBuff the input buffer of precomputed hash to be signed
	 * @param hashOffset the offset into the buffer where the hash begins
	 * @param hashLength the byte length of the hash
	 * @param sigBuff the output buffer to store signature data
	 * @param sigOffset the offset into sigBuff at which to begin signature data
	 * @return number of bytes of signature output in sigBuff
	 * @exception CryptoException with the following reason codes:
	 * <ul>
	 * <li><code>CryptoException.UNINITIALIZED_KEY</code> if key not
	 * initialized.
	 * <li><code>CryptoException.INVALID_INIT</code> if this
	 * <code>Signature</code> object is not initialized or initialized for
	 * signature verify mode.
	 * <li><code>CryptoException.ILLEGAL_USE</code> if one of the following
	 * conditions is met:
	 * <ul>
	 * <li>if the <code>hashLength</code> value is not equal to the length of
	 * the algorithm's message digest length.
	 * <li>if this <code>Signature</code> algorithm includes message recovery
	 * functionality.
	 * <li>if the Signature algorithm does not compute a distinct message digest
	 * value prior to applying cryptographic primitives
	 * </ul>
	 * </ul>
	 */
	public abstract short signPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset)
			throws CryptoException;

	/**
	 * Verifies the signature of precomputed hash data.
	 * <p>
	 * A call to this method also resets this <code>Signature</code> object to
	 * the state it was in when previously initialized via a call to
	 * <code>init()</code>. That is, the object is reset and available to verify
	 * another precomputed hash. In addition, note that the initial vector(IV)
	 * used in AES, DES and Korean SEED algorithms in CBC mode will be reset to
	 * 0.
	 * <p>
	 * Note:
	 * <ul>
	 * <li><em>This method throws an exception if the underlying signature
	 * algorithm does not compute a distinct message digest value prior to
	 * applying cryptographic primitives. These algorithms throw exception -
	 * DES, triple DES, AES, and KOREAN SEED.</em>
	 * <li><em>Any data previously accumulated from previous calls to the
	 * <code>update</code> method are discarded.</em>
	 * </ul>
	 * <p>
	 * The hash and output buffer data may overlap.
	 * <p />
	 * In addition to returning a {@code boolean} result, this method sets the
	 * result in an internal state which can be rechecked using assertion
	 * methods of the {@link javacardx.security.SensitiveResult SensitiveResult}
	 * class, if supported by the platform.
	 *
	 * @param hashBuff the input buffer of precomputed hash to be verified
	 * @param hashOffset the offset into the buffer where the hash begins
	 * @param hashLength the byte length of the hash
	 * @param sigBuff the input buffer containing signature data
	 * @param sigOffset the offset into <code>sigBuff</code> where signature
	 * data begins
	 * @param sigLength the byte length of the signature data
	 * @return <code>true</code> if the signature verifies, <code>false</code>
	 * otherwise. Note, if <code>sigLength</code> is inconsistent with this
	 * <code>Signature</code> algorithm, <code>false</code> is returned.
	 * @exception CryptoException with the following reason codes:
	 * <ul>
	 * <li><code>CryptoException.UNINITIALIZED_KEY</code> if key not
	 * initialized.
	 * <li><code>CryptoException.INVALID_INIT</code> if this
	 * <code>Signature</code> object is not initialized or initialized for
	 * signature sign mode.
	 * <li><code>CryptoException.ILLEGAL_USE</code> if one of the following
	 * conditions is met:
	 * <ul>
	 * <li>if the <code>hashLength</code> value is not equal to the length of
	 * the algorithm's message digest length.
	 * <li>if this <code>Signature</code> algorithm includes message recovery
	 * functionality.
	 * <li>if the Signature algorithm does not compute a distinct message digest
	 * value prior to applying cryptographic primitives
	 * </ul>
	 * </ul>
	 */
	public abstract boolean verifyPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset,
			short sigLength) throws CryptoException;

	/**
	 * The {@code OneShot} class is a specialization of the {@code Signature}
	 * class intended to support efficient one-shot signing and verification
	 * operations that may avoid persistent memory writes entirely. The
	 * {@code OneShot} class uses a delegation model where calls are delegated
	 * to an instance of a {@code Signature}-implementing class configured for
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
	 * Signature.OneShot sig = null;
	 * try {
	 *     sig = Signature.OneShot.open(MessageDigest.ALG_SHA, Signature.SIG_CIPHER_RSA, Cipher.PAD_PKCS1);
	 *     sig.init(someRSAKey, Signature.MODE_SIGN);
	 *     sig.sign(someInData, (short) 0, (short) someInData.length, sigData, (short) 0);
	 * } catch (CryptoException ce) {
	 *     // Handle exception
	 * } finally {
	 *     if (sig != null) {
	 *        sig.close();
	 *        sig = null;
	 *     }
	 * }
	 * ...
	 * </pre>
	 *
	 * @since 3.0.5
	 */
	public static final class OneShot extends Signature {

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
			//return (InternalNativoJavaCard.getCurrentFrameContext() == InternalNativoJavaCard.getContextoByObject(actualInstance[(short)0]));
		}

		private void setActual(Signature actual, short context){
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
		 * {@code OneShot} with the selected message digest algorithm, cipher
		 * algorithm and padding algorithm.
		 * <p>
		 * Note:
		 * <ul>
		 * <li><em>Note that the cipher algorithms listed in the Signature class
		 * include some choices not available directly as a Cipher - e.g
		 * {@code DSA}.</em>
		 * <li><em>When there is no discrete message digest algorithm, use the
		 * {@code MessageDigest.ALG_NULL} choice for the message digest
		 * algorithm.</em>
		 * <li><em>When the padding algorithm is built into the cipher algorithm
		 * use the {@code PAD_NULL} choice for the padding algorithm.</em>
		 * </ul>
		 *
		 * @param messageDigestAlgorithm the desired message digest algorithm.
		 * Valid codes listed in {@code ALG_*} constants in the MessageDigest
		 * class e.g. {@link javacard.security.MessageDigest#ALG_NULL ALG_NULL}.
		 * @param cipherAlgorithm the desired cipher algorithm. Valid codes
		 * listed in {@code SIG_CIPHER_*} constants in the Signature class e.g.
		 * {@link javacard.security.Signature#SIG_CIPHER_DES_MAC4}.
		 * @param paddingAlgorithm the desired padding algorithm. Valid codes
		 * listed in {@code PAD_*} constants in the Cipher class e.g.
		 * {@link javacardx.crypto.Cipher#PAD_NULL PAD_NULL}.
		 * @return the {@code OneShot} object instance of the requested
		 * algorithm.
		 * @throws CryptoException with the following reason codes:
		 * <ul>
		 * <li>{@code CryptoException.NO_SUCH_ALGORITHM} if the requested
		 * message digest algorithm or cipher algorithm or padding algorithm or
		 * their combination is not supported.</li>
		 * </ul>
		 * @throws javacard.framework.SystemException with the following reason
		 * codes:
		 * <ul>
		 * <li>{@code SystemException.NO_RESOURCE} if sufficient resources are
		 * not available.</li>
		 * </ul>
		 */
		public static final OneShot open(byte messageDigestAlgorithm,
				byte cipherAlgorithm,
				byte paddingAlgorithm)
				throws CryptoException {
			if(systemInstance == null){
				systemInstance = new OneShot();
				InternalNativoJavaCard.setContext(systemInstance, JCRE_ENTRY_POINT_TEMPORAL);
				//InternalNativoJavaCard.setAsJCREEntryPoint(systemInstance, (byte)0, (byte)0);
			}
			if(opened == null){
				opened = JCSystem.makeTransientBooleanArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
				InternalNativoJavaCard.setContext(opened, JCRE_ENTRY_POINT_TEMPORAL);
				//InternalNativoJavaCard.setAsJCREEntryPoint(opened, (byte)0, (byte)0);
			}
			if(isClosed()){
				//short currentContext = InternalNativoJavaCard.getCurrentFrameContext();
				//InternalNativoJavaCard.setContext(systemInstance, currentContext);
				systemInstance.setActual(Signature.getInstance(messageDigestAlgorithm, cipherAlgorithm, paddingAlgorithm, false), JCRE_ENTRY_POINT_TEMPORAL);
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
			
                        return;
		}

		/**
		 * Always throws a {@code CryptoException}.This method is not supported
		 * by {@code OneShot}.
		 *
		 * @param inBuff the input buffer of data to be signed/verified.
		 * @param inOffset the offset into the input buffer where input data
		 * begins.
		 * @param inLength the byte length to sign/verify.
		 * @throws CryptoException with the following reason codes:
		 * <ul>
		 * <li>{@code CryptoException.ILLEGAL_USE} always.</li>
		 * </ul>
		 */
		@Override
		public final void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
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
			((Signature)actualInstance[(short)0]).init(theKey, theMode);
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
			((Signature)actualInstance[(short)0]).init(theKey, theMode, bArray, bOff, bLen);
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
		public void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset, short initialDigestLength, byte[] digestedMsgLenBuf, short digestedMsgLenOffset, short digestedMsgLenLength) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			((Signature)actualInstance[(short)0]).setInitialDigest(initialDigestBuf, initialDigestOffset, initialDigestLength, digestedMsgLenBuf, digestedMsgLenOffset, digestedMsgLenLength);
			return;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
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
			return ((Signature)actualInstance[(short)0]).getAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public byte getMessageDigestAlgorithm() {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).getMessageDigestAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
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
			return ((Signature)actualInstance[(short)0]).getCipherAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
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
			return ((Signature)actualInstance[(short)0]).getPaddingAlgorithm();
//			return (byte) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public short getLength() throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).getLength();
//			return (short) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).sign(inBuff, inOffset, inLength, sigBuff, sigOffset);
//			return (short) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @param hashOff
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public short signPreComputedHash(byte[] hashBuff, short hashOff, short hashLength, byte[] sigBuff, short sigOffset) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).signPreComputedHash(hashBuff, hashOff, hashLength, sigBuff, sigOffset);
//			return (short) 0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public boolean verify(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).verify(inBuff, inOffset, inLength, sigBuff, sigOffset, sigLength);
//			return false;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @param hashOff
		 * @return 
		 * @throws SecurityException if this JCRE owned temporary instance of
		 * the {@code OneShot} object was opened in a context different from
		 * that of the caller.
		 */
		@Override
		public boolean verifyPreComputedHash(byte[] hashBuff, short hashOff, short hashLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((Signature)actualInstance[(short)0]).verifyPreComputedHash(hashBuff, hashOff, hashLength, sigBuff, sigOffset, sigLength);
//			return false;
		}

	}
//#endif	

}
