/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package internal;

import javacard.framework.Applet;
import javacard.framework.ISOException;
import javacard.framework.Shareable;
import mmar.nativojc.InternalNativoJavaCard;
import org.globalplatform.*;
import sim.toolkit.*;

/**
 *
 * @author globalPlatform.Group
 */
public abstract class CommonSD extends Applet implements ToolkitInterface, GlobalService{
	
	// Eventos 
    public final byte EVENT_PROCESA_OPEN_COMMAND = -4;
	public final byte EVENT_PROCESA_SCP03T = -7;
	public static final short CONTEXTO_JCRE = (short) 0x0300;
	public final short GLOBAL_PIN_IDENTIFIER = 0x0011;

	/*//////////////////////////////////////////////////////////////////////////
	/*Interfaz ToolkitInterface
	*///////////////////////////////////////////////////////////////////////////
	@Override
	public void processToolkit(byte event) throws ToolkitException {

		short result = 0;
		if (event == EVENT_PROCESA_OPEN_COMMAND) {

			// Llamamos al punto de entrada del OPEN
			result = entryPointRemoto();

			// Devolvemos el status de respuesta
			ISOException.throwIt(result);
		} 
		else if (event == EVENT_PROCESA_SCP03T)
		{
			result = InternalNativoJavaCard.procesaSCP03T();




			// Devolvemos el status de respuesta
			ISOException.throwIt(result);
		}
	}
	
    /**
     * Método llamado por el JCRE una vez seleccionado. Lanza siempre una ISO7816.SW_UNKNOWN
     *
     * 
	 * @return 
     */
    public abstract short entryPointRemoto();

	
	/*//////////////////////////////////////////////////////////////////////////
	/*Interfaz Global Service
	*///////////////////////////////////////////////////////////////////////////
	@Override
	public Shareable getServiceInterface(GPRegistryEntry clientRegistryEntry, short sServiceName, byte[] baBuffer, short sOffset, short sLength) throws ISOException {
       
		//if serviceName was not shifted to the left 8 bytes as required by the standard, it is shifted locally
		//Some applets dont shift the serviceName parameter and is necesary shift it to get the inteface correctly
		if(((short)(sServiceName&(short)0xFF00) == (short)0xFF00)|| ((short)(sServiceName&(short)0xFF00) == (short)0x0000)) 
		{
			sServiceName = (short)(sServiceName<<8);
			
			if((short)(sServiceName&(short)0xFF00) == (short)(GPSystem.FAMILY_CVM + 0x00))
				sServiceName = (short)(sServiceName + GLOBAL_PIN_IDENTIFIER);
		
		}
		
		// Comprobamos el servicio requerido
        if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_SECURE_CHANNEL) {

            return (this);
        } else if (sServiceName == (short) ((GPSystem.FAMILY_CVM << 8) + GLOBAL_PIN_IDENTIFIER)) {

            return (this);
        }
		return null;
	}

}

