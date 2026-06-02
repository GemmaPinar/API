/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import uicc.hci.framework.HCIException;
import uicc.hci.framework.HCIListener;
import uicc.hci.framework.HCIService;

/**
 *
 * @author antonio.lopez
 */
public class ClassHCIService implements HCIService{
    
    byte hciType;
    
    public ClassHCIService (){
    }
    
    public void register(HCIListener listener) throws HCIException{
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(listener);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_register(hciType, listener));
    }
    public void deregister(HCIListener listener){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(listener);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_deregister(hciType, listener));
    }
    public void requestCallbackNotification(byte event) throws HCIException{
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_requestCallbackNotification(hciType, event));
    }
    public void activateEvent(byte event) throws HCIException{
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_activateEvent(hciType, event));
    }
    public void deactivateEvent(byte event) throws HCIException{
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_deactivateEvent(hciType, event));
    }
    public boolean getEventNotificationStatus(byte event) throws HCIException{
        short result = Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_getEventNotificationStatus(hciType, event));
        if (result == 0){
            return true;
        }
        else{
            return false;
        }
    }
}
