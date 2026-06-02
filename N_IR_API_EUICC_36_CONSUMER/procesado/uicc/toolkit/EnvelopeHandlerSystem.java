//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit;

import uicc.cat_re.*;
import uicc.toolkit.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>EnvelopeHandlerSystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>EnvelopeHandler</code> interface.
 *
 * @see        EnvelopeHandler
 */
public final class EnvelopeHandlerSystem {

	
	// Campo estatico que contiene la referencia al objeto "EnvelopeHandler"
	private static EnvelopeHandler    oSystemInstance = null;
	
	/**
	 *Constructor for the EnvelopeHandlerSystem object
	 */
	private EnvelopeHandlerSystem() { }


	/**
	 * Returns the single system instance of the <code>EnvelopeHandler</code> class.
	 * The applet shall get the reference of the handler at its triggering,
	 * the beginning of the processToolkit method.
	 *
	 * @return     reference of the temporary JCRE entry point object of the <code>EnvelopeHandler</code>
	 * @exception  ToolkitException  with the following reason codes: <ul>
	 *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is not available.</ul>
	 */
	public static EnvelopeHandler getTheHandler() throws ToolkitException {
		 
		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_ENVELOPE_AVAILABILITY]==0) {
			
			ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
		}
		
		return(oSystemInstance);
	}
}


