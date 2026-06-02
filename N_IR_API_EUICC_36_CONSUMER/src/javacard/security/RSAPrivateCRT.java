package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Esta clase genera una clave  de tipo privada CRT para algoritmos de cifrado asimetrico              */
/*********************************************************************************************************************/

import javacard.framework.*;
import javacardx.crypto.*;
import mmar.nativojc.*;


class RSAPrivateCRT implements RSAPrivateCrtKey, KeyEncryption{

    //Definimos el tipo de RSA para saber el tipo a bajo nivel
    private byte[] tipoRSA = new byte[1];
    private byte[] arrayClave;
//EMV
//#if $ant:EMV == true
    private byte[] modulo;
    private byte[] expPublico;
//#endif
    private boolean initialized;
    private Cipher 	refCipher = null;
    //este array contendra si las claves estan inicializadas
    //en el siguiente orden P,Q,PQ,DP1,DQ1  
    private byte[] 	initArray;
//EMV
//#if $ant:EMV == true     
    private byte[] discoverArray;
//#endif    
    private short   longitudClave;
    private short resto = 0;
//EMV
//#if $ant:EMV == true
    //private short restoMod = 0;
//#endif

    /*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Descripcion   : Construye una instancia de clave tipo publica                                                 */
    /*****************************************************************************************************************/
//#if $ant:JC_305 == true
	    RSAPrivateCRT(short longitud, short keyMemoryType) {

		longitudClave =(short)(longitud/2);

//EMV
//#.if $ant:EMV == true
		//Calculo resto
		if(longitudClave % 8 != 0){
			resto=(short)(8 - longitudClave % 8);
		}
//#.endif

		switch(keyMemoryType) {
			case JCSystem.MEMORY_TYPE_PERSISTENT:
				 //Este array contiene la clave en el siguiente orden
				//P,Q,PQ,DP1,DQ1
				arrayClave = new byte[(short)(((longitudClave + resto)*5)+((longitudClave + 30)*3))];
//EMV
//#.if $ant:EMV == true
				modulo = new byte[(short)longitud];
				expPublico = new byte[4];
//#.endif
				initialized = false;
				//Contiene si esta inicializado P,Q,PQ,DP1,DQ1
				initArray=new byte[5];
//EMV
//#.if $ant:EMV == true         
				discoverArray=new byte[5];
//#.endif
				//tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
				 //Este array contiene la clave en el siguiente orden
				//P,Q,PQ,DP1,DQ1
				arrayClave = JCSystem.makeTransientByteArray((short)(((longitudClave + resto)*5)+((longitudClave + 30)*3)), JCSystem.CLEAR_ON_RESET);
//EMV
//#.if $ant:EMV == true
				modulo = JCSystem.makeTransientByteArray((short)longitud, JCSystem.CLEAR_ON_RESET);
				expPublico = JCSystem.makeTransientByteArray((short)4, JCSystem.CLEAR_ON_RESET);
//#.endif
				initialized = false;
				//Contiene si esta inicializado P,Q,PQ,DP1,DQ1
				initArray =JCSystem.makeTransientByteArray((short)5, JCSystem.CLEAR_ON_RESET);
//EMV
//#.if $ant:EMV == true         
				discoverArray = JCSystem.makeTransientByteArray((short)5, JCSystem.CLEAR_ON_RESET);
//#.endif
				//tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
				 //Este array contiene la clave en el siguiente orden
				//P,Q,PQ,DP1,DQ1
				arrayClave = JCSystem.makeTransientByteArray((short)(((longitudClave + resto)*5)+((longitudClave + 30)*3)), JCSystem.CLEAR_ON_DESELECT);
//EMV
//#.if $ant:EMV == true
				modulo = JCSystem.makeTransientByteArray((short)longitud, JCSystem.CLEAR_ON_DESELECT);
				expPublico = JCSystem.makeTransientByteArray((short)4, JCSystem.CLEAR_ON_DESELECT);
//#.endif
				initialized = false;
				//Contiene si esta inicializado P,Q,PQ,DP1,DQ1
				initArray =JCSystem.makeTransientByteArray((short)5, JCSystem.CLEAR_ON_DESELECT);
//EMV
//#.if $ant:EMV == true         
				discoverArray = JCSystem.makeTransientByteArray((short)5, JCSystem.CLEAR_ON_DESELECT);
//#.endif
				//tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT;
				break;
				
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				return;
		}
		//tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE;
		switch(keyMemoryType) {
			case JCSystem.MEMORY_TYPE_PERSISTENT:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE_TRANSIENT_RESET;
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
				tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE_TRANSIENT_DESELECT;
				break;
				
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				return;
		}
	}
//#endif
		
    RSAPrivateCRT(short longitud){

        longitudClave =(short)(longitud/2);

//EMV
//#if $ant:EMV == true
        //Calculo resto
        if(longitudClave%8!=0){
            resto=(short)(8-longitudClave%8);
        }
        //if(longitud%8!=0){
        //    restoMod=(short)(8-longitud%8);
        //}
//#endif
        
        //Este array contiene la clave en el siguiente orden
        //P,Q,PQ,DP1,DQ1
        arrayClave = new byte[(short)(((longitudClave+resto)*5)+((longitudClave+30)*3))];
//EMV
//#if $ant:EMV == true
        //modulo = new byte[(short)(longitud+restoMod)];
		modulo = new byte[(short)longitud];
        //expPublico = new byte[8];
		expPublico = new byte[4];
//#endif

        initialized=false;
       
        //Contiene si esta inicializado P,Q,PQ,DP1,DQ1
        initArray=new byte[5];
//EMV
//#if $ant:EMV == true         
        discoverArray=new byte[5];
//#endif
        tipoRSA[0] = KeyBuilder.TYPE_RSA_CRT_PRIVATE;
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
    /* Autor         : JPLUS                                                                                         */
    /*****************************************************************************************************************/
    public void clearKey(){

        //InternalNativoJavaCard.arrayFillNonAtomic(arrayClave, (short) 0, (short)((longitudClave+resto)*5), (byte)0);
        InternalNativoJavaCard.securingArray(arrayClave, (short)0, (short)((longitudClave+resto)*5), Cipher.MODE_ENCRYPT);
//EMV
//#if $ant:EMV == true
        //InternalNativoJavaCard.arrayFillNonAtomic(modulo, (short) 0, (short)((longitudClave*2)+restoMod), (byte)0);
        //InternalNativoJavaCard.securingArray(modulo, (short)0, (short)((longitudClave*2)+restoMod), Cipher.MODE_ENCRYPT);
        //InternalNativoJavaCard.arrayFillNonAtomic(expPublico, (short) 0, (short)8, (byte)0);
        //InternalNativoJavaCard.securingArray(expPublico, (short)0, (short)8, Cipher.MODE_ENCRYPT);
//#endif
        InternalNativoJavaCard.arrayFill(initArray,(short)0,(short)5,(byte)0, false);
        initialized=false;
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

        return (short)((longitudClave*2)*8);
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


	/****************************************************************************************************************/
	/* Metodo           : setP                                                                                       */
   	/* Descripcion      : Establece P de la clave privada RSACRT                                                     */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/*****************************************************************************************************************/
	public void setP(byte[] buffer, short offset, short length){

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){

			if (length!=(short)(longitudClave)){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//Securizamos el array
			InternalNativoJavaCard.arrayCopy(buffer, offset, arrayClave, (short)0, (short)length,(byte)0x01);
			InternalNativoJavaCard.securingArray(arrayClave, (short)0, (short)length, Cipher.MODE_ENCRYPT);
			
		} else {
			
			try{
				if ((length<=(short)0x0000) || (refCipher.doFinal(buffer, offset, length, arrayClave, (short)0)!=longitudClave)){

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				//Securizamos el array
				InternalNativoJavaCard.securingArray(arrayClave, (short)0, (short)length, Cipher.MODE_ENCRYPT);
			} catch(CryptoException e) {
				
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		//Comprobamos el resultado
		if(InternalNativoJavaCard.claveInicializada(initArray,(byte)0)){

			initialized = true;
		}
		//EMV
		//#if $ant:EMV == true
		if(InternalNativoJavaCard.claveInicializada(discoverArray,(byte)0)){

			InternalNativoJavaCard.discoverPublicRSACRTExponent(arrayClave,modulo,expPublico,longitudClave);
			InternalNativoJavaCard.arrayFill(discoverArray,(short)0,(short)5,(byte)0, false);
		}
		//#endif    		
	}

	
	/*****************************************************************************************************************/
   	/* Metodo           : setQ                                                                                       */
   	/* Descripcion      : Establece Q de la clave privada RSACRT                                                     */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/*****************************************************************************************************************/
	public void setQ(byte[] buffer, short offset, short length){

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){
			
			if (length!=longitudClave){

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
			//Securizamos el array
			InternalNativoJavaCard.arrayCopy(buffer, offset, arrayClave, (short)(longitudClave + resto), (short)length,(byte)0x01);
			InternalNativoJavaCard.securingArray(arrayClave, (short)(longitudClave + resto), (short)length, Cipher.MODE_ENCRYPT);
		} else{
        
			try{
				if ((length<=(short)0x0000) || (refCipher.doFinal(buffer, offset, length, arrayClave, (short)(longitudClave + resto))!=longitudClave)){

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				//Securizamos el array
				InternalNativoJavaCard.securingArray(arrayClave, (short)(longitudClave + resto), (short)length, Cipher.MODE_ENCRYPT);
			}
         	catch(CryptoException e){
            
         		CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
         	}
		}
	
		//Comprobamos el resultado
		if(InternalNativoJavaCard.claveInicializada(initArray,(byte)1)){
			initialized = true;
		}
//EMV
//#if $ant:EMV == true
		if(InternalNativoJavaCard.claveInicializada(discoverArray,(byte)1)){

			InternalNativoJavaCard.discoverPublicRSACRTExponent(arrayClave,modulo,expPublico,longitudClave);
			InternalNativoJavaCard.arrayFill(discoverArray,(short)0,(short)5,(byte)0, false);
		}
//#endif
	}


	/*****************************************************************************************************************/
   	/* Metodo           : setPQ                                                                                     */
   	/* Descripcion      : Establece PQ de la clave privada RSACRT                                                     */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/*****************************************************************************************************************/
	public void setPQ(byte[] buffer, short offset, short length){
		
		short res=0;

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){

			if ((length>longitudClave) || (length<=(short)0x0000)){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//si no nos han metido todos los bytes rellenamos a cero por la izquierda
			if (length!=longitudClave){
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*2),(short)(longitudClave-length),(byte)0, false);                            
			}
			//Securizamos el array
			InternalNativoJavaCard.arrayCopy(buffer, offset, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*2)), (short)length,(byte)0x01);
			InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*2), (short)longitudClave, Cipher.MODE_ENCRYPT);
		} else{
        
			try{

				if (((length<=(short)0x0000) || (res=refCipher.doFinal(buffer, offset, length, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*2))))>longitudClave)){

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}

				//dejamos todo a cero
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*2),(short)(longitudClave-res),(byte)0, false);
				//Securizamos el array
				InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*2), (short)longitudClave, Cipher.MODE_ENCRYPT);
			}
			catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}
	
		//Comprobamos el resultado
		if(InternalNativoJavaCard.claveInicializada(initArray,(byte)2)){
			initialized = true;
		} 
//EMV
//#if $ant:EMV == true
		if(InternalNativoJavaCard.claveInicializada(discoverArray,(byte)2)){
			InternalNativoJavaCard.discoverPublicRSACRTExponent(arrayClave,modulo,expPublico,longitudClave);
			InternalNativoJavaCard.arrayFill(discoverArray,(short)0,(short)5,(byte)0, false);
		}
//#endif
	}


	/*****************************************************************************************************************/
   	/* Metodo           : setDP1                                                                                     */
   	/* Descripcion      : Establece DP1 de la clave privada RSACRT                                                   */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/*****************************************************************************************************************/
	public void setDP1(byte[] buffer, short offset, short length){
		
		short res=0;

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){

			if ((length>longitudClave) || (length<=(short)0x0000)){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
 		
			//si no nos han metido todos los bytes rellenamos a cero por la izquierda
			if (length!=longitudClave){
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*3),(short)(longitudClave-length),(byte)0, false);
				//InternalNativoJavaCard.securingArray(arrayClave, (short)(longitudClave*3), (short)(longitudClave-length), Cipher.MODE_ENCRYPT);
			}

			//Securizamos el array
			InternalNativoJavaCard.arrayCopy(buffer, offset, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*3)), (short)length,(byte)0x01);
			InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*3), (short)longitudClave, Cipher.MODE_ENCRYPT);
		} else{
        
			try{

				if (((length<=(short)0x0000) || (res=refCipher.doFinal(buffer, offset, length, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*3))))>longitudClave)){
					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}

				//dejamos todo a cero
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*3),(short)(longitudClave - res),(byte)0, false);
				//Securizamos el array
				InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*3), (short)longitudClave, Cipher.MODE_ENCRYPT);
			} catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}
	
		//Comprobamos el resultado
		if(InternalNativoJavaCard.claveInicializada(initArray,(byte)3)){
			initialized = true;
		}
//EMV
//#if $ant:EMV == true
		if(InternalNativoJavaCard.claveInicializada(discoverArray,(byte)3)){
			InternalNativoJavaCard.discoverPublicRSACRTExponent(arrayClave,modulo,expPublico,longitudClave);
			InternalNativoJavaCard.arrayFill(discoverArray,(short)0,(short)5,(byte)0, false);
		}
//#endif
	}


	/*****************************************************************************************************************/
   	/* Metodo           : setDQ1                                                                                     */
   	/* Descripcion      : Establece DQ1 de la clave privada RSACRT                                                   */
   	/* Parametros       : Buffer origen, offset y longitud de los datos                                              */
   	/*****************************************************************************************************************/
	public void setDQ1(byte[] buffer, short offset, short length){
		
		short res=0;

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (refCipher == null){

			if ((length>longitudClave) || (length<=(short)0x0000)){

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//si no nos han metido todos los bytes rellenamos a cero por la izquierda
			if (length!=longitudClave){
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*4),(short)(longitudClave-length),(byte)0, false);
			}

			//Securizamos el array
			InternalNativoJavaCard.arrayCopy(buffer, offset, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*4)), (short)length,(byte)0x01);
			InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*4), (short)longitudClave, Cipher.MODE_ENCRYPT);
		} else{
        
			try{

				if (((length<=(short)0x0000) || (res=refCipher.doFinal(buffer, offset, length, arrayClave, (short)((longitudClave-length) + ((longitudClave + resto)*4))))>longitudClave)){
					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
            
				//dejamos todo a cero
				InternalNativoJavaCard.arrayFill(arrayClave,(short)((longitudClave + resto)*4),(short)(longitudClave-res),(byte)0, false);
				//Securizamos el array
				InternalNativoJavaCard.securingArray(arrayClave, (short)((longitudClave + resto)*4), (short)longitudClave, Cipher.MODE_ENCRYPT);
			} catch(CryptoException e){
         		CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
         	}
		}
	
		//Comprobamos el resultado
		if(InternalNativoJavaCard.claveInicializada(initArray,(byte)4)){
			initialized = true;
		}
//EMV
//#if $ant:EMV == true
		if(InternalNativoJavaCard.claveInicializada(discoverArray,(byte)4)){
			InternalNativoJavaCard.discoverPublicRSACRTExponent(arrayClave,modulo,expPublico,longitudClave);
			InternalNativoJavaCard.arrayFill(discoverArray,(short)0,(short)5,(byte)0, false);
		}
//#endif
	}
	

	/*****************************************************************************************************************/
	/* Metodo           : getP                                                                                       */
   	/* Descripcion      : Devuelve P de la clave privada RSACRT                                                      */
   	/* Parametros       : Buffer donde poner los datos, offset                                                       */
   	/* Retorno          : Numero de bytes de P                                                                       */
   	/*****************************************************************************************************************/
   	public short getP(byte[] buffer, short offset){
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte)0);
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);

		if(initArray[0] == (byte)0){

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		//Securizamos el array
		InternalNativoJavaCard.arrayCopy(arrayClave, (short)0, aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
		InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
		InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);

		return((short)longitudClave);
   	}


	/*****************************************************************************************************************/
   	/* Metodo           : getQ                                                                                       */
   	/* Descripcion      : Devuelve Q de la clave privada RSACRT                                                      */
   	/* Parametros       : Buffer donde poner los datos, offset                                                       */
   	/* Retorno          : Numero de bytes de Q                                                                       */
   	/*****************************************************************************************************************/
   	public short getQ(byte[] buffer, short offset){
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte)0);
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
   		
		if(initArray[1] == (byte)0){

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}

		//Securizamos el array
		InternalNativoJavaCard.arrayCopy(arrayClave, (short)(longitudClave+resto), aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
		InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
		InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);

		return((short)longitudClave);
   	}
   

	/*****************************************************************************************************************/
   	/* Metodo           : getPQ                                                                                      */
   	/* Descripcion      : Devuelve PQ de la clave privada RSACRT                                                     */
   	/* Parametros       : Buffer donde poner los datos, offset                                                       */
   	/* Retorno          : Numero de bytes de PQ                                                                      */
   	/*****************************************************************************************************************/
   	public short getPQ(byte[] buffer, short offset){
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte)0);
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
   	
		if(initArray[2] == (byte)0){

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}

		//Securizamos el array
		InternalNativoJavaCard.arrayCopy(arrayClave, (short)((longitudClave+resto)*2), aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
		InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
		InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);

		return((short)longitudClave);
	}

   
   	/*****************************************************************************************************************/
   	/* Metodo           : getDP1                                                                                     */
   	/* Descripcion      : Devuelve  DP1 de la clave privada RSACRT                                                   */
   	/* Parametros       : Buffer donde poner los datos, offset                                                       */
   	/* Retorno          : Numero de bytes de DP1                                                                     */
   	/*****************************************************************************************************************/
   	public short getDP1(byte[] buffer, short offset){
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte)0);
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);

		if(initArray[3] == (byte)0){

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}

		//Securizamos el array
		InternalNativoJavaCard.arrayCopy(arrayClave, (short)((longitudClave+resto)*3), aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
		InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
		InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);

		return((short)longitudClave);
	}

   	/*****************************************************************************************************************/
   	/* Metodo           : getDQ1                                                                                     */
   	/* Descripcion      : Devuelve DQ1 de la clave privada RSACRT                                                    */
   	/* Parametros       : Buffer donde poner los datos, offset                                                       */
   	/* Retorno          : Numero de bytes de DQ1                                                                     */
   	/*****************************************************************************************************************/
   	public short getDQ1(byte[] buffer, short offset){
		
		byte[] aux = InternalNativoJavaCard.getJCREObjects((byte)0);
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
   		
		if(initArray[4] == (byte)0){

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);	
		}

		//Securizamos el array
		InternalNativoJavaCard.arrayCopy(arrayClave, (short)((longitudClave+resto)*4), aux, (short)0, (short)(longitudClave+resto),(byte)0x01);
		InternalNativoJavaCard.securingArray(aux, (short)0, (short)(longitudClave+resto), Cipher.MODE_DECRYPT);
		InternalNativoJavaCard.arrayCopy(aux, (short)0, buffer, offset, (short)longitudClave,(byte)0x01);
		InternalNativoJavaCard.arrayFill(aux, (short)0, (short)(longitudClave + resto), (byte)0, false);

		return((short)longitudClave);
	}
}
