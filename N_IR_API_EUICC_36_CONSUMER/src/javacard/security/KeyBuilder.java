package javacard.security;
// Version 3.0.5
//#if $ant:JC_305 == true
import javacard.framework.JCSystem;
import mmar.nativojc.InternalNativoJavaCard;
//#endif

/**
  * Esta clase representa la clase base para la creacion de claves.
  */
public class KeyBuilder{
		
    /** Clave tipo AES CLEAR_ON_RESET */
    public static final byte  TYPE_AES_TRANSIENT_RESET		= (byte) 13;
    /** Clave tipo AES CLEAR_ON_DESELECT */
    public static final byte  TYPE_AES_TRANSIENT_DESELECT	= (byte) 14;
    /** Clave tipo AES en memoria permanente */
    public static final byte  TYPE_AES				= (byte) 15;
		
    /** Clave tipo DES CLEAR_ON_RESET */
    public static final byte  TYPE_DES_TRANSIENT_RESET    	= (byte)  1;
    /** Clave tipo DES CLEAR_ON_DESELECT */
    public static final byte  TYPE_DES_TRANSIENT_DESELECT 	= (byte)  2;
    /** Clave tipo DES en memoria permanente */     
    public static final byte  TYPE_DES                    	= (byte)  3;

    /** Clave publica RSA */
    public static final byte  TYPE_RSA_PUBLIC             	= (byte)  4;
    /** Clave privada RSA */
    public static final byte  TYPE_RSA_PRIVATE            	= (byte)  5;
    /** Clave privada RSA tipo CRT (Chinese Remainder Theorem) */
    public static final byte  TYPE_RSA_CRT_PRIVATE        	= (byte)  6;

    /** Clave publica DSA */
    public static final byte  TYPE_DSA_PUBLIC             	= (byte)  7;
    /** Clave privada DSA */
    public static final byte  TYPE_DSA_PRIVATE            	= (byte)  8;

    /** Clave publica EC_F2M */
    public static final byte  TYPE_EC_F2M_PUBLIC		= (byte) 9;
    /** Clave privada EC_F2M */
    public static final byte  TYPE_EC_F2M_PRIVATE		= (byte) 10;
    /** Clave publica EC_FP */
    public static final byte  TYPE_EC_FP_PUBLIC			= (byte) 11;
    /** Clave privada EC_FP */
    public static final byte  TYPE_EC_FP_PRIVATE		= (byte) 12;
        
    /** Longitud clave AES 128 bits (16 bytes) */
    public static final short LENGTH_AES_128              	= (short) 128;
    /** Longitud clave AES 192 bits (24 bytes) */
    public static final short LENGTH_AES_192              	= (short) 192;
    /** Longitud clave AES 256 bits (32 bytes) */
    public static final short LENGTH_AES_256              	= (short) 256;
		
    /** Longitud clave DES 64 bits (8 bytes) */
    public static final short LENGTH_DES                  	= (short) 64;
    /** Longitud clave DES 128 bits (16 bytes) */
    public static final short LENGTH_DES3_2KEY            	= (short) 128;
    /** Longitud clave DES 192 bits (24 bytes) */
    public static final short LENGTH_DES3_3KEY            	= (short) 192;

    /** Longitud clave RSA 512 bits (64 bytes) */
    public static final short LENGTH_RSA_512              	= (short) 512;
    /** Longitud clave RSA 736 bits (92 bytes) */
    public static final short LENGTH_RSA_736              	= (short) 736;
    /** Longitud clave RSA 768 bits (96 bytes) */
    public static final short LENGTH_RSA_768              	= (short) 768;
    /** Longitud clave RSA 896 bits (112 bytes) */
    public static final short LENGTH_RSA_896              	= (short) 896;
    /** Longitud clave RSA 1024 bits (128 bytes) */
    public static final short LENGTH_RSA_1024             	= (short) 1024;
    /** Longitud clave RSA 1280 bits (160 bytes) */
    public static final short LENGTH_RSA_1280             	= (short) 1280;
    /** Longitud clave RSA 1536 bits (192 bytes) */
    public static final short LENGTH_RSA_1536             	= (short) 1536;
    /** Longitud clave RSA 1984 bits (248 bytes) */
    public static final short LENGTH_RSA_1984             	= (short) 1984;
    /** Longitud clave RSA 2048 bits (256 bytes) */
    public static final short LENGTH_RSA_2048             	= (short) 2048;
    
    /** Longitud clave DSA 512 bits (64 bytes) */
    public static final short LENGTH_DSA_512              	= (short) 512;
    /** Longitud clave DSA 768 bits (96 bytes) */
    public static final short LENGTH_DSA_768              	= (short) 768;
    /** Longitud clave DSA 1024 bits (128 bytes) */
    public static final short LENGTH_DSA_1024             	= (short) 1024;

		/** Longitud clave EF_F2M 113 bits */
    public static final short LENGTH_EC_F2M_113           	= (short) 113;
    /** Longitud clave EF_F2M 131 bits */
    public static final short LENGTH_EC_F2M_131           	= (short) 131;
    /** Longitud clave EF_F2M 163 bits */
    public static final short LENGTH_EC_F2M_163           	= (short) 163;
    /** Longitud clave EF_F2M 193 bits */
    public static final short LENGTH_EC_F2M_193           	= (short) 193;

    /** Longitud clave EF_F2P 112 bits */
    public static final short LENGTH_EC_FP_112            	= (short) 112;
    /** Longitud clave EF_F2P 128 bits */
    public static final short LENGTH_EC_FP_128            	= (short) 128;
    /** Longitud clave EF_F2P 160 bits */
    public static final short LENGTH_EC_FP_160            	= (short) 160;
    /** Longitud clave EF_F2P 192 bits */
    public static final short LENGTH_EC_FP_192            	= (short) 192;
    
    // Constantes para la version 2.2.2
    public static final byte TYPE_KOREAN_SEED_TRANSIENT_RESET = 16;
    public static final byte TYPE_KOREAN_SEED_TRANSIENT_DESELECT = 17;
    public static final byte TYPE_KOREAN_SEED = 18;
    public static final byte TYPE_HMAC_TRANSIENT_RESET = 19;
    public static final byte TYPE_HMAC_TRANSIENT_DESELECT = 20;
    public static final byte TYPE_HMAC = 21;
    public static final short LENGTH_KOREAN_SEED_128= 128;
    public static final short LENGTH_HMAC_SHA_1_BLOCK_64= 64;
    public static final short LENGTH_HMAC_SHA_256_BLOCK_64= 64;
    public static final short LENGTH_HMAC_SHA_384_BLOCK_128= 128;
    public static final short LENGTH_HMAC_SHA_512_BLOCK_128= 128;
		
    // Constantes para la version 3.0
    public static final byte TYPE_RSA_PRIVATE_TRANSIENT_RESET = 22;
    public static final byte TYPE_RSA_PRIVATE_TRANSIENT_DESELECT = 23;
    public static final byte TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET = 24;
    public static final byte TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT = 25;
    public static final byte TYPE_DSA_PRIVATE_TRANSIENT_RESET = 26;
    public static final byte TYPE_DSA_PRIVATE_TRANSIENT_DESELECT = 27;
    public static final byte TYPE_EC_F2M_PRIVATE_TRANSIENT_RESET = 28;
    public static final byte TYPE_EC_F2M_PRIVATE_TRANSIENT_DESELECT = 29;
    public static final byte TYPE_EC_FP_PRIVATE_TRANSIENT_RESET = 30;
    public static final byte TYPE_EC_FP_PRIVATE_TRANSIENT_DESELECT = 31;
    public static final short LENGTH_EC_FP_224 = (short) 224;    
    public static final short LENGTH_EC_FP_256 = (short) 256;    
    public static final short LENGTH_EC_FP_384 = (short) 384;		
    public static final short LENGTH_RSA_4096  = (short) 4096;
		
// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte TYPE_DH_PUBLIC = 32;
	public static final byte TYPE_DH_PUBLIC_TRANSIENT_DESELECT = 33;
	public static final byte TYPE_DH_PUBLIC_TRANSIENT_RESET = 34;
	public static final byte TYPE_DH_PRIVATE = 35;
	public static final byte TYPE_DH_PRIVATE_TRANSIENT_DESELECT = 36;
	public static final byte TYPE_DH_PRIVATE_TRANSIENT_RESET = 37;
	public static final byte ALG_TYPE_DES = 1;
	public static final byte ALG_TYPE_AES = 2;
	public static final byte ALG_TYPE_DSA_PUBLIC = 3;
	public static final byte ALG_TYPE_DSA_PRIVATE = 4;
	public static final byte ALG_TYPE_EC_F2M_PUBLIC = 5;
	public static final byte ALG_TYPE_EC_F2M_PRIVATE = 6;
	public static final byte ALG_TYPE_EC_FP_PUBLIC = 7;
	public static final byte ALG_TYPE_EC_FP_PRIVATE = 8;
	public static final byte ALG_TYPE_HMAC = 9;
	public static final byte ALG_TYPE_KOREAN_SEED = 10;
	public static final byte ALG_TYPE_RSA_PUBLIC = 11;
	public static final byte ALG_TYPE_RSA_PRIVATE = 12;
	public static final byte ALG_TYPE_RSA_CRT_PRIVATE = 13;
	public static final byte ALG_TYPE_DH_PUBLIC = 14;
	public static final byte ALG_TYPE_DH_PRIVATE = 15;
	public static final byte ALG_TYPE_EC_F2M_PARAMETERS = 16;
	public static final byte ALG_TYPE_EC_FP_PARAMETERS = 17;
	public static final byte ALG_TYPE_DSA_PARAMETERS = 18;
	public static final byte ALG_TYPE_DH_PARAMETERS = 19;
	public static final short LENGTH_RSA_3072 = (short) 3072;
	public static final short LENGTH_EC_FP_521 = 521;
	public static final short LENGTH_DH_1024 = (short) 1024;
	public static final short LENGTH_DH_2048 = (short) 2048;
//EC_KEYS
//#.if $ant:EC_KEYS == true	
	private static final byte TYPE_EC_FP_PARAMETERS = 38;
//#.endif	
//#endif
	

	
    /**
      * Constructor.
      */
    private KeyBuilder(){
    }


    /**
      * Crea claves criptograficas para algoritmos de firma y cifrado.<p>
      *
      * Solo las instancias creadas con este metodo se pueden utilizar para inicializar instancias de
      * <code>Signature, Cipher</code> y <code> KeyPair</code>. Notar como la referencia devuelta habra que realizarle
      * un cast para obtener el tipo de clave se desea.<p>
      * <b>NOTA: en la implementacion se ha decidino no utilizar el parametro <code>keyEncryption</code>, ya que el las
      *    diferentes implementaciones de las claves implementan el intefaz <code>keyEncryption</code>. El unico problema
      *    seria que en nuestra implementacion siempre se podria hacer un cast al objeto que devuelve, cuando no deberia
      *    ser asi para el caso que el parametro sea FALSE.</b>
      *  @param keyType Tipo de clave a generar.
      *  @param keyLength Longitud de la clave a generar en bits, depende del tipo de clave.
	  *  @param keyEncryption Si es true se solicita una clave que implemente el interface javacardx.crypto.KeyEncription 
      *  @return Referencia al objeto Key solicitado   
      *  @exception <code>CryptoException</code> con codigo de razon:<ul>
      *    <li><code>CryptoException.NO_SUCH_ALGORITHM</code> si el tipo de clave no esta implementada, 
      *              o la longitud no es valida para esa clave
      *    </ul>
      */
    public static Key buildKey(byte keyType, short keyLength, boolean keyEncryption) throws CryptoException{

        Key clave = null;
//RSA_KEYS
//#if $ant:RSA_KEYS == true
        // Quitamos variable local px no se utiliza claves RSA por ahora
        byte tipoRSA = (byte)0;
//#endif
		
//EC_KEYS
//#if $ant:EC_KEYS == true
        byte tipoECKeys = (byte)0;
 //#endif 
		
// Version 3.0.5
//#if $ant:JC_305 == true
		byte memory = (byte)0;
//#endif

		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(keyType, (byte)(keyLength & 0x00FF), (byte)((keyLength >> 8) & 0x00FF), (byte)0, (byte)0x30) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		
        switch( keyType ){

            case TYPE_DES                    :
            case TYPE_DES_TRANSIENT_RESET    :
            case TYPE_DES_TRANSIENT_DESELECT :
                if ( (keyLength != LENGTH_DES )       &&
                     (keyLength != LENGTH_DES3_2KEY ) &&
                     (keyLength != LENGTH_DES3_3KEY ) )
                     {
                       CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                     }
                clave = new DES(keyType, keyLength);
            break;
//AES
//#if $ant:AES == true
            case TYPE_AES                    :
            case TYPE_AES_TRANSIENT_RESET    :
            case TYPE_AES_TRANSIENT_DESELECT :
                if ( (keyLength != LENGTH_AES_128 ) &&
                     (keyLength != LENGTH_AES_192 ) &&
                     (keyLength != LENGTH_AES_256 ) )
                     {
                       CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                     }
                clave = new AES(keyType, keyLength);
            		break;
//#endif
//RSA_KEYS
//#if $ant:RSA_KEYS == true
            case TYPE_RSA_PUBLIC:
                tipoRSA = (byte)2;

            case TYPE_RSA_CRT_PRIVATE:
				tipoRSA = (byte) (tipoRSA+1);

            case TYPE_RSA_PRIVATE:

                if((keyLength < LENGTH_RSA_512) ||
                   (keyLength > LENGTH_RSA_2048) ||
                   (keyLength%32 != 0) ){

                	CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                }

                if(tipoRSA == (byte)0){

                    clave = new RSAPrivate((short)(keyLength/8));
                }
                else if(tipoRSA == (byte)1){

                    clave = new RSAPrivateCRT((short)(keyLength/8));
                }
                else{

                    clave = new RSAPublic((short)(keyLength/8));
                }
                break;
				
//JC_305
//#.if $ant:JC_305 == true
				//los ponemos bajo el define de jc305 porque aunque no correspondan...
				//...directamente con esa version de la norma la forma que tienen...
				//...de llamar al constructor si que es propia de esa version.
			case TYPE_RSA_PRIVATE_TRANSIENT_DESELECT:
				memory++;
			case TYPE_RSA_PRIVATE_TRANSIENT_RESET:
				if((keyLength < LENGTH_RSA_512) ||
                   (keyLength > LENGTH_RSA_2048) ||
                   (keyLength%32 != 0) ){

                	CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                }
				memory++;
				clave = new RSAPrivate((short)(keyLength/8), memory);
				break;
				
			case TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT:
				memory++;
			case TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET:
				if((keyLength < LENGTH_RSA_512) ||
                   (keyLength > LENGTH_RSA_2048) ||
                   (keyLength%32 != 0) ){

                	CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                }
				memory++;
				clave = new RSAPrivateCRT((short)(keyLength/8), memory);
				break;
//#.endif
//#endif

//HMAC
//#if $ant:HMAC == true
            case TYPE_HMAC                      :
            case TYPE_HMAC_TRANSIENT_DESELECT   :
            case TYPE_HMAC_TRANSIENT_RESET      :
				
                clave = new HMAC(keyType, (short) (keyLength/8));
				
            break;
//#endif

//EC_KEYS
//#if $ant:EC_KEYS == true
//			case TYPE_EC_F2M_PUBLIC:
//				tipoECKeys = 1;
//			case TYPE_EC_F2M_PRIVATE:
//			case TYPE_EC_F2M_PRIVATE_TRANSIENT_RESET:
//			case TYPE_EC_F2M_PRIVATE_TRANSIENT_DESELECT:
//				if ((keyLength != LENGTH_EC_F2M_113) && (keyLength != LENGTH_EC_F2M_131) &&
//					(keyLength != LENGTH_EC_F2M_163) && (keyLength != LENGTH_EC_F2M_193))
//					{
//						 CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
//					}
//				if (tipoECKeys == 0)
//				{
//					clave = new ECPrivate(keyType, keyLength);
//				}else{
//					clave = new ECPublic(keyType, keyLength);
//				}
//				
//				
//			break;
			case TYPE_EC_FP_PUBLIC:
				tipoECKeys = 1;
			case TYPE_EC_FP_PRIVATE:
			case TYPE_EC_FP_PRIVATE_TRANSIENT_RESET: 
			case TYPE_EC_FP_PRIVATE_TRANSIENT_DESELECT:
				if ((keyLength != LENGTH_EC_FP_112) && (keyLength != LENGTH_EC_FP_128) &&
					(keyLength != LENGTH_EC_FP_160) && (keyLength != LENGTH_EC_FP_192) &&
					(keyLength != LENGTH_EC_FP_224) && (keyLength != LENGTH_EC_FP_256) &&
					(keyLength != LENGTH_EC_FP_384)
//Version 3.0.5
//#.if $ant:JC_305 == true
						&& (keyLength != LENGTH_EC_FP_521)
//#.endif
						)
					{
						 CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
					}
				if (tipoECKeys == 0)
				{
					clave = new ECPrivate(keyType, keyLength);
				}else{
					clave = new ECPublic(keyType, keyLength);
				}
				
            break;
//#endif
            default:
                CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
            break;
        }// fin switch keyType

        return(clave);
    }// fin metodo buildKey
	
// Version 3.0.5
//#if $ant:JC_305 == true
    /**
     * Creates uninitialized cryptographic keys for signature and cipher
     * algorithms. Only instances created by this method may be the key objects
     * used to initialize instances of <code>Signature</code>,
     * <code>Cipher</code> and <code>KeyPair</code>. Note that the object
     * returned must be cast to their appropriate key type interface.
     *
     * @param algorithmicKeyType
     *            the type of key and algorithm to be generated. Valid codes listed in
     *            <code>ALG_TYPE_*</code> constants, for example
     *            {@link #ALG_TYPE_DES ALG_TYPE_DES}.
     * @param keyMemoryType
     *            the type of memory for key data storage. Valid codes listed in
     *            <code>JCSystem.MEMORY_TYPE_*</code> constants, for example
     *            {@link javacard.framework#MEMORY_TYPE_PERSISTENT MEMORY_TYPE_PERSISTENT}.
     * @param keyLength
     *            the key size in bits. The valid key bit lengths are key type
     *            dependent. Some common key lengths are listed above above in
     *            the <code>LENGTH_*</code> constants, for example
     *            {@link #LENGTH_DES LENGTH_DES}.
     * @param keyEncryption
     *            if <code>true</code> this boolean requests a key
     *            implementation which implements the
     *            <code>javacardx.crypto.KeyEncryption</code> interface. The
     *            key implementation returned may implement the
     *            <code>javacardx.crypto.KeyEncryption</code> interface even
     *            when this parameter is <code>false</code>.
     * @return the key object instance of the requested algorithmic key type,
     *             key memory storage type, key length and
     *             encrypted access required
     * @exception CryptoException
     *                with the following reason codes:
     *                <ul>
     *                <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if
     *                the requested algorithm associated with the specified
     *                algorithmic type, or memory storage type for key, or
     *                size of key or key encryption interface requested is not
     *                supported.
     *                </ul>
     * @since 3.0.4
     * @see #buildKey(byte, short, boolean)
     */
    public static Key buildKey(byte algorithmicKeyType,
            byte keyMemoryType,
            short keyLength,
            boolean keyEncryption) throws CryptoException {
        
        byte keyType = getSharedDomainKeyType(algorithmicKeyType, keyMemoryType);
		
		//Comprobamos si el dispositivo soporta el algoritmo solicitado
		if (InternalNativoJavaCard.checkDeviceLimitations(algorithmicKeyType, keyMemoryType, (byte)(keyLength & 0x00FF), (byte)((keyLength >> 8) & 0x00FF), (byte)0x40) != 0)
		{
			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}
		
        switch(keyType)
		{
			case 0:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				return null;
//EC_KEYS
//#.if $ant:EC_KEYS == true				
			case TYPE_EC_FP_PARAMETERS:

				if ((keyLength != LENGTH_EC_FP_112) && (keyLength != LENGTH_EC_FP_128)
						&& (keyLength != LENGTH_EC_FP_160) && (keyLength != LENGTH_EC_FP_192)
						&& (keyLength != LENGTH_EC_FP_224) && (keyLength != LENGTH_EC_FP_256)
						&& (keyLength != LENGTH_EC_FP_384) && (keyLength != LENGTH_EC_FP_521)) {

					CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				}

				return (new ECKeyParameters(algorithmicKeyType, keyLength));
//#.endif				
				
//RSA_KEYS
//#.if $ant:RSA_KEYS == true
			case TYPE_RSA_PUBLIC:
				if((keyLength < LENGTH_RSA_512) || (keyLength > LENGTH_RSA_2048) || (keyLength%32 != 0) ) {
					CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				}
				return (new RSAPublic((short)(keyLength/8), keyMemoryType));
				
			case TYPE_RSA_PRIVATE:
			case TYPE_RSA_PRIVATE_TRANSIENT_RESET:
			case TYPE_RSA_PRIVATE_TRANSIENT_DESELECT:
				if((keyLength < LENGTH_RSA_512) || (keyLength > LENGTH_RSA_2048) || (keyLength%32 != 0) ) {
					CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				}
				return (new RSAPrivate((short)(keyLength/8), keyMemoryType));
				
			case TYPE_RSA_CRT_PRIVATE:
			case TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET:
			case TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT:
				if((keyLength < LENGTH_RSA_512) || (keyLength > LENGTH_RSA_2048) || (keyLength%32 != 0) ) {
					CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				}
				return (new RSAPrivateCRT((short)(keyLength/8), keyMemoryType));
//#.endif
				
//EC_KEYS
//#.if $ant:EC_KEYS == true
			case TYPE_EC_FP_PUBLIC:
				if (keyMemoryType == JCSystem.MEMORY_TYPE_PERSISTENT) {
					return buildKey(keyType, keyLength, keyEncryption);
				} else {
					if ((keyLength != LENGTH_EC_FP_112) && (keyLength != LENGTH_EC_FP_128) && (keyLength != LENGTH_EC_FP_160) && (keyLength != LENGTH_EC_FP_192) &&
						(keyLength != LENGTH_EC_FP_224) && (keyLength != LENGTH_EC_FP_256) && (keyLength != LENGTH_EC_FP_384)	&& (keyLength != LENGTH_EC_FP_521))	{
						 CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
					}	
					return (new ECPublic(keyType, keyLength, keyMemoryType));
				}
				
//			case TYPE_EC_F2M_PUBLIC:
//				if (keyMemoryType == JCSystem.MEMORY_TYPE_PERSISTENT) {
//					return buildKey(keyType, keyLength, keyEncryption);
//				} else {
//					return (new ECPublic(keyType, keyLength));
//				}
//#.endif
			default:
				return buildKey(keyType, keyLength, keyEncryption);
				
		}
    }	
	
	private static byte getSharedDomainKeyType(byte algorithmicKeyType, byte keyMemoryType) {
		switch (algorithmicKeyType) {
			case ALG_TYPE_DES:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_DES;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_DES_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_DES_TRANSIENT_RESET;
					default:
						return 0;
				}
			case ALG_TYPE_AES:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_AES;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_AES_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_AES_TRANSIENT_RESET;
					default:
						return 0;
				}
//EC_KEYS
//#.if $ant:EC_KEYS == true			
			case ALG_TYPE_DH_PRIVATE:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_DH_PRIVATE;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_DH_PRIVATE_TRANSIENT_RESET;
					default:
						return 0;
				}
			case ALG_TYPE_DH_PUBLIC:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_DH_PUBLIC;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_DH_PUBLIC_TRANSIENT_RESET;
					default:
						return 0;
				}
			case ALG_TYPE_EC_FP_PUBLIC:
				
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_EC_FP_PUBLIC;
					default:
					return 0;
				}

			case ALG_TYPE_EC_FP_PRIVATE:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_EC_FP_PRIVATE;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_EC_FP_PRIVATE_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_EC_FP_PRIVATE_TRANSIENT_RESET;
					default:
						return 0;
				}

			case ALG_TYPE_EC_F2M_PUBLIC:
				
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_EC_F2M_PUBLIC;
					default:
					return 0;
				}
				

			case ALG_TYPE_EC_F2M_PRIVATE:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_EC_F2M_PRIVATE;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_EC_F2M_PRIVATE_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_EC_F2M_PRIVATE_TRANSIENT_RESET;
					default:
						return 0;
				}
				
			case ALG_TYPE_EC_FP_PARAMETERS:
                if (keyMemoryType != JCSystem.MEMORY_TYPE_PERSISTENT) {
					return 0;
				}
				return TYPE_EC_FP_PARAMETERS;
                               
            case ALG_TYPE_EC_F2M_PARAMETERS:
            case ALG_TYPE_DH_PARAMETERS:
            case ALG_TYPE_DSA_PARAMETERS:
                return 0;
//#.endif	
//HMAC
//#.if $ant:HMAC == true
			case ALG_TYPE_HMAC:
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_HMAC;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_HMAC_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_HMAC_TRANSIENT_RESET;
					default:
						return 0;
				}
//#.endif	
//RSA_KEYS
//#.if $ant:RSA_KEYS == true			
			case ALG_TYPE_RSA_PUBLIC:
				
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_RSA_PUBLIC;
					default:
					return 0;
				}

			case ALG_TYPE_RSA_PRIVATE:
				
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_RSA_PRIVATE;
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_RSA_PRIVATE_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_RSA_PRIVATE_TRANSIENT_RESET;
					default:
					return 0;
				}
				
			case ALG_TYPE_RSA_CRT_PRIVATE:
				
				switch (keyMemoryType) {
					case JCSystem.MEMORY_TYPE_PERSISTENT:
						return TYPE_RSA_CRT_PRIVATE;				
					case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
						return TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT;
					case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
						return TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET;
					default:
					return 0;
				}
//#.endif
			default:
				return 0;
		}
	}
	
    /**
     * Creates cryptographic keys for signature and key agreement
     * algorithms. Only instances created by this method may be the key objects
     * used to initialize instances of <CODE>Signature</CODE>,
     * <CODE>KeyAgreement</CODE> and <CODE>KeyPair</CODE>. Note that the object
     * returned must be cast to their appropriate key type interface.
     * 
     * <P>
     * The domain parameters object in the <CODE>domainParameters</CODE> argument is shared
     * with other keys created using the same parameter argument.
     * This means that any changes to the shared parameters - by calling one of the
     * setter methods - will be reflected within the other keys sharing these
     * parameters.  
     *
     * <P>
     * The domainParameters argument must be a special parameters object. Parameter objects
     * can be created using key algorithm types which are suffixed with _PARAMETERS using the
     * {@link #buildKey(byte, byte, short, boolean)} method.
     * The key value, such as the secret S or the public point W for an EC Key, or X or Y for DH 
     * and DSA Key will never be shared.
     * The key size is determined by information contained in the <CODE>domainParameters</CODE> argument.
     * <P>
     * 
     * @param algorithmicKeyType
     *            the type of key and algorithm to be generated. Valid codes listed in
     *            <code>ALG_TYPE_*</code> constants, for example
     *            {@link #ALG_TYPE_EC_F2M_PUBLIC ALG_TYPE_EC_F2M_PUBLIC}. 
     * @param keyMemoryType
     *            the type of memory for key data storage. Valid codes listed in
     *            <code>JCSystem.MEMORY_TYPE_*</code> constants, for example
     *            {@link javacard.framework#MEMORY_TYPE_PERSISTENT MEMORY_TYPE_PERSISTENT}.
     * @param domainParameters
     *            a special parameters object containing domain parameters.
     *            Parameter objects can be created created using key types
     *            which are suffixed with _PARAMETERS
     * @param keyEncryption
     *            if <CODE>true</CODE> this boolean requests a key
     *            implementation which implements the
     *            <CODE>javacardx.crypto.KeyEncryption</CODE> interface. The
     *            key implementation returned may implement the
     *            <CODE>javacardx.crypto.KeyEncryption</CODE> interface even
     *            when this parameter is <CODE>false</CODE>.
     * @return the key object instance of the requested key type, length and
     *         encrypted access
     * @exception CryptoException
     *                with the following reason codes:
     *                <UL>
     *                <LI><CODE>CryptoException.NO_SUCH_ALGORITHM</CODE> if
     *                the requested algorithm associated with the specified
     *                type, size of key and key encryption interface is not
     *                supported.</LI>
     *                </UL>
     */
    public static Key buildKeyWithSharedDomain(byte algorithmicKeyType,
            byte keyMemoryType, Key domainParameters, boolean keyEncryption)
            throws CryptoException {
				
        if(domainParameters == null){
            CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
        }
		
    	byte keyType = getSharedDomainKeyType(algorithmicKeyType, keyMemoryType);
		
        short keyLength = domainParameters.getSize();
        Key key = null;
//EC_KEYS
//#.if $ant:EC_KEYS == true			
        switch (keyType) {
            case TYPE_EC_FP_PUBLIC:
            case TYPE_EC_FP_PRIVATE:
            case TYPE_EC_FP_PRIVATE_TRANSIENT_DESELECT:
            case TYPE_EC_FP_PRIVATE_TRANSIENT_RESET:
               if ((keyLength != LENGTH_EC_FP_112) && (keyLength != LENGTH_EC_FP_128) &&
					(keyLength != LENGTH_EC_FP_160) && (keyLength != LENGTH_EC_FP_192) &&
					(keyLength != LENGTH_EC_FP_224) && (keyLength != LENGTH_EC_FP_256) &&
					(keyLength != LENGTH_EC_FP_384) && (keyLength != LENGTH_EC_FP_521)) {
                    CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                }
				
				if (keyType == TYPE_EC_FP_PUBLIC) {
					key = new ECPublic(keyType, keyLength);
				} else {
					key = new ECPrivate(keyType, keyLength);
				}
                
                break; 
            case ALG_TYPE_EC_FP_PARAMETERS:
				key = buildKey(keyType, keyMemoryType, keyLength, keyEncryption);
            
			case TYPE_EC_F2M_PUBLIC:
			case TYPE_EC_F2M_PRIVATE:
			case TYPE_EC_F2M_PRIVATE_TRANSIENT_DESELECT:
			case TYPE_EC_F2M_PRIVATE_TRANSIENT_RESET:
			case ALG_TYPE_EC_F2M_PARAMETERS:
            default:
                CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
                break;
        }
//#.endif		
        return key;
    }
    
//#endif	
	
}// fin clase KeyBuilder

