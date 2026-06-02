package uicc.cat_re;

//--------- Zona de Importaciones ----------//
// 
import uicc.toolkit.*;
// 
import sim.toolkit.*;
import uicc.utilremoto.*;
import javacard.framework.*;
import mmar.nativo.*;
// 


// 
import uicc.connection.*;
// 
import mmar.nativojc.*;
// 


// 
import uicc.usim.geolocation.GeoLocationEventListener;
// 
// 
import uicc.usim.geolocation.GeoLocationInfo;
// 
// 
import uicc.usim.suci.SUCICalculator;
import uicc.usim.suci.SUCIException;
// 
// 	
import org.globalplatform.upgrade.*;
// 
// 



public class Dispatcher {
    // Contexto del JCRE

    public static final short JCRE_CONTEXT = (short) 0x0300;
    // Offsets para indexar las variables del sistema --> Variable que son compartidas entre "C" y "J+"
    public static final byte OFFSET_PROCESSING_SEND = (byte) 0;
    public static final byte OFFSET_ENVELOPE_AVAILABILITY = (byte) 1;
    public static final byte OFFSET_ENVELOPE_RESPONSE_AVAILABILITY = (byte) 2;
    public static final byte OFFSET_ENVELOPE_AVAILABILITY_AUX = (byte) 3;
    public static final byte OFFSET_ENVELOPE_RESPONSE_AVAILABILITY_AUX = (byte) 4;
    public static final byte OFFSET_EVENTO_DISPARO = (byte) 5;
    public static final byte OFFSET_PROFILE_AVAILABLE = (byte) 6;
    public static final byte OFFSET_ISO_EXCEPTION_REPLY_BUSY = (byte) 7;
// 
    public static final byte OFFSET_ISO_EXCEPTION_6F_XX_MSB = (byte) 8;
    public static final byte OFFSET_ISO_EXCEPTION_6F_XX_LSB = (byte) 9;
// 
    // Array de Bytes que contiene variables compartidas entre "C" y  "J+" => 
    public static byte[] variablesSistema;
    // Offsets para indexar en el registro del Applet donde se almacena los Objetos:
    // --> sim.access.SIMView (2G)
    public static final byte OFFSET_FILE_SYSTEM_2G = (byte) 28;
    // --> sim.toolkit.ToolkitRegistry (2G)
    public static final byte OFFSET_REF_TOOLKIT_REG_2G = (byte) 30;
    // --> uicc.toolkit.ToolkitRegistry (3G)
    public static final byte OFFSET_REF_TOOLKIT_REG_3G = (byte) 32;
    // --> Evento del cat-tp
    public static final byte EVENT_FORMATTED_SDU_CAT_TP = (byte) 62;
    public static final byte EVENT_UNFORMATTED_SDU_CAT_TP = (byte) 63;
    public static final byte EVENT_CAT_TP_LINK_SIGNAL = (byte) 64;

//





    
    //--------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al sim.toolkit.processToolkit
    //--------------------------------------------------------------------------------------------------
    public static void triggerApplet2G() {

        sim.toolkit.ToolkitInterface appletToolkit;	// Obtengo una referencia al ToolkitInterface

        appletToolkit = (sim.toolkit.ToolkitInterface) InternalNativo.getToolkitInterface();

        try {
            appletToolkit.processToolkit(variablesSistema[OFFSET_EVENTO_DISPARO]);
        } catch (Throwable e) {
        }
    }

// 
    //---------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al uicc.toolkit.processToolkit
    //---------------------------------------------------------------------------------------------------
    public static void triggerApplet3G() {
		
		short event;

        uicc.toolkit.ToolkitInterface appletToolkit;	// Obtengo una referencia al ToolkitInterface

        appletToolkit = (uicc.toolkit.ToolkitInterface) InternalNativo.getToolkitInterface();

		event = (short) variablesSistema[OFFSET_EVENTO_DISPARO];

		if (variablesSistema[OFFSET_EVENTO_DISPARO] <= (byte) 0x83)
		{
			event &= (short)0x00FF;
		}

        try {

            appletToolkit.processToolkit(event);
        } catch (ISOException e) {

            // Si el applet ha lanzado una ISOException con codigo de razon 9300 --> Se avisa al CatRe para
            // que envie un status word de 9300 y aborte el resto de la ejecucion.
            if (e.getReason() == (short) 0x9300) {

                variablesSistema[OFFSET_ISO_EXCEPTION_REPLY_BUSY] = (byte) 0x01;
            }
// 
// 
            // Si el applet ha lanzado una ISOException con codigo de raz�n 6FXX y el evento es el
            // EVENT_FORMATTED_SMS_PP_ENV --> Se avisa al CatRe para que envie un status word de 6FXX
            // y aborte el resto de la ejecucion.
            if (((e.getReason() & (short) 0x6F00) == (short) 0x6F00) && (variablesSistema[OFFSET_EVENTO_DISPARO] == uicc.usim.toolkit.ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV)) {

                variablesSistema[OFFSET_ISO_EXCEPTION_6F_XX_LSB] = (byte) (e.getReason() & 0x00FF);
                variablesSistema[OFFSET_ISO_EXCEPTION_6F_XX_MSB] = (byte) ((e.getReason() & 0xFF00) >> 8);
            }
// 
// 
        } catch (Throwable e) {
        }
    }
// 

// 



















    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al uicc.utilremoto.plugInInterface
    //-------------------------------------------------------------------------------------------------------
    public static void triggerRemoteSecurity() {

        //SecureRemoteInterface  securityDomain;
        Applet securityDomain;
        byte[] bufferInOut;
        short offset;
        short length;
        byte result;

        securityDomain = InternalNativo.getSecurityInterface();
        bufferInOut = InternalNativo.getSecurityBuffer();
        offset = InternalNativo.getSecurityOffset();
        length = InternalNativo.getSecurityLength();

        try {
            result = (byte) ((SecureRemoteInterface) securityDomain).processRemoteSecurity((byte[]) bufferInOut, offset, length);
            InternalNativo.setResultRemoteInterface((byte) result);
        } catch (Throwable e) {
            InternalNativo.setResultRemoteInterface((byte) -1);
        }
    }

// 



















// 
    //------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al uicc.connection.Observer
    //------------------------------------------------------------------------------------------------
    public static void triggerCATTP() {

        Observer obs;

        // Se obtiene el objeto Observer para ser invocado
        obs = (uicc.connection.Observer) InternalNativo.CatTpObserverObject();

        try {
            obs.eventObserved((uicc.connection.Event) InternalNativo.CatTpEventObject());
        } catch (ClassCastException ex) {
        }
    }
// 

// 

































































// 
    //-----------------------------------------------------------------------------------------------
    // Metodo estatico que es invocado por el CAT-RE cuando quiere disparar al uicc.usim.Geolocation
    //-----------------------------------------------------------------------------------------------
    public static void triggerGEOLOCATIONLISTENER() 
    {
        // Se obtiene el objeto GeoLocationEventListener para ser invocado.
        GeoLocationEventListener geoLocationEventListener = (GeoLocationEventListener) 
                InternalNativo.GEO_API_get_set_GeoLocationObject((byte)5, (Object)null); 
        
        GeoLocationInfo geoLocationInfo = (GeoLocationInfo) 
                InternalNativo.GEO_API_get_set_GeoLocationObject((byte)2, (Object)null); 
        
        try
        {
            // Cualquier excepcion producida se ignora.
            geoLocationEventListener.processGeoLocationEventListener(geoLocationInfo);
            
        } catch (Exception e) {}
    }
// 

// 
    //-----------------------------------------------------------------------------------------------
    // Metodo estatico que es invocado por el CAT-RE cuando quiere disparar al uicc.usim.suci
    //-----------------------------------------------------------------------------------------------
    public static void triggerSUCI()
    {
        SUCICalculator suciCal;  
        // Usamos el buffer de comunicaciones que tiene como longitud maxima para enviar respuesta 255 bytes
        // Como offset ponemos 5 para colocar los datos detras de la cabecera.
        byte[] buffer = InternalNativo.getAppBuffer();
        short bOffset = 0x0005;
        short bLengthOUT = (short) (0x00FF - bOffset);
		short bLength = bLengthOUT;

        suciCal = (SUCICalculator) InternalNativo.getSUCIAppInterface();

        try {
			// Llamamos al metodo del applet
            bLengthOUT = suciCal.getSUCI(buffer, bOffset, bLengthOUT);
			if ((bLengthOUT < 0) || (bLengthOUT > bLength))
			{
				// Tamaño de la respuesta es mayor que el buffer de comunicaciones
				InternalNativo.SUCI_API_getSUCI(buffer, (short)0x6985, (short)0x6985);
			} else 
			{
				// Respuesta normal
				InternalNativo.SUCI_API_getSUCI(buffer, bOffset, bLengthOUT);
			}
        } catch (Throwable e) {
			//Si ocurre alguna excepcion, el calculo del SUCI lo hace la USIM
			InternalNativo.SUCI_API_getSUCI(buffer, (short)0x6985, (short)0x6985);
        }
    }
//     

// 	
public static short triggerELFUpgrade()
   {
		Object exampleElementApp;
		Element exampleElement;
		exampleElementApp = (Object) InternalNativoJavaCard.getELFHandler();
        if (exampleElementApp instanceof OnUpgradeListener) {
            switch (InternalNativoJavaCard.getELFState()) {
                //SAVE
				case 0:
					try{
							exampleElement = ((OnUpgradeListener) exampleElementApp).onSave();
							InternalNativoJavaCard.setELFElement(exampleElement);
							}catch (ISOException e) { 
                            ISOException.throwIt(e.getReason()); 
                            return  e.getReason();       
                        }                                   
                        break;

                //RESTORE
                case 1:
                    try{
                            exampleElement = (Element) InternalNativoJavaCard.getELFElement();
                            if(exampleElement!= null)
                                    ((OnUpgradeListener) exampleElementApp).onRestore(exampleElement);
						}catch (ISOException e) { 
							ISOException.throwIt(e.getReason()); 
							return  e.getReason();       
                        }
                        break;
                //onCleanup
                case 3:
                    try{
							((OnUpgradeListener) exampleElementApp).onCleanup();
						}catch (ISOException e) { 
							ISOException.throwIt(e.getReason()); 
							return  e.getReason();       
						}
                        break;

                //onConsolidate
                case 4:	
                    try{
                            ((OnUpgradeListener) exampleElementApp).onConsolidate();
                        }catch (ISOException e) { 
                            ISOException.throwIt(e.getReason()); 
                            return  e.getReason();       
                        }
                        break;

                           default:
									ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
									return  ISO7816.SW_CONDITIONS_NOT_SATISFIED; 
                   }
           }
           return 0;
   }
// 

// 



































































 
        
    //------------------------------------------------------------
    // Metodo Estatico que se encarga de lanzar las exceptiones 2G
    //------------------------------------------------------------
    public static short lanzaExcepcion2G(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {

            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {

            case (short) 0xC000:
            case (short) 0x8004:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));


            case (short) 0xA000:
            case (short) 0x8008:
                TransactionException.throwIt(TransactionException.BUFFER_FULL);


            case (short) 0x9900:
            case (short) 0x8002:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));


            case (short) 0x8400:
            case (short) 0x8006:
                throw ((SecurityException) InternalNativoJavaCard.getSystemException((byte) 6));


            default:
                sim.toolkit.ToolkitException.throwIt((short) -res);
        }

        return ((short) 0);
    }

// 
    //------------------------------------------------------------
    // Metodo Estatico que se encarga de lanzar las exceptiones 3G
    //------------------------------------------------------------
    public static short lanzaExcepcion3G(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {

            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {

            case (short) 0xC000:
            case (short) 0x8004:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));


            case (short) 0xA000:
            case (short) 0x8008:
                TransactionException.throwIt(TransactionException.BUFFER_FULL);


            case (short) 0x9900:
            case (short) 0x8002:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));


            case (short) 0x8400:
            case (short) 0x8006:
                throw ((SecurityException) InternalNativoJavaCard.getSystemException((byte) 6));


            case (short) 0xA100:
                APDUException.throwIt(APDUException.BAD_LENGTH);


            case (short) 0xA200:
                SystemException.throwIt(SystemException.ILLEGAL_VALUE);


            default:
                uicc.toolkit.ToolkitException.throwIt((short) -res);
        }

        return ((short) 0);
    }
// 

// 































// 
    public static short lanzaExcepcionCATTP(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {

            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {

            case (short) 0xC000:
            case (short) 0x8004:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));

            case (short) 0x9900:
            case (short) 0x8002:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));

            case (short) 0x8400:
            case (short) 0x8006:
                throw ((SecurityException) InternalNativoJavaCard.getSystemException((byte) 6));

            default:
                uicc.connection.ConnectionException.throwIt((short) -res);
        }

        return ((short) 0);
    }
// 

// 



































// 
    public static short lanzaExcepcionGEO(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {

            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {

            case (short) 0xC000:
            case (short) 0x8004:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));

            case (short) 0x9900:
            case (short) 0x8002:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));

            case (short) 0xA000:
            case (short) 0x8008:
                TransactionException.throwIt(TransactionException.BUFFER_FULL);

            case (short) 0x8400:
            case (short) 0x8006:
                throw ((SecurityException) InternalNativoJavaCard.getSystemException((byte) 6));

            default:
                uicc.usim.geolocation.GeoLocationException.throwIt((short) -res);
        }

        return ((short) 0);
    }
// 

//     
    public static short lanzaExceptionSUCI(short res) {
        
        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {
            return (res);
        }
        
        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {
            
            case (short) 0xC000:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));                
                
            case (short) 0xA200:
                SystemException.throwIt(SystemException.ILLEGAL_VALUE);

            default:
                uicc.usim.suci.SUCIException.throwIt((short) -res);
        }
        
        return ((short) 0);
    }
//  
    
// 































    
    
}


