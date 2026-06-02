package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Esta clase genera una clave  de tipo privada para algoritmos de cifrado asimetrico                  */
/*********************************************************************************************************************/

import javacardx.crypto.*;
import javacard.framework.*;
import mmar.nativojc.*;

class RSAPrivate implements RSAPrivateKey, KeyEncryption{

    //Definimos el tipo de RSA para saber el tipo a bajo nivel
    private byte[] tipoRSA = new byte[1];
    // Definimos una constante con el tamano de la clave
    private byte[] exponente;
    private byte[] modulo;
//EMV
//#if $ant:EMV == true
    private byte[] expPublico;
//#endif
    private boolean initialized;
    private boolean initExponent;
    private boolean initModulo;
    private short   longitudClave;
    private short   longitudExponente = 0;
    private Cipher refCipher = null;
    private short resto = 0;


    /*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Descripcion   : Construye una instancia de clave tipo publica                                                 */
    /*                                                                                                               */
    /* Parametros    : longitud es la longitud de la clave en ===="BYTES"====                                        */
    /*****************************************************************************************************************/
//#if $ant:JC_305 == true
    RSAPrivate(short longitud, short keyMemoryType) {
		
//EMV
//#.if $ant:EMV == true
		//Calculo resto
		if(longitud%8!=0){
			resto=(short)(8-longitud%8);
		}
//#.endif
		
		switch(keyMemoryType) {
			case JCSystem.MEMORY_TYPE_PERSISTENT:
				exponente = new byte[(short)(longitud+resto)];
				modulo = new byte[(short)longitud];
//EMV
//#.if $ant:EMV == true
				expPublico = new byte[4];
//#.endif
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
				exponente = JCSystem.makeTransientByteArray((short)(longitud + resto), JCSystem.CLEAR_ON_RESET);
				modulo = JCSystem.makeTransientByteArray((short)longitud, JCSystem.CLEAR_ON_RESET);
//EMV
//#.if $ant:EMV == true
				expPublico = JCSystem.makeTransientByteArray((short)4, JCSystem.CLEAR_ON_RESET);
//#.endif
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
				exponente = JCSystem.makeTransientByteArray((short)(longitud + resto), JCSystem.CLEAR_ON_DESELECT);
				modulo = JCSystem.makeTransientByteArray((short)longitud, JCSystem.CLEAR_ON_DESELECT);
//EMV
//#.if $ant:EMV == true
				expPublico = JCSystem.makeTransientByteArray((short)4, JCSystem.CLEAR_ON_DESELECT);
//#.endif
				break;
				
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				return;
		}
		
		initialized=false;
		initExponent=false;
		initModulo=false;
		longitudClave = longitud;
		//tipoRSA[0] = KeyBuilder.TYPE_RSA_PRIVATE;
		switch(keyMemoryType) {
			case JCSystem.MEMORY_TYPE_PERSISTENT:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_PRIVATE;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_PRIVATE_TRANSIENT_RESET;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_PRIVATE_TRANSIENT_DESELECT;
				break;
				
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				return;
		}
    }
//#endif
	
	RSAPrivate(short longitud) {

//EMV
//#if $ant:EMV == true
        //Calculo resto
        if(longitud%8!=0){
            resto=(short)(8-longitud%8);
        }
//#endif
        exponente=new byte[(short)(longitud+resto)];
        //modulo=new byte[(short)(longitud+resto)];
		modulo=new byte[(short)longitud];
//EMV
//#if $ant:EMV == true
        expPublico=new byte[4];
//#endif
        
		//aux=JCSystem.makeTransientByteArray((short)(longitud+resto),JCSystem.CLEAR_ON_RESET);
        initialized=false;
        initExponent=false;
        initModulo=false;
        longitudClave = longitud;
        tipoRSA[0] = KeyBuilder.TYPE_RSA_PRIVATE;
    }


    /*****************************************************************************************************************/
    /* Metodo        : isInitialized                                                                                 */
    /* Descripcion   : Devuelve el estado de inicializacion de la clave.                                             */
    /* Parametros    : Ninguno                                                                                       */
    /* Retorna       :                                                                                               */
    /*               : true , si la clave esta inicializada                                                          */
    /*               : false , si la clave no esta inicializada                                                      */
    /*****************************************************************************************************************/
    public boolean isInitialized(){

        return(initialized);
    }


    /*****************************************************************************************************************/
    /* Metodo        : clearKey                                                                                      */
    /* Descripcion   : Limpia la clave y establece el estado de inicializacion a false.                              */
    /* Parametros    : Ninguno                                                                                       */
    /*****************************************************************************************************************/
    public void clearKey(){

        //InternalNativoJavaCard.arrayFillNonAtomic(modulo, (short) 0, (short)(longitudClave+resto), (byte) 0);
        //InternalNativoJavaCard.securingArray(modulo, (short)0, (short)(longitudClave+resto), Cipher.MODE_ENCRYPT);
        //InternalNativoJavaCard.arrayFillNonAtomic(exponente, (short) 0, (short)(longitudClave+resto), (byte) 0);
        //InternalNativoJavaCard.securingArray(exponente, (short)0, (short)(longitudClave+resto), Cipher.MODE_ENCRYPT);
        InternalNativoJavaCard.securingArray(exponente, (short)0, (short)(longitudClave+resto), Cipher.MODE_ENCRYPT);
//EMV
//#if $ant:EMV == true        
		//InternalNativoJavaCard.arrayFillNonAtomic(expPublico, (short) 0, (short)8, (byte) 0);
        //InternalNativoJavaCard.securingArray(expPublico, (short)0, (short)8, Cipher.MODE_ENCRYPT);
//#endif
        initialized=false;
        initExponent=false;
        initModulo=false;
    }


    /*****************************************************************************************************************/
    /* Metodo           : getType                                                                                    */
    /* Descripcion      : Devuelve el tipo de clave                                                                  */
    /* Parametros       :                                                                                            */
    /* Retorna          : Tipo de la clave                                                                           */
    /*****************************************************************************************************************/
    public byte getType(){

    	return(tipoRSA[0]);
    }


    /*****************************************************************************************************************/
    /* Metodo           : getSize                                                                                    */
    /* Descripcion      : Devuelve el tamano de la clave en numero de bits                                           */
    /* Parametros       :                                                                                            */
    /* Retorna          : Tamano de la clave                                                                         */
    /*****************************************************************************************************************/
    public short getSize(){

        return (short)(longitudClave*8);
    }


    /*****************************************************************************************************************/
    /* Metodo           : setKeyCipher                                                                               */
    /* Descripcion      : Asocia un objeto Cipher a la clase                                                         */
    /* Parametros       : Objeto Cipher que se quiere asociar                                                        */
    /* Retorna          :                                                                                            */
    /*****************************************************************************************************************/
    public void setKeyCipher(Cipher keyCipher){

        refCipher = keyCipher;
    }


    /*****************************************************************************************************************/
    /* Metodo           : getKeyCipher                                                                               */
    /* Descripcion      : Devuelve el objeto Cipher asociado a la clase                                              */
    /* Parametros       :                                                                                            */
    /* Retorna          : Objeto Cipher asociado. Puede ser Null                                                     */
    /*****************************************************************************************************************/
    public Cipher getKeyCipher(){

        return(refCipher);
    }


   	/*****************************************************************************************************************/
   	/* Metodo           : setModulus                                                                                 */
   	/* Descripcion      : Establece el modulo de la clave publica de RSA                                             */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/* Retorna          :                                                                                            */
   	/*****************************************************************************************************************/
	public void setModulus(byte[] buffer, short offset, short length) throws CryptoException{
	
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//byte[] auxiliar=InternalNativoJavaCard.getJCREObjects((byte)0);

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){

			if (length!=(short)longitudClave){

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//Securizamos el array
			//InternalNativoJavaCard.arrayCopy(buffer, (short)offset, aux, (short)0, (short)length,(byte)0x01);
			//InternalNativoJavaCard.securingArray(aux, (short)0, (short)length, Cipher.MODE_ENCRYPT);
			//InternalNativoJavaCard.arrayCopy(aux, (short)0, modulo, (short)0, (short)(length+resto),(byte)0x01);
			InternalNativoJavaCard.arrayCopy(buffer, (short)offset, modulo, (short)0, (short)length,(byte)0x01);
		}
		else{
			try{

				if ((length<=(short)0x0000) || (refCipher.doFinal(buffer, offset, length, modulo, (short)0)!=longitudClave)){

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}

				//Securizamos el array
				//InternalNativoJavaCard.securingArray(aux, (short)0, (short)longitudClave, Cipher.MODE_ENCRYPT);
				//InternalNativoJavaCard.arrayCopy(aux, (short)0, modulo, (short)0, (short)(longitudClave+resto),(byte)0x01);
				//InternalNativoJavaCard.arrayCopy(aux, (short)0, modulo, (short)0, (short)longitudClave,(byte)0x01);

			} catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		initModulo = true;

  	if(initExponent == true){
//EMV
//#if $ant:EMV == true
		InternalNativoJavaCard.discoverReciprocalRSAExponent(modulo,exponente,expPublico,longitudClave);
		//InternalNativoJavaCard.securingArray(expPublico, (short)0, (short)8, Cipher.MODE_ENCRYPT);
//#endif

		initialized = true;
	}
}


	/*****************************************************************************************************************/
    /* Metodo           : setExponent                                                                                */
    /* Descripcion      : Establece el exponente de la clave publica de RSA                                          */
    /* Parametros       : Buffer origen, offset y longitud de los datos                                              */
    /* Retorna          :                                                                                            */
    /*****************************************************************************************************************/
    public void setExponent(byte[] buffer, short offset, short length) throws CryptoException{

		short res=0;

        longitudExponente = length;
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
        
        //Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){
			
            if ((length>longitudClave) || (length<=(short)0x0000)){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }

            //si no nos han metido todos los bytes rellenamos a cero por la izquierda
            if (length!=longitudClave){
				InternalNativoJavaCard.arrayFill(exponente,(short)0,(short)(longitudClave-length),(byte)0, false);
            }

            //Securizamos el array
            InternalNativoJavaCard.arrayCopy(buffer, (short)offset, exponente, (short)(longitudClave-length), (short)length,(byte)0x01);
            InternalNativoJavaCard.securingArray(exponente, (short)0, (short)longitudClave, Cipher.MODE_ENCRYPT);
        } else{
            try{
                if (((length<=(short)0x0000) || (res=refCipher.doFinal(buffer, offset, length, exponente, (short)0))>longitudClave)){
                    CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
                }

                //dejamos todo a cero
				if (res!=longitudClave){
                    //dejamos todo a cero
                    InternalNativoJavaCard.arrayFill(exponente,(short)0,(short)(longitudClave-res),(byte)0, false);
                }
                //Securizamos el array
                InternalNativoJavaCard.securingArray(exponente, (short)0, (short)longitudClave, Cipher.MODE_ENCRYPT);
            } catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }

		}
	  	
		initExponent=true;

		if(initModulo == true){
//EMV
//#if $ant:EMV == true
			InternalNativoJavaCard.discoverReciprocalRSAExponent(modulo,exponente,expPublico,longitudClave);
			//InternalNativoJavaCard.securingArray(expPublico, (short)0, (short)8, Cipher.MODE_ENCRYPT);
//#endif
        	initialized = true;
    	}
    }


    /*****************************************************************************************************************/
    /* Metodo           : getModulus                                                                                 */
    /* Descripcion      : Devuelve el modulo de la clave publica de RSA                                              */
    /* Parametros       : Buffer destino y offset a los datos                                                        */
    /* Retorna          : Devuelve el valor del modulo de la clave.                                                  */
    /*****************************************************************************************************************/
    public short getModulus(byte[] buffer, short offset){
    	
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
    	if(initModulo == false){
			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}
        
        //Securizamos el array
        //InternalNativoJavaCard.arrayCopy(modulo, (short)0, aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
        //InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
        //InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayCopy(modulo, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);

        return((short)longitudClave);
    }


    /*****************************************************************************************************************/
    /* Metodo           : getExponent                                                                                */
    /* Descripcion      : Devuelve el exponente de la clave publica de RSA                                           */
    /* Parametros       : Buffer destino y offset a los datos                                                        */
    /* Retorna          : Devuelve el valor del exponente de la clave.                                               */
    /*****************************************************************************************************************/
    public short getExponent(byte[] buffer, short offset){
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte) 0);
    	
    	if(initExponent == false){
			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}
        
        //Securizamos el array
        InternalNativoJavaCard.arrayCopy(exponente, (short)0, aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
        InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
        InternalNativoJavaCard.arrayCopy(aux, (short)(longitudClave - longitudExponente), buffer, offset, (short)longitudExponente,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);
        
        return((short)longitudExponente);
    }
}
