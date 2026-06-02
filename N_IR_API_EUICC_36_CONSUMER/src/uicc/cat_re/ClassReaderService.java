/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import uicc.hci.services.readermode.ReaderService;

/**
 *
 * @author antonio.lopez
 */
public class ClassReaderService extends ClassHCIService implements ReaderService {

    public ClassReaderService(){
        hciType = (byte)2; 
    }
    
    public byte getReaderRFType() {

        return InternalNativo.HCI_API_getReaderRFType();
    }
}
