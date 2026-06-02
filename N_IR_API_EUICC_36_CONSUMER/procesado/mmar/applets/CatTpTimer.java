package mmar.applets;

import sim.toolkit.*;
import javacard.framework.*;
import mmar.nativo.*;

/**
 *  CatTPTimer
 */
public final class CatTpTimer extends Applet implements ToolkitInterface {
    
    public CatTpTimer (){
        ToolkitRegistry reg = ToolkitRegistry.getEntry();
        reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
    }
    
    /**
     * Metodo llamado por el JCRE para instalar el applet.
     */
    public static void install (byte bArray[], short bOffset, byte bLength) throws ISOException {
        CatTpTimer cat_tpTimer = new CatTpTimer ();
        InternalNativo.inicializaAplicacionRemota ((byte)5);
        InternalNativo.catTp_SetTimerAppIndex ();
        cat_tpTimer.register (bArray, (short)(bOffset + 1), bArray[bOffset]);
    }
    
    /**
     * Metodo que se ejecuta cuando se dispara el applet
     */
    public void processToolkit (byte event) throws ToolkitException {
        //InternalNativo.catTp_TimerManager();
    }
    
    /**
     * Metodo implementado por un applet generico
     */
    public void process (APDU apdu){
        
    }
    
}

