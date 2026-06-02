//------------------------------------------------------------------------------
// Paquete:     uicc.toolkit
//
// Descripcion: Este paquete contiene todas las clases que implementan la parte
// Toolkit del interfaz UICC API
//
//------------------------------------------------------------------------------
package uicc.cat_re;

//--------------------- Zona de Importaciones -------------------------------------
import mmar.nativo.*; //Para que llame al archivo InternalNativo

import uicc.toolkit.*; //Usamos esto pq es donde esta el archivo Dispatcher.java
//---------------------------------------------------------------------------------

/**
 * The BERTLVViewHandler interface offers methods to retrieve information about TLVs stored in BER TLV list.
 */
public class ClassBERTLVViewHandler extends ClassViewHandler implements BERTLVViewHandler{
	/**
	 * Returns the BER Tag of the BER TLV list 
	 * @return the tag value
	 */
	public byte getTag(){
		
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.getTag(idHandler)));
	}
	
	/**
	 * Returns the BER TLV size, this includes the tag and the length.
	 * The length of the TLV list can be retrieved with the ViewHandler.getLength() method.
	 * @return the size of the BER TLV structure 
	 */
	public short getSize(){
		
		return(Dispatcher.lanzaExcepcion3G(InternalNativo.getSize(idHandler)));
	}
}


