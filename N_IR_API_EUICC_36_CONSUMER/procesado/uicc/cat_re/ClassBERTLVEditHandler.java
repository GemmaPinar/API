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
 * The BERTLVEditHandler interface offers methods to set the TAG of a BER TLV List and to edit the BER TLV list.
 * An object that implements this interface has to take care that the length information of the BER TLV list is updated.
 */
public class ClassBERTLVEditHandler extends ClassEditHandler implements BERTLVEditHandler{
	
	// Constructor
	public ClassBERTLVEditHandler(){
	}

	// Sobrecarga del constructor
	public ClassBERTLVEditHandler(short capacidad){
		
		byte[] handler_usuario = new byte[(short)(capacidad+(short)7)];
		
		handler_usuario[0]=(byte)0x00;
		handler_usuario[1]=(byte)0x00;					// Ningun TLV selecionado
		handler_usuario[2]=(byte)0x00;					// Ningun TLV selecionado, parte baja
		handler_usuario[3]=(byte)0x00;					// Longitud de	lo construido es cero
		handler_usuario[4]=(byte)0x00;					// Longitud de	lo construido es cero, parte baja
		handler_usuario[5]=(byte)(capacidad>>8);		// Esto es la longitud maxima
		handler_usuario[6]=(byte)(capacidad);			// Esto es la longitud maxima

		idHandler2 = handler_usuario;
		idHandler = InternalNativo.handleT_a_short(idHandler2);
	}
	
	/**
	 * Sets the tag of the BER TLV list
	 * 
	 * @param bBERTag the TAG value of the BER TLV list
	 */
	public void setTag(byte bBERTag){
		
		InternalNativo.setTag(idHandler, bBERTag);
	}
	
		
	// ------Duplicamos el codigo de los metodos de la clase ClassBERTLVViewHandler puesto
	// que no se permite la herencia multiple. Es decir que esta clase ya esta heredando de la
	// clase ClassEditHandler.
	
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
	
	// --------------------------------------------------------------------------------------------------------
}
