//---------------------------------------------------------------------------------------------------
// Paquete: uicc.toolkit
// Descripcion: Este paquete contiene todas las clases que implementan la parte Toolkit del interfaz 
//              UICC API
//---------------------------------------------------------------------------------------------------
package uicc.cat_re;

import mmar.nativo.*; //Para que llame al archivo InternalNativo
import mmar.nativojc.InternalNativoJavaCard;
import uicc.toolkit.*; //Usamos esto pq es donde esta el archivo Dispatcher.java


public abstract class ClassViewHandler implements ViewHandler {
   
	short idHandler;
	byte[] idHandler2;

 	// ---------------- Public methods -------------------------

   	public ClassViewHandler(){
   	}


   	public short getCapacity() throws ToolkitException{
   	
		return((short)Dispatcher.lanzaExcepcion3G(InternalNativo.getCapacity(idHandler)));
   	}

	
   	public short getLength() throws ToolkitException{
   	
   		return(Dispatcher.lanzaExcepcion3G(InternalNativo.getLength(idHandler)));
   	}
	
	
   	public short copy(byte[] dstBuffer, short dstOffset, short dstLength) throws java.lang.NullPointerException,
			java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{
	
            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(dstBuffer);

            return(Dispatcher.lanzaExcepcion3G(InternalNativo.copy(idHandler,dstBuffer,dstOffset,dstLength)));
   	}


   	public byte findTLV(byte tag, byte occurrence) throws ToolkitException{
   	
      return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.findTLV(idHandler,tag,occurrence)));
   	}

	public short getValueLength() throws ToolkitException{
	
		return(Dispatcher.lanzaExcepcion3G(InternalNativo.getValueLength(idHandler)));
   	}
   
   	public byte getValueByte(short valueOffset) throws ToolkitException{
   	
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.getValueByte(idHandler,valueOffset)));
   	}
	
   	public short getValueShort(short valueOffset) throws ToolkitException{

      	// Nuevo Metodo de Release6
      	// return(Dispatcher.lanzaExcepcion3G(InternalNativo.getValueShort(idHandler,valueOffset)));
      	
      	Dispatcher.lanzaExcepcion3G(InternalNativo.getValueShort(idHandler,valueOffset,(byte)1));
      	return(InternalNativo.getValueShort(idHandler,valueOffset,(byte)0));
   	}
	
   	public short copyValue(short valueOffset, byte[] dstBuffer, short dstOffset, short dstLength) throws 
			java.lang.NullPointerException, java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(dstBuffer);

            return(Dispatcher.lanzaExcepcion3G(InternalNativo.copyValue(idHandler,valueOffset,dstBuffer,dstOffset,dstLength)));
   	}
   

   	public byte compareValue(short valueOffset, byte[] compareBuffer, short compareOffset, short compareLength) throws 
   			java.lang.NullPointerException, java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(compareBuffer);

            short result=InternalNativo.compareValue(idHandler, valueOffset,compareBuffer,compareOffset,compareLength);
       	
            if(result<(byte)(-1)){

                Dispatcher.lanzaExcepcion3G((short)result);
            }

            return (byte)result;
        }

	public short findAndCopyValue(byte tag, byte[] dstBuffer, short dstOffset) throws java.lang.NullPointerException,
                        java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(dstBuffer);
            
            return(Dispatcher.lanzaExcepcion3G(InternalNativo.findAndCopyValue1(idHandler,tag,dstBuffer,dstOffset)));
   	}

   	public short findAndCopyValue(byte tag, byte occurence, short valueOffset, byte[] dstBuffer, short dstOffset, short dstLength)
                    throws java.lang.NullPointerException,java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(dstBuffer);

            return(Dispatcher.lanzaExcepcion3G(InternalNativo.findAndCopyValue2(idHandler,tag,occurence,valueOffset,dstBuffer,dstOffset,dstLength)));
   	}

   	public byte findAndCompareValue(byte tag, byte[] compareBuffer, short compareOffset) throws java.lang.NullPointerException,
                        java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(compareBuffer);
		
            short result=(short)InternalNativo.findAndCompareValue1(idHandler,tag,compareBuffer,compareOffset);

            if(result<(short)-1){

                    Dispatcher.lanzaExcepcion3G((short)result);
            }
            return(byte)result;
	}

   	public byte findAndCompareValue(byte tag, byte occurence, short valueOffset, byte[] compareBuffer, short compareOffset, short compareLength) throws 
   			java.lang.NullPointerException, java.lang.ArrayIndexOutOfBoundsException, ToolkitException
   	{
		
            
            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(compareBuffer);
            
            short result=(short)InternalNativo.findAndCompareValue2(idHandler,tag,occurence,valueOffset,compareBuffer,compareOffset,compareLength);
		
            if(result<(short)-1){

                    Dispatcher.lanzaExcepcion3G((short)result);
            }
            return(byte)result;
	}
}
