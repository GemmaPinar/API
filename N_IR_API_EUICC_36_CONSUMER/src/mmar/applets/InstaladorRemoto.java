package mmar.applets;

import sim.toolkit.*;
import uicc.cat_re.*;
import javacard.framework.*;
import mmar.nativo.*;


public class InstaladorRemoto extends Applet implements ToolkitInterface{

    private ToolkitRegistry reg;
    
    /**
     * Obtengo el manejador del sistema de ficheros, registro el applet con los siguientes
     * eventos:
     *   -EVENT_FORMATTED_SMS_PP_ENV
     *   -EVENT_UNFORMATTED_SMS_CB
     *   -EVENT_UNFORMATTED_SMS_CB_CONCATENATED
     *	 -EVENT_PROFILE_DOWNLOAD
     */
    private InstaladorRemoto(){

        reg = ToolkitRegistry.getEntry();

        reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
    }
    
    /**
     * Metodo llamado por el JCRE para instalar el applet.
     */
    public static void install(byte[] buffer, short offset, byte length) throws ISOException{

        InstaladorRemoto applet = new InstaladorRemoto();

        InternalNativo.inicializaAplicacionRemota((byte)1);

        applet.register();
    }
    
    /**
     * Metodo llamado por el SIM Toolkit Framework cuando se produce alguno de los eventos
     * en los que esta registrado la gestion remota de ficheros. Controla independientemente
     * del SIMView la seguridad, el fichero actual y el registro actual.
     * 
     * @param event indica el evento que ha producido la llamada al metodo.
     */
    public void process(APDU apdu) throws ISOException{
    }
    
    /**
	 * Metodo llamado por el JCRE una vez seleccionado. Lanza siempre una ISO7816.SW_UNKNOWN
	 * 
	 * @param apdu Contiene el apdu para el applet.
	 * 
	 */
    public void processToolkit(byte event) throws ToolkitException{

        //InternalNativo.instaladorRemotoNativo(event);
    }
}