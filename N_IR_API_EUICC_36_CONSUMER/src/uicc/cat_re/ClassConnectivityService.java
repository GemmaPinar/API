/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import uicc.hci.framework.HCIException;
import uicc.hci.services.connectivity.ConnectivityService;

/**
 *
 * @author antonio.lopez
 */
public class ClassConnectivityService extends ClassHCIService implements ConnectivityService {

    public ClassConnectivityService(){
        hciType = (byte)1; 
    }
    
    public void prepareAndSendConnectivityEvent() throws HCIException {
        
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendConnectivityEvent());
    }

    public void prepareAndSendTransactionEvent(
            byte[] aid,
            short aidOffset,
            short aidLen,
            byte[] parameters,
            short parametersOffset,
            short parametersLen) throws HCIException, ArrayIndexOutOfBoundsException, NullPointerException {
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(aid);
        InternalNativoJavaCard.accesoGrupo2Native(parameters);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendTransactionEvent1(aid, aidOffset, aidLen, parameters, parametersOffset, parametersLen));
    }

    public void prepareAndSendTransactionEvent(
            byte[] parameters,
            short parametersOffset,
            short parametersLen) throws HCIException, ArrayIndexOutOfBoundsException, NullPointerException {
        
        // Firewall Java Card        
        InternalNativoJavaCard.accesoGrupo2Native(parameters);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendTransactionEvent2(parameters, parametersOffset, parametersLen));
    }
}
