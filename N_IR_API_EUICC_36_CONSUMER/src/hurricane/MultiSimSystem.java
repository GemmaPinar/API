/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hurricane;

import mmar.nativo.*;

public class MultiSimSystem extends java.lang.Object{     
    
    /************************************************************************************
    * Method       : getAkaParametersHandler												
    * Description  : Method to get a reference to an IAKAParametersHandler object of an NAA																					
    * Parameters   : aid -> AID of the requested NAA																	
    * Return	   : an instance of the IAKAParametersHandler interface																
    ************************************************************************************/
    public static IAkaParametersHandler getAkaParametersHandler(javacard.framework.AID aid){
        
       // Se crea el unico objeto IAkaParametersHandler que hay en la tarjeta
        IAkaParametersHandler ref = (IAkaParametersHandler)InternalNativo.NAA_API_IAkaParametersObject((byte)0, (Object)null, aid);         
        if (ref == null){
            ref = new ClassIAkaParametersHandler(); 
            InternalNativo.NAA_API_IAkaParametersObject((byte)1, (Object)ref, aid); 
        }
       return ref;
    }          
       /*IAkaParametersHandler ref;
       ref = new ClassIAkaParametersHandler();
       return ref;*/    
}
