package uicc.cat_re;

//--------- Zona de Importaciones ----------//
// #if $ant:API_REL6_CATRE == true
import uicc.toolkit.*;
// #endif
import sim.toolkit.*;
import uicc.utilremoto.*;
import javacard.framework.*;
import mmar.nativo.*;
// #if $ant:SCWS == true
import uicc.scws.*;
// #endif
// #if $ant:CATTP_API == true
import uicc.connection.*;
// #endif
import mmar.nativojc.*;
// #if $ant:NoApiGP == false
import org.globalplatform.*;
// #endif
// #if $ant:GEOLOCATION_REL13 == true
import uicc.usim.geolocation.GeoLocationEventListener;
// #endif
// #if $ant:GEOLOCATION == true
import uicc.usim.geolocation.GeoLocationInfo;
// #endif
// #if $ant:SUCI_REL15 == true
import uicc.usim.suci.SUCICalculator;
import uicc.usim.suci.SUCIException;
// #endif
// #if $ant:ELF_UPGRADE == true	
import org.globalplatform.upgrade.*;
// #endif
// #if $ant:API_SUSPEND_MECHANISM == true
import uicc.suspendresume.*;
// #endif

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
// #if $ant:API_REL7_CATRE == true
    public static final byte OFFSET_ISO_EXCEPTION_6F_XX_MSB = (byte) 8;
    public static final byte OFFSET_ISO_EXCEPTION_6F_XX_LSB = (byte) 9;
// #endif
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

//#if $ant:API_SUSPEND_MECHANISM == true
    //Offsets para recoger los tiempos con getBuffer
    public static final byte OFF_MIN_TIME_VAL  = (byte) 1;
    public static final byte OFF_MAX_TIME_UNIT = (byte) 2;
    public static final byte OFF_MAX_TIME_VAL  = (byte) 3;
	
//#endif    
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

// #if $ant:API_REL6_CATRE == true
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
// #endif
// #if $ant:API_REL7_CATRE == true
            // Si el applet ha lanzado una ISOException con codigo de raz�n 6FXX y el evento es el
            // EVENT_FORMATTED_SMS_PP_ENV --> Se avisa al CatRe para que envie un status word de 6FXX
            // y aborte el resto de la ejecucion.
            if (((e.getReason() & (short) 0x6F00) == (short) 0x6F00) && (variablesSistema[OFFSET_EVENTO_DISPARO] == uicc.usim.toolkit.ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV)) {

                variablesSistema[OFFSET_ISO_EXCEPTION_6F_XX_LSB] = (byte) (e.getReason() & 0x00FF);
                variablesSistema[OFFSET_ISO_EXCEPTION_6F_XX_MSB] = (byte) ((e.getReason() & 0xFF00) >> 8);
            }
// #endif
// #if $ant:API_REL6_CATRE == true
        } catch (Throwable e) {
        }
    }
// #endif

// #if $ant:WIB == true
    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al uicc.utilremoto.plugInInterface
    //-------------------------------------------------------------------------------------------------------
    public static void triggerPlugIn() {

        //PlugInInterface  Plug;
        Applet Plug;
        byte[] bufferInOut;

        Plug = InternalNativo.getPlugInInterface();
        bufferInOut = InternalNativo.getPlugInBuffer();

        try {
            ((PlugInInterface) Plug).executePlugIn((byte[]) bufferInOut);
        } catch (Throwable e) {
        }
    }
// #endif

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

// #if $ant:NoApiGP == false
    public static void triggerStoreData() {

        Application app;
        byte[] bufferInOut;
        short offset;
        short length;

        app = (Application) InternalNativo.getAppInterface();
        bufferInOut = InternalNativo.getAppBuffer();
        offset = InternalNativo.getAppOffset();
        length = InternalNativo.getAppLength();

        try {
            app.processData((byte[]) bufferInOut, offset, length);
        } catch (Throwable e) {
        }
    }
// #endif

// #if $ant:CATTP_API == true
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
// #endif

// #if $ant:SCWS == true
    //-----------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado por el catre cuando quiere disparar al uicc.scws.ScwsExtension
    //-----------------------------------------------------------------------------------------------
    public static void triggerSCWS() {

        ScwsExtension scws;
        HttpRequest request = null;
        HttpResponse response = null;

        // Se obtiene el objeto ScwsExtension para ser invocado
        scws = (uicc.scws.ScwsExtension) InternalNativo.SCWSExtensionObject();

        request = (HttpRequest) InternalNativo.getHttpRequest();
        if (request == null) {
            request = new ClassHttpRequest();
            InternalNativo.setHTTPObjectAsJCREEntryPoint(request, (byte) 0);
        }

        response = (HttpResponse) InternalNativo.getHttpResponse();
        if (response == null) {
            response = new ClassHttpResponse();
            InternalNativo.setHTTPObjectAsJCREEntryPoint(response, (byte) 1);
        }

        try {
            // Se obtiene el comando http
            switch (InternalNativo.httpCommand()) {
                case 1:
                    scws.doGet(request, response);
                    break;
                case 2:
                    scws.doHead(request, response);
                    break;
                case 3:
                    scws.doDelete(request, response);
                    break;
                case 4:
                    scws.doPut(request, response);
                    break;
                case 5:
                    scws.doPost(request, response);
                    break;
                case 6:
                    scws.doOptions(request, response);
                    break;
                case 7:
                    scws.doTrace(request, response);
                    break;
            }
        } // Si se produce algun tipo de excepcion en el servlet el SCWS envia un Internal Server Error. Este error se enviara
        // siempre y cuando el servlet sea un content provider
        catch (ScwsException ee) {

            if (ee.getReason() == ScwsException.METHOD_NOT_SUPPORTED) {
                InternalNativo.sendError(ScwsConstants.SC_METHOD_NOT_ALLOWED, (byte) 0x03);
            } else {
                InternalNativo.sendError(ScwsConstants.SC_INTERNAL_SERVER_ERROR, (byte) 0x03);
            }
        } catch (Exception e) {

            InternalNativo.sendError(ScwsConstants.SC_INTERNAL_SERVER_ERROR, (byte) 0x03);
        }
    }
// #endif

// #if $ant:GEOLOCATION_REL13 == true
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
// #endif

// #if $ant:SUCI_REL15 == true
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
// #endif    

// #if $ant:ELF_UPGRADE == true	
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
// #endif

// #if $ant:API_SUSPEND_MECHANISM == true	
    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado para disparar al uicc.suspendresume.suspendRequest
    //-------------------------------------------------------------------------------------------------------	
    public static short triggerSuspendRequest() {

        SuspendMechanism suspendInterface;
        short timeMaxApplet;

        //Get Applet Object
        suspendInterface = (SuspendMechanism) InternalNativo.getSuspendMechanismInterface();

        //It's instanced and intialize bufferDatosIO in order to get time values and units
        byte[] apduBuffer = InternalNativo.getAppBuffer();

        //Call suspend Request with minTime and maxTime
        timeMaxApplet = suspendInterface.suspendRequest(apduBuffer[ISO7816.OFFSET_CDATA], apduBuffer[ISO7816.OFFSET_CDATA + OFF_MIN_TIME_VAL],
                apduBuffer[ISO7816.OFFSET_CDATA + OFF_MAX_TIME_UNIT], apduBuffer[ISO7816.OFFSET_CDATA + OFF_MAX_TIME_VAL]);

        //If suspendRequest returns SUSPEND_REQUEST_REJECTED returns 0
        if (timeMaxApplet < 0) {
            return timeMaxApplet;
        }

        return timeMaxApplet;
    }

    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado para disparar al uicc.suspendresume.suspendOperation
    //-------------------------------------------------------------------------------------------------------	
    public static void triggerSuspendOperation() {

        SuspendMechanism suspendInterface;

        //Get Applet Object
        suspendInterface = (SuspendMechanism) InternalNativo.getSuspendMechanismInterface();

        //It's instanced and intialize bufferDatosIO in order to get time values and units
        byte[] apduBuffer = InternalNativo.getAppBuffer();

        //Call suspend Operation 
        try {
            suspendInterface.suspendOperation(apduBuffer[ISO7816.OFFSET_CDATA + OFF_MAX_TIME_UNIT], apduBuffer[ISO7816.OFFSET_CDATA + OFF_MAX_TIME_VAL]);

        } catch (Exception e) {
            //Exceptions thrown by this method are caught by the UICC runtime environment and ignored.
        }

    }

    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado para disparar al uicc.suspendresume.resumeIndication
    //-------------------------------------------------------------------------------------------------------		
    public static void triggerResumeIndication() {

        SuspendMechanism suspendInterface;
        //Get Applet Object
        suspendInterface = (SuspendMechanism) InternalNativo.getSuspendMechanismInterface();

        //Call resume Indication
        try {
            suspendInterface.resumeIndication();

        } catch (Exception e) {
            //Exceptions thrown by this method are caught by the UICC runtime environment and ignored.
        }

    }
// #endif 
        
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

// #if $ant:API_REL6_CATRE == true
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
// #endif

// #if $ant:SCWS == true
    public static short lanzaExcepcionSWCS(short res) {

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
                uicc.scws.ScwsException.throwIt((short) -res);
        }

        return ((short) 0);
    }
// #endif

// #if $ant:CATTP_API == true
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
// #endif

// #if $ant:HCI == true
    public static short lanzaExcepcionHCI(short res) {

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

            case (short) 0xA200:
                SystemException.throwIt(SystemException.ILLEGAL_VALUE);

            default:
                uicc.hci.framework.HCIException.throwIt((short) -res);
        }

        return ((short) 0);
    }
// #endif

// #if $ant:GEOLOCATION == true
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
// #endif

// #if $ant:SUCI_REL15 == true    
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
// #endif 
    
// #if $ant:API_SUSPEND_MECHANISM == true	
    //-------------------------------------------------------------------------------------------------------
    // Metodo Estatico que es invocado para gestionar las Excepciones de mecanismo Suspend
    //-------------------------------------------------------------------------------------------------------	
    public static short lanzaExcepcionSuspend(short res) {

        // Si el valor no es negativo --> Se retorna lo que se indique por parametro
        if (res >= 0) {

            return (res);
        }

        // Si el valor es negativo --> Se lanza una excepcion
        switch (res) {

            case (short) 0xC000:
                throw ((NullPointerException) InternalNativoJavaCard.getSystemException((byte) 5));

            case (short) 0x9000:
                throw ((ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException((byte) 1));

            //Lanza las excepciones 
            // 0x8001 UNEXPECTED_TIME_UNIT
            // 0x8002 UNEXPECTED_COMPARE	
            // 0x8003 UNEXPECTED_OVERFLOW		
            default:
                SuspendException.throwIt((short) -res);
        }
        //Devuelve 0 si se trata de una excepción de tipo SuspendException
        return ((short) 0);
    }

// #endif    
    
}

