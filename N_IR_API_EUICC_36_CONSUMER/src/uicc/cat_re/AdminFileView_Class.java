package uicc.cat_re;

import mmar.nativo.*;
import mmar.nativojc.*;
import uicc.toolkit.*;
import uicc.access.*;
import uicc.access.fileadministration.*;
import javacard.framework.*;

// #if $ant:API_REL7_CATRE == true
public class AdminFileView_Class extends FileView_Class implements uicc.access.fileadministration.AdminFileView, uicc.access.bertlvfile.AdminBERTLVFileView {
// #else
public class AdminFileView_Class extends FileView_Class implements uicc.access.fileadministration.AdminFileView {
// #endif
	
	
	public AdminFileView_Class(byte evento, byte tipoAplicacion, byte[] AD) throws SystemException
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


	public void deleteFile(short fid) throws UICCException, TransactionException{
	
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

		result=InternalNativo.FVA_deleteFile(AID_AccessDomain, fileContext, fid);

		if(result<0){
			
			lanza(result);
		}
	}	
             
	public void createFile(ViewHandler viewHandler) throws NullPointerException, UICCException, AdminException, TransactionException{
	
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

		result=InternalNativo.FVA_createFile(AID_AccessDomain, fileContext, viewHandler);

		if(result<0){
			
			lanza(result);
		}
	}
            
	public void resizeFile(ViewHandler viewHandler) throws NullPointerException, UICCException, AdminException, TransactionException{
		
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

		result=InternalNativo.FVA_resizeFile(AID_AccessDomain, fileContext, viewHandler);

		if(result<0){
			
			lanza(result);
		}
	}

	public static void lanza(short res){

       
		switch (res) {

			case (short)0xC000:
			case (short)0x8004:
								throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)5));

			case (short)0xA000:
			case (short)0x8008:
								TransactionException.throwIt(TransactionException.BUFFER_FULL);

			default:
				
				if (res < (short)-100)
				{
					AdminException.throwIt((short)((short)(-res) - (short)100));
				}
				else
				{
					UICCException.throwIt((short)(-res));
				}
		}
	}
}

