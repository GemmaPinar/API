//---------------------------------------------------------------------------------
// Paquete:     uicc.usim.toolkit
//---------------------------------------------------------------------------------
package uicc.cat_re;

//-----------------------------------------------------------------------------
// IMPORTS
//-----------------------------------------------------------------------------
import uicc.toolkit.ToolkitException;

import uicc.toolkit.EnvelopeHandler;

import mmar.nativo.*; //Para que llame al archivo InternalNativo

import uicc.usim.toolkit.*; //Usamos esto pq es donde esta el archivo Dispatcher.java



public class ClassUSATEnvelopeHandler extends ClassEnvelopeHandler implements USATEnvelopeHandler{
    
    
    public short getTPUDLOffset() throws ToolkitException {
    
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getTPUDLOffset()));
    }
    
    
    public short getSecuredDataOffset() throws ToolkitException {
    
    	// Se llama a la funcion con 1 para obtener offset
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getSecuredDataOffsetLength((byte)1)));
    }
    
    
    public short getSecuredDataLength() throws ToolkitException {
    	
    	// Se llama a la funcion con 0 para obtener length
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getSecuredDataOffsetLength((byte)0)));
    }
    
    
    public short getUserDataLength() throws ToolkitException {
    	
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getUserDataLength()));
    }
    
    
    public short getShortMessageOffset() throws ToolkitException {
    	
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getShortMessageOffset()));
    }
    
    
    public short getShortMessageLength() throws ToolkitException{
    
    	return(Dispatcher.lanzaExcepcion3G(InternalNativo.getShortMessageLength()));
    }

}


