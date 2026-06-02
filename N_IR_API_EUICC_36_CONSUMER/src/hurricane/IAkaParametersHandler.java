/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hurricane;



/*********************************************************************************************************************/
/* Description : The IAKParametersHandler interface defines the methods to manage AKA parameters of an NAA.          */
/*               The IAkaParameters of an NAA have to be updated upon commit method invocation.                      */
/*               The current version supports only Milenage parameters.                                              */
/*********************************************************************************************************************/ 
public interface IAkaParametersHandler {
    
    public void commit(); 
    public short readAuthCounter(byte[] authCounter, short offset); 
    public short readSqn(byte[] sqn, short offset); 
    public void setAlgoParameters(byte[] algoData, short algoOptionsOff, short kiOff, short opcOff, short rotationConstOff, short xoringConstOff); 
    public void	setAuthCounter(byte[] maxCntr, short maxCntrOffset, byte[] curCntr, short curCntrOffset); 
    public void setSqnParameters(byte[] sqnData, short optionsOff, short deltaOff, short ageLimitOff, short sqnOff); 

}
