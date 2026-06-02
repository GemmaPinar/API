/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacardx.crypto;

import javacard.security.*;
import mmar.nativojc.*;
import javacard.framework.*;



class NormalCipherAEAD extends AEADCipher {
	
	//Constante para devolver las excepciones
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    private static final byte SECURITY_EXCEPTION = (byte)0x06;
	
	//Mascaras para el byte encryptState (0xA5 encrypt realizado / 0x5A decrypt realizado)
	private static final byte ENCRYPT_DONE = (byte) 0xA5;
	private static final byte DECRYPT_DONE = (byte) 0x5A;
	
	//Constantes del modo en el doFinal
	private static final byte MODE_DECRYPT = 0x01;
	private static final byte MODE_ENCRYPT = 0x02;
	private static final byte MODE_DECRYPT_ONLY	= 0x05;
	
	/** Para almacenar que algoritmo se requiere */
    protected byte algoritmo;

    //para almacenar la longitud en bytes de la firma
    protected short longitudFirma;

	/** Para almacenar que algoritmo tipo cipher se requiere */
    protected byte cipherAlgorithm;

	/** Para almacenar que padding se requiere */
    protected byte paddingAlgorithm;

	/** Almacenara update + longParcial + semilla + resParcial (1+1+16+32) **/
	/** resParcial: ICBActual + datosSobrantesUpdate (16 + 16) **/
    protected byte[] bufferDatos;

    /** Para saber si el objeto cipher esta inicializado + clave + modo + tipoCifrado*/
    protected byte[] datosInit;
	
	/** Para almacenaer los Additional Authenticated Data y el tag **/
	protected byte[] datosAAD;
	protected byte[] tag;
	
	/** Mascara de estado **/
	protected byte encryptState;
	
	/** Para almacenar la longitud de los Additional Authenticated Data **/
	protected short datosAADLen;
	
	
	/*****************************************************************************************************************/
	/* Metodo        : Constructor                                                                                   */
	/* Parametros    :                                                                                               */
	/*  algorithm    : tipo de algoritmo que se usara.                                                               */
	/*****************************************************************************************************************/
	NormalCipherAEAD(byte algorithm, byte ciphAlg, byte padAlg){
		//Se recomienda que el IV se restrinja a 16 bytes para interoperabilidad 
		//La longitud del tag admitida por nuestra implementacion puede ser 128 120 112 104 96 o 64 y 32 (bits)...
		//... 16 15 14 13 12 o 8 y 4 (bytes)
		//La longitud de los datos AAD la vamos a limitar a 512 bytes por ser el maximo en strongbox
		
		datosInit = new byte[5];

		bufferDatos = JCSystem.makeTransientByteArray((short)(1+1+16+32),JCSystem.CLEAR_ON_RESET);

		algoritmo = algorithm;
		longitudFirma = 16;
		cipherAlgorithm = ciphAlg;
		paddingAlgorithm = padAlg;
		
		datosAAD = new byte[512]; 
		tag = new byte[16];
		
		encryptState = 0;
		
		datosAADLen = 0;
	}

	/*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto <code>Cipher</code> con la clave <code>Key</code>. Este metodo	     */
    /*                    debe ser usado para los algoritmos que no necesitan parametros de inicializacion           */
    /*                    o usan valores por defecto.                                                                */
    /* Parametros       :                                                                                            */
    /*  theKey          : clave a usar para cifrar o descifrar.                                                      */
    /*  theMode         : modo <code>MODE_DECRYPT</code o <code>MODE_ENCRYPT</code>>.                                */
    /*****************************************************************************************************************/
	public void init(Key theKey, byte theMode) throws CryptoException {
		short resul = InternalNativoJavaCard.initCipherAES((byte)2);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
		
		//Comprobamos si nos devuelve alguna excepcion
//		if (resul<(short)0x0000){
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);
		
		//Limpiamos el flag de estado
		encryptState = 0;
	}

	/*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto Cipher con la clave indicada en el parametro y los parametros         */
    /*                    especificados.                                                                             */
    /* Parametros       :                                                                                            */
    /*  theKey          : objeto Key para firmar o verificar.                                                        */
    /*  theMode         : modo, MODE_DECRYPT o MODE_ENCRYPT.                                                         */
    /*  bArray          : byte array que contiene la informacion de inicializacion del algoritmo especificado.       */
    /*  bOff            : offset dentro de bArray donde comienza la informacion.                                     */
    /*  bLen            : longitud en bytes de los datos del algorimo especificado.                                  */
    /*****************************************************************************************************************/
	public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException {
		short resul = InternalNativoJavaCard.initCipherAES((byte)5);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
		
		//Comprobamos si nos devuelve alguna excepcion
//		if (resul<(short)0x0000){
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);
		
		//Limpiamos el flag de estado
		encryptState = 0;
	}

	/****************************************************************************************************************/
    /* Metodo           : init.                                                                                     */
    /* Descripcion      : Inicializa el objeto Cipher con la clave indicada en el parametro y los parametros        */
    /*                    especificados.                                                                            */
    /* Parametros       :                                                                                           */
    /*  theKey          : objeto Key para firmar o verificar.                                                       */
    /*  theMode         : modo, MODE_DECRYPT o MODE_ENCRYPT.                                                        */
    /*  nonceBuf        : byte array que contiene la semilla.														*/
    /*  nonceOff        : offset dentro de nonceBuf donde comienza la informacion.									*/
    /*  nonceLen        : longitud en bytes de la semilla.															*/
	/*  adataLen        : longitud del additional Associated data.													*/
    /*  messageLen      : longitud del mensaje de entrada.															*/
    /*  tagSize         : longitud del authentication tag.															*/
    /****************************************************************************************************************/
	public void init(Key theKey, byte theMode, byte[] nonceBuf, short nonceOff, short nonceLen, short adataLen, short messageLen, short tagSize) throws CryptoException {
		short resul = InternalNativoJavaCard.initCipherAES((byte)8);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
		
		//Comprobamos si nos devuelve alguna excepcion
//		if (resul<(short)0x0000){
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);
		
		//Limpiamos el flag de estado
		encryptState = 0;
	}

	/****************************************************************************************************************/
    /* Metodo           : updateAAD.																				*/
    /* Descripcion      : Actualiza los Additional Associated Data que seran verificados mediante el tag.			*/
    /* Parametros       :																							*/
    /*  aadBuf          : byte array que contiene los datos AAD.													*/
    /*  aadOff          : offset dentro de aadBuf donde comienza la informacion.									*/
    /*  aadLen          : longitud de los datos AAD.																*/
    /****************************************************************************************************************/
	public void updateAAD(byte[] aadBuf, short aadOff, short aadLen) throws CryptoException {
		//ILLEGAL_USE if updating the AAD value is conflicting with the state of this cipher (Not initialized)
		if (datosInit[0] != 1) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0x8800);
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		}
		
		InternalNativoJavaCard.arrayCopy(aadBuf, (short)aadOff, datosAAD, (short)datosAADLen, (short)aadLen,(byte)0x01);
		
		datosAADLen += (short)aadLen;
	}

	/*****************************************************************************************************************/
    /* Metodo           : update.                                                                                    */
    /* Descripcion      : Acumula el cifrado o el descifrado de los datos de entrada.                                */
    /* Parametros       :                                                                                            */
    /*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
    /*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
    /*  inLength        : bytes a firmar.                                                                            */
    /*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
    /*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
    /* Retorna          : numero de bytes de salida en outBuff.                                                      */
    /*****************************************************************************************************************/
	public short update(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException {
		
		//ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION
		//if ((outOffset < (short)0) || ((outOffset >= (outBuff.length & (short)0x00FF))) || (((short)((inBuff.length & (short)0x00FF) - inOffset) < inLength))) {
		if ((outOffset < (short)0) || (outOffset >= outBuff.length) || ((short)(inBuff.length - inOffset) < inLength) || (inLength < (short)0)) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0x9900);
			throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
		}
		
		short res = InternalNativoJavaCard.gestionCipherDES_AES(false);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();
		
//		if(res<(short)0x0000){
//			chequeaResultado(res);
//		}
		chequeaResultado(res, invRes);

		return (res);
	}

	/*****************************************************************************************************************/
	/* Metodo           : doFinal.                                                                                   */
	/* Descripcion      : Genera el cifrado o el descifrado de todos o los ultimos datos de entrada.                 */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
	/*  inLength        : bytes a firmar.                                                                            */
	/*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
	/*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
	/* Retorna          : numero de bytes de salida en outBuff.                                                      */
	/*****************************************************************************************************************/
	public short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException {
		
		//ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION
		//if ((outOffset < (short)0) || ((outOffset >= (outBuff.length & (short)0x00FF))) || (((short)((inBuff.length & (short)0x00FF) - inOffset) < inLength))) {
		//if ((outOffset < (short)0) || ((outOffset >= (outBuff.length & (short)0xFFFF))) || (((short)((inBuff.length & (short)0xFFFF) - inOffset) < inLength))) {
		if ((outOffset < (short)0) || (outOffset >= outBuff.length) || ((short)(inBuff.length - inOffset) < inLength) || (inLength < (short)0)) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0x9900);
			throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
		}
		
		short res = InternalNativoJavaCard.gestionCipherDES_AES(true);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();
		
//		if(res<(short)0x0000){
//			chequeaResultado(res);
//		}
		chequeaResultado(res, invRes);
		
		//Damos valor al encryptState para poder llamar a las funciones de verificacion de tag despues
		if(datosInit[3] == MODE_ENCRYPT) {
			encryptState = ENCRYPT_DONE;
		} else if ((datosInit[3] == MODE_DECRYPT) || (datosInit[3] == MODE_DECRYPT_ONLY)) {
			encryptState = DECRYPT_DONE;
		}
		
		//El valor de la semilla debe resetearse a 0
		InternalNativoJavaCard.arrayFill(bufferDatos, (short)2, (short)0x10, (byte)0, true);
		
		//Los AAData deben resetearse tambien a 00s
		InternalNativoJavaCard.arrayFill(datosAAD, (short)0, (short)512, (byte)0, true);
		datosAADLen = 0;

		return(res);
	}

	/****************************************************************************************************************/
    /* Metodo           : retrieveTag.																				*/
    /* Descripcion      : Copia el tag en el buffer y devuelve el numero de bytes.									*/
    /* Parametros       :                                                                                           */
    /*  tagBuf          : byte array que va a contener el tag.														*/
    /*  tagOff			: offset al tag dentro del buffer.															*/
    /*  tagLen          : longitud del tag.																			*/
	/* Retorna			: longitud del tag coincidente con tagLen.													*/
	/****************************************************************************************************************/
	public short retrieveTag(byte[] tagBuf, short tagOff, short tagLen) throws CryptoException {
		
		//Si no se ha llamado al doFinal devolvemos ILLEGAL_USE
		if (encryptState != ENCRYPT_DONE) {
			//BRs: V.PERT.ResultErrorSkip 
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0x8800);
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		}
		//Si la longitud no esta soportada devolvemos ILLEGAL_VALUE
		if ((tagLen > (short)0x10) || (tagLen == 0)) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0xD000);
			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}
		if(tagBuf == null) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0xC000);
			throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
		}
		
		InternalNativoJavaCard.arrayCopy(tag, (short)0, tagBuf, (short)tagOff, (short)tagLen,(byte)0x01);
		
		return ((short)tagLen);
	}

	/****************************************************************************************************************/
    /* Metodo           : verifyTag.																				*/
    /* Descripcion      : Verifica el tag que se pasa como parametro con el almacenado en la estructura				*/
    /* Parametros       :																							*/
    /*  receivedTagBuf	: buffer array que contiene el tag															*/
    /*  receivedTagOff	: offet al tag dentro del buffer															*/
    /*  receivedTagLen	: longitud del tag																			*/
    /*  requiredTagLen	: longitud requerida del tag																*/
    /* Retorna			: TRUE en caso de que coincidan y FALSE en caso contrario									*/
    /****************************************************************************************************************/
	public boolean verifyTag(byte[] receivedTagBuf, short receivedTagOff, short receivedTagLen, short requiredTagLen) throws CryptoException {
		
		//Si no se ha llamado al doFinal devolvemos ILLEGAL_USE
		if (encryptState != DECRYPT_DONE) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0x8800);
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		}
		//Si la longitud no esta soportada devolvemos ILLEGAL_VALUE
		if ((requiredTagLen > (short)0x10) || (receivedTagLen != requiredTagLen) || (requiredTagLen == 0)) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0xD000);
			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}
		if(receivedTagBuf == null) {
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip
			//chequeaResultado((short)0xC000);
			throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
		}
		
		if (InternalNativoJavaCard.arrayCompare(receivedTagBuf, receivedTagOff, tag, (short)0, requiredTagLen) == 0) {
			return true;
		}
		return false;
	}

	public byte getAlgorithm() {
		return(algoritmo);
	}

	public byte getCipherAlgorithm() {
		return(cipherAlgorithm);
	}

	public byte getPaddingAlgorithm() {
		return (paddingAlgorithm);
	}
	
	/**********************************************************************************************/
	/* Metodo      : chequeaResultado													          */
	/* Descripcion : Chequea el resultado de entrada									          */
	/* Parametros:                                                                                */
	/*      res -  Valor de entrada a chequear                                                    */
	/* Salida: Lanza excepcion si la hay, si no devuelve el valor de entrada                      */
	/**********************************************************************************************/
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
	//private void chequeaResultado (short res){
	private void chequeaResultado (short res, short invRes){

		switch(res){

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
                if(((res & invRes) != 0) || ((res | invRes) != (short)0xFFFF))
                {
                    throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
                }
		}
	}
	
}
