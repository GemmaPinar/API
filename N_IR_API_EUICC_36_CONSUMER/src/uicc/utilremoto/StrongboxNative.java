/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uicc.utilremoto;

import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author juancarlos.ramos
 */
public class StrongboxNative {
	
	public static byte isBootSignalEventSupported(){
		return InternalNativoJavaCard.isBootSignalEventSupported();		
	}
	
	public static byte isDeviceRebooted(){
		return InternalNativoJavaCard.isDeviceRebooted();		
	}
	
	public static void clearDeviceBooted(boolean resetBootFlag){
		InternalNativoJavaCard.clearDeviceBooted(resetBootFlag);	
	}
	
}
