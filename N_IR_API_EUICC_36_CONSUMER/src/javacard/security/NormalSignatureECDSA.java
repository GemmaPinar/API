/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacard.security;

import javacard.framework.JCSystem;
import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author javier.hernandez.sec
 */
class NormalSignatureECDSA extends Signature{
	
	// Constante para devolver las excepciones
    protected static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    protected static final byte SECURITY_EXCEPTION = (byte)0x06;
	
	/** Para almacenar que algoritmo se requiere */
    protected byte algoritmo;
	
	// Para saber cual es la longitud de la firma para el modo Verify
    protected short longitudFirma;
	
	 /*
     * Estructura bufferDatos:
     *      update(1 byte)          0
     *      longParcial(1 byte)     1
     *      resParcial(x bytes)		2
     *
     *      Total= x bytes
     *
     */
    protected byte[] bufferDatos;

	/*
     * Estructura datosInit:
     *      INICIALIZADO(1 byte)		0
     *      Clave(2 bytes)				1
     *      Modo(1 byte)				3
     *		TIPOCIFRADO (1 byte)		4
	 *
     *      Total= 5 bytes
     *
     */
	
    /** Para saber si el objeto Signature esta inicializado */
    protected byte[] datosInit;
	
//#if $ant:JC_305 == true	
	// Para almacenar que algoritmo tipo cipher se requiere
	protected byte cipherAlgorithm;

	// Para almacenar que padding se requiere
	protected byte paddingAlgorithm;
	
	// Para almacenar que messagedigest se requiere
	protected byte messageDigestAlgorithm;
//#endif
	
	/*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Parametros    :                                                                                               */
    /*  algorithm    : Tipo de algoritmo que se usara.                                                               */
    /*****************************************************************************************************************/
//#if $ant:JC_305 == true	
    NormalSignatureECDSA(byte algorithm, byte messAlg, byte ciphAlg, byte padAlg, short size){
//#else
    NormalSignatureECDSA(byte algorithm, short size){		
//#endif
		bufferDatos = JCSystem.makeTransientByteArray(size, JCSystem.CLEAR_ON_RESET);
		datosInit = new byte[5];
		 
		algoritmo = algorithm;

//#if $ant:JC_305 == true
		cipherAlgorithm = ciphAlg;
		paddingAlgorithm = padAlg;
		messageDigestAlgorithm = messAlg;
//#endif
	}

	public void init(Key theKey, byte theMode) throws CryptoException {
		short resul;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul;

		if (theKey != null) {
			if (theKey instanceof ECKey) {
				resul = InternalNativoJavaCard.initECDSA();
				invResul = InternalNativoJavaCard.getInvResult();
			} else {
				//CryptoException.ILLEGAL_VALUE
				resul = (short)0xD000;
				invResul = (short)0x2FFF;
			}
		} else {
			//NullPointerException
			resul = (short)0xC000;
			invResul = (short)0x3FFF;
		}

        //Comprobamos si nos devuelve alguna excepcion
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
	}

	public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException {
		CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
	}

	public byte getAlgorithm() {
		return algoritmo;
	}

	public short getLength() throws CryptoException {
		
		short resul = InternalNativoJavaCard.getLengthNat();
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul = InternalNativoJavaCard.getInvResult();
		
//        if (resul < (short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);

        return(longitudFirma);
	}
		
	public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {
		short resul;

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)3, (byte)3);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
	}

	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException {
		short resul;

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)5, (byte)5);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
        
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);            
//        }
		chequeaResultado(resul, invResul);

        //Devolvemos la longitud de la firma
        return(resul);
	}
		
	public boolean verify(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
		short resul;

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)6, (byte)6);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

        //BRs: V.PERT.ECCSignVerify2
        //if (res<(short)0x0001){
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//            return(false);
//        }
		chequeaResultado(resul, invResul);
		
		if((resul < (short) 0x0000) || ((resul & invResul) != 0) || ((resul | invResul) != (short)0xFFFF))
		{
			return (false);
		}
		
        //Devolvemos resultado
        return(true);
	}
	
//#if $ant:JC_305 == true	
	@Override
	public boolean verifyPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
		short resul;
		
		//Chequeamos las longitudes
		if (checkHashLength(messageDigestAlgorithm, hashLength) != true) {
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		}

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)6, (byte)2);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

        //BRs: V.PERT.ECCSignVerify2
        //if (res<(short)0x0001){
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//            return(false);
//        }
		
		chequeaResultado(resul, invResul);
		
		if((resul < (short) 0x0000) || ((resul & invResul) != 0) || ((resul | invResul) != (short)0xFFFF))
		{
			return (false);
		}
		
        //Devolvemos resultado
        return(true);
	}

	@Override
	public short signPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset) throws CryptoException {
		short resul;
		
		//Chequeamos las longitudes
		if (checkHashLength(messageDigestAlgorithm, hashLength) != true) {
			CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		}

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)5, (byte)1);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
        
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);            
//        }
		chequeaResultado(resul, invResul);
		
        //Devolvemos la longitud de la firma
        return(resul);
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
		short resul;

        resul = InternalNativoJavaCard.gestionSignatureECDSA((byte)6, (byte)4);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		//short invResul = (short)~resul;
        
        //BRs: V.PERT.ECCSignVerify2 v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
		
        return;
	}
//#endif
		
	/*****************************************************************************************************************/
    /* Metodos privados de la clase                                                                                  */
    /*****************************************************************************************************************/

	/**
	 *
	 * @param resul
	 */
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
	
	protected boolean checkHashLength(byte digest, short hashLength) {
		byte length = 0;
		switch (digest) {
			case MessageDigest.ALG_SHA:
				length = MessageDigest.LENGTH_SHA;
				break;
			case MessageDigest.ALG_MD5:
				length = MessageDigest.LENGTH_MD5;
				break;
			case MessageDigest.ALG_RIPEMD160:
				length = MessageDigest.LENGTH_RIPEMD160;
				break;
			case MessageDigest.ALG_SHA_224:
				length = MessageDigest.LENGTH_SHA_224;
				break;
			case MessageDigest.ALG_SHA_256:
				length = MessageDigest.LENGTH_SHA_256;
				break;
			case MessageDigest.ALG_SHA_384:
				length = MessageDigest.LENGTH_SHA_384;
				break;
			case MessageDigest.ALG_SHA_512:
				length = MessageDigest.LENGTH_SHA_512;
				break;
			default:
				CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
				break;
		}
		if (length != hashLength)
		{
			return false;
		} else {
			return true;
		}
	}
	
}