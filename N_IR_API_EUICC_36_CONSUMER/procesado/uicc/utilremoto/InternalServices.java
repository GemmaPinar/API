/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.utilremoto;

import mmar.nativo.*; 

/**
 *
 * @author antonio.lopez
 */
public class InternalServices {
    
    public static boolean SystemAlgorithmChange (byte a2G, byte a3G, byte cRES){
        
        if (InternalNativo.SystemAlgorithmChange(a2G, a3G, cRES) == 1){
            return true; 
        }
        else{
            return false; 
        }
    }
    
    public static boolean OTASMSResposenByFile (byte register){
        if (InternalNativo.OTASMSResposenByFile(register) == 1){
            return true;
        }
        else{
            return false;
        }
    }
    
}

