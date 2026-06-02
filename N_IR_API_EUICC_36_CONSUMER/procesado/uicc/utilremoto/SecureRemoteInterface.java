package uicc.utilremoto;

import javacard.framework.Shareable;
 
public abstract interface SecureRemoteInterface extends Shareable {

	byte processRemoteSecurity (byte[] bufferInOut, short offset, short length); 
}

