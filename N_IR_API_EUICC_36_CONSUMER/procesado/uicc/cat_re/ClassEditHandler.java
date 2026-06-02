//------------------------------------------------------------------------------
// Paquete:     uicc.toolkit
//
// Descripcion: Este paquete contiene todas las clases que implementan la parte
// Toolkit del interfaz UICC API
//
//------------------------------------------------------------------------------
package uicc.cat_re;

//--------------------- Zona de Importaciones -------------------------------------

import mmar.nativo.*; // Para que llame al archivo InternalNativo
import mmar.nativojc.InternalNativoJavaCard;
import uicc.toolkit.*; // Usamos esto pq es donde esta el archivo Dispatcher.java

//---------------------------------------------------------------------------------


public class ClassEditHandler extends ClassViewHandler implements EditHandler{

// ------------------------------- Public methods ---------------------------------
    // Constructor
    public ClassEditHandler(){
    }

    // Sobrecarga del constructor
    public ClassEditHandler(short capacidad){
       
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
    
    
    public void clear() throws ToolkitException {
       
       Dispatcher.lanzaExcepcion3G(InternalNativo.clear(idHandler));
    }
    
   	public void appendArray(byte[] buffer, short  offset, short  length) throws NullPointerException,
			  ArrayIndexOutOfBoundsException, ToolkitException {

                // Firewall Java Card
                InternalNativoJavaCard.accesoGrupo2Native(buffer);
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendArray(idHandler,buffer,offset,length));
	}
   
	public void appendTLV(byte tag, byte value1, byte[] value2, short value2Offset, short value2Length) throws NullPointerException,
		ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(value2);

            Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV2(idHandler,tag,value1,value2,value2Offset,value2Length));
   	}
   
     
   	public void appendTLV(byte tag, byte value) throws ToolkitException {
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV3(idHandler,tag,value));
   	}
   
   	public void appendTLV(byte tag, byte value1, byte value2) throws ToolkitException {
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV4(idHandler,tag,value1,value2));
	}


	public void appendTLV(byte tag, byte[] value, short  valueOffset, short  valueLength) throws NullPointerException,
			ArrayIndexOutOfBoundsException,ToolkitException {

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(value);

            Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV5(idHandler,tag,value,valueOffset,valueLength));
   	}


   	public void appendTLV(byte tag, byte value1, byte value2, byte value3) throws ToolkitException
   	{
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV1(idHandler,tag,value1,value2,value3));
   	}

	public void appendTLV(byte tag, short value) throws ToolkitException
   	{
		// Nuevo Metodo de Release6
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV6(idHandler,tag,value));
	}

   
	public void appendTLV(byte tag, byte value1, short value2) throws ToolkitException
	{
		// Nuevo Metodo de Release6
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV7(idHandler,tag,value1,value2));
	}
   
   
   	public void appendTLV(byte tag, short value1, short value2) throws ToolkitException
   	{
      	// Nuevo Metodo de Release6
		Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV8(idHandler,tag,value1,value2));
	}
   
   
   	public void appendTLV(byte tag, byte[] value1, short value1Offset, short value1Length, byte[] value2,  short value2Offset, short value2Length)
              throws java.lang.NullPointerException,java.lang.ArrayIndexOutOfBoundsException,ToolkitException
   	{
            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(value1);

            // Nuevo Metodo de Release6
            Dispatcher.lanzaExcepcion3G(InternalNativo.appendTLV9(idHandler,tag,value1,value1Offset,value1Length,value2,value2Offset,value2Length));
   	}
}

