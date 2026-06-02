//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit;

import uicc.cat_re.*;
import uicc.toolkit.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>EnvelopeResponseHandlerSystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>EnvelopeResponseHandler</code> interface.
 *
 * @see        EnvelopeResponseHandler
 */
public final class EnvelopeResponseHandlerSystem {

	// Campo estatico que contiene la referencia al objeto "EnvelopeResponseHandler"
	private static EnvelopeResponseHandler    oSystemInstance = null;
	
	/**
	 * Constructor is protected
	 */
	private EnvelopeResponseHandlerSystem() { }


	/**
	 * Returns the single system instance of the <code>EnvelopeResponseHandler</code> class.
	 * The Applet shall get the reference of the handler at its triggering, the beginning of
	 * the processToolkit method.
	 *
	 * @return                       reference of the temporary JCRE entry point object of the EnvelopeResponseHandler
	 * @exception  ToolkitException  with the following reason codes: <ul>
	 *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is not available.</ul>
	 */
	public static EnvelopeResponseHandler getTheHandler() throws ToolkitException {
		
		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_ENVELOPE_RESPONSE_AVAILABILITY]==0){
			
			ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
		}
    	
    	return (oSystemInstance);
	}
}


