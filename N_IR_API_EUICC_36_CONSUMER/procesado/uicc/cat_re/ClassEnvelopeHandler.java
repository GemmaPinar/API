//---------------------------------------------------------------------------------
// Paquete:     uicc.toolkit
//---------------------------------------------------------------------------------
package uicc.cat_re;

import mmar.nativo.*; //Para que llame al archivo InternalNativo

import uicc.toolkit.*; //Usamos esto pq es donde esta el archivo Dispatcher.java



public class ClassEnvelopeHandler extends ClassBERTLVViewHandler implements EnvelopeHandler {

	//Constructor
	public ClassEnvelopeHandler(){
	}
	
	
	public byte getItemIdentifier() throws ToolkitException{
	
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.getItemIdentifier(idHandler)));
	}
	
	public byte getChannelIdentifier() throws ToolkitException{
	
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.getChannelIdentifier(idHandler)));
	}
	
	public short getChannelStatus(byte channelIdentifier) throws ToolkitException{
	
		//return(Dispatcher.lanzaExcepcion3G(InternalNativo.getChannelStatus(idHandler, channelIdentifier)));
		
		Dispatcher.lanzaExcepcion3G(InternalNativo.getChannelStatus(idHandler,channelIdentifier,(byte)1));
		return(InternalNativo.getChannelStatus(idHandler,channelIdentifier,(byte)0));
	}
}
