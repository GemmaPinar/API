package uicc.cat_re;

import mmar.nativo.*;
import mmar.nativojc.*;
import uicc.toolkit.*;
import uicc.access.*;
import uicc.access.fileadministration.*;
import javacard.framework.*;

// #if $ant:API_REL7_CATRE == true
public class FileView_Class implements uicc.access.FileView, uicc.access.bertlvfile.BERTLVFileView {
// #else
public class FileView_Class implements uicc.access.FileView {
// #endif
	
	short	context;
	byte[]	AID_AccessDomain;	// Tipo Aplicacion + Condiciones de acceso del Objeto FileView (4 bytes)
	byte[]	fileContext;		// Path del Objeto FileView 
	
	
	public FileView_Class() { 
	}
	
	public FileView_Class(byte evento, byte tipoAplicacion, byte[] AD) throws SystemException
	{
		// Creamos el objeto que contiene el byte de Tipo Aplicacion y las Condiciones de Acceso
		AID_AccessDomain = new byte[5];
		
		// Creamos el objeto que contiene el path ...
		switch (evento)
		{
			case JCSystem.NOT_A_TRANSIENT_OBJECT:
			
				fileContext = new byte[16];
				break;
				
			case JCSystem.CLEAR_ON_RESET:
			
				fileContext = JCSystem.makeTransientByteArray ((short)16, JCSystem.CLEAR_ON_RESET);
				break;
				
			case JCSystem.CLEAR_ON_DESELECT:
			
				fileContext = JCSystem.makeTransientByteArray ((short)16, JCSystem.CLEAR_ON_DESELECT);
				break;
			
			default:
				SystemException.throwIt(SystemException.ILLEGAL_VALUE);
		}	
		
		// Una vez que ya tengo el espacio reservado se pone a dar valores a los campos 
		
		// Asigno Contexto --> contexto en curso
		context = InternalNativoJavaCard.getCurrentFrameContext();;
		
		// Asigno Tipo Applicacion
		AID_AccessDomain[0]=tipoAplicacion;
		
		// Asigno Condiciones de acceso del Objeto FileView
		InternalNativoJavaCard.arrayCopy(AD, (short)0, AID_AccessDomain, (short)1, (short)4, (byte)0x01); 
		
		// Asigno el path a MF 
		InternalNativo.setDefaultPath(tipoAplicacion, fileContext);
		
		// Paso el objeto a una funcion que me lo crea cono JCRE Entry Point Permanente
		InternalNativoJavaCard.setAsJCREEntryPoint(AID_AccessDomain, (byte)0, (byte)1);
		
		// Si el fileContext es permanente o CLEAR ON RESET, se pasa a contexto de JCRE
		if ( evento != JCSystem.CLEAR_ON_DESELECT )
		{
			// Paso el objeto a una funcion que me lo crea cono JCRE Entry Point Permanente
			InternalNativoJavaCard.setAsJCREEntryPoint(fileContext,(byte)0, (byte)1);
		}
		// Si es CLEAR ON DESELECT no se pasa a contexto de JCRE porque un objeto con dicho contexto no puede ser CLEAR ON DESELECT
		else
		{
			InternalNativoJavaCard.setAsJCREEntryPoint(fileContext,(byte)0, (byte)0);
		}
	}	


// #if $ant:API_REL7_CATRE == true
	public int retrieveData(int tag, int dataObjectOffset, byte[] responseBuffer, short responseOffset, short responseLength) {
		
		int result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Adem?s tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Se cambia de nuevo el contexto a JCRE
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		result=InternalNativo.FV_retrieveData(AID_AccessDomain, fileContext, tag, dataObjectOffset, responseBuffer, responseOffset, responseLength);

		if(result<0){
			
			lanza((short)result);
		}

		return(result);
	}

	public int getTAGList(byte mode, int[] responseBuffer, short responseOffset, short responseLength) {
		
		int result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Adem?s tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Se cambia de nuevo el contexto a JCRE
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		result=InternalNativo.FV_getTAGList(AID_AccessDomain, fileContext, mode, responseBuffer, responseOffset, responseLength);

		if(result<0){
			
			lanza((short)result);
		}

		return(result);
	}

	public int setData(int tag, byte mode, int dataLength, byte[] data, short offset, short length) {
				
		int result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Adem?s tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Se cambia de nuevo el contexto a JCRE
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		result=InternalNativo.FV_setData(AID_AccessDomain, fileContext, tag, mode, dataLength, data, offset, length);

		if(result<0){
			
			lanza((short)result);
		}

		return(result);
	}

	public void deleteData(int tag) {
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Adem?s tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Se cambia de nuevo el contexto a JCRE
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		result=InternalNativo.FV_deleteData(AID_AccessDomain, fileContext, tag);

		if(result<0){
			
			lanza(result);
		}

		return;
	}
// #endif

	public short select(short fid, byte fcp[], short fcpOffset, short fcpLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException {
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Se cambia de nuevo el contexto a JCRE
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		result=InternalNativo.FV_select1(AID_AccessDomain, fileContext, fid, fcp, fcpOffset, fcpLength);

		if(result<0){
			
			lanza(result);
		}

		return(result);
	}
	
	
	
	
	public void select(short fid) throws UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_select2(AID_AccessDomain, fileContext, fid);

		if(result<0){
			
			lanza(result);
		}
	}

	
	
	
	public void select(byte sfi) throws UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_select3(AID_AccessDomain, fileContext, sfi);

		if(result<0){
			
			lanza(result);
		}
	}




	public short status(byte fcp[],	short fcpOffset, short fcpLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_status(AID_AccessDomain, fileContext, fcp, fcpOffset, fcpLength);

		if(result<0){
			
			lanza(result);
		}
		return(result);
	}




	public short readBinary(short fileOffset, byte resp[], short respOffset, short respLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_readBinary(AID_AccessDomain, fileContext, fileOffset,  resp, respOffset, respLength);

		if(result<0){
			
			lanza(result);
		}
		return(result);		
	}




	public void updateBinary(short fileOffset, byte data[],	short dataOffset, short dataLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_updateBinary(AID_AccessDomain, fileContext, fileOffset,  data, dataOffset, dataLength);

		if(result<0){
			
			lanza(result);
		}
	}




	public short readRecord(short recNumber, byte mode, short recOffset, byte resp[], short respOffset, short respLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_readRecord(AID_AccessDomain, fileContext, recNumber,  mode, recOffset,  resp, respOffset, respLength);

		if(result<0){
			
			lanza(result);
		}
		return(result);
	}




	public void updateRecord(short recNumber, byte mode, short recOffset, byte data[], short dataOffset, short dataLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_updateRecord(AID_AccessDomain, fileContext, recNumber,  mode, recOffset,  data, dataOffset, dataLength);

		if(result<0){
			
			lanza(result);
		}
	}




	public short searchRecord(byte mode, short recordNum, short searchIndication, byte[] patt, short pattOffset, short pattLength, short[] response, short respOffset, short respLength) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_searchRecord(AID_AccessDomain, fileContext, mode, recordNum, searchIndication, patt, pattOffset, pattLength, response, respOffset, respLength);

		if(result<0){
			
			lanza(result);
		}
		return(result);
	}


	

	public short increase(byte[] incr, short incrOffset, short incrLength, byte[] resp, short respOffset) throws NullPointerException, ArrayIndexOutOfBoundsException, UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_increase(AID_AccessDomain, fileContext, incr, incrOffset, incrLength, resp, respOffset);

		if(result<0){
			
			lanza(result);
		}
		return(result);
	}




	public void deactivateFile() throws UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_deactivateFile(AID_AccessDomain, fileContext);

		if(result<0){
			
			lanza(result);
		}
	}


	

	public void activateFile() throws UICCException{
		
		short result;
		
		// El FileView es un objeto con contexto de JCRE. Ahora se cambia al contexto del applet para que se pueda chequear si se
		// produce la security exception en el caso de que fileContext sea un un ClearOnDeselect y se este ejecutando en el processToolkit
		// de un applet toolkit
		InternalNativoJavaCard.switchContext(context);
		
		// Esta asignacion se hace para lanzar la security exception en el caso de que fileContext sea un un ClearOnDeselect y se
		// este ejecutando en el processToolkit de un applet toolkit
		// Ademas tambien se lanza la excepcion NullPointerException cuando la referencia al fileContext es NULL (esto se produce
		// cuando dicho fileContext es CLEAR ON DESELECT y se borra la aplicacion que se lo creo)
		// result=(short)fileContext[0];
		result=(short)(this.getFileContextArray())[0];
		
		// Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		result=InternalNativo.FV_activateFile(AID_AccessDomain, fileContext);

		if(result<0){
			
			lanza(result);
		}
	}



	
	public static void lanza(short res){

       
		switch (res) {

			case (short)0xC000:
			case (short)0x8004:
								throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)5));

			case (short)0x9900:
			case (short)0x8002:
								throw((ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException((byte)1));

			default:
				
				UICCException.throwIt((short)-res);
		}
	}
	
	
	byte[] getFileContextArray()
	{
		return fileContext;
	}
}

