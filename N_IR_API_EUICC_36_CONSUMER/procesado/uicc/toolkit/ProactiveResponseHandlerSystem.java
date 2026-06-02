//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit;

import uicc.cat_re.*;
import uicc.toolkit.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>ProactiveResponseHandlerSystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>ProactiveResponseHandler</code> interface.
 *
 * @see        ProactiveResponseHandler
 */
public final class ProactiveResponseHandlerSystem {

	
	// Campo estatico que contiene la referencia al objeto "ProactiveHandler"
	private static ProactiveResponseHandler  oSystemInstance = null;
	
	/**
	 */
	private ProactiveResponseHandlerSystem() { }


	/**
	 * Returns the single system instance of the <code>ProactiveResponseHandler</code> class.
	 * The applet shall get the reference of the handler at its triggering, the beginning of
	 * the processToolkit method.
	 *
	 * @return                       reference of the temporary JCRE entry point object of the ProactiveResponseHandler
	 * @exception  ToolkitException  with the following reason codes: <ul>
	 *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy.</ul>
	 */
	public static ProactiveResponseHandler getTheHandler() throws ToolkitException {
		// Cambiamos el contexto
      	InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
				if(Dispatcher.variablesSistema[Dispatcher.OFFSET_PROCESSING_SEND]==1){
			
	         ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
        }
        
        if(Dispatcher.variablesSistema[Dispatcher.OFFSET_PROFILE_AVAILABLE]==0){
			
	         ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
        }
        
        return (oSystemInstance);
	}
}


