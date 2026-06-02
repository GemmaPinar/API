//---------------------------------------------------------------------------------
// Paquete:     uicc.toolkit
//---------------------------------------------------------------------------------
package uicc.cat_re;

import mmar.nativo.*; // Para que llame al archivo InternalNativo

import uicc.toolkit.*; // Usamos esto pq es donde esta el archivo Dispatcher.java

public class ClassEnvelopeResponseHandler extends ClassBERTLVEditHandler implements EnvelopeResponseHandler {
    
    
    // Constructor
    public ClassEnvelopeResponseHandler(){
    }
    
    /**
     * Prepares the Envelope response
     *
     * @param value indicating successful processing of the Envelope command
     *        in case of CALL_CONTROL the framework has to set the Boolean value always to true
     *        The UICC toolkit framework has to map the boolean value to the correct status word
     *
     * @exception  ToolkitException  with the following reason codes: <ul>
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy </ul>
     * @exception  APDUException     with the following reason code: <ul>
     *      <li><code>BAD_LENGTH</code> if the resulting response length is greater
     *      than 256 and the response data has to be retrieved by the GET RESPONSE
     *      command.</ul>
     */
    public void post(boolean statusType) throws /*APDUException,*/ ToolkitException{
        
        byte statusTypeAux;
        
        if ((Dispatcher.variablesSistema[Dispatcher.OFFSET_EVENTO_DISPARO] == ToolkitConstants.EVENT_CALL_CONTROL_BY_NAA) || (statusType==true)) {
            statusTypeAux=(byte)0x9F;
        } else {
            statusTypeAux=(byte)0x9E;
        }
        
        Dispatcher.lanzaExcepcion3G(InternalNativo.generateRP(statusTypeAux, (byte)0));
    }
    
    
    /**
     * Prepare the Envelope response in a BER TLV structure. Should be used with Envelope
     * Call Control by NAA or with an Unrecognized Envelope. The tag value is to be used
     * to set the Result for Call Control.
     *
     * @param value indicating successful processing of the Envelope command
     *        in case of CALL_CONTROL the framework has to set the Boolean value always to   true
     *        the UICC toolkit framework has to map the boolean value to the correct status word
     *
     * @param  tag the BER Tag to be used at the beginning of the Comprehension_TLV list.
     * @exception  APDUException     with the following reason code: <ul>
     *      <li><code>BAD_LENGTH</code> if the resulting response length is greater
     *      than 256 bytes and the response data has to be retrieved by the GET RESPONSE
     *      command.</ul>
     *
     * @exception  ToolkitException  with the following reason codes: <ul>
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if the handler is busy</ul>
     */
    public void postAsBERTLV(boolean statusType, byte tag) throws /*APDUException,*/ ToolkitException {
        byte statusTypeAux;
        
        if ((Dispatcher.variablesSistema[Dispatcher.OFFSET_EVENTO_DISPARO] == ToolkitConstants.EVENT_CALL_CONTROL_BY_NAA) || (statusType==true)) {
            statusTypeAux=(byte)0x9F;
        } else {
            statusTypeAux=(byte)0x9E;
        }
        
        Dispatcher.lanzaExcepcion3G(InternalNativo.postAsBERTLV(statusTypeAux, tag));
    }
}
