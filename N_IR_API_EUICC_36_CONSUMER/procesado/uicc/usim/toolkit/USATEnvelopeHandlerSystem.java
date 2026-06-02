package uicc.usim.toolkit;


import uicc.cat_re.*;
import uicc.toolkit.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>USATEnvelopeHandlerSystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>USATEnvelopeHandler</code> interface.<p>
 *
 * @see USATEnvelopeHandler
 */
public final class USATEnvelopeHandlerSystem {

	// Campo estatico que contiene la referencia al objeto "EnvelopeHandler"
	private static USATEnvelopeHandler    oSystemInstance = null;
     
     /**
      */
      private USATEnvelopeHandlerSystem() { }

    
    /**
     * Returns the single system instance of the <code>USATEnvelopeHandler</code> class.
     * The applet shall get the reference of the handler at its triggering, the beginning of
     * the processToolkit method.
     *
     * @return     reference of the temporary JCRE entry point object of the <code>USATEnvelopeHandler</code>
     * @exception  ToolkitException  with the following reason codes: <ul>
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy.</ul>
     */
    public static USATEnvelopeHandler getTheHandler() throws uicc.toolkit.ToolkitException {
        
        // Cambiamos el contexto
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_ENVELOPE_AVAILABILITY]==0) {
			
			ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
		}
		
		return(oSystemInstance);
    }
}


