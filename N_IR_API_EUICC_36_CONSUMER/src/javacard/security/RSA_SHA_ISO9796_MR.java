package javacard.security;

import mmar.nativojc.*;
import javacard.framework.*;
// Version 3.0.5
//#if $ant:JC_305 == true
import javacardx.crypto.Cipher;
//#endif

/**
 *
 * @author JavaCard.Group
 */
class RSA_SHA_ISO9796_MR extends NormalSignatureRSA implements SignatureMessageRecovery {

	// Variable donde se guarda el bloque para hacer el hash
	private byte[] resulhash;
	private short[] lonMsgRec;

	RSA_SHA_ISO9796_MR(byte algorithm) {
// Version 3.0.5
//#if $ant:JC_305 == true
		super(algorithm, MessageDigest.ALG_SHA, Cipher.PAD_ISO9796_MR);
//#else
		super(algorithm);
//#endif
		/**
		 * Almacenara update + longParcial + beginVerify + resParcial
		 * (1+1+1+XXX) *
		 */
//		bufferDatos = JCSystem.makeTransientByteArray((short) (1 + 1 + 1 + 256), JCSystem.CLEAR_ON_RESET);
		lonMsgRec = new short[1];
		lonMsgRec[(short) 0] = 0;
		resulhash = new byte[20];
	}

	/**
	 * **************************************************************************************************************
	 */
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
	/**
	 * **************************************************************************************************************
	 */
	public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException {

		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
	}

	public short beginVerify(byte[] sigAndRecDataBuff, short buffOffset, short sigLength) throws CryptoException {

		short res;

		res = InternalNativoJavaCard.messageRecovery((byte) 0);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();

//		if (res < (short) 0x0000) {
//			chequeaResultado(res);
//		}
		chequeaResultado(res, invRes);

		return (res);
	}

	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, short[] recMsgLen, short recMsgLenOffset) throws CryptoException {

		short res;

		res = InternalNativoJavaCard.messageRecovery((byte) 1);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();

//		if (res < (short) 0x0000) {
//			chequeaResultado(res);
//		}
		chequeaResultado(res, invRes);

		//Devolvemos la longitud de la firma
		return (longitudFirma);

	}

	public boolean verify(byte[] inBuff, short inOffset, short inLength) throws CryptoException {

		short res;

		res = InternalNativoJavaCard.messageRecovery((byte) 2);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();

//		if (res < (short) 0x0001) {
//			chequeaResultado(res);
//			return (false);
//		}
		
		chequeaResultado(res, invRes);
		
		if((res < (short) 0x0001) || ((res & invRes) != 0) || ((res | invRes) != (short)0xFFFF))
		{
			return (false);
		}
		
		//Devolvemos resultado
		return (true);

	}

	public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {

		short res;

		res = InternalNativoJavaCard.messageRecovery((byte) 3);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();

//		if (res < (short) 0x0000) {
//			chequeaResultado(res);
//		}
		chequeaResultado(res, invRes);
	}

	public boolean verify(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, short sigLength) {

		CryptoException.throwIt(CryptoException.ILLEGAL_USE);

		//Devolvemos resultado
		return (false);
	}

	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException {

		CryptoException.throwIt(CryptoException.ILLEGAL_USE);

		//Devolvemos la longitud de la firma
		return (0);
	}
	
	public short signPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset) throws CryptoException {

		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
		return (0);
	}

	public boolean verifyPreComputedHash(byte[] hashBuff, short hashOffset, short hashLength, byte[] sigBuff, short sigOffset, short sigLength) throws CryptoException {
		
		CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        return(true);
	}

}
