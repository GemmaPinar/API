/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mmar.applets;

import javacard.framework.*;
import mmar.nativojc.InternalNativoJavaCard;
import uicc.toolkit.*;
import uicc.utilremoto.*;

public class Network_Attachment_Applet extends Applet implements AppletEvent, ToolkitInterface, ToolkitConstants {

	/**
	 * The installation parameter offsets.
	 *
	 */
	private final static byte PARAM_POOL_INTERVAL_TIME = (byte) 0x00;
	private final static byte PARAM_STATUS_TIME = (byte) 0x01;
	private final static byte PARAM_NUM_RETRY_CONFIRMATION = (byte) 0x03;
	private final static byte PARAM_CONFIGURATION = (byte) 0x04;
	private final static byte PARAM_TIMER_VALUE = (byte) 0x05;
	private final static byte PARAM_UL_TEST = (byte) 0x08;
	private final static byte PARAM_COUNTER_STATUS_NOTIF = (byte)0x09;

	//Notification Types
	private final static byte ROLLBACK_PROFILE = 0x00;
	private final static byte PROFILE_ENABLE_OK = 0x01;
	private final static byte FALLBACK_PROFILE = 0x02;
	private final static byte FIRST_NOTIF_INACTIVITY = (byte) 0xFF;
	private final static byte AUTO_CONFIRMATION = (byte) 0xFE;
// #if $ant:CHANGE_PROTOCOL_FROM_SMS_TO_HTTP_WHEN_NO_RECEIVE_CONFIRMATION == true
	private final static byte PROFILE_ENABLE_OK_CHANGE_PROTOCOL_TO_HTTP = (byte) 0xFD;
// #endif

	//Offset CONFIG_PARAMS in H_HND_CONFIG_EUICC
	private final static byte MASK_ULTEST_HTTP = 0x01;
	private final static byte MASK_FLAGNOTIF = 0x02;
	private final static byte MASK_ROLLBACK_CASE2 = 0x04;
	private final static byte MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION = 0x10;
	private final static byte MASK_PENDING_ROLLBACK_FALLBACK = 0x20;
	private final static byte MASK_FALLBACK_STATE = 0x40;
	private final static short MASK_HTTPS_NOTIF_SESSION_RESTORE = 0x80;

	//Offset CONFIG_PARAMS_2 in H_HND_CONFIG_EUICC
	private final static byte MASK_FALLBACK_LIMITED_SERVICE = 0x01;
	private final static byte MASK_FLAG_NO_NOTIFICATIONS = 0x02;
	private final static byte MASK_NA_TIMER_DISABLED = 0x40;

	/**
	 * ****************************************************************************
	 *  PRIVATE ATTRIBUTES
	 * ****************************************************************************
	 */
	
	/**
	 * The time of request pool interval.
	 *
	 */
	private static short interval = 0x0000;
	
	/**
	 * Number of status for rollback.
	 *
	 */
	private static short rollback_counter_limit = 0x0000;
	
	/**
	 * Number of status for fallback.
	 *
	 */
	private static short fallback_counter_limit = 0x04;
	
	/**
	 * Primer Terminal Profile tras la instalacion del applet
	 *
	 */
	private static byte first_TerminalProfile = 0x01;

	/**
	 * Number of retry notification.
	 *
	 */
	private static short numRetryNotification = 0x0000;

	/**
	 * Configuration byte.
	 *
	 */
	// Bit 0: Si se pone a uno se desactiva la funcionalidad de volver al perfil anterior cuando no se establece cobertura - ROLLBACK 1
	// Bit 1: Si se pone a uno se desactiva la funcionalidad de volver al perfil anterior cuando se han agotado los reintentos de las notificaciones - ROLLBACK 2
	private static short configApp = 0x0000;

	/**
	 * Number of status to send notification.
	 *
	 */
	private static byte timerValue[] = {(byte) 0x00, (byte) 0x00, (byte) 0x00};

	/**
	 * UL_TEST
	 *
	 */
	// Bit 0: Si se pone a uno se desactiva la funcionalidad de volver al perfil anterior cuando no se establece cobertura
	// Bit 1: Si se pone a uno se desactiva la funcionalidad de volver al perfil anterior cuando se han agotado los reintentos de las notificaciones
	private static short ULTest = 0x0000;

	//Contador: Almacena el numero de disparos del applet debidos al EVENT_STATUS_COMMAND (sin el mecanismo Fallback activado)
	private short[] statusCmdCounter;

	//Contador: Almacena el numero de veces que se ha enviado la notificacion
	private byte[] notificationCounter;

	//Contador: Almacena el numero de disparos del applet debidos al EVENT_STATUS_COMMAND cuando el mecanismo Fallback esta activado
	private short[] statusFallbackCounter;

	// Flag que indica que comienza el conteo de Status para el mecanismo de Fallback
	private byte[] flagStartFallbackCounter;

	// Flag que indica que se esta a la espera de la confirmacion de una notificacion
	private byte[] flagNotification;

	// Flag que indica que se ha cogido cobertura
	private byte[] flagNormalService;

	// Flag que indica que se ha enviado la primera notificacion 
	private byte firstNotification = 0x00;

	//Identificador del timer
	private byte IDTimer = (byte) 0x00;

	//Protocol for notification
	private byte notifProtocol = (byte) 0xA0;

	//Longitud del IMEI
	private byte IMEIlength = 0x00;

	//Array para almacenar el IMEI
	private static byte IMEIvalue[] = {(byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00, (byte) 0x00};

	// Numero de status que se han de producir desde que se coge red hasta que se envía la notificación
	private static byte numStatusNotif = 0;
	
	//Contador: Almacena el numero de disparos del applet debidos al EVENT_STATUS_COMMAND antes de enviar la Notification
	// despues de haber cogido cobertura
	private byte[] statusNotifCounter;

	
	/**
	 * ****************************************************************************
	 * *** PUBLIC METHODS
	 * ****************************************************************************
	 */
	// Constructor
	public Network_Attachment_Applet() {
		//Contador: Almacena el numero de disparos del applet debidos al EVENT_STATUS_COMMAND
		statusCmdCounter = JCSystem.makeTransientShortArray((short) 1, JCSystem.CLEAR_ON_RESET);

		// Flag que indica el numero de veces que se ha enviado la notificacion
		notificationCounter = JCSystem.makeTransientByteArray((short) 1, JCSystem.CLEAR_ON_RESET);

		// Flag que indica que se esta a la espera de la confirmacion de una notificacion
		flagNotification = JCSystem.makeTransientByteArray((short) 1, JCSystem.CLEAR_ON_RESET);

		// Flag que indica que se ha cogido cobertura (bit menos significativo) 
		// Tambien indica si ya se ha recibido la confirmacion o si se ha dado por confirmada (para primera notificacion)
		flagNormalService = JCSystem.makeTransientByteArray((short) 1, JCSystem.CLEAR_ON_RESET);

		//Contador: Almacena el numero de disparos del applet debidos al EVENT_STATUS_COMMAND cuando el mecanismo Fallback esta activado
		statusFallbackCounter = JCSystem.makeTransientShortArray((short) 1, JCSystem.CLEAR_ON_RESET);

		// Flag que indica que comienza el conteo de Status para el mecanismo de Fallback
		flagStartFallbackCounter = JCSystem.makeTransientByteArray((short) 1, JCSystem.CLEAR_ON_RESET);
		
		// Contador: Almacena el numero de status recibidos después de haber cogido cobertura antes de enviar la Nofitication
		statusNotifCounter = JCSystem.makeTransientByteArray((short) 1, JCSystem.CLEAR_ON_RESET);
		
		
		
	}

	/**
	 * This method installs the SAT applet.
	 *
	 * @param param The installation bytes.
	 * @param offset The offset of the relevant data.
	 * @param length The length of the relevant data.
	 *
	 * @exception ISOException.
	 *
	 * Metodo llamado por el JCRE para instalar el applet.
	 *
	 */
	public static void install(byte[] param, short offset, byte length) throws ISOException {

		// Crea una instancia del Applet
		Network_Attachment_Applet applet = new Network_Attachment_Applet();

		// Registro la instancia del Applet. Registro de los eventos asociados en el "Toolkit Registry"
		applet.register(param, (short) (offset + 1), (byte) param[offset]);

		// Set the specific parameter offset.
		// param + offset apunta a una cadena con esta informacion: LV AID + LV Privilegios + LV Application specific parameters
		short specificParameterOffset = (short) (offset + (param[offset] & 0xFF) + (param[(short) (offset + (param[offset] & 0xFF) + 1)] & 0xFF) + 3);

		//Obtenemos el intervalo entre STATUS configurado en los parametros de instalacion del applet
		interval = (short) (param[(short) (specificParameterOffset + PARAM_POOL_INTERVAL_TIME)] & (short) 0x00FF);
		//Si el intervalo configurado es cero, se modifica por el valor por defecto
		if (interval == 0x0000) {
			interval = (short) 15;
		}

		//Obtenemos el numero de STATUS necesarios para disparar el mecanismo de ROLLBACK
		rollback_counter_limit = (short) (((param[(short) (specificParameterOffset + PARAM_STATUS_TIME)] << 8) & (short) 0xFF00) + (param[(short) (specificParameterOffset + PARAM_STATUS_TIME + 1)] & (short) 0x00FF));
		//Si el numero de STATUS necesarios para disparar el ROLLBACK fue confirado a 0, se modifica por el valor por defecto
		if (rollback_counter_limit == 0x0000) {
			rollback_counter_limit = (short) 10;
		}

		//Obtenemos el numero de reintentos para notificaciones via SMS configurados inicialmente
		numRetryNotification = (short) (param[(short) (specificParameterOffset + PARAM_NUM_RETRY_CONFIRMATION)] & (short) 0x00FF);

		//Establecemos el numero de reintentos disponibles para notificaciones via SMS en el Handler H_HND_CONFI_EUICC
		ToolkitFrameworkUtil.getSetConfigParam((byte) 0x06, (byte) 0x01, (byte) numRetryNotification, (byte) 0);

		//Obtenemos la configuracion inicial de los mecanismos de ROLLBACK y FALLBACK 
		configApp = (short) (param[(short) (specificParameterOffset + PARAM_CONFIGURATION)] & (short) 0x00FF);

		//Establecemos el intervalo utilizado para la gestion de reintentos de notificaciones via SMS
		Util.arrayCopy(param, (short) (specificParameterOffset + PARAM_TIMER_VALUE), timerValue, (short) 0, (short) 3);

		//Obtenemos la configuracion relativa a modo asociado a las pruebas de UL
		ULTest = (short) (param[(short) (specificParameterOffset + PARAM_UL_TEST)] & (short) 0x00FF);

		//Obtenemos el numero de status necesarios antes de enviar notificación
		numStatusNotif = param[(short) (specificParameterOffset + PARAM_COUNTER_STATUS_NOTIF)];
		
	
		//Copy the value of bit 2 of configApp (RollBack case2) to the handle ...
		//.. H_HND_CONFIG_EUICC in the field OFFSET_CONFIG_PARAMS
		if ((byte) (configApp & 0x02) != 0x00) {
			ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) 0x01, MASK_ROLLBACK_CASE2);
		}

		//Copy the value of ULTest to the handle H_HND_CONFIG_EUICC in the field
		//OFFSET_CONFIG_PARAMS
		ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) ULTest, MASK_ULTEST_HTTP);

		//Copy the value of bit 3 of configApp [FALLBACK enable(0)/disable(1)] to the handle ...
		//.. H_HND_CONFIG_EUICC in the field OFFSET_CONFIG_PARAMS [where FALLBACK enable(1)/disable(0)]
		if ((byte) (configApp & 0x04) == 0x00) {
			ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) 0x01, MASK_FALLBACK_STATE);
		}

		//Reset the field flagNotif in the H_HND_CONFIG_EUICC 
		ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF);

		// Almacena la referencia a la entrada del Toolkit Registry de este applet
		ToolkitRegistry registro = null;

		// Obtiene la referencia a la entrada del Toolkit Registry
		// Como la llamada al metodo es posterior al applet.register(), registro tomara un valor distinto de null
		registro = ToolkitRegistrySystem.getEntry();

		// Registro del evento EVENT_PROFILE_DOWNLOAD, 0x01
		registro.setEvent(EVENT_PROFILE_DOWNLOAD);
		// Registro del evento EVENT_DOWNLOAD_LOCATION_STATUS, 0x0F
		registro.setEvent(EVENT_EVENT_DOWNLOAD_LOCATION_STATUS);
	}

	// Esta aplicacion implementa el interfaz AppletEvent
	// Cuando una aplicacion, que esta dentro de un mismo paquete con otras aplicaciones, tiene un array estatico que esta
	// referenciado, no se pueden borrar las aplicaciones que utilicen ese estatico; por eso se utiliza este metodo, que es
	// llamado antes de desinstalar una aplicacion, donde se ponen a null los estaticos de modo que el recolector de basura
	// los elimine, y de esta forma se puedan borrar las aplicaciones
	@Override
	public void uninstall() {

	}

	//Metodo que proporciona visibilidad de este applet para otros paquetes
	@Override
	public Shareable getShareableInterfaceObject(AID clientAID, byte parameter) {
		if ((clientAID == null) && (parameter == 0x01)) // Es el CAT_RE
		{
			return this;
		}

		return null;

	}

	// Metodo gestor de los eventos del Applet. LLamado por la "Triggering Entity"
	@Override
	public void processToolkit(short evento) throws ToolkitException {

		byte index = 0;
		ProactiveHandler cmdProactivo;
        AID aid =  InternalNativoJavaCard.getAID(); 
                
		//Verificamos si tenemos que borrar el campo del timer
		if((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0x00, MASK_NA_TIMER_DISABLED) != 0) && (IDTimer != 0))
		{
			IDTimer = 0;
			ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x02, (byte) 0x00, MASK_NA_TIMER_DISABLED);
		}

		// Inicializar la referencia al Proactive Handler
		try {
			cmdProactivo = ProactiveHandlerSystem.getTheHandler();
		} catch (Exception e) {

			//Gestion de reentrada (sesion proactiva en curso) para el evento TIMER_EXPIRATION
			if (evento == EVENT_TIMER_EXPIRATION) {
				ISOException.throwIt((short) 0x9300);
			}
			return;
		}
		
		// Inicializar la referencia al Proactive Response Handler
		ProactiveResponseHandler responsehandler = ProactiveResponseHandlerSystem.getTheHandler();
		// Inicializar la referencia al Envelope Handler
		EnvelopeHandler envelopeHandler;

		// Obtiene la referencia a la entrada del Toolkit Registry
		// La referencia obtenida sera la misma que la obtenida al hacer la llamada en el metodo install
		// ya que cada vez que un applet Toolkit invoca al getEntry obtiene la misma entrada
		ToolkitRegistry registro = ToolkitRegistrySystem.getEntry();

		
		if (ToolkitFrameworkUtil.getSetConfirmationFirstNotif((byte) 0x00, (byte) 0x00) == 0x02) {
			firstNotification = 2;
			ToolkitFrameworkUtil.getSetConfirmationFirstNotif((byte) 0x01, (byte) 0x03);
		}

		switch (evento) {

			// El applet responde al evento EVENT_PROFILE_DOWNLOAD
			case (EVENT_PROFILE_DOWNLOAD):

				//Si es el primer Terminal Profile tras la instalacion del applet
				if(first_TerminalProfile == 1)
				{
					//Desactivamos el flag que indica que se trata del primer terminal profile tras la instalacion del applet
					first_TerminalProfile = 0;
				}
				//Si no es el primer Terminal Profile tras la instalacion del applet hay que comprobar si alguno de los...
				//... parametros configurables a traves del comando propietario fue actualizado
				else{
					//Obtenemos el valor del campo del offset "OFFSET_TIME_INTERVAL_BETWEEN_STATUS" del handler "H_HND_CONFIG_EUICC"
					if((((short)(ToolkitFrameworkUtil.getSetConfigParam((byte) 0x03, (byte)0x00, (byte) 0, (byte) 0)) & (short)0x00FF) != interval) && 
						((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x03, (byte) 0, (byte) 0, (byte) 0)) != 0))
					{
						//Actualizamos el intervalo entre comandos STATUS
						interval = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x03, (byte) 0, (byte) 0, (byte) 0);
					}
					
					//Obtenemos el valor  del campo del offset "OFFSET_STATUS_NUMBER_FOR_ROLLBACK" del handler "H_HND_CONFIG_EUICC"
					if((((short)ToolkitFrameworkUtil.getSetConfigParam((byte) 0x04, (byte)0, (byte) 0, (byte) 0)) != rollback_counter_limit) && 
						((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x04, (byte) 0, (byte) 0, (byte) 0)) != 0))
					{
						//Actualizamos el numero de STATUS necesarios para el ROLLBACK
						rollback_counter_limit = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x04, (byte)0, (byte) 0, (byte) 0);
					}

					//Obtenemos el valor  del campo del offset "OFFSET_STATUS_NUMBER_FOR_FALLBACK" del handler "H_HND_CONFIG_EUICC"
					if(((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x05, (byte) 0, (byte) 0, (byte) 0)) != fallback_counter_limit) && 
						((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x05, (byte) 0, (byte) 0, (byte) 0)) != 0))
					{
						//Actualizamos el numero de STATUS necesarios para el ROLLBACK
						fallback_counter_limit = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x05, (byte) 0, (byte) 0, (byte) 0);
					}
				}

				//Inicializamos las variables utilizadas para la gestion de las notificaciones
				flagNotification[0] = 0;
				notificationCounter[0] = 0;
				flagNormalService[0] = 0;

				//Si estamos ante una restauracion de una sesion HTTPs asociada al proceso de notificaciones ...
				//...no hay que registrarse al evento STATUS
				if((ToolkitFrameworkUtil.getSetConfigParam((byte) 0, (byte) 0x01, (byte) 0, (byte) MASK_HTTPS_NOTIF_SESSION_RESTORE) & 0x00FF) == (MASK_HTTPS_NOTIF_SESSION_RESTORE & 0x00FF))
				{
					//Resetamos el flag que indica que estamos ante una restauracion de una sesion HTTPs asociada a notificaciones
					ToolkitFrameworkUtil.getSetConfigParam((byte) 1, (byte) 0x01, (byte) 0, (byte) MASK_HTTPS_NOTIF_SESSION_RESTORE);
                    
                    //Actualizamos la variable que indica si estamos a la espera de confirmacion 
					if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0])
                    {
						flagNotification[0] = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF);
					}
				}
				else{
					// Registro al evento EVENT_STATUS_COMMAND, 19
					// Nos registramos al PollInterval para poder luego utilizar el evento Status Command, si no no funciona el Status Command
					registro.requestPollInterval(interval);
					
					//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
					// ... and the protocol to use is HTTP set the new value
					if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
						&& (estamosEnXProtocolo((byte) 0x05) == 1))
                    {
						ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
					}
				}

				if (IDTimer != 0) {
					registro.releaseTimer(IDTimer);
					IDTimer = 0;
				}

				//Se resetea el flag que indica que hay rollback o fallback "real" (perfilAnterior != perfilActual)
				ToolkitFrameworkUtil.getSetConfigParam((byte) 1, (byte) 0x01, (byte) 0, MASK_PENDING_ROLLBACK_FALLBACK);

				break;

			// El applet responde al evento EVENT_EVENT_DOWNLOAD_LOCATION_STATUS
			case (EVENT_EVENT_DOWNLOAD_LOCATION_STATUS):

				//Se comprueba si hay un fallback o un rollback "real" (perfilAnterior != perfilActual) pendiente, si lo hubiera no hariamos caso ...
				// ... al evento EVT_DOWNLOAD_LOCATION_STATUS hasta que se produzca el rollback/fallback con su correspondiente RESET
				if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0, (byte) 0x01, (byte) 0, MASK_PENDING_ROLLBACK_FALLBACK) != MASK_PENDING_ROLLBACK_FALLBACK) {
					// Inicializar la referencia al Envelope Handler
					envelopeHandler = EnvelopeHandlerSystem.getTheHandler();

					if (envelopeHandler.findTLV(TAG_LOCATION_STATUS, (byte) 1) != ToolkitConstants.TLV_NOT_FOUND) 
					{
						// Si hay cobertura
						// Si el TLV LOCATION STATUS indica 'Normal Service'
						if (envelopeHandler.getValueByte((short) 0) == (byte) 0) 
						{

							// Se indica en un flag que se ha cogido cobertura
							flagNormalService[0] |= 1;

							// Se desactiva el mecanismo de Fallback
							flagStartFallbackCounter[0] = 0;

							//Si el protocolo utilizado por las notificaciones es HTTPS activamos el contador de status
							if (estamosEnXProtocolo((byte) 0x05) == 1) {
								ToolkitFrameworkUtil.getSetConfigParam((byte) 0x02, (byte)0, (byte) 0x01, (byte) 0x00);
							}

							// Se chequea si estamos a la espera de confirmacion, en cuyo caso no se hace nada ante este evento
							// Tambien comprobamos si ya hemos recibido la confirmacion a la notificacion en el perfil actual, en cuyo caso tampoco hacemos nada
							if ((flagNotification[0] == 0) && ((flagNormalService[0] & 0x10) != 0x10)
								&& (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte)0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) == 0)
								&& (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) == 0)) 
							{

								// Resetea el numero de STATUS COMMANDS recibidos
								statusCmdCounter[0] = 0x00;

								//Antes de enviar la notificacion habria que solicitar el IMEI (con reintentos automaticos)...
								// ... ya que el IMEI debe formar parte de los datos de la NOTIFICACION!!!!
								// Se envia un comando proactivo PROVIDE_LOCAL_INFO solicitando el IMEI del terminal
								cmdProactivo.init((byte) ToolkitConstants.PRO_CMD_PROVIDE_LOCAL_INFORMATION, (byte) 0x01, (byte) 0x82);

								for (index = 0; index < 3; index++) {
									cmdProactivo.send();

									// Se comprueba si el Result del TERMINAL RESPONSE no es un codigo de error 0x2X ...
									//.... salimos del bucle de reintento automatico
									if (((responsehandler.getGeneralResult()) & 0x00F0) != 0x20) {
										break;
									}
								}

								// Si se han agotado el numero de reintentos automaticos y sigue dando ...
								// error, se enviara la notificacion sin el IMEI
								if (((responsehandler.getGeneralResult()) & 0x00F0) <= 0x20) 
								{

									// Comprobar si se ha recibido el IMEI TAG
									if ((responsehandler.findTLV(ToolkitConstants.TAG_IMEI, (byte) 1)) != ToolkitConstants.TLV_NOT_FOUND) 
									{

										// Se comprueba si el IMEI es el mismo que el almacenado en el array
										if (responsehandler.compareValue((short) 0x00, IMEIvalue, (short) 0x00, (short) IMEIvalue.length) != 0) {

											// Si no coincide, se copia el IMEI recibido en un array de bytes que sera utilizado para la generacion de las notificaciones
											responsehandler.copyValue((short) 0x00, IMEIvalue, (short) 0x00, (short) IMEIvalue.length);
										}

										// Actualizamos la longitud del IMEI
										if (IMEIlength == 0) {
											IMEIlength = 8;
										}

										//Si no se ha recibido el IMEI
									} else if (IMEIlength != 0) {
										//Reseteamos la longitud del IMEI
										IMEIlength = 0;
									}
								} //Si se produce un error ante la solicitud del IMEI
								else {
									if (IMEIlength != 0) {
										//Reseteamos la longitud del IMEI
										IMEIlength = 0;
									}
								}

								// Resetea el numero de STATUS COMMANDS recibidos
								statusCmdCounter[0] = 0x00;

								//Si la funcionalidad de esperar un determinado numero de status antes de enviar una Notification está activada
								if ((numStatusNotif > 0)&&(estamosEnXProtocolo((byte) 0x05) == 1)) {
									statusNotifCounter[0] = 1;
									return;
								}
																	

								// Se obtiene el protocolo a usar para la notificacion
								// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
								// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
								getprotocolToUse(registro);

								// Si la conexion se ha establecido correctamente llamamos al metodo sendEUICCNotification que se encargara de enviar las notificaciones
								// Hay que crear un nuevo nativo donde se le pase como parametro el IMEIValue (es necesario para la NOTIFICACION)
								ToolkitFrameworkUtil.sendEUICCNotification(PROFILE_ENABLE_OK, IMEIvalue, IMEIlength, (byte) 0, interval);

								// Se comprueba si el sistema ha enviado realmente una notificacion o no 
								if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0, MASK_FLAG_NO_NOTIFICATIONS) == (byte) 0)
								{
									// Si realmente se envio la notificacion
								// Se marca el flag que indica que se esta a la espera de una confirmacion
								flagNotification[0] = 1;
								}

								//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
								// ... and the protocol to use is HTTP set the new value
								if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
									&& (estamosEnXProtocolo((byte) 0x05) == 1)) 
								{
									ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
								}

								if (firstNotification == (byte) 0) {
									firstNotification = 1;
								}
							} 
							//Comprobamos si la confirmacion a la notificacion ya fue recibida
							else if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) != 0) 
									|| (estamosEnXProtocolo((byte) 0x05) == 1)) {
								// Desregistramos el evento EVENT_STATUS_COMMAND
								registro.requestPollInterval((short) 0);
							}

						} // Si el TLV LOCATION STATUS indica 'Limited Service' o 'No Service'
						else {
							// Solo entrara en juego el mecanismo Fallback si previamente se ha cogido cobertura
							// y no se ha activado el conteo para el mecanismo de fallback
							if (((flagNormalService[0] & 0x01) == 1) && (flagStartFallbackCounter[0] == 0)) 
							{
								// Check H_HND_CONFIG_EUICC in the field OFFSET_CONFIG_PARAMS - MASK_FALLBACK_STATE [where FALLBACK enable(1)/disable(0)]
								if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0x00, MASK_FALLBACK_STATE) == MASK_FALLBACK_STATE) 
								{
									//If the profile enabled is fallback profile don't launch Fallback Mechanism
                                    if( ToolkitFrameworkUtil.getProfileByMode_API((byte)0x04,aid)!= ToolkitFrameworkUtil.getProfileByMode_API((byte)0x02,aid))
                                    {
										//Check H_HND_CONFIG_EUICC in the field OFFSET_CONFIG_PARAM_2 - MASK_FALLBACK_LIMITED_SERVICE if ...
										//... FALLBACK mechanism must be restricted to LIMITED SERVICE
										if((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0x00, MASK_FALLBACK_LIMITED_SERVICE) == 0) ||
											((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0x00, MASK_FALLBACK_LIMITED_SERVICE) == MASK_FALLBACK_LIMITED_SERVICE) && (envelopeHandler.getValueByte((short) 0) == (byte) 1)))
										{
	
											//Si el protocolo utilizado por las notificaciones es HTTPS deshabilitamos el contador de status de inactividad
											if (estamosEnXProtocolo((byte) 0x05) == 1) {
												ToolkitFrameworkUtil.getSetConfigParam((byte) 0x02, (byte)0, (byte) 0x00, (byte) 0x00);
											}
	
											//gotoFallBackProfile(registro);
											// Se inicia el mecanismo de Fallback
											flagStartFallbackCounter[0] = 1;
	
											// Se resetea el contador de Fallback
											statusFallbackCounter[0] = 0;
	
											// Registramos al evento EVENT_STATUS_COMMAND
											registro.requestPollInterval(interval);
										}
									}
                                  }
								}
							}
						}
					}

				break;

			// El applet responde al evento EVENT_STATUS_COMMAND
			case (EVENT_STATUS_COMMAND):

				// Si no esta activado el mecanismo de Fallback
				if (flagStartFallbackCounter[0] == 0) {
				
					//Si la funcionalidad de esperar un determinado numero de status antes de enviar Notification esta activada
					if(statusNotifCounter[0] != 0)
					{						
						//Si se ha llegado al maximo numero de status enviaremos la notificacion, en caso contrario salimos sin realizar ninguna accion
						if (statusNotifCounter[0] < (numStatusNotif + 1)) 
						{
							//Incrementamos el numero de status
							statusNotifCounter[0]++;
							return;
						}
						else
						{							
							// Se obtiene el protocolo a usar para la notificacion
							// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
							// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
							getprotocolToUse(registro);

							// Si la conexion se ha establecido correctamente llamamos al metodo sendEUICCNotification que se encargara de enviar las notificaciones
							// Hay que crear un nuevo nativo donde se le pase como parametro el IMEIValue (es necesario para la NOTIFICACION)
							ToolkitFrameworkUtil.sendEUICCNotification(PROFILE_ENABLE_OK, IMEIvalue, IMEIlength, (byte) 0, (short) 0);

							// Se comprueba si el sistema ha enviado realmente una notificacion o no 
							if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0, MASK_FLAG_NO_NOTIFICATIONS) == (byte) 0)
							{
								// Si realmente se envio la notificacion
								// Se marca el flag que indica que se esta a la espera de una confirmacion
								flagNotification[0] = 1;
							}

							//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
							// ... and the protocol to use is HTTP set the new value
							if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
								&& (estamosEnXProtocolo((byte) 0x05) == 1)) 
							{
								ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
							}

							//Se activa el flag para indicar que se ha producido la primera conexion
							if (firstNotification == (byte) 0) {
								firstNotification = 1;
							}

							//Desactivamos el flag que indica que el proceso de espera de envio de notificacion esta en curso
							statusNotifCounter[0] = 0;
						}
						return;
					}
					
					
					
					
					
					// Incrementamos el contador de disparos del applet debidos al evento EVENT_STATUS_COMMAND
					statusCmdCounter[0] = (short) (statusCmdCounter[0] + (short) 1);

					//Envio de notificaciones
					if (flagNotification[0] == 0) 
					{
						// Si es el status es inferior o igual al maximo de Status establecido
						if (statusCmdCounter[0] <= rollback_counter_limit) 
						{

							//Se solicita el IMEI. 
							// Se envia un comando proactivo PROVIDE_LOCAL_INFO solicitando el IMEI del terminal
							cmdProactivo.init((byte) ToolkitConstants.PRO_CMD_PROVIDE_LOCAL_INFORMATION, (byte) 0x01, (byte) 0x82);

							for (index = 0; index < 3; index++) {
								cmdProactivo.send();

								// Se comprueba si el Result del TERMINAL RESPONSE no es un codigo de error 0x2X ...
								//.... salimos del bucle de reintento automatico
								if (((responsehandler.getGeneralResult()) & 0x00F0) != 0x20) {
									break;
								}
							}

							// Si se han agotado el numero de reintentos automaticos y sigue dando ...
							// error, se enviara la notificacion sin el IMEI
							if (((responsehandler.getGeneralResult()) & 0x00F0) <= 0x20) 
							{

								// Comprobar si se ha recibido el IMEI TAG
								if ((responsehandler.findTLV(ToolkitConstants.TAG_IMEI, (byte) 1)) != ToolkitConstants.TLV_NOT_FOUND) 
								{

									// Se comprueba si el IMEI es el mismo que el almacenado en el array
									if (responsehandler.compareValue((short) 0x00, IMEIvalue, (short) 0x00, (short) IMEIvalue.length) != 0) 
									{

										// Si no coincide, se copia el IMEI recibido en un array de bytes que sera utilizado para la generacion de las notificaciones
										responsehandler.copyValue((short) 0x00, IMEIvalue, (short) 0x00, (short) IMEIvalue.length);
									}

									// Actualizamos la longitud del IMEI
									if (IMEIlength == 0) {
										IMEIlength = 8;
									}

								} else if (IMEIlength != 0) {
									//Reseteamos la longitud del IMEI
									IMEIlength = 0;
								}
							} //Si se produce un error ante la solicitud del IMEI
							else {
								if (IMEIlength != 0) {
									//Reseteamos la longitud del IMEI
									IMEIlength = 0;
								}
							}

							//Se envia el proactivo PROVIDE LOCAL INFO - LOCATION INFORMATION para comprobar ...
							// ... si la EUICC se ha conectado a la red
							cmdProactivo.init((byte) ToolkitConstants.PRO_CMD_PROVIDE_LOCAL_INFORMATION, (byte) 0x00, (byte) 0x82);

							for (index = 0; index < 3; index++) {
								cmdProactivo.send();

								// Se comprueba si el Result del TERMINAL RESPONSE no es un codigo de error 0x2X ...
								//.... salimos del bucle de reintento automatico
								if (((responsehandler.getGeneralResult()) & 0x00F0) != 0x20) {
									break;
								}
							}

							// Se comprueba si el TERMINAL RESPONSE esta OK
							if ((((responsehandler.getGeneralResult() & 0x00F0) == 0x00) && (responsehandler.getGeneralResult() != 0x06)) || ((responsehandler.getGeneralResult() & 0x00F0) == 0x10)) 
							{
								// Comprobar si se ha recibido el LOCATION_INFORMATION TAG
								if ((responsehandler.findTLV(ToolkitConstants.TAG_LOCATION_INFORMATION, (byte) 1)) != ToolkitConstants.TLV_NOT_FOUND) 
								{
									// Resetea el numero de STATUS COMMANDS recibidos
									statusCmdCounter[0] = 0x00;

									// Se indica en un flag que se ha cogido cobertura
									flagNormalService[0] |= 1;

									//Si la funcionalidad de esperar un determinado numero de status antes de enviar Notification esta activada
									if ((numStatusNotif > 0)&&(estamosEnXProtocolo((byte) 0x05) == 1)) 
									{
										statusNotifCounter[0] = 1;
										return;
									}

									// Se obtiene el protocolo a usar para la notificacion
									// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
									// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
									getprotocolToUse(registro);

									// Si la conexion se ha establecido correctamente llamamos al metodo sendEUICCNotification que se encargara de enviar las notificaciones
									// Hay que crear un nuevo nativo donde se le pase como parametro el IMEIValue (es necesario para la NOTIFICACION)
									ToolkitFrameworkUtil.sendEUICCNotification(PROFILE_ENABLE_OK, IMEIvalue, IMEIlength, (byte) 0, (short) 0);

									// Se comprueba si el sistema ha enviado realmente una notificacion o no 
									if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x02, (byte) 0, MASK_FLAG_NO_NOTIFICATIONS) == (byte) 0)
									{
										// Si realmente se envio la notificacion
									// Se marca el flag que indica que se esta a la espera de una confirmacion
									flagNotification[0] = 1;
									}

									//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
									// ... and the protocol to use is HTTP set the new value
									if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
										&& (estamosEnXProtocolo((byte) 0x05) == 1)) 
                                    {
										ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
									}

									//Se activa el flag para indicar que se ha producido la primera conexion
									if (firstNotification == (byte) 0) {
										firstNotification = 1;
									}

									return;
								}
							}

							// Se comprueba si ha llegado al limite de STATUS en cuyo caso se considera que se ha producido inactividad
							// Si se produce inactividad porque el perfil activo no ha sido capaz de ...
							// ... conectarse a la red.
							if (statusCmdCounter[0] == rollback_counter_limit) 
							{
								//Volvemos al perfil anterior
								gotoRollBackProfile(registro, (byte) 0x01);
							}
						}
					} //flagNotification[0] != 0 --> Estamos a la espera de recibir la CONFIRMACION de la notificacion
					// Si se produce inactividad ("x" status sin recibir la confirmacion) - REINTENTOS de notificaciones
					// Se lanza un TIMER MANAGEMENT para la gestion de los reintentos 
					else {

						//Si esta configurado el applet para la herramienta de UL, no es necesario esperar...
						//... a que se produzca inactividad para considerar como recibida la confirmacion ...
						//... a la primera notificacion
						if ((ULTest & (short) 0x01) == (short) 0x01) 
						{
							if (firstNotification == (byte) 1) 
							{
								// Resetea el numero de STATUS COMMANDS recibidos
								statusCmdCounter[0] = 0x00;

								//En caso de inactividad en la recepcion de la confirmacion de la primera conexion,
								// ... se llama al nativo para modificar el estado de la conexion y se modifica 
								// ... el flag para indicar que ya paso la primera conexion.
								firstNotification = (byte) 0x02;

								ToolkitFrameworkUtil.sendEUICCNotification(FIRST_NOTIF_INACTIVITY, null, (byte) 0, (byte) 0, (short) 0);

								//Reset the flag that indicate the system is waiting for a confirmation
								flagNotification[0] = 0;

								// Se activa el flag que indica que la notificacion se ha dado por confirmada. no se enviaran mas notificaciones
								// hasta que se produzca un cambio de perfil
								ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) 0x01, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION);

								// Desregistramos el evento EVENT_STATUS_COMMAND
								registro.requestPollInterval((short) 0);

								return;
							}
						}

						//Si se ha producido INACTIVIDAD (el servidor no envia la CONFIRMACION de la ...
						// ... NOTIFICACION durante "counter" STATUS CMD)
						if (statusCmdCounter[0] == rollback_counter_limit) 
						{
							
							if((firstNotification != (byte) 0x02) && (notificationCounter[0] >= (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x06, (byte) 0x00, (byte) numRetryNotification, (byte) 0) & 0x00FF)))
							{
								gotoRollBackProfile(registro, (byte) 0x02);
								return;
							}
							
							//Comprobamos si la confirmacion a la notifiacion ya fue recibida previamente
							if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte)0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) == 0) 
							{
								try {
									//Pedir a ME un timer y registro al evento TIMER_EXPIRATION
									IDTimer = registro.allocateTimer();

								} // Si se produce una excepcion porque no hay timer disponibles, se supende ...
								// ... el envio de notificaciones y volvemos al perfil anterior
								catch (Exception e) {
									//Volvemos al perfil anterior
									gotoRollBackProfile(registro, (byte) 0x02);

									return;
								}

								//Pedir al ME que el timer comience la cuenta del tiempo definido en "TimerValue"
								cmdProactivo.init(PRO_CMD_TIMER_MANAGEMENT, (byte) 0, (byte) 0x82);
								cmdProactivo.appendTLV(TAG_TIMER_IDENTIFIER, IDTimer);
								cmdProactivo.appendTLV(TAG_TIMER_VALUE, timerValue, (short) 0, (short) timerValue.length);

								for (index = 0; index < 3; index++) {
									cmdProactivo.send();

									// Se comprueba si el Result del TERMINAL RESPONSE no es un codigo de error 0x2X ...
									//.... salimos del bucle de reintento automatico
									if (((responsehandler.getGeneralResult()) & 0x00F0) != 0x20) {
										break;
									}
								}

								// Si se han agotado el numero de reintentos automaticos y sigue dando ...
								// error, se vuelve al perfil anterior
								if (((responsehandler.getGeneralResult()) & 0x00F0) >= 0x20) {
									
									//Se libera el timer en caso de que se produzca un error en el envio del Timer Management
									if (IDTimer != (byte) 0) {
										registro.releaseTimer(IDTimer);
										IDTimer = 0;
									}
									
									//Volvemos al perfil anterior
									gotoRollBackProfile(registro, (byte) 0x02);
								}
							}
						}
					}
				} // Si esta activado el mecanismo de Fallback
				else {
					
					//Comprobamos el estado del mecanismo de Fallback (H_HND_CONFIG_EUICC in the field OFFSET_CONFIG_PARAMS - MASK_FALLBACK_STATE [where FALLBACK enable(1)/disable(0)])
					if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0x00, MASK_FALLBACK_STATE) == MASK_FALLBACK_STATE)
					{
						
						// Se envia el proactivo PROVIDE LOCAL INFO - LOCATION INFORMATION para comprobar ...
						// ... si la EUICC se ha conectado a la red
						cmdProactivo.init((byte) ToolkitConstants.PRO_CMD_PROVIDE_LOCAL_INFORMATION, (byte) 0x00, (byte) 0x82);
	
						for (index = 0; index < 3; index++) {
							cmdProactivo.send();
	
							// Se comprueba si el Result del TERMINAL RESPONSE no es un codigo de error 0x2X ...
							//.... salimos del bucle de reintento automatico
							if (((responsehandler.getGeneralResult()) & 0x00F0) != 0x20) {
								break;
							}
						}
	
						// Se comprueba si el TERMINAL RESPONSE esta OK
						if ((((responsehandler.getGeneralResult() & 0x00F0) == 0x00) && (responsehandler.getGeneralResult() != 0x06)) || ((responsehandler.getGeneralResult() & 0x00F0) == 0x10)) {
							// Comprobar si se ha recibido el LOCATION_INFORMATION TAG
							if ((responsehandler.findTLV(ToolkitConstants.TAG_LOCATION_INFORMATION, (byte) 1)) != ToolkitConstants.TLV_NOT_FOUND) {
								// Se desactiva el mecanismo de Fallback
								flagStartFallbackCounter[0] = 0;
	
								//Si el protocolo utilizado por las notificaciones es HTTPS activamos el contador de status
								if (estamosEnXProtocolo((byte) 0x05) == 1) {
									ToolkitFrameworkUtil.getSetConfigParam((byte) 0x02, (byte)0, (byte) 0x01, (byte) 0x00);
								}
	
								//Comprobamos si la notificacion fue confirmada previamente
								if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) != 0)
								{
									//Desregistramos el evento EVENT_STATUS_COMMAND
									registro.requestPollInterval((short) 0);
								}
	
								return;
							}
						}
	
						// Si no hay informacion de red
						// Incrementamos el contador de disparos del applet debidos al evento EVENT_STATUS_COMMAND para el mecanismo de Fallback
						statusFallbackCounter[0] = (short) (statusFallbackCounter[0] + (short) 1);
	
						// Se comprueba si ha llegado al limite de STATUS
						if (statusFallbackCounter[0] == fallback_counter_limit) {
										
							// Se desactiva el mecanismo de Fallback
							flagStartFallbackCounter[0] = 0;
	
							//Si el protocolo utilizado por las notificaciones es HTTPS activamos el contador de status
							if (estamosEnXProtocolo((byte) 0x05) == 1){
								ToolkitFrameworkUtil.getSetConfigParam((byte) 0x02, (byte)0, (byte) 0x01, (byte) 0x00);
							}
	
							// Si es asi se hace Fallback
							gotoFallBackProfile(registro);
						}
					}
					//Si el mecanismo de FALLBACK esta deshabilitado
					else
					{
						// Se desactiva el mecanismo de Fallback
						flagStartFallbackCounter[0] = 0;

						//Si el protocolo utilizado por las notificaciones es HTTPS activamos el contador de status
						if (estamosEnXProtocolo((byte) 0x05) == 1) {
							ToolkitFrameworkUtil.getSetConfigParam((byte) 0x02, (byte)0, (byte) 0x01, (byte) 0x00);
						}
						
						//Comprobamos si la notificacion fue confirmada previamente
						if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) != 0)
						{
							//Desregistramos el evento EVENT_STATUS_COMMAND
							registro.requestPollInterval((short) 0);
						}
					}
				}

				break;

			case (EVENT_TIMER_EXPIRATION):

				if (IDTimer != (byte) 0) {
					registro.releaseTimer(IDTimer);
					IDTimer = 0;
				}

				//Si se ha producido un cambio de perfil en mitad de un reintento y estamos a la espera del ...
				//... REFRESH UICC RESET, se cancela el lanzamiento de los reintentos.
				if((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x07, (byte) 0, (byte) 0, (byte) 0)) == 0)
				{
					// Comprobamos si el contador de notificaciones ha llegado al limite
					if (notificationCounter[0] >= (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x06, (byte) 0x00, (byte) numRetryNotification, (byte) 0) & 0x00FF)) 
					{	
						// Volvemos al perfil anterior si no esta bloqueado el rollback
						gotoRollBackProfile(registro, (byte) 0x02);
	
						return;
					}
	
					//El applet debe dispararse tanto si el flag se ha puesto desde el applet del NA -> flagNotification = 1...
					//...como si se pone desde el codigo C al estar en una sesion HTTP -> flagNotification = 2 y ademas hay un cambio a SMS
					if ((flagNotification[0] == 1) || 
						((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0xC3) == 1) && 
						(flagNotification[0] == 2)))
					{
	
						// Incrementamos el contador de envio de notificaciones
						notificationCounter[0] = (byte) (notificationCounter[0] + (byte) 1);
	
						// Resetea el numero de STATUS COMMANDS recibidos
						statusCmdCounter[0] = 0x00;
	
						// Se obtiene el protocolo a usar para la notificacion
						// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
						// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
						getprotocolToUse(registro);
	
						// Si todavia quedan reintentos, llamamos al metodo SENDEUICCNOTIFICATION para reenviar la notificacion
						// Se utiliza el tipo de notificacion almacenado
						ToolkitFrameworkUtil.sendEUICCNotification(PROFILE_ENABLE_OK, IMEIvalue, IMEIlength, (byte) 0, (short) 0);

					}
				}
				break;

			default:

				break;
		}
	}

	@Override
	public void process(APDU apdu) {

		byte[] buffer = apdu.getBuffer();

		if (selectingApplet()) {

		}
	}

	//rollback_type: 
	//	0x01: Roolback debido a que el perfil no coge cobertura
	//	0x02: Roolback debido a que se han agotado los reintentos esperando confirmacion
	private void gotoRollBackProfile(ToolkitRegistry registro, byte rollback_type) {
		byte incSeqNumber = 0;

		//Check if the notification has been send 
		if (flagNotification[0] != 0) {
			//If the notification has been send the EUICC must increment the Notification Sequence Number
			incSeqNumber = 1;
		}

		// Resetea el contador
		notificationCounter[0] = 0x00;

		flagNotification[0] = 0;

		//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
		// ... and the protocol to use is HTTP set the new value
		if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
			&& (estamosEnXProtocolo((byte) 0x05) == 1)) 
		{
			ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
		}

		//Desregistramos el evento EVENT_STATUS_COMMAND
		registro.requestPollInterval((short) 0);

		//Si se ha producido un rollback debido a q el perfil activo no ha cogido cobertura ...
		//... se comprueba si la configuracion del applet permite ejecutar el rollback
		if (((configApp & (short) 0x01) == (short) 0x00) && (rollback_type == (byte) 0x01) && (firstNotification != (byte) 0)) {

			// Se obtiene el protocolo a usar para la notificacion
			// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
			// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
			getprotocolToUse(registro);

			ToolkitFrameworkUtil.sendEUICCNotification(ROLLBACK_PROFILE, IMEIvalue, IMEIlength, incSeqNumber, (short) 0);
		}

		if (rollback_type == (byte) 0x02) {
			// Si se ha alcanzado el numero maximo de reintentos y no se ha recibido la confirmacion se llama al metodo sendEUICCNotification
			// que cambiara de perfil para volver al perfil anterior y hara un REFRESH

			// Activamos el flag para indicar que se agotaron los reintentos sin recibir confirmacion bloqueando el envio de mas notificaciones
			// hasta que se produzca un RESET
			flagNormalService[0] |= 0x10;

// #if $ant:CHANGE_PROTOCOL_FROM_SMS_TO_HTTP_WHEN_NO_RECEIVE_CONFIRMATION == true
			//Si el protocolo utilizado por las notificaciones es SMS y esta activado esta funcionalidad, se cambia a protocolo HTTP para enviar de nuevo la notificacion
			if (estamosEnXProtocolo((byte) 0x07) == 1)
            {
				ToolkitFrameworkUtil.sendEUICCNotification(PROFILE_ENABLE_OK_CHANGE_PROTOCOL_TO_HTTP, IMEIvalue, IMEIlength, (byte) 0, (short) 0);
			}
			else
// #endif
			{
				if (firstNotification == (byte) 2) {
					// Se comprueba si el flag que indica que no se vuelva al perfil anterior en caso de agotar los reintentos de las
					// notificaciones esta desactivado
					if ((configApp & (short) 0x02) == (short) 0x00) {

						// Se obtiene el protocolo a usar para la notificacion
						// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
						// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
						getprotocolToUse(registro);

						ToolkitFrameworkUtil.sendEUICCNotification(ROLLBACK_PROFILE, IMEIvalue, IMEIlength, incSeqNumber, (short) 0);
					} else {
						// Si se han agotado los reintentos y hay que dar por confirmada la notificacion, comprobamos que no se haya dado por confirmada previamente
						if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION) == 0) {

							// Se activa el flag que indica que la notificacion se ha dado por confirmada. no se enviaran mas notificaciones
							// hasta que se produzca un cambio de perfil
							ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) 0x01, MASK_NO_MORE_RETRIES_AUTO_CONFIRMATION);

							ToolkitFrameworkUtil.sendEUICCNotification(AUTO_CONFIRMATION, IMEIvalue, IMEIlength, (byte) 1, (short) 0);
						}
					}
				}
			}
		}

		// Resetea el numero de STATUS COMMANDS recibidos
		statusCmdCounter[0] = 0x00;
	}

	private void gotoFallBackProfile(ToolkitRegistry registro) {
		byte incSeqNumber = 0;

		//Check if the notification has been send 
		if (flagNotification[0] != 0) {
			//If the notification has been send the EUICC must increment the Notification Sequence Number
			incSeqNumber = 1;
		}

		notificationCounter[0] = 0;

		flagNotification[0] = 0;

		//If the flagNotif stored in H_HND_CONFIG_EUICC is different to value of flagNotification...
		// ... and the protocol to use is HTTP set the new value
		if ((ToolkitFrameworkUtil.getSetConfigParam((byte) 0x00, (byte) 0x01, (byte) 0, MASK_FLAGNOTIF) != (byte) flagNotification[0]) 
			&& (estamosEnXProtocolo((byte) 0x05) == 1)) {
			ToolkitFrameworkUtil.getSetConfigParam((byte) 0x01, (byte) 0x01, (byte) flagNotification[0], MASK_FLAGNOTIF);
		}

		//Desregistramos el evento EVENT_STATUS_COMMAND
		registro.requestPollInterval((short) 0);

		if (IDTimer != (byte) 0) {
			registro.releaseTimer(IDTimer);
			IDTimer = 0;
		}

		// Se obtiene el protocolo a usar para la notificacion
		// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
		// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
		getprotocolToUse(registro);

		//Comprobamos si la primera notificacion fue confirmada o fue dada por confirmada (cambio de perfil sin enviar/confirmar...
		//... la primera notificacion)
		if (firstNotification == (byte) 2) {
			ToolkitFrameworkUtil.sendEUICCNotification(FALLBACK_PROFILE, IMEIvalue, IMEIlength, incSeqNumber, (short) 0);
		}

		statusCmdCounter[0] = 0;
	}

	// Metodo para determinar el protocolo a usar para las notificaciones
	//	0xA0: SMS
	//	0xA1: HTTPS
	private void getprotocolToUse(ToolkitRegistry registro) {
		// Se obtiene el protocolo a usar para la notificacion
		// En caso de que el protocolo para la notificacion sea HTTP, sera necesario desregistrar...
		// ... el applet del evento STATUS para que la inactividad sea gestionada por el sistema (Amendment_B retries)
		notifProtocol = ToolkitFrameworkUtil.getSetProtocolPriority((byte) 0x00, (byte) 0x00);

		//Si el protocolo para notificar es HTTPS
		if (notifProtocol == 0xA1) {

			//Aunque la tabla indique HTTPS, puede ser que haya habido un cambio de protocolo a SMS...
			//... y en ese caso la tabla no se actualiza
			if (ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0xC3) == 0) {
				//Desregistramos el evento EVENT_STATUS_COMMAND
				registro.requestPollInterval((short) 0);
	
				//Si hay timer solicitado se libera
				if (IDTimer != (byte) 0) {
					registro.releaseTimer(IDTimer);
					IDTimer = 0;
				}
			}
            else {
                notifProtocol = (byte) 0xA0;
            }
		}
	}
    
	// Funcion que devuelve true o false en funcion de si estamos en el protocolo que se manda por parametro...
	//... esta funcion es necesaria desde el momento en el que la tabla de prioridades no se actualiza en el caso...
	//... de que haya cambios de protocolo mediante agotamiento de reintentos...
	//...SMS - 0x07 //// HTTPS - 0x05
	byte estamosEnXProtocolo (byte protocolo) {
		short changeHTTPSToSMS = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0xC3);
		short changeSMSToHTTPS = ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0x3C);

		// Estaremos con SMS si la tabla marca como prioritario SMS y no ha habido cambio a HTTPS o si la tabla marca HTTPS pero...
		//...si que ha habido cambio de HTTPS a SMS
		if (protocolo == 0x07) {
			if (((ToolkitFrameworkUtil.getSetProtocolPriority((byte) 0x00, (byte) 0x00) == 0xA0) && (changeSMSToHTTPS == 0x00))
				|| ((ToolkitFrameworkUtil.getSetProtocolPriority((byte) 0x00, (byte) 0x00) == 0xA1) && (changeHTTPSToSMS != 0x00)))
			{
				//estamos en SMS
				//ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0x11);
				return (byte) 1;
			} else {
				//no estamos en SMS
				//ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0x22);
				return (byte) 0;
			}
		} else if (protocolo == 0x05) {
			if (((ToolkitFrameworkUtil.getSetProtocolPriority((byte) 0x00, (byte) 0x00) == 0xA0) && (changeSMSToHTTPS != 0x00))
				|| ((ToolkitFrameworkUtil.getSetProtocolPriority((byte) 0x00, (byte) 0x00) == 0xA1) && (changeHTTPSToSMS == 0x00)))
			{
				//estamos en HTTPS
				//ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0x33);
				return (byte) 1;
			} else {
				//no estamos en HTTPS
				//ToolkitFrameworkUtil.getSetConfigParam((byte) 0x0F, (byte) 0, (byte) 0, (byte) 0x44);
				return (byte) 0;
			}
		} else {
			//No existe ese protocolo
			return 0;
		}
	}
}
