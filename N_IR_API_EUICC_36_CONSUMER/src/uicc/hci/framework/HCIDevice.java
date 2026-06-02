/******************************************************************************
 *
 ******************************************************************************/
package uicc.hci.framework;

import javacard.framework.*;
import mmar.nativo.InternalNativo;
import uicc.cat_re.ClassCardEmulationMessage;
import uicc.cat_re.ClassCardEmulationService;
import uicc.cat_re.ClassConnectivityService;
import uicc.cat_re.ClassConnectivityMessage;
import uicc.cat_re.ClassReaderMessage;
import uicc.cat_re.ClassReaderService;
import uicc.cat_re.Dispatcher;

/**
 * This class provides a factory to retrieve objects instances that implement sub
 * interfaces of <code>HCIService</code>.
 *
 **/
public final class HCIDevice {

    /** Identifies the service object for reader mode functionality */
    public final static short READER_SERVICE_ID = (short)2;
   
    /** Identifies the service object for card emulation mode functionality */
    public static final short CARD_EMULATION_SERVICE_ID = (short)3;
    
    /** Identifies the service object for connectivity functionality */
    public final static short CONNECTIVITY_SERVICE_ID = (short)4;

    /** UICC is activated in low power mode */
    public final static byte LOW_POWER_MODE = (byte)0x00;
    
    /** UICC is activated in full power mode */
    public final static byte FULL_POWER_MODE = (byte)0x01;
    

    /**
     * private constructor
     **/
    private HCIDevice() {
    }


    /**
     * This method is used to retrieve an instances that implement one of <code>HCIService</code>
     * subinterfaces defined in this specification.
     * <P>
     * This method returns <code>null</code> if the <code>Applet.register()</code> method has not yet
     * been invoked.
     *
     * @param serviceID shall be one of the constants (*)_SERVICE_ID defined 
     * in this class.
     * @return reference to the permanent JCRE entry point object of the <code>HCIService</code> or
     *         <code>null</code> if not yet registered.
     * @throws HCIException with reason:
     * <ul>
     * <li>HCI_ACCESS_NOT_GRANTED if access to the indicated service is
     * not permitted for the Applet
     * <li>HCI_SERVICE_NOT_AVAILABLE if the requested service type is not available
     * </ul>
     * @exception SystemException with the following reason code: <ul>
     *      <li><code>ILLEGAL_VALUE</code> <ul><li>if the serviceID does not match with the predefined values</li></ul>
     *
     */
    public static HCIService getHCIService(short serviceID) throws HCIException, SystemException {
        
        // Se comprueba que el metodo se ejecute cuando ya se ha procesado el metodo register
        if (InternalNativo.registerOK()==(short)0x0001){
            return null;
        }
        
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_checkHCIService(serviceID));
        
        switch (serviceID){
            
            case CARD_EMULATION_SERVICE_ID: 
                
                // Se obtiene el servicio para card emulation almacenado en el array HCI_API_INFO (el servicio se crea por ini)
                ClassCardEmulationService cemServ = (ClassCardEmulationService)InternalNativo.HCI_API_get_HCIService((byte)0); 

                // Se retorna el Service...
                return cemServ; 
                
            case CONNECTIVITY_SERVICE_ID: 
                
                // Se obtiene el servicio para connectivity almacenado en el array HCI_API_INFO (el servicio se crea por ini)
                ClassConnectivityService conServ = (ClassConnectivityService)InternalNativo.HCI_API_get_HCIService((byte)1); 

                // Se retorna el Service...
                return conServ; 
                
            case READER_SERVICE_ID: 
                
                // Se obtiene el servicio para reader almacenado en el array HCI_API_INFO (el servicio se crea por ini)
                ClassReaderService remServ = (ClassReaderService)InternalNativo.HCI_API_get_HCIService((byte)2); 

				// Se retorna el Service...
                return remServ; 
                
            default: 
                SystemException.throwIt(SystemException.ILLEGAL_VALUE);
                return null;
        }
    }
        
    
    /**
     * This method returns the current power mode of the UICC as defined in TS 102 613.
     * Possible values are:
     * <ul>
     * <li>LOW_POWER_MODE</li>
     * <li>FULL_POWER_MODE</li>
     * </ul>
     * @return the current power mode or -1 if the power mode can not be retrieved
     */
    public static byte getPowerMode() { 
        
        return InternalNativo.HCI_API_getPowerMode(); 
    }


    /**
     * This method is used to retrieve information about the availability of a HCIService
     * more related to user interface
     *
     * @param serviceID shall be one of the constants (*)_SERVICE_ID defined in this class
     * @return (byte)0x00 if the service is available and can be used
     *         otherwise bit values set to
     *              <ul>
     *              <li> bit 0 set: interface not supported by terminal
     *              <li> bit 1 set: service not supported by terminal
     *              <li> bit 2 set: access not allowed for Applet
     *              <li> bit 3 set: HCI interface currently disabled in UICC
     *              </ul>
     */
    public static byte isHCIServiceAvailable(short serviceID) {
    
        return InternalNativo.HCI_API_isHCIServiceAvailable(serviceID); 
    }
}

