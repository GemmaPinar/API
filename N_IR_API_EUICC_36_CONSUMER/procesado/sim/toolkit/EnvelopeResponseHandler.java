//---------------------------------------------------------------------------------------------------
// Paquete: sim.toolkit
// Descripcion: Este paquete contiene todas las clases que implementan la parte Toolkit del interfaz
//              SIM API
//---------------------------------------------------------------------------------------------------
package sim.toolkit;

//---------------------- Zona de Importaciones --------------------------------


import uicc.cat_re.*;
import mmar.nativo.*;
import mmar.nativojc.*;
//-----------------------------------------------------------------------------

/**
 *
 * The EnvelopeResponseHandler class contains basic methods to handle the <b>Envelope response
 * </b>data field. This class will be used by the Toolkit applet in order to
 * edit the response to current Envelope command. No constructor is available
 * for the Toolkit applet. The EnvelopeResponseHandler class is a <b>Temporary
 * JCRE Entry Point Object</b>. The only way to get a EnvelopeResponseHandler
 * reference is through the <code>getTheHandler()</code> static method.<p>
 *

 *
 * @see ViewHandler
 * @see EditHandler
 * @see EnvelopeHandler
 * @see ToolkitException
 */

public final class EnvelopeResponseHandler extends EditHandler {


    // -------------------- Zona de atributos ---------------------------------

    /* Instancia del sistema para esta clase */
    private static EnvelopeResponseHandler oSystemInstance = null;


    // ------------------------ Constructors ----------------------------------
    /**
     * Este constructor invoca a su vez al constructor de la clase base para
     * transferirle los datos con que esta debe inicializarse y transforma
     * el objeto recien creado en un 'Entry Point Temporary del JCRE'
     */
    private EnvelopeResponseHandler() {
    }


    // ------------------------------- Public methods -------------------------

    /**
     * Returns the single system instance of the EnvelopeResponseHandler class.
     * The applet shall get the reference of the handler at its triggering,
     * the beginning of the processToolkit method.
     *
     * @return reference of the system instance
	 *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy.</ul>
     */

    public static EnvelopeResponseHandler getTheHandler() throws ToolkitException {

		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
		
		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_ENVELOPE_RESPONSE_AVAILABILITY]==0){
			
	    	ToolkitException.throwIt(ToolkitException.HANDLER_NOT_AVAILABLE);
    	}
        
        return (oSystemInstance);
    }

    /**
     * Pepares the Envelope response. Should be used with Envelope SMS-PP Data
     * Download.
     *
     * @param statusType the status to be sent to the ME (9Fxx or 9Exx)
	 *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>INVALID_STATUS_TYPE</code> if the statusType is not supported.</ul>
     */

    public void post (byte statusType) throws ToolkitException {
    	
		Dispatcher.lanzaExcepcion2G(InternalNativo.generateRP(statusType, (byte)0));
	}
    /**
     * Prepare the Envelope response in a BER TLV structure. Should be used with Envelope
     * Call Control by SIM or MO Short Message Control by SIM. The tag value is to be used
     * to set the Result for Call Control and MO Short Message Control by the SIM.
     *
     * @param statusType the status to be sent to the ME (9Fxx or 9Exx)
     * @param tag the BER Tag to be used at the beginning of the SIMPLE_TLV list.
	 *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>INVALID_STATUS_TYPE</code> if the statusType is not supported.</ul>
     */

    public void postAsBERTLV (byte statusType, byte tag) throws ToolkitException {

		Dispatcher.lanzaExcepcion2G(InternalNativo.postAsBERTLV(statusType, tag));
    }
  
    public short getCapacity() throws ToolkitException{
	
		return((short)Dispatcher.lanzaExcepcion2G(InternalNativo.getCapacity(idHandler)));
    }
	



}

