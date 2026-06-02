/**
* Applet toolkit - WIB
*/
package mmar.applets;

import sim.access.*;
import sim.toolkit.*;
import javacard.framework.*;
import mmar.nativo.*;


public class Wib13_2 extends javacard.framework.Applet implements sim.toolkit.ToolkitInterface{


	private ToolkitRegistry reg;

	// Constructor
	public Wib13_2() {

		reg = ToolkitRegistry.getEntry();
		
	
		// Nos registramos al evento "Evento formateado segun la 3.48"
		reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
		

	}

	// Metodo install para registrar el applet.
	public static void install(byte bArray[], short bOffset, byte bLength){

		Wib13_2 MyApplet = new Wib13_2();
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











