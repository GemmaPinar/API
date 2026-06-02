 //---------------------------------------------------------------------------------------------------
// Paquete: sim.toolkit
// Descripcion: Este paquete contiene todas las clases que implementan la parte Toolkit del interfaz
//              SIM API
//---------------------------------------------------------------------------------------------------
package sim.toolkit;

//-----------------------------------------------------------------------------
import uicc.cat_re.*;
import mmar.nativo.*;
import mmar.nativojc.*;
import javacard.framework.*;
//-----------------------------------------------------------------------------

/**
 *
 * The EnvelopeHandler class contains basic methods to handle the <b>Envelope
 * </b>data field. This class will be used by the Toolkit applet in order to
 * have access to the current Envelope information. No constructor is available
 * for the Toolkit applet. The EnvelopeHandler class is a <b>Temporary JCRE
 * Entry Point Object</b>. The only way to get a EnvelopeHandler reference is
 * through the <code>getTheHandler()</code> static method.<p>
 *
 * Toolkit Applet Example:<pre><code>
 * private static final byte MY_TAG = (byte)0x54;
 * private byte[] data;
 * data = new byte[32];
 *
 * void processToolkit(byte event) throws ToolkitException {
 *     // get the EnvelopeHandler system instance
 *     EnvelopeHandler theEnv = EnvelopeHandler.getTheHandler();
 *     // look for MY_TAG TLV
 *     if (theEnv.findTLV(MY_TAG, (byte)1) != TLV_NOT_FOUND) {
 *         // check first element byte
 *         if (theEnv.getValueByte((short)0) == (byte)1) {
 *             // copy element part into data buffer
 *             theEnv.copyValue((short)1,
 *                              data,
 *                              (short)0,
 *                              (short)(theEnv.getValueLength() - 1));
 *         }
 *     }
 * }
 * </code></pre>
 *
 * @see ViewHandler
 * @see EnvelopeResponseHandler
 * @see ProactiveHandler
 * @see ToolkitException
 */

public final class EnvelopeHandler extends ViewHandler {


    // ---------------------- Zona de Constantes -------------------------------

    /** Offset fijo del campo TPUDL en la cabecera del SMS-DELIVER, la parte variable dependera de la longitud de la */
    /** direccion origen */
    static final byte  OFFSET_DELIVER_TPUDL               = (byte)0x0C;

    /** Tipo de mensaje SMS-DELIVER => bit 0 = '0' y bit 1 = '0' en la cabecera del mensaje corto */
    static final byte SMS_DELIVER               = (byte)0x00;


    // ---------------------- Zona de Atributos -------------------------------

    private static EnvelopeHandler    oSystemInstance = null;

    // ------------------------------- Constructors ---------------------------

    /**
     * Este constructor invoca a su vez al constructor de la clase base para
     * transferirle los datos con que esta debe inicializarse y transforma
     * el objeto recien creado en un 'Entry Point Temporary del JCRE'
     */

    private EnvelopeHandler() {
	}


    // ------------------------------- Public methods -------------------------

    /**
     * Returns the single system instance of the EnvelopeHandler class.
     * The applet shall get the reference of the handler at its triggering,
     * the beginning of the processToolkit method.
     *
     * @return reference of the system instance
	 *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy.</ul>
     */

    public static EnvelopeHandler getTheHandler() throws ToolkitException{

		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

		if(Dispatcher.variablesSistema[Dispatcher.OFFSET_ENVELOPE_AVAILABILITY]==0){
			
			ToolkitException.throwIt (ToolkitException.HANDLER_NOT_AVAILABLE);
		}

		return(oSystemInstance);
    }

    /**
     * Returns the Envelope BER-TLV tag.
     *
     * @return Envelope BER-TLV tag
     *
     */

    public byte getEnvelopeTag()  {

		return((byte)InternalNativo.getTag(idHandler));
	}

    /**
     * Looks for the TP-UDL field in the first TPDU TLV element in the Envelope
     * data field. This method can be used on the events EVENT_FORMATTED_SMS_PP_ENV,
     * EVENT_FORMATTED_SMS_PP_UPD, EVENT_UNFORMATTED_SMS_PP_ENV, EVENT_UNFORMATTED_SMS_PP_UPD.
     *
     * @return TPUDL offset in the first TPDU TLV element if TPUDL exists.
     *      The TPUD length can be recovered by using the getValueByte method in Handler class.
     *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>UNAVAILABLE_ELEMENT</code> in case of unavailable TPDU TLV element or if the TPUDL field does not exist</ul>
     */

    public short getTPUDLOffset() throws ToolkitException {
		
		return(Dispatcher.lanzaExcepcion2G(InternalNativo.getTPUDLOffset()));
	}

	/**
	* Looks for the Secured Data from the Command Packet in the first SMS TPDU
	* Simple TLV contained in the Envelope handler. This can be used on an event
	* EVENT_FORMATTED_SMS_PP_ENV, EVENT_FORMATTED_SMS_PP_UPD, if the SMS TP-UD is formatted
	* according to GSM03.48 Single Short Message.
	*
	* @return the offset of the Secured Data first byte in the first SMS TPDU TLV element
	*
	* @exception ToolkitException with the following reason codes: <ul>
	*      <li><code>UNAVAILABLE_ELEMENT</code> in case of unavailable SMS TPDU TLV element or missing Secured Data </ul>
	*/

	public short getSecuredDataOffset() throws ToolkitException {
	
		// Se llama a la funcion con 1 para obtener offset
		return(Dispatcher.lanzaExcepcion2G(InternalNativo.getSecuredDataOffsetLength((byte)1)));
	}

    /**
     * Looks for the length of the Secured Data from the Command Packet in the first SMS TPDU
     * Simple TLV contained in the Envelope handler. This can be used on an event
     * EVENT_FORMATTED_SMS_PP_ENV, EVENT_FORMATTED_SMS_PP_UPD, if the SMS TP-UD is formatted
     * according to GSM03.48 Single Short Message.
     *
     * @return the length of the Secured Data contained in the first SMS TPDU TLV element (without padding bytes)
     *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>UNAVAILABLE_ELEMENT</code> in case of unavailable SMS TPDU TLV element or missing Secured Data </ul>
     */

    public short getSecuredDataLength() throws ToolkitException {

		// Se llama a la funcion con 0 para obtener length       
		return(Dispatcher.lanzaExcepcion2G(InternalNativo.getSecuredDataOffsetLength((byte)0)));
    }

    /**
     * Returns the item identifier byte value from the first Item Identifier TLV
     * element in the current Envelope data field.
     *
     * @return item identifier
     *
     * @exception ToolkitException with the following reason codes: <ul>
     *      <li><code>UNAVAILABLE_ELEMENT</code> in case of unavailable TLV element</ul>
     */

    public byte getItemIdentifier() throws ToolkitException {

        return((byte)Dispatcher.lanzaExcepcion2G(InternalNativo.getItemIdentifier(idHandler)));
    }


    public byte getChannelIdentifier() throws ToolkitException {

	    return((byte)Dispatcher.lanzaExcepcion2G(InternalNativo.getChannelIdentifier(idHandler)));
    }

    public short getUserDataLength() throws ToolkitException {

	    return((short)Dispatcher.lanzaExcepcion2G(InternalNativo.getUserDataLength()));
    }

    public short getCapacity() throws ToolkitException{

	    return((short)Dispatcher.lanzaExcepcion2G(InternalNativo.getCapacity(idHandler)));
    }



}

