package mmar.applets;

import sim.toolkit.*;
import sim.access.*;
import javacard.framework.*;
import uicc.cat_re.*;
import mmar.nativo.*;

public class Scws extends javacard.framework.Applet implements sim.toolkit.ToolkitInterface{


    /**
     * Obtengo el manejador del sistema de ficheros, registro el applet con los siguientes
     * eventos:
     *   -EVENT_FORMATTED_SMS_PP_ENV
     *	 -EVENT_PROFILE_DOWNLOAD
     */
    public Scws(){

        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
	}
    
    /**
     * Metodo llamado por el JCRE para instalar el applet.
     */
    public static void install(byte bArray[], short bOffset, byte bLength) throws ISOException {

         Scws scws = new Scws();
         InternalNativo.inicializaAplicacionRemota((byte)9);
         scws.register(bArray, (short)(bOffset+1), bArray[bOffset]);
	}
	
    /**
     * Metodo llamado por el SIM Toolkit Framework cuando se produce alguno de los eventos
     * en los que esta registrado la gestion remota de ficheros. Controla independientemente
     * del SIMView la seguridad, el fichero actual y el registro actual.
     * 
     * @param event indica el evento que ha producido la llamada al metodo.
     */
    public  void processToolkit(byte event) throws ToolkitException {
    }

    /**
     * Metodo llamado por el JCRE una vez seleccionado. Lanza siempre una ISO7816.SW_UNKNOWN
     * 
     * @param apdu Contiene el apdu para el applet.
     * 
     */
    public void process(APDU apdu){
        ISOException.throwIt(ISO7816.SW_UNKNOWN);
    }
}