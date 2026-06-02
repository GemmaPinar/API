/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacard.security;

import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author javier.hernandez.sec
 */
class ECKeyAgreement extends KeyAgreement {

	//Constante para devolver las excepciones
	protected static final byte NULL_POINTER_EXCEPTION = (byte) 0x05;
	protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;

	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
	// Constante que indica el indice dentro de la tabla de excepciones
	protected static final byte SECURITY_EXCEPTION = (byte) 0x06;

	/**
	 * Para almacenar que algoritmo se requiere
	 */
	protected byte algoritmo;

	/*
     * Estructura datosInit:
     *      INICIALIZADO(1 byte)		0
     *      Clave(2 bytes)				1
	 *
     *      Total= 3 bytes
     *
	 */
	/**
	 * Para saber si el objeto KeyAgreement esta inicializado
	 */
	protected byte[] datosInit;

	ECKeyAgreement(byte algorithm) {

		datosInit = new byte[3];

		algoritmo = algorithm;
	}

	@Override
	public void init(PrivateKey privKey) throws CryptoException {

		//BRs: V.PERT.ResultErrorSkip
		//BRs: V.PERT.ResultCheckSingleMSBFlip
		short resul;
		short invResul;

		if (privKey != null) {
			if (privKey instanceof ECPrivateKey) {
				resul = InternalNativoJavaCard.initECKA();
                //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
				invResul = InternalNativoJavaCard.getInvResult();
			} else {
				//CryptoException.ILLEGAL_VALUE
				resul = (short) 0xD000;
				invResul = (short) 0x2FFF; //~resul;
			}
		} else {
			//NUllPointerException
			resul = (short) 0xC000;
			invResul = (short) 0x3FFF; //~resul;
		}

		//Comprobamos si nos devuelve alguna excepcion
//        if (resul < (short) 0x0000) {
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
	}

	@Override
	public byte getAlgorithm() {
		return (algoritmo);
	}

	@Override
	public short generateSecret(byte[] publicData, short publicOffset, short publicLength, byte[] secret, short secretOffset) throws CryptoException {

		short resul = InternalNativoJavaCard.generateSecretECKA();
		//BRs: V.PERT.ResultErrorSkip
		//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		short invResul = InternalNativoJavaCard.getInvResult();

		//Comprobamos si nos devuelve alguna excepcion
//        if (resul < (short) 0x0000) {
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);

		return resul;
	}

	/**
	 * **************************************************************************************************************
	 */
	/* Metodos privados de la clase                                                                                  */
	/**
	 * **************************************************************************************************************
	 */
	/**
	 *
	 * @param resul
	 */
	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
	//protected void chequeaResultado(short resul) {
	protected void chequeaResultado(short resul, short invResul) {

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
				if (((resul & invResul) != 0) || ((resul | invResul) != (short) 0xFFFF)) {
					throw ((SecurityException) InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
				}
		}
	}

}

