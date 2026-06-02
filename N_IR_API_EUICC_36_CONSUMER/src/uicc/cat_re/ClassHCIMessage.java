/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.cat_re;

import mmar.nativo.InternalNativo;
import uicc.hci.framework.HCIMessage;

/**
 *
 * @author antonio.lopez
 */
public class ClassHCIMessage implements HCIMessage {
    
    public boolean isHeading(){
        byte result = InternalNativo.HCI_API_isHeading(); 
        if (result == 0){
            return false;
        }else{
            return true;
        }
    }
    
    public boolean isComplete(){
        byte result = InternalNativo.HCI_API_isComplete(); 
        if (result == 0){
            return false;
        }else{
            return true;
        }
    }
    
    public byte getType(){
        return InternalNativo.HCI_API_getType(); 
    }
    
    public byte getInstruction(){
        return InternalNativo.HCI_API_getInstruction(); 
    }
    
    public byte[] getReceiveBuffer(){
        return InternalNativo.HCI_API_getReceiveBuffer(); 
    }
    
    public short getReceiveOffset(){
        return InternalNativo.HCI_API_getReceiveOffset(); 
    }
    
    public short getReceiveLength(){
        return InternalNativo.HCI_API_getReceiveLength(); 
    }
}
