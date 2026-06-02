/**
* Applet toolkit - WIB
*/
package mmar.applets;

import sim.access.*;
import sim.toolkit.*;
import javacard.framework.*;
import mmar.nativo.*;


public class Wib13_1 extends javacard.framework.Applet implements sim.toolkit.ToolkitInterface{


	private ToolkitRegistry reg;

	private byte[] buffer;

	// Constructor
	public Wib13_1(){

		reg = ToolkitRegistry.getEntry();
		buffer = new byte[1];
		byte itemId;



		// Nos registramos al event_menu_seleccion y generamos N entradas de menu (vacias) y deshabilitadas
		while(true){
	
			try{
	
				itemId = reg.initMenuEntry(buffer, (short)0, (short)1, (byte)0, false, (byte)0, (short)0);
				reg.disableMenuEntry(itemId);
			}
			catch (ToolkitException e){
	
				if (e.getReason() == ToolkitException.REGISTRY_ERROR){
		
					// he alcanzado el numero max de entradas de menu.. me salgo del while 1
					break;
				}
	
			// cualquier otro tipo de excepcion toolkit, la relanzo...
	
			ToolkitException.throwIt(e.getReason());
	
			} // fin catch
	
		} // fin while


		reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
	
		// Nos registramos al evento "Evento formateado segun la 3.48"
		reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);


	}

	// Metodo install para registrar el applet.
	public static void install(byte bArray[], short bOffset, byte bLength){

		Wib13_1 MyApplet = new Wib13_1();
		InternalNativo.inicializaAplicacionRemota((byte)8);
		MyApplet.register(bArray, (short)(bOffset+1), bArray[bOffset]);

	}


	// Metodo Process Toolkit: Metodo llamado por el SIM Toolkit Framework cuando se produce un evento.
	public void processToolkit(byte event) throws ToolkitException {
	}

	// Metodo process: Metodo que es invocado cuando se le selecciona por aid.
	public void process(APDU apdu){

	}
}











