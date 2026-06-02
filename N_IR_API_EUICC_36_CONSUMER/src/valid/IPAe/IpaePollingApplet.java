/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package valid.IPAe;

import javacard.framework.*;
import org.globalplatform.Personalization;
import uicc.toolkit.*;
import uicc.utilremoto.ToolkitFrameworkUtil;

/**
 *
 * @author I+D group
 */
public class IpaePollingApplet extends javacard.framework.Applet implements
		ToolkitInterface, uicc.toolkit.ToolkitConstants, uicc.usim.toolkit.ToolkitConstants, AppletEvent, Personalization {
	
	// Constants
	final static byte IPAE_TYPE_INSTALL = 0;
	final static byte IPAE_TYPE_PROCESS = 1;
	final static byte IPAE_TYPE_PROCESSTOOLKIT = 2;
	final static byte IPAE_TYPE_PROCESSDATA = 3;

	/**
	 * Installs this applet.
	 *
	 * @param bArray the array containing installation parameters
	 * @param bOffset the starting offset in bArray
	 * @param bLength the length in bytes of the parameter data in bArray
	 * @throws uicc.toolkit.ToolkitException
	 */
	public static void install(byte[] bArray, short bOffset, byte bLength) {
		
		// The input buffer is checked and the initial configuration is set
		short aux = ToolkitFrameworkUtil.IPAe(IPAE_TYPE_INSTALL, bArray, bOffset, (short)bLength);
		
		// If there is an exception, it is returned
		if(aux != 0) ISOException.throwIt(aux);
				
		// Create a new applet instace
		IpaePollingApplet myIPAe = new IpaePollingApplet();		
		
	}

	/**
	 * Only this class's install method should create the applet object.
	 */
	protected IpaePollingApplet() {
		// Finally register the applet
		register();
	}

	/**
	 * Method called by the Toolkit Framework
	 *
	 * @param clientAID the AID of the calling application
	 * @param parameter
	 */
	@Override
	public Shareable getShareableInterfaceObject(AID clientAID, byte parameter) {
		// According to CAT Runtime Environment behaviour for ToolkitInterface object retrieval
		if ((clientAID == null) && (parameter == (byte) 0x01)) {
			return ((Shareable) this);
		} else {
			return (null);
		}
	}

	/**
	 * Processes an incoming APDU.
	 *
	 * @see APDU
	 * @param apdu the incoming APDU
	 */
	@Override
	public void process(APDU apdu) {
		
		// Retrieve the APDU buffer to access incoming and outgoing data
		byte[] buffer = apdu.getBuffer();

		// If the applet is still being selected, exit the method and stop execution
		if (this.selectingApplet()) 
			return;
		
		// The IPAE internal configuration and RAM global variables are returned
		short length = ToolkitFrameworkUtil.IPAe(IPAE_TYPE_PROCESS, buffer, (short)0, (short)0);

		// Prepares the APDU buffer for outgoing data transmission
		apdu.setOutgoing();

		// Specifies the number of bytes to be sent in the response
		apdu.setOutgoingLength(length);

		// Sends 'length' bytes from 'buffer' starting at the incoming data offset (ISO7816.OFFSET_CDATA)
		apdu.sendBytesLong(buffer, ISO7816.OFFSET_CDATA, length);
	}	

	@Override
	public void processToolkit(short event) {
		// The C code method that handles events is called
		ToolkitFrameworkUtil.IPAe(IPAE_TYPE_PROCESSTOOLKIT, null, event, (short)0);	
	}

	@Override
	public void uninstall() {

	}

	@Override
	public short processData(byte[] inBuffer, short inOffset, short inLength, byte[] outBuffer, short outOffset) {
		// This refers to the C code method that handles remote IPAe commands.
		short aux = ToolkitFrameworkUtil.IPAe(IPAE_TYPE_PROCESSDATA, inBuffer, inOffset, inLength);

		if (aux != 0) // If there is an exception, it is returned
		{
			ISOException.throwIt(aux);
		}

		// Finally
		return aux;
	}	
}
