/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hurricane;

import mmar.nativo.*;
import mmar.nativojc.InternalNativoJavaCard;


public class ClassIAkaParametersHandler implements IAkaParametersHandler{
	
    //Constructor de la clase
    public ClassIAkaParametersHandler(){}

    
    /************************************************************************************
    * Method       : commit					
    * Description  : Method to commit AKA parameters to the NAA	
    * Parameters   : 						
    * Return	   : 						 
    ************************************************************************************/	
    public void commit() throws uicc.access.UICCException{
        short res = InternalNativo.NAA_API_commit();
        if (res <0) {
            lanzaExcHurr(res);
        }
    }  
    
    /************************************************************************************
    * Method       : readAuthCounter							
    * Description  : Method to read current authentication counter from a NAA		
    *																					
    * Parameters   : authCounter -> reference to the target byte array				
    *                offset -> offset in the authCounter buffer for the response data	
    *																				
    * Return	   : Length of the data which have been written in the buffer		
    ************************************************************************************/
    public short readAuthCounter(byte[] authCounter, short offset){
        short res = 0;
        res = InternalNativo.NAA_API_readAuthCounter(authCounter,offset);
        if (res <0) {
            lanzaExcHurr(res);
        }
        return res;
    }

    /************************************************************************************
    * Method       : readSqn							
    * Description  : Method to read current SQN (sequence number array) from a NAA	
    *																					
    * Parameters   : sqn -> reference to the target byte array					
    *                offset -> offset in the sqn buffer for the response data		
    * Return	   : Length of the data which have been written in the buffer (192bytes)
    ************************************************************************************/
    public short readSqn(byte[] sqn, short offset){
        short res = 0;
        res = InternalNativo.NAA_API_readSqn(sqn, offset);
        if (res <0) {
            lanzaExcHurr(res);
        }
        return res;
    }

    /************************************************************************************
    * Method       : setAlgoParameters									
    * Description  : Method to set algorithm parameters to NAA						
    *																				
    * Parameters   : algoData -> byte array containing the following parameters:	
    *                       Algorithm options, KI, OPc, Rotation Constants for Milenage
    *                       Xoring constants for Milenage							
    *                algoOptionsOff -> offset of the algorithm options in source buffer 
    *                kiOff -> offset of the KI in the source buffer	
    *                opcOff -> offset of the OPc in the source buffer				
    *                rotationConstOff -> offset of the rotation constants			
    *                xoringConstOff -> offset of the xoring constants									
    * Return	   : 																				
    ************************************************************************************/
    public void setAlgoParameters(byte[] algoData, short algoOptionsOff, short kiOff, short opcOff, short rotationConstOff, short xoringConstOff){
        short res = InternalNativo.NAA_API_setAlgoParameters(algoData, algoOptionsOff, kiOff, opcOff,rotationConstOff,xoringConstOff);
        if (res <0) {
            lanzaExcHurr(res);
        }	
    }

    /************************************************************************************
    * Method       : setAuthCounter											
    * Description  : Method to set authentication counter						
    *																				
    * Parameters   : maxCntr -> byte array containing maximum authentication counter 
    *                maxCntrOffset -> offset of the maximum authentication counter		
    *                curCntr -> byte array containing the current authentication counter
    *                curCntrOffset -> offset of the current authentication counter										
    * Return	   : 																
    ************************************************************************************/
    public void	setAuthCounter(byte[] maxCntr, short maxCntrOffset, byte[] curCntr, short curCntrOffset){
        short res = InternalNativo.NAA_API_setAuthCounter(maxCntr, maxCntrOffset, curCntr, curCntrOffset); 
        if (res <0) {
            lanzaExcHurr(res);
        }
    }

    /************************************************************************************
    * Method       : setSqnParameters												
    * Description  : Method to set SQN parameters and value							
    *																					
    * Parameters   : sqnData -> byte array containing the following parameters:		
    *                       SQN options, SQN delta, SQN age limit and SQN value			
    *                optionsOff -> offset of the SQN options 							
    *                deltaOff -> offset of the SQN delta							
    *                ageLimitOff -> offset of the SQN age limit 					
    *                sqnOff -> offset of the SQN value															
    * Return	   : 																
    ************************************************************************************/
    public void setSqnParameters(byte[] sqnData, short optionsOff, short deltaOff, short ageLimitOff, short sqnOff){
        short res = InternalNativo.NAA_API_setSqnParameters(sqnData, optionsOff, deltaOff, ageLimitOff,sqnOff);
        if (res <0) {
            lanzaExcHurr(res);
        }
    } 

    
    public static short lanzaExcHurr(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {
            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {
            case (short) 0xC000:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));

            case (short) 0x9900:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));

            default:
                uicc.access.UICCException.throwIt((short) -res);
        }
        return ((short) 0);
    }
}