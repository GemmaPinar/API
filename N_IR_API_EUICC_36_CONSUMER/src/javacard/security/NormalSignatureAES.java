package javacard.security;

import mmar.nativojc.*;
import javacard.framework.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase implementa la clase abstracta Signature cuando no se requiere que este objeto sea        */
/*               compartido.                                                                                         */
/*********************************************************************************************************************/
class NormalSignatureAES extends Signature {

	//Constante para devolver las excepciones
	protected static final byte NULL_POINTER_EXCEPTION = (byte) 0x05;
	protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    protected static final byte SECURITY_EXCEPTION = (byte)0x06;

	/*
	 *      estructura bufferDatos:
	 *      update(1 byte)          0
	 *      longParcial(1 byte)     1
	 *      semilla(16 bytes)       2
	 *      resParcial(32 bytes)   18
	 *
	 *      Total= 50 bytes
	 *
	 */
	protected byte[] bufferDatos;

	/**
	 * Para saber si el objeto Signature esta inicializado
	 */
	protected byte[] datosInit;

	/**
	 * Para almacenar que algoritmo se requiere
	 */
	protected byte algoritmo;

	// Para saber cual es la longitud de la firma para el modo Verify
	protected short longitudFirma;

// Version 3.0.5
//#if $ant:JC_305 == true	
	/**
	 * Para almacenar que algoritmo tipo cipher se requiere
	 */
	protected byte cipherAlgorithm;

	/**
	 * Para almacenar que padding se requiere
	 */
	protected byte paddingAlgorithm;
	
	/**
	 * Para almacenar que messagedigest se requiere
	 */
	protected byte messageDigestAlgorithm;
//#endif

	/*****************************************************************************************************************/
	/* Metodo        : Constructor                                                                                   */
	/* Parametros    :                                                                                               */
	/*  algorithm    : Tipo de algoritmo que se usara.                                                               */
	/*****************************************************************************************************************/
// Version 3.0.5
//#if $ant:JC_305 == true	
	NormalSignatureAES(byte algorithm, byte ciphAlg, byte padAlg) {
//#else
	NormalSignatureAES(byte algorithm ) {		
//#endif
		bufferDatos = JCSystem.makeTransientByteArray((short) 50, JCSystem.CLEAR_ON_RESET);
//EMV_RAM
//#if $ant:EMV_RAM == true
		if (InternalNativoJavaCard.instalandoVMPA() == true) {
			datosInit = JCSystem.makeTransientByteArray((short) 5, JCSystem.CLEAR_ON_RESET);
		} else {
//#endif
			datosInit = new byte[5];
//EMV_RAM
//#if $ant:EMV_RAM == true
		}
//#endif
		algoritmo = algorithm;
// Version 3.0.5
//#if $ant:JC_305 == true
		cipherAlgorithm = ciphAlg;
		paddingAlgorithm = padAlg;
		messageDigestAlgorithm = MessageDigest.ALG_NULL;
//#endif
		longitudFirma = (short) 16;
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
	public void init(Key theKey, byte theMode) throws CryptoException {

		short resul = InternalNativoJavaCard.initAES((byte) 2);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul = InternalNativoJavaCard.getInvResult();

		//Comprobamos si nos devuelve alguna excepcion
//		if (resul < (short) 0x0000) {
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);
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
	public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException {

		short resul = InternalNativoJavaCard.initAES((byte) 5);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul = InternalNativoJavaCard.getInvResult();

		//Comprobamos si nos devuelve alguna excepcion
//		if (resul < (short) 0x0000) {
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);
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
	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException {

		short resul;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invRes;

		resul = InternalNativoJavaCard.gestionSignatureDES_AES((byte) 5);
		invRes = InternalNativoJavaCard.getInvResult();
				
//		if (res < (short) 0x0000) {
//			chequeaResultado(res);
//		}
		chequeaResultado(resul, invRes);

		//Devolvemos la longitud de la firma
		return (longitudFirma);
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
	public boolean verify(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, short sigLength) {

		short resul;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invRes;

		resul = InternalNativoJavaCard.gestionSignatureDES_AES((byte) 6);
		invRes = InternalNativoJavaCard.getInvResult();
		
//		if (res < (short) 0x0001) {
//			chequeaResultado(res);
//			return (false);
//		}
		chequeaResultado(resul, invRes);
		
		if((resul < (short) 0x0001) || ((resul & invRes) != 0) || ((resul | invRes) != (short)0xFFFF))
		{
			return (false);
		}

		//Devolvemos resultado
		return (true);
	}

	/*****************************************************************************************************************/
	/* Metodo           : update.                                                                                    */
	/* Descripcion      : Acumula la firma de los datos de entrada.                                                  */
	/* Parametros       :                                                                                            */
	/*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
	/*  inOffset        : offset dentro de inBuffer a partir del cual estan los datos.                               */
	/*  inLength        : bytes a firmar.                                                                            */
	/*****************************************************************************************************************/
	public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {

		short resul;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul;

		resul = InternalNativoJavaCard.gestionSignatureDES_AES((byte) 3);
		invResul = InternalNativoJavaCard.getInvResult();

//		if (res < (short) 0x0000) {
//			chequeaResultado(res);
//		}
		chequeaResultado(resul, invResul);
	}

	/*****************************************************************************************************************/
	/* Metodo           : getAlgorithm.                                                                              */
	/* Descripcion      : Obtiene el algoritmo Signature.                                                            */
	/* Parametros       : Ninguno.                                                                                   */
	/* Retorna          : codigo del algoritmo.                                                                      */
	/*****************************************************************************************************************/
	public byte getAlgorithm() {

		return (algoritmo);
	}

	/*****************************************************************************************************************/
	/* Metodo           : getLength.                                                                                 */
	/* Descripcion      : Devuelve la longitud de los datos firmados.                                                */
	/* Parametros       : Ninguno.                                                                                   */
	/* Retorna          : longitud en bytes de los datos firmados.                                                   */
	/*****************************************************************************************************************/
	public short getLength() {
		short resul = InternalNativoJavaCard.getLengthNat();
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul = InternalNativoJavaCard.getInvResult();

//		if (resul < (short) 0x0000) {
//			chequeaResultado(resul);
//		}
		chequeaResultado(resul, invResul);

		return (longitudFirma);
	}

	/*****************************************************************************************************************/
	/* Metodo           : chequeaResultado.                                                                          */
	/* Descripcion      :                                                                                            */
	/* Parametros       :                                                                                            */
	/*  resul           : codigo de excepcion                                                                        */
	/*****************************************************************************************************************/
	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
	//private void chequeaResultado(short resul) {
	private void chequeaResultado(short resul, short invResul) {

		switch (resul) {

			case ((short) 0xC000):
				throw (NullPointerException) InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

			case ((short) 0x9900):
				throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

			case ((short) 0x8800):
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);

			case ((short) 0xA000):
				CryptoException.throwIt(CryptoException.INVALID_INIT);

			case ((short) 0xB000):
				CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);

			case ((short) 0xD000):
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

// Version 3.0.5
//#if $ant:JC_305 == true	
	@Override
	public boolean verifyPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return false;
	}

	@Override
	public short signPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return (short) 0;
	}

	@Override
	public byte getPaddingAlgorithm() {
		return paddingAlgorithm;
	}

	@Override
	public byte getCipherAlgorithm() {
		return cipherAlgorithm;
	}

	@Override
	public byte getMessageDigestAlgorithm() {
		return messageDigestAlgorithm;
	}

	@Override
	public void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset, short initialDigestLength, byte[] digestedMsgLenBuf, short digestedMsgLenOffset, short digestedMsgLenLength) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
	}
//#endif	
}
