/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import uicc.hci.services.cardemulation.CardEmulationService;

/**
 *
 * @author antonio.lopez
 */
public class ClassCardEmulationService extends ClassHCIService implements CardEmulationService {

    public ClassCardEmulationService (){
        hciType = (byte)0; 
    }
    
    public byte getCardRFType() {
        return InternalNativo.HCI_API_getCardRFType();
    }
}
