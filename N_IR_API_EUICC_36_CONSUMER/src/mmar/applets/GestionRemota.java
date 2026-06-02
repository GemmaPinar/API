package mmar.applets;

import sim.toolkit.*;
import sim.access.*;
import javacard.framework.*;
import uicc.cat_re.*;
import mmar.nativo.*;
/**
*Clase encargada de la gestion remota de ficheros mediante el mecanismo dataDownLoad.
*Los comandos que se permiten estan definidos en la norma 3.48.
*El manejo de los pines afecta el estado de los pines de la tarjeta.
*
*
*@see EditHandler
*@see EnvelopeHandler
*@see EnvelopeResponseHandler
*@see MEProfile
*@see ProactiveHandler
*@see ProactiveResponseHandler
*@see SIMSystem
*@see SIMView
*@see SIMViewException
*@see ToolkitConstants
*@see ToolkitException
*@see ToolkitInterface
*@see ToolkitRegistry
*@see ViewHandler
*/
public class GestionRemota extends javacard.framework.Applet implements sim.toolkit.ToolkitInterface{


    /**
     * Obtengo el manejador del sistema de ficheros, registro el applet con los siguientes
     * eventos:
     *   -EVENT_FORMATTED_SMS_PP_ENV
     *   -EVENT_UNFORMATTED_SMS_CB
     *   -EVENT_UNFORMATTED_SMS_CB_CONCATENATED
     *	 -EVENT_PROFILE_DOWNLOAD
     */
    public GestionRemota(){

        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
        reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
        
        
    }
    
    /**
     * Metodo llamado por el JCRE para instalar el applet.
     */
    public static void install(byte bArray[], short bOffset, byte bLength) throws ISOException {

         GestionRemota gestionRemota = new GestionRemota();

         InternalNativo.inicializaAplicacionRemota((byte)1);

         gestionRemota.register(bArray, (short)(bOffset+1), bArray[bOffset]);
   
// #if $ant:API_REL7_CATRE == true
         uicc.toolkit.ToolkitRegistry regUSIM = uicc.toolkit.ToolkitRegistrySystem.getEntry();
         regUSIM.setEvent(uicc.usim.toolkit.ToolkitConstants.EVENT_FORMATTED_USSD);
// #endif
         
	}
	
    /**
     * Metodo llamado por el SIM Toolkit Framework cuando se produce alguno de los eventos
     * en los que esta registrado la gestion remota de ficheros. Controla independientemente
     * del SIMView la seguridad, el fichero actual y el registro actual.
     * 
     * @param event indica el evento que ha producido la llamada al metodo.
     */
    public  void processToolkit(byte event) throws ToolkitException {

        //InternalNativo.ejecutarComandosRemotos(event);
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