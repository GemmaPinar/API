/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sd_am;

import javacard.framework.ISOException;
import javacard.framework.Shareable;
import javacard.security.CryptoException;
import org.globalplatform.Authority;
import org.globalplatform.GPRegistryEntry;
import org.globalplatform.GPSystem;
import org.globalplatform.openprocessor.OpenSystem;

/**
 *
 * @author globalPlatform.Group
 */
public class CASD extends SDx implements Authority {

	byte mode_CA = 0;

	/**
	 * Install
	 *
	 * @param bArray
	 * @param bOffset
	 * @param bLength
	 */
	public static void install(byte[] bArray, short bOffset, byte bLength) {
	}// install


	@Override
	public void init(byte theMode) throws CryptoException {
		//NormalAuthority.init(theMode, this);
		// Chequeamos el valor del modo
		if ((theMode != Authority.MODE_SIGN) && (theMode != Authority.MODE_KEY_RECOVERY)) {
			// Error
			CryptoException.throwIt(CryptoException.INVALID_INIT);
		}

		// Inicializamos el modo de funcionamiento del CASD
		mode_CA = theMode;

		// Inicializamos la variable que indica el numero de datos parciales
		//num_partial_data = 0;
	}

	@Override
	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset) throws CryptoException {

		// Chequeamos el modo en el que se inicializo el CASD
		if (mode_CA != Authority.MODE_SIGN) {
			CryptoException.throwIt(CryptoException.INVALID_INIT);
		}

		return OpenSystem.signRecoveryAuthority(inBuff, inOffset, inLength, sigBuff, sigOffset, (byte) 1, this);
	}

	@Override
	public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {

		OpenSystem.signRecoveryAuthority(inBuff, inOffset, inLength, null, (short) 0, (byte) 0, this);
	}

	@Override
	public short recoverKey(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException {

		// Chequeamos el modo en el que se inicializo el CASD
		if (mode_CA != Authority.MODE_KEY_RECOVERY) {
			CryptoException.throwIt(CryptoException.INVALID_INIT);
		}

		return OpenSystem.signRecoveryAuthority(inBuff, inOffset, inLength, outBuff, outOffset, (byte) 2, this);
	}

	@Override
	public Shareable getServiceInterface(GPRegistryEntry clientRegistryEntry, short sServiceName, byte[] baBuffer, short sOffset, short sLength) throws ISOException {
		
		//if serviceName was not shifted to the left 8 bytes as required by the standard, it is shifted locally
		//Some applets dont shift the serviceName parameter and is necesary shift it to get the inteface correctly
		if(((short)(sServiceName&(short)0xFF00) == (short)0xFF00)|| ((short)(sServiceName&(short)0xFF00) == (short)0x0000)) 
		{
			sServiceName = (short)(sServiceName<<8);
			
			if((short)(sServiceName&(short)0xFF00) == (short)(GPSystem.FAMILY_CVM + 0x00))
				sServiceName = (short)(sServiceName + GLOBAL_PIN_IDENTIFIER);
		
		}
		
		// Comprobamos el servicio requerido
		if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_AUTHORITY) {

			return (this);
		} else if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_SECURE_CHANNEL) {
			
			return (this);
		} else if (sServiceName == (short) ((GPSystem.FAMILY_CVM << 8) + GLOBAL_PIN_IDENTIFIER)) {

			return (this);
		}
		return null;
	}
}

