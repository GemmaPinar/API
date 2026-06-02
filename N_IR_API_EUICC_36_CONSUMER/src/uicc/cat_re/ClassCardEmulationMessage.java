/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import uicc.hci.framework.HCIException;
import uicc.hci.services.cardemulation.CardEmulationMessage;

/**
 *
 * @author antonio.lopez
 */
public class ClassCardEmulationMessage extends ClassHCIMessage implements CardEmulationMessage {

    public void prepareAndSendGetParameterCommand(byte paramID) throws HCIException {

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendGetParameterCommand(paramID,(byte)0x00));
    }

    public void prepareAndSendSendDataEvent(byte[] data, short offset, short len) throws HCIException,
            NullPointerException,
            ArrayIndexOutOfBoundsException {

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendSendDataEvent(data, offset, len));
    }

    public boolean selectingMessage() {
        byte result = InternalNativo.HCI_API_selectingMessage();
        
        if (result == 0){
            return false; 
        }else{
            return true;
        }
    }
}
