package uicc.system;

import uicc.toolkit.*;
import javacard.framework.*;

import mmar.nativo.*; //Para que llame al archivo InternalNativo

import uicc.cat_re.*; //Usamos esto pq es donde esta el archivo Dispatcher.java

/**
 * The <code>HandlerBuilder</code> class is a class to create objects that are implementing TLV handler interfaces.
 */
public final class HandlerBuilder {
	
	// ------------------------------- Constants ------------------------------
	public static final byte EDIT_HANDLER = (byte)0x01;
	public static final byte BER_EDIT_HANDLER = (byte)0x02;
	
	// ------------------------------- Constructors ---------------------------
   	/**
	 *Constructor for the HandlerBuilder object
	 */
	private HandlerBuilder () { }

      	
	/**
	 * Allocates a TLVHandler with an internal buffer of length capacity
	 *
	 * @param type indicating the type of the Handler
	 * @param capacity the length of the internal buffer of the Handler.It corresponds to the maximum size of the TLV list managed by the handler.
	 * @exception SystemException with the following reason code: <ul>
	 *      <li><code>ILLEGAL_VALUE</code> <ul><li>if the type does not match with the predefined values</li>
	 *      <li> if <code>capacity</code>is negative</li></ul></li>
	 *      <li><code>NO_RESOURCE</code> if there are not enough resources in the card to allocate the handler</li></ul>
         * @return a <code>ViewHandler</code> object
	 */
	public static ViewHandler buildTLVHandler(byte type, short capacity) throws SystemException {
	
		
		if(capacity < (short)0){
				SystemException.throwIt(SystemException.ILLEGAL_VALUE);
		}
		
		if((short)(capacity+(short)7) < (short)0){
				SystemException.throwIt(SystemException.NO_RESOURCE);
		}
		
		if(type == EDIT_HANDLER){
			
			ClassEditHandler a = new ClassEditHandler((short)(capacity/*+7*/)); // Se suma 7 bytes de capacidad que es donde ira el status de dicho handler
			
			return (ViewHandler)a;
		}
		else if((type == BER_EDIT_HANDLER)){
		
			ClassBERTLVEditHandler b = new ClassBERTLVEditHandler((short)(capacity/*+7*/));
		
			return (ViewHandler)b;
		}
		else{
			// Lanzamos la excepcion ILLEGAL_VALUE
			SystemException.throwIt(SystemException.ILLEGAL_VALUE);
			return null;
		}
	
	}
	
	/**
	 * Allocates a TLVHandler with an internal buffer of length capacity. 
	 * Copies the buffer content to an internal buffer of the TLVHandler starting at <code>offset</code>. 
	 * The internal buffer shall be at least <code>length</code> long.
	 *
	 * @param type indicating the type of the Handler
	 * @param capacity the length of the internal buffer of the Handler. It corresponds to the maximum size of the TLV list managed by the handler.
	 * @param buffer holding initialization data for the TLV Handler the content of this buffer will
	 *               be copied into the internal buffer of the handler and will be unchanged.
	 * @param offset offset into the buffer indicating the start of the content that has to be copied into the internal buffer of the handler
	 * @param length length of the content that has to be copied from the buffer
	 * @exception SystemException with the following reason code: <ul>
	 *      <li><code>ILLEGAL_VALUE</code><ul><li>if the type does not match with the predefined values</li>
	 *      <li>if <code>capacity</code> is negative</li></ul></li>
	 *      <li><code>NO_RESOURCE</code> if there are not enough resources in the card to allocate the handler</li></ul>
	 * @exception  NullPointerException     if <code>buffer</code> is <code>null</code>
	 * @exception ArrayIndexOutOfBoundsException <ul> 
	 *      <li>if <code>offset</code> would cause access outside array bounds, or if <code>length</code> is negative.</li>
	 *      <li>if <code>offset+length</code> is greater than the length of the buffer</li></ul>
	 * @exception ToolkitException with the following reason code: <ul>
	 *      <li><code>BAD_INPUT_PARAMETER</code> if <code>length</code> is greater than <code>capacity</code></ul>
         * @return a <code>ViewHandler</code> object
	 */
	public static ViewHandler buildTLVHandler(byte type, short capacity, byte[] buffer, short offset, short length) 
	throws ArrayIndexOutOfBoundsException,SystemException,NullPointerException, ToolkitException {
		
		// Se comprueba si la longitud del array que se quiere copiar es mayor que la capacidad del handler
		// Si es asi se lanza la excepcion BAD INPUT PARAMETER
		if( (capacity >= (short)0) && (length > capacity) )
		{
			ToolkitException.throwIt(ToolkitException.BAD_INPUT_PARAMETER);
		}
		
		if(type == EDIT_HANDLER)
		{
			EditHandler a = (EditHandler)buildTLVHandler(type, capacity);
			a.appendArray(buffer, offset, length);
			return((ViewHandler)a);
		}
		else if((type == BER_EDIT_HANDLER))
		{
			BERTLVEditHandler a = (BERTLVEditHandler)buildTLVHandler(type, capacity);
			a.appendArray(buffer, offset, length);
			return((ViewHandler)a);
		}
		else
		{
			// Lanzamos la excepcion ILLEGAL_VALUE
			SystemException.throwIt(SystemException.ILLEGAL_VALUE);
			return null;
		}
	}
}


