
package javacard.security;
import mmar.nativojc.*;

/*********************************************************************************************************************
 * Description : Esta clase es un contenedor de un par de claves (una clave publica y una clave privada). Esta clase *
 *               dispone de un metodo de generacion de claves                                                        *
 *********************************************************************************************************************/
public final class KeyPair{

	//Constante para devolver las excepciones
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    private static final byte SECURITY_EXCEPTION = (byte)0x06;

    //Tipos de las claves contenidas en esta clase
    public static final byte ALG_RSA        = 1;

    public static final byte ALG_RSA_CRT    = 2;

    public static final byte ALG_DSA        = 3;
	
    public static final byte ALG_EC_F2M     = 4;
	
    public static final byte ALG_EC_FP      = 5;

// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte ALG_DH = 6;
//#endif

    private PublicKey clavePublica;
    private PrivateKey clavePrivada;
    private byte arrayExponentePublico[];

    /********************************************************************************************************************************
     * Method				: Constructor																							*
     * Description			: Construye una instancia de KeyPair para el algoritmo especificado y de la longitud					*
     *						  especificada. Para inicializar la instancia de KeyPair usa el metodo genKeyPair()						*
     * Params				:																										*
     * @param algorithm		: tipo de algoritmo que necesita el par de claves para ser creadas										*
     * @param keyLength		: el tamano de la clave en bits																			*
     ********************************************************************************************************************************/
    public KeyPair(byte algorithm, short keyLength) throws CryptoException{

    	if((keyLength != KeyBuilder.LENGTH_RSA_512) 
			&& (keyLength != KeyBuilder.LENGTH_RSA_768)
			&& (keyLength != KeyBuilder.LENGTH_RSA_896)
			&& (keyLength != KeyBuilder.LENGTH_RSA_1024)
			&& (keyLength != KeyBuilder.LENGTH_RSA_1280)
			&& (keyLength != KeyBuilder.LENGTH_RSA_1536)
			&& (keyLength != KeyBuilder.LENGTH_RSA_2048)
//EC_KEYS
//#if $ant:EC_KEYS == true
//			&& (keyLength != KeyBuilder.LENGTH_EC_F2M_113)
//			&& (keyLength != KeyBuilder.LENGTH_EC_F2M_131)
//			&& (keyLength != KeyBuilder.LENGTH_EC_F2M_163)
//			&& (keyLength != KeyBuilder.LENGTH_EC_F2M_193)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_112)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_128)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_160)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_192)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_224)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_256)
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_384)
//#.if $ant:JC_305 == true
			&& (keyLength != KeyBuilder.LENGTH_EC_FP_521)
//#.endif
//#endif
		){

            CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
        }
        
        switch(algorithm){
            case ALG_RSA:
                clavePublica  = (RSAPublicKey)KeyBuilder.buildKey(KeyBuilder.TYPE_RSA_PUBLIC,(short)keyLength,true);
                clavePrivada  = (RSAPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_RSA_PRIVATE,(short)keyLength,true);
                arrayExponentePublico = new byte[16];

            break;
            case ALG_RSA_CRT:
                clavePublica  = (RSAPublicKey)KeyBuilder.buildKey(KeyBuilder.TYPE_RSA_PUBLIC,(short)keyLength,true);
                clavePrivada  = (RSAPrivateCrtKey)KeyBuilder.buildKey(KeyBuilder.TYPE_RSA_CRT_PRIVATE,(short)keyLength,true);
                arrayExponentePublico = new byte[16];
            break;
//EC_KEYS
//#if $ant:EC_KEYS == true
//			case ALG_EC_F2M:
//				clavePublica  = (ECPublicKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_F2M_PUBLIC,(short)keyLength,true);
//              clavePrivada  = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_F2M_PRIVATE,(short)keyLength,true);
//			break;
			case ALG_EC_FP:
				clavePublica  = (ECPublicKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PUBLIC,(short)keyLength,true);
                clavePrivada  = (ECPrivateKey)KeyBuilder.buildKey(KeyBuilder.TYPE_EC_FP_PRIVATE,(short)keyLength,true);
			break;				
//#endif								
            default:
                CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
            break;
        }//fin switch algorithm
    }


    /*****************************************************************************************************************
     * Method        : Constructor                                                                                   *
     * Description   : Construye un nuevo objeto KeyPair que contiene las claves publica y privada especificadas     *
     * Paras	     :                                                                                               *
     *																												 *
	 * @param publicKey																								 *
	 * @param privateKey																							 *
	 *****************************************************************************************************************/
    public KeyPair(PublicKey publicKey, PrivateKey privateKey) throws CryptoException{

        if (((publicKey.getSize() != KeyBuilder.LENGTH_RSA_512)  || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_512)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_768)  || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_768)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_896)  || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_896)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_1024) || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_1024)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_1280) || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_1280)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_1536) || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_1536)) 
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_RSA_2048) || (privateKey.getSize() != KeyBuilder.LENGTH_RSA_2048))
//EC_KEYS
//#if $ant:EC_KEYS == true		
//			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_F2M_113)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_F2M_113))
//			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_F2M_131)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_F2M_131))
//			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_F2M_163)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_F2M_163))
//			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_F2M_193)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_F2M_193))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_112)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_112))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_128)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_128))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_160)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_160))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_192)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_192))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_224)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_224))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_256)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_256))
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_384)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_384))				
//#.if $ant:JC_305 == true
			&& ((publicKey.getSize() != KeyBuilder.LENGTH_EC_FP_521)  || (privateKey.getSize() != KeyBuilder.LENGTH_EC_FP_521))
//#.endif
//#endif
		){

            CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
        }

        if ((publicKey.getSize() != privateKey.getSize()) || (publicKey.getType() == privateKey.getType())){
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }

        switch(privateKey.getType()){
            case KeyBuilder.TYPE_RSA_PRIVATE:
                clavePublica = (RSAPublicKey)publicKey;
                clavePrivada = (RSAPrivateKey)privateKey;
                arrayExponentePublico = new byte[16];
            break;
            case KeyBuilder.TYPE_RSA_CRT_PRIVATE:
                clavePublica = (RSAPublicKey)publicKey;
                clavePrivada = (RSAPrivateCrtKey)privateKey;
                arrayExponentePublico = new byte[16];
            break;
//EC_KEYS
//#if $ant:EC_KEYS == true
				
//			case KeyBuilder.TYPE_EC_F2M_PRIVATE:
//                clavePublica = publicKey;
//                clavePrivada = privateKey;
//            break;
				
			case KeyBuilder.TYPE_EC_FP_PRIVATE:
                clavePublica = (ECPublicKey)publicKey;
                clavePrivada = (ECPrivateKey)privateKey;
            break;
//#endif				
            default:
                CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
            break;
        }
   }


    /*****************************************************************************************************************
     * Method	     : genKeyPair                                                                                    *
     * Description   : Inicializa los objetos clave encapsulados en esta instancia de KeyPair con nuevos valores     *
     * Params	     : Ninguno                                                                                       *
     *****************************************************************************************************************/
    public final void genKeyPair() throws CryptoException {
    	
        byte[] auxiliar = InternalNativoJavaCard.getJCREObjects((byte) 0);
		boolean keyInitialized = true;
		
//EC_KEYS
//#if $ant:EC_KEYS == true	
		short sizeBytes = 0;
//#endif	
		
		//Inicializamos los objetos key encapsulados
		//Clave Publica
		switch (clavePublica.getType()) {
			case KeyBuilder.TYPE_RSA_PUBLIC:
				
				short tamExp = 0;

		try{
            tamExp = ((RSAPublicKey) clavePublica).getExponent(auxiliar, (short) 0);
            if (tamExp != 16) {
                InternalNativoJavaCard.arrayFill(arrayExponentePublico, (short) 0, (short) (16 - tamExp), (byte) 0, false);
		}
            InternalNativoJavaCard.arrayCopy(auxiliar, (short) 0, arrayExponentePublico, (short)(16 - tamExp), tamExp, (byte)0x01);
        } catch (CryptoException e) {
					keyInitialized = false;
		}

				if (keyInitialized) {
            if(tamExp>(short)0x10 || tamExp<=(short)0x00){
                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }
		}
		else{
			InternalNativoJavaCard.arrayFill(arrayExponentePublico, (short)0, (short)arrayExponentePublico.length, (byte)0, false);
            arrayExponentePublico[15]=(byte)0x01;
            arrayExponentePublico[14]=(byte)0x00;
            arrayExponentePublico[13]=(byte)0x01;
            ((RSAPublicKey)clavePublica).setExponent(arrayExponentePublico,(short)13,(short)3);
		}
		
			break;
//EC_KEYS
//#if $ant:EC_KEYS == true
			case KeyBuilder.TYPE_EC_FP_PUBLIC:
				
				short length;
				short offset = 0;
				
				sizeBytes = (short)(((ECPublicKey) clavePublica).getSize()/8);
				
//#.if $ant:JC_305 == true
				if ((((ECPublicKey) clavePublica).getSize() % 8) != 0x00){
					sizeBytes++;
				}
//#.endif
				
				if (((ECPublic) clavePublica).isInitializedParameter() == false)
				{
					//Llamamos a nativo para cargar valores por defecto
					InternalNativoJavaCard.loadDefaultParametersECC((short)sizeBytes);
					//Establecemos los parametros	
					//auxiliar =  Field | lengthA | A | lengthB | B | LengthR | R | LengthG | G (Gx | Gy)
					((ECPublicKey) clavePublica).setFieldFP(auxiliar, (short) 0, sizeBytes);
					offset += sizeBytes;
					
					// Obtenemos la longitud del parametro A
					length = (short)(((short)auxiliar[offset] << 8) | ((short)auxiliar[(short)(offset + 1)] & 0x00FF));
					((ECPublicKey) clavePublica).setA(auxiliar, (short) (sizeBytes + 2), length);
					offset += length + 2;
					
					// Obtenemos la longitud del parametro B
					length = (short)(((short)auxiliar[offset] << 8) | ((short)auxiliar[(short)(offset + 1)] & 0x00FF));
					((ECPublicKey) clavePublica).setB(auxiliar, (short) (offset + 2), (short) length);
					offset += length + 2;
					
					// Obtenemos la longitud del parametro R
					length = (short)(((short)auxiliar[offset] << 8) | ((short)auxiliar[(short)(offset + 1)] & 0x00FF));
					((ECPublicKey) clavePublica).setR(auxiliar, (short) (offset + 2), length);
					offset += length + 2;
					
					// Obtenemos la longitud del parametro G
					length = (short)(((short)auxiliar[offset] << 8) | ((short)auxiliar[(short)(offset + 1)] & 0x00FF));
					((ECPublicKey) clavePublica).setG(auxiliar, (short) (short) (offset + 2), (short) length);	
				}

				break;
			case KeyBuilder.TYPE_EC_F2M_PUBLIC:
//#endif				
			default:
                CryptoException.throwIt(CryptoException.ILLEGAL_USE);
            break;
				
		}
		
		//Inicializamos los objetos key encapsulados
		//Clave Privada
        short resul;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip
		short invResul;
		
		switch(clavePrivada.getType()){
			case KeyBuilder.TYPE_RSA_PRIVATE:
				resul = InternalNativoJavaCard.generaClaves(arrayExponentePublico,(short)(clavePublica.getSize()/8), ALG_RSA, null);
				//BRs: V.PERT.ResultErrorSkip
				//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
				invResul = InternalNativoJavaCard.getInvResult();
				
                //Comprobamos si nos devuelve alguna excepcion
//				if (resul<(short)0x0000){
//					chequeaResultado(resul);
//				}
				chequeaResultado(resul, invResul);
				
				((RSAPrivateKey)clavePrivada).setModulus(auxiliar,(short)0,(short)((clavePrivada.getSize())/8));
				((RSAPublicKey)clavePublica).setModulus(auxiliar,(short)0,(short)((clavePublica.getSize())/8));
                ((RSAPrivateKey)clavePrivada).setExponent(auxiliar,(short)((clavePrivada.getSize())/8),(short)((clavePrivada.getSize())/8));
				break;				
				
			case KeyBuilder.TYPE_RSA_CRT_PRIVATE:
                resul = InternalNativoJavaCard.generaClaves(arrayExponentePublico,(short)(clavePublica.getSize()/8), ALG_RSA_CRT, null);
				//BRs: V.PERT.ResultErrorSkip
				//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
				invResul = InternalNativoJavaCard.getInvResult();
				
                //Comprobamos si nos devuelve alguna excepcion
//				if (resul<(short)0x0000){
//					chequeaResultado(resul);
//				}
				chequeaResultado(resul, invResul);
				
                ((RSAPrivateCrtKey)clavePrivada).setP(auxiliar,(short)0,(short)(clavePrivada.getSize()/16));
                ((RSAPrivateCrtKey)clavePrivada).setQ(auxiliar,(short)(((clavePrivada.getSize())/16)),(short)(clavePrivada.getSize()/16));
                ((RSAPrivateCrtKey)clavePrivada).setDP1(auxiliar,(short)(((clavePrivada.getSize())/16)*2),(short)(clavePrivada.getSize()/16));
                ((RSAPrivateCrtKey)clavePrivada).setDQ1(auxiliar,(short)(((clavePrivada.getSize())/16)*3),(short)(clavePrivada.getSize()/16));
                ((RSAPrivateCrtKey)clavePrivada).setPQ(auxiliar,(short)(((clavePrivada.getSize())/16)*4),(short)(clavePrivada.getSize()/16));
                ((RSAPublicKey)clavePublica).setModulus(auxiliar,(short)(((clavePrivada.getSize())/16)*5),(short)((clavePublica.getSize())/8));            
				break;

//EC_KEYS
//#if $ant:EC_KEYS == true
			case KeyBuilder.TYPE_EC_FP_PRIVATE:				
				resul = InternalNativoJavaCard.generaClaves(auxiliar, sizeBytes, ALG_EC_FP, this);
				//BRs: V.PERT.ResultErrorSkip
				//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
				invResul = InternalNativoJavaCard.getInvResult();
				
				//Comprobamos si nos devuelve alguna excepcion
//				if (resul<(short)0x0000){
//					chequeaResultado(resul);
//				}
				chequeaResultado(resul, invResul);
				
				((ECPublicKey) clavePublica).setW(auxiliar, (short) 0, (short)((sizeBytes * 2) +1));
				
				break;
			
			case KeyBuilder.TYPE_EC_F2M_PRIVATE:
//#endif				
			default:
                CryptoException.throwIt(CryptoException.ILLEGAL_USE);
            break;
		}

    }


    /*****************************************************************************************************************
     * Method        : getPublic                                                                                     *
     * Description   : Devuelve una referencia a la clave publica de este objeto KeyPair                             *
     * Params	     : Ninguno                                                                                       *
     *																												 *										
	 * @return		 : Referencia a la clave publica del par de claves												 *
	 *****************************************************************************************************************/
    public PublicKey getPublic(){

        return (clavePublica);
    }


    /*****************************************************************************************************************
     * Method        : getPrivate                                                                                    *
     * Description   : Devuelve una referencia a la clave privada de este objeto KeyPair                             *
     * Params		 : Ninguno                                                                                       *
     *																												 *
	 * @return		 : Referencia a la clave privada del par de claves												 *
	 *****************************************************************************************************************/
    public PrivateKey getPrivate(){

        return (clavePrivada);
    }
	

	/*****************************************************************************************************************
     * Metodos privados de la clase                                                                                  *
     *****************************************************************************************************************/

	/**
	 *
	 * @param resul
	 */
	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
	//private void chequeaResultado(short resul){
	private void chequeaResultado(short resul, short invResul){

        switch(resul){

            case ((short)0xC000):
                throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

            case ((short)0x9900):
                throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

            case ((short)0x8800):
                CryptoException.throwIt(CryptoException.ILLEGAL_USE);

            case ((short)0xA000):
                CryptoException.throwIt(CryptoException.INVALID_INIT);

            case ((short)0xB000):
                CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);

            case ((short)0xD000):
                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);

			//BRs: V.PERT.ResultErrorSkip
            //BRs: V.PERT.ResultCheckSingleMSBFlip
            default:
                if(((resul & invResul) != 0) || ((resul | invResul) != (short)0xFFFF))
                {
                    throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
                }
        }
    }
}
