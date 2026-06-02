/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import javacard.framework.SystemException;
import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import uicc.hci.framework.HCIException;
import uicc.hci.services.readermode.ReaderMessage;

/**
 *
 * @author antonio.lopez
 */
public class ClassReaderMessage extends ClassHCIMessage implements ReaderMessage {

    public void prepareAndSendGetParameterCommand(byte paramid) throws HCIException,
            SystemException {

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendGetParameterCommand(paramid,(byte)0x01));
    }

    public void prepareAndSendWriteXchgDataCommand(byte timeout, byte[] data, short offset, short len) throws HCIException,
            NullPointerException,
            ArrayIndexOutOfBoundsException,
            SystemException {

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendWriteXchgDataCommand(timeout, data, offset, len));
    }

    public void restartReaderModeProcedure() throws HCIException {
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_restartReaderModeProcedure());
    }
}
