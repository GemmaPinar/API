//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit;

import uicc.cat_re.*;
import uicc.toolkit.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>ProactiveHandlerSystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>ResponseHandler</code> interface.
 *
 * @see        ProactiveHandler
 */
public final class ProactiveHandlerSystem {

	// Campo estatico que contiene la referencia al objeto "ProactiveHandler"
	private static ProactiveHandler  oSystemInstance = null;
		
	/**
	 */
	private ProactiveHandlerSystem() { }


	/**
	 * Returns the single system instance of the <code>ProactiveHandler</code> class.
	 * The applet shall get the reference of the handler at its triggering, the beginning of
	 * the processToolkit method.
	 *
	 * @return                       reference of the temporary JCRE entry point object of the ProactiveHandler
	 * @exception  ToolkitException  with the following reason codes: <ul>
	 *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy.</ul>
	 */
	public static ProactiveHandler getTheHandler() throws ToolkitException {

		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_PROCESSING_SEND]==1){
			
	        ToolkitException.throwIt(ToolkitException.HANDLER_NOT_AVAILABLE);
	    }
	    
	    if(Dispatcher.variablesSistema[Dispatcher.OFFSET_PROFILE_AVAILABLE]==0){
			
	         ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
        }
		
		return (oSystemInstance);
	}
}


