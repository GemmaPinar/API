package javacard.security;

import mmar.nativojc.*;
import javacard.framework.*;
import javacardx.crypto.Cipher;

/*********************************************************************************************************************/
/* Descripcion : Esta clase implementa la clase abstracta Signature cuando no se requiere que este objeto sea        */
/*               compartido.                                                                                         */
/*********************************************************************************************************************/
class NormalSignatureHMAC extends Signature {

    //Constante para verificar CryptoException ILLEGAL_VALUE
    protected static final short  ERROR = (short)0x8800;

    //Constante para devolver las excepciones
    protected static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    protected static final byte SECURITY_EXCEPTION = (byte)0x06;

    //Constantes para bufferDatos
    protected static final short  offsetUpdate = 0;
    protected static final short  offsetLongParcial = 1;
    protected static final short  offsetResParcial = 2;

    /** Para almacenar que algoritmo se requiere */
    protected byte algoritmo;
    /** Referencia al objeto tipo clave que se va a usar para certificar */
    //protected Key clave;
    protected Object[] claveSignature;

    /** Almacenara update(1) + longParcial (1) + resParcial **/
    protected byte[] bufferDatos;

    /** Para saber si el objeto signature esta inicializado.
    1 inicializado + 1 modo + 2 longitudFirma + 1 tipoCifrado*/
    protected byte[] datosInit;

    // Para saber cual es la longitud de la firma para el modo Verify
    protected short longitudFirma;

// Version 3.0.5
//#if $ant:JC_305 == true	
	/** Para almacenar que algoritmo tipo cipher se requiere */
    protected byte cipherAlgorithm;

	/** Para almacenar que padding se requiere */
    protected byte paddingAlgorithm;
	
	/** Para almacenar que messagedigest se requiere */
	protected byte messageDigestAlgorithm;
//#endif	

    /*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Parametros    :                                                                                               */
    /*  algorithm    : Tipo de algoritmo que se usara.                                                               */
    /*****************************************************************************************************************/
// Version 3.0.5
//#if $ant:JC_305 == true	
    NormalSignatureHMAC(byte algorithm, byte messAlg, short size, short length){
//#else
    NormalSignatureHMAC(byte algorithm, short size, short length){
//#endif
		bufferDatos = JCSystem.makeTransientByteArray(size, JCSystem.CLEAR_ON_RESET);
//EMV_RAM
//#if $ant:EMV_RAM == true
        if(InternalNativoJavaCard.instalandoVMPA() == true){
            datosInit = JCSystem.makeTransientByteArray((short)5,JCSystem.CLEAR_ON_RESET);
            claveSignature = JCSystem.makeTransientObjectArray((short)1, JCSystem.CLEAR_ON_RESET);
        }
        else{
//#endif
            datosInit = new byte[5];
            claveSignature = new Object[1];
//EMV_RAM
//#if $ant:EMV_RAM == true
        }
//#endif
        algoritmo = algorithm;
// Version 3.0.5
//#if $ant:JC_305 == true	
		cipherAlgorithm = Signature.SIG_CIPHER_HMAC;
		paddingAlgorithm = Cipher.PAD_NULL;
		messageDigestAlgorithm = messAlg;
//#endif
		longitudFirma = length;
    }


    /*****************************************************************************************************************/
    /* Metodo           : getAlgorithm.                                                                              */
    /* Descripcion      : Obtiene el algoritmo Signature.                                                            */
    /* Parametros       : Ninguno.                                                                                   */
    /* Retorna          : codigo del algoritmo.                                                                      */
    /*****************************************************************************************************************/
    public byte getAlgorithm(){

        return(algoritmo);
    }


    /*****************************************************************************************************************/
    /* Metodo           : getLength.                                                                                 */
    /* Descripcion      : Devuelve la longitud de los datos firmados.                                                */
    /* Parametros       : Ninguno.                                                                                   */
    /* Retorna          : longitud en bytes de los datos firmados.                                                   */
    /*****************************************************************************************************************/
    public short getLength(){

        Key clave = (Key)claveSignature[(short)0];
        //short longitudFirma = Util.makeShort(datosInit[(short)2], datosInit[(short)3]);

        //Miramos si el objeto Signature esta inicializado
        //if(!inicializado[(short)0]){
        if(datosInit[0]==0){

            CryptoException.throwIt(CryptoException.INVALID_INIT);
        }

        //Miramos si la clave esta inicializada
        if(!(clave.isInitialized())){

            CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
        }

        return(longitudFirma);
    }

    	/*****************************************************************************************************************/
	/* Metodo           : init.                                                                                      */
	/* Descripcion      : Inicializa el objeto <code>Signature</code> con la clave <code>Key</code>. Este metodo     */
	/*                    debe ser usado para los algoritmos que no necesitan parametros de inicializacion           */
	/*                    o usan valores por defecto.                                                                */
	/*                    Nota:<ul>                                                                                  */
	/*                         <li>DES y triple DES usaran como semilla inicial 0 si este metodo es usado</ul>       */
	/* Parametros       :                                                                                            */
	/*  theKey          : objeto Key para firmar o verificar.                                                        */
	/*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
	/*****************************************************************************************************************/
	public void init(Key theKey, byte theMode) throws CryptoException{

            //Rellenamos la semilla a ceros para evitar que este previamente inicializada
            //InternalNativoJavaCard.arrayFill(semilla,(short)0,(short)(semilla.length / 2),(byte)0, false);

            // Almacenamos el modo y la clave e inicializamos la semilla
            //modo = theMode;
            datosInit[1]=theMode;
            //clave = theKey;
            claveSignature[0]= theKey;

            //Miramos si la clave esta inicializada
            //if(!(theKey.isInitialized())){
			if (theKey.isInitialized() == false) {

                CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
            }

            //Al algoritmo se le suma 0x30 porque los nativos valen tanto para cipher como signature
            //y si se pasa el algoritmo directamente el nativo no sabria distinguir
            short resul=InternalNativoJavaCard.initHMAC((byte)(theMode+2),(byte)(algoritmo+(byte)0x30),(short)theKey.getSize(),theKey.getType(),theKey.isInitialized(),bufferDatos);

            //Comprobamos si nos devuelve alguna excepcion
            if(resul==ERROR){

                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }

            //Guardamos el tipo de cifrado para pasarselo al metodo update
            //tipoCifrado=(byte)resul;
            datosInit[4]=(byte)resul;
/*
            //Inicializamos bufferDatos
            InternalNativoJavaCard.arrayFill(bufferDatos,(short)0,(short)bufferDatos.length ,(byte)0, false);
*/
/*            //Inicializamos el objeto Signature
            longParcial[0] = (byte)0;

            InternalNativoJavaCard.arrayFill(resParcial,(short)0,(short)resParcial.length ,(byte)0, false);

            //Esta variable la ponemos a false
            //para indicar que todavia no se ha ejecutado ningun update
            update[0] = false;
*/
            //inicializado[(short)0] = true;
            datosInit[0] = 1;
	}


	/*****************************************************************************************************************/
	/* Metodo           : init.                                                                                      */
	/* Descripcion      : Inicializa el objeto <code>Signature</code> con la clave <code>Key</code> y los            */
	/*                    parametros especificos.                                                                    */
	/*                    Nota:<ul>                                                                                  */
	/*                         <li>DES y triple DES esperan un array de bytes de longitud 8 como semilla             */
	/*                         inicial en <code>bArray</code>.                                                       */
	/*                         <li>RSA y DSA lanzaran <code>CryptoException.ILLEGALVALUE.</ul>                       */
	/* Parametros       :                                                                                            */
	/*  theKey          : objeto Key para firmar o verificar.                                                        */
	/*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
	/*  bArray          : byte array que contiene la informacion de inicializacion del algoritmo especificado.       */
	/*  bOff            : offset dentro de bArray donde comienza la informacion.                                     */
	/*  bLen            : longitud en bytes de los datos del algorimo especificado.                                  */
	/*****************************************************************************************************************/
	public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException{

            //HMAC algorithms throw CryptoException.ILLEGAL_VALUE
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
	}

	/*****************************************************************************************************************/
	/* Metodo           : sign.                                                                                      */
	/* Descripcion      : Genera la firma de todos o los ultimos datos de entrada.                                   */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuffer a partir del cual estan los datos a firmar.                      */
	/*  inLength        : bytes a firmar.                                                                            */
	/*  sigBuff         : buffer de salida para guardar los datos firmados.                                          */
	/*  sigOffset       : offset dentro de sigBuffer a partir del cual estan los datos firmados.                     */
	/* Retorna          : Numero de bytes de salida cifrada en sigBuff.                                              */
	/*****************************************************************************************************************/
	public short sign(byte[] inBuff,  short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException{

            Key clave = (Key)claveSignature[0];
            //short longitudFirma = Util.makeShort(datosInit[(short)2], datosInit[(short)3]);
            
            //if(modo != MODE_SIGN || !inicializado[(short)0]){
            if(datosInit[1] != MODE_SIGN || (datosInit[0]==0)){
                CryptoException.throwIt(CryptoException.INVALID_INIT);
            }

            //Obtenemos las claves
            //((HMACKey)clave).getKey(InternalNativoJavaCard.getJCREObjects((byte)0),(short)0);

            //Al algoritmo se le suma 16 porque los nativos valen tanto para cipher como signature
            //y si se pasa el algoritmo directamente el nativo no sabria distinguir
//            short res = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,sigBuff,sigOffset,(short)0,
//                    tipoCifrado,bufferDatos,(byte)(modo+2),true,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,clave.getSize(),clave);
            short resul = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,sigBuff,sigOffset,(short)0,
                    datosInit[4],bufferDatos,(byte)(datosInit[1]+2),true,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,(short)(clave.getSize()/8),clave);
			
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
			short invResul = InternalNativoJavaCard.getInvResult();

//            if (resul<(short)0x0000)
//            {
//                chequeaResultado(resul);
//            }
			chequeaResultado(resul, invResul);
/*
            InternalNativoJavaCard.arrayCopy(bufferDatos,offsetResParcial,sigBuff,sigOffset,longitudFirma,(byte)0x01);

            //Rellenamos la semilla a ceros para evitar que este previamente inicializada
            //InternalNativoJavaCard.arrayFill(semilla,(short)0,(short)(semilla.length / 2),(byte)0, false);
            bufferDatos[offsetLongParcial] = (byte)0;

            bufferDatos[offsetUpdate] = (byte)0;
*/
            //Devolvemos la longitud de la firma
            return(longitudFirma);
	}



	/*****************************************************************************************************************/
	/* Metodo           : verify.                                                                                    */
	/* Descripcion      : Verifica la firma de todos o los ultimos datos de entrada contra la firma pasada en el     */
	/*                    buffer sigBuff.                                                                            */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuffer a partir del cual estan los datos a firmar.                      */
	/*  inLength        : bytes a firmar.                                                                            */
	/*  sigBuff         : buffer de salida para guardar los datos firmados.                                          */
	/*  sigOffset       : offset dentro de sigBuffer a partir del cual estan los datos firmados.                     */
	/*  sigLength       : bytes de datos firmados.                                                                   */
	/* Retorna          : TRUE si la firma se verifica, FALSE de otra forma.                                         */
	/*****************************************************************************************************************/
	public boolean verify(byte[] inBuff,short inOffset,short inLength, byte[] sigBuff, short sigOffset, short sigLength){

            Key clave = (Key)claveSignature[0];
            //short longitudFirma = Util.makeShort(datosInit[(short)2], datosInit[(short)3]);
            
            //if(modo != MODE_VERIFY || !inicializado[(short)0]){
            if(datosInit[1] != MODE_VERIFY || (datosInit[0]==0)){
                CryptoException.throwIt(CryptoException.INVALID_INIT);
            }
/*
            //napa para controlar las excepciones sobre el buffer sigBuff
            //Util.arrayCompare(sigBuff, sigOffset, sigBuff, sigOffset, sigLength);
            InternalNativoJavaCard.verificaArray( sigBuff, sigOffset, sigLength);

            InternalNativoJavaCard.verificaArray( inBuff, inOffset, inLength);

            //El valor correcto de sigLength depende del algoritmo que se esta utilizando, no es un valor fijo
            if(longitudFirma != sigLength) return(false);
*/
            //Obtenemos las claves
            //((HMACKey)clave).getKey(InternalNativoJavaCard.getJCREObjects((byte)0),(short)0);

            //Al algoritmo se le suma 16 porque los nativos valen tanto para cipher como signature
            //y si se pasa el algoritmo directamente el nativo no sabria distinguir
//            short res = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,sigBuff,sigOffset,sigLength,
//                    tipoCifrado,bufferDatos,(byte)(modo+2),true,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,clave.getSize(),clave);
            short resul = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,sigBuff,sigOffset,sigLength,
                    datosInit[4],bufferDatos,(byte)(datosInit[1]+2),true,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,(short)(clave.getSize()/8),clave);
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
			short invResul = InternalNativoJavaCard.getInvResult();

//            if (resul<(short)0x0000)
//            {
//                chequeaResultado(resul);
//            }
			chequeaResultado(resul, invResul);

            //Comprobamos el resultado
            if(resul == 1){
                return(true);
            }
            else
            {
                return(false);
            }
/*
            //Rellenamos la semilla a ceros para evitar que este previamente inicializada
            //InternalNativoJavaCard.arrayFill(semilla,(short)0,(short)(semilla.length / 2),(byte)0, false);
            bufferDatos[offsetLongParcial] = (byte)0;

            bufferDatos[offsetUpdate] = (byte)0;

            //Devolvemos resultado
            return(res);*/
	}


	/*****************************************************************************************************************/
	/* Metodo           : update.                                                                                    */
	/* Descripcion      : Acumula la firma de los datos de entrada.                                                  */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuffer a partir del cual estan los datos.                               */
	/*  inLength        : bytes a firmar.                                                                            */
	/*****************************************************************************************************************/
	public void update(byte[] inBuff,  short inOffset, short inLength) throws CryptoException{

            Key clave = (Key)claveSignature[0];
            //short longitudFirma = Util.makeShort(datosInit[(short)2], datosInit[(short)3]);
            /*
            if ((inLength!=(short)0x0000) && (!update[0])){
                // Copia atomica
		//InternalNativoJavaCard.arrayCopy(semilla,(short)0,resParcial,(short)0,(short)semilla.length,(byte)0x01);
            }
*/
            //Miramos si el objeto Signature esta inicializado
            //if(!inicializado[(short)0]){
            if(datosInit[0]==0){

                CryptoException.throwIt(CryptoException.INVALID_INIT);
            }

            //Obtenemos las claves
            //((HMACKey)clave).getKey(InternalNativoJavaCard.getJCREObjects((byte)0),(short)0);

            //Al algoritmo se le suma 16 porque los nativos valen tanto para cipher como signature
            //y si se pasa el algoritmo directamente el nativo no sabria distinguir
//            short res = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,null,(short)0,(short)0,
//                    tipoCifrado,bufferDatos,(byte)(modo+2),false,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,clave.getSize(),clave);
            short resul = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,null,(short)0,(short)0,
                    datosInit[4],bufferDatos,(byte)(datosInit[1]+2),false,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma,(short)(clave.getSize()/8),clave);
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
			short invResul = InternalNativoJavaCard.getInvResult();

//            if (resul<(short)0x0000)
//            {
//                chequeaResultado(resul);
//            }
			chequeaResultado(resul, invResul);
/*
            //Si estamos aqui signifina que hemos realizado un update correcto
            if ((inLength!=(short)0x0000) && (bufferDatos[offsetUpdate]==0)){

                bufferDatos[offsetUpdate] = (byte)1;
            }
*/
        }



	/*****************************************************************************************************************/
	/* Metodos privados de la clase                                                                                  */
	/*****************************************************************************************************************/

        /**********************************************************************************************/
        /* Metodo      : chequeaResultado	                    				      */
        /* Descripcion : Chequea el resultado de entrada					      */
        /* Parametros:                                                                                */
        /*      res -  Valor de entrada a chequear                                                    */
        /* Salida: Lanza excepcion si la hay, si no devuelve el valor de entrada                      */
        /**********************************************************************************************/
		//BRs: V.PERT.ResultErrorSkip
		//BRs: V.PERT.ResultCheckSingleMSBFlip
		//private void chequeaResultado(short resul) {
		private void chequeaResultado(short resul, short invResul) {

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
					
				//BRs: V.PERT.ResultErrorSkip
				//BRs: V.PERT.ResultCheckSingleMSBFlip
				default:
					if(((resul & invResul) != 0) || ((resul | invResul) != (short)0xFFFF))
					{
						throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
					}
            }

        }
// Version 3.0.5
//#if $ant:JC_305 == true
	@Override
	public void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset, short initialDigestLength, byte[] digestedMsgLenBuf, 
								short digestedMsgLenOffset, short digestedMsgLenLength) throws CryptoException {
		//This method throws an exception if the underlying signature algorithm does not compute a distinct message digest value prior to... 
		//...applying cryptographic primitives. These algorithms throw exception - DES, triple DES, AES, HMAC and KOREAN SEED.
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return;
	}

	@Override
	public byte getMessageDigestAlgorithm() {
		return messageDigestAlgorithm;
	}

	@Override
	public byte getCipherAlgorithm() {
		return cipherAlgorithm;
	}

	@Override
	public byte getPaddingAlgorithm() {
		return paddingAlgorithm;
	}

	@Override
	public short signPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return (short) 0;
	}

	@Override
	public boolean verifyPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return false;
	}

	/*****************************************************************************************************************/
	/* Metodo           : updateInterno.                                                                             */
	/* Descripcion      :                                                                                            */
	/* Parametros       :                                                                                            */
	/*  inBuff          :                                                                                            */
	/*  inOffset        :                                                                                            */
	/*  inLength        :                                                                                            */
	/*  outBuffer       :                                                                                            */
	/*  outOffset       :                                                                                            */
	/*  sigLength       :                                                                                            */
	/*  esUltimo        :                                                                                            */
	/*****************************************************************************************************************/
/*	private void updateInterno(byte[] inBuff, short inOffset, short inLength, byte[] outBuffer, short outOffset, boolean esUltimo){

            short res;

//            if(update[0] == false){
                // Copia atomica
		//InternalNativoJavaCard.arrayCopy(semilla,(short)0,resParcial,(short)0,(short)semilla.length,(byte)0x01);
//            }


            //Obtenemos las claves
            ((HMACKey)clave).getKey(InternalNativoJavaCard.getJCREObjects((byte)0),(short)0);

            //Al algoritmo se le suma 16 porque los nativos valen tanto para cipher como signature
            //y si se pasa el algoritmo directamente el nativo no sabria distinguir
            res = InternalNativoJavaCard.gestionSignatureHMAC(inBuff,inOffset,inLength,outBuffer,outOffset,tipoCifrado,bufferDatos,
                            (byte)(modo+2),esUltimo,clave.isInitialized(),(byte)(algoritmo+(byte)0x30),longitudFirma);

            if (res<(short)0x0000)
            {
                chequeaResultado(res);
            }
        }*/
//#endif
}