package uicc.utilremoto;

import javacard.framework.Shareable;
 
public abstract interface PlugInInterface extends Shareable {

	void executePlugIn(byte[] bufferInOut); 
}

