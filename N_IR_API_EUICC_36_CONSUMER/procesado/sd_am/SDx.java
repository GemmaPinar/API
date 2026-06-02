/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sd_am;

import javacard.framework.AID;
import javacard.framework.APDU;
import javacard.framework.Applet;
import javacard.framework.AppletEvent;
import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import javacard.framework.JCSystem;
import javacard.framework.MultiSelectable;
import javacard.framework.Shareable;
import javacard.framework.Util;
//BRs: V.PERT.SkipExceptionOnSCProcessSecurity v2.0
import mmar.nativojc.InternalNativoJavaCard;
import org.globalplatform.*;
import org.globalplatform.GPSystem;
import org.globalplatform.openprocessor.OpenSystem;
import sim.toolkit.ToolkitConstants;
import sim.toolkit.ToolkitException;
import sim.toolkit.ToolkitInterface;
import sim.toolkit.ToolkitRegistry;

// 






/**
 *
 * @author globalPlatform.Group
 */
public class SDx extends Applet implements Personalization, MultiSelectable, SecureChannel, SecureChannelx,SecureChannelx2, AppletEvent, ToolkitInterface, GlobalService
        // Amendment B SCP81
        //		
        , HTTPAdministration // 
{

	protected OpenSystem systemService;
	Authority CASD = null;
	GlobalService GS = null;
	// commands
	final byte INITIALIZE = (byte) 0x50;
	final byte EXTERNAL = (byte) 0x82;
	final byte STORE_DATA = (byte) 0xE2;
// 









	// Eventos 
	public final byte EVENT_PROCESA_SEGURIDAD_SSD_81 = -6;
	public final byte EVENT_PROCESA_OPEN_COMMAND = -4;
	public static final short CONTEXTO_JCRE = (short) 0x0300;
	public final short GLOBAL_PIN_IDENTIFIER = 0x0011;
	
	final static byte[] SSD_AID = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x01, (byte) 0x51,
		(byte) 0x53, (byte) 0x50, (byte) 0x41};
	
	final static byte[] CASD_AID = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x01, (byte) 0x51,
		(byte) 0x53, (byte) 0x50, (byte) 0x43, (byte) 0x41, (byte) 0x53, (byte) 0x44, (byte) 0x00};

// 
    private static final byte EVENT_FORMATTED_SDU_CAT_TP = (byte) 0x3E;
// 
    
	// toolkit registry for remote application
	protected ToolkitRegistry reg;

	/**
	 * Installs this applet.
	 *
	 * @param bArray the array containing installation parameters
	 * @param bOffset the starting offset in bArray
	 * @param bLength the length in bytes of the parameter data in bArray
	 */
	public static void install(byte[] bArray, short bOffset, byte bLength) {

		SDx ssd = null;
		CASD casd = null;

		if (Util.arrayCompare(bArray, (short) (bOffset - SSD_AID.length), SSD_AID, (short) 0, (short) SSD_AID.length) == 0) {
			ssd = new SDx(); //SSD
		} else if (Util.arrayCompare(bArray, (short) (bOffset - CASD_AID.length), CASD_AID, (short) 0, (short) CASD_AID.length) == 0) {
			casd = new CASD(); //CASD
		} else {
			return;
		}		

		if (ssd != null) {
			ssd.systemService = new OpenSystem();
			if (ssd.systemService.CompruebaParametrosToolkit() == true) {
		
				// Solo hacemos esto si el la instancia es para remoto
				ssd.reg = ToolkitRegistry.getEntry();
				ssd.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
				ssd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
				ssd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
				ssd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
// 
				ssd.reg.setEvent(EVENT_FORMATTED_SDU_CAT_TP);
// 
				ssd.systemService.inicializaAplicacionRemota((byte)1);
			}
			ssd.register();
		}
		else if (casd != null) {
			casd.systemService = new OpenSystem();
			if (casd.systemService.CompruebaParametrosToolkit() == true) {

			// Solo hacemos esto si el la instancia es para remoto
				casd.reg = ToolkitRegistry.getEntry();
				casd.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
// 
				casd.reg.setEvent(EVENT_FORMATTED_SDU_CAT_TP);
// 
				casd.systemService.inicializaAplicacionRemota((byte)1);
			}
			casd.register();
		}
		
//
         uicc.toolkit.ToolkitRegistry regUSIM = uicc.toolkit.ToolkitRegistrySystem.getEntry();
         regUSIM.setEvent(uicc.usim.toolkit.ToolkitConstants.EVENT_FORMATTED_USSD);
// 		
	}

	/*//////////////////////////////////////////////////////////////////////////
	 /*Interfaz ToolkitInterface
	 *///////////////////////////////////////////////////////////////////////////
	@Override
	public void processToolkit(byte event) throws ToolkitException {

		short result = 0;
		if (event == EVENT_PROCESA_OPEN_COMMAND) {

			// Llamamos al punto de entrada del OPEN
			result = entryPointRemoto();

			// Devolvemos el status de respuesta
			ISOException.throwIt(result);
		}
	}

	/*//////////////////////////////////////////////////////////////////////////
	 /*Interfaz Global Service
	 *///////////////////////////////////////////////////////////////////////////
	@Override
	public Shareable getServiceInterface(GPRegistryEntry clientRegistryEntry, short sServiceName, byte[] baBuffer, short sOffset, short sLength) throws ISOException {
		
		//if serviceName was not shifted to the left 8 bytes as required by the standard, it is shifted locally
		//Some applets dont shift the serviceName parameter and is necesary shift it to get the inteface correctly
		if(((short)(sServiceName&(short)0xFF00) == (short)0xFF00)|| ((short)(sServiceName&(short)0xFF00) == (short)0x0000)) 
		{
			sServiceName = (short)(sServiceName<<8);
			
			if((short)(sServiceName&(short)0xFF00) == (short)(GPSystem.FAMILY_CVM + 0x00))
				sServiceName = (short)(sServiceName + GLOBAL_PIN_IDENTIFIER);
		
		}
		
		// Comprobamos el servicio requerido
		if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_SECURE_CHANNEL) {

			return (this);
		} else if (sServiceName == (short) ((GPSystem.FAMILY_CVM << 8) + GLOBAL_PIN_IDENTIFIER)) {

			return (this);
		} // Amendment B SCP81
		//
		else if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_HTTP_ADMINISTRATION) {

			return (this);
		} //  // Amendment B SCP81
		else {
			return null;
		}
	}

	public short entryPointRemoto() {
		byte[] bufferDatos = APDU.getCurrentAPDUBuffer();
		short respuesta = 0;
		byte instruccion = bufferDatos[ISO7816.OFFSET_INS];
// 



		if ((respuesta = systemService.procesaProtocolo80_81()) != 0) {
			return respuesta;
		}

// 





















		switch (instruccion) {
			case INITIALIZE:
			case EXTERNAL:
				boolean hayClaveActiva = systemService.hayClave();

				// Initilize Update
				// Creamos la claves de sesion
				if (hayClaveActiva) {
					respuesta = this.processSecurity(APDU.getCurrentAPDU());
				} else {
					// Utilizamos el canal seguro del SD asociado  para abrir una sesion segura
					respuesta = GPSystem.getSecureChannel().processSecurity(APDU.getCurrentAPDU());

				}
			default:

				respuesta = systemService.procesaComando(null, respuesta);

// 












				// ejecutamos el store data en java
				if ((instruccion == STORE_DATA) && (respuesta != (short) 0)) {
					respuesta = procesaStoreDataCommand(bufferDatos);
					if (respuesta == (short) 0) {
						return Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1);
					} else if ((short) (respuesta & (short) 0xFF00) == (short) 0x0000) {
						return (short) (respuesta | (short) 0x6100);
					}
				}

		}

// 














































































		return respuesta;
	}

	short procesaStoreDataCommand(byte[] comando) {

		short respuesta;
		Personalization destinoP;
		Application destino;
//
		boolean ISOCase4 = true ;
		if((comando[ISO7816.OFFSET_P1]& 0x01) != 0x01)
		{
			ISOCase4 = false;
		}
// 
		short entrada = systemService.appletProcessaStoreData(comando);
		short inLength = (short) ((comando[ISO7816.OFFSET_LC] & 0x00FF) + ISO7816.OFFSET_CDATA);
		if (entrada < 0) {
			//Se ha puesto el error en sw
			return (0);
		}

		//Si implementa el interfaz Personalization hay que llamar a ese processData
		try {
			destinoP = (Personalization) (systemService.getObjetoApplet(entrada));
		} catch (Exception e) {
			try {
				destino = (Application) (systemService.getObjetoApplet(entrada));
			} catch (Exception e1) {
				//No implementa ninguno de los 2 interfaces
				Util.setShort(comando, (short) ISO7816.OFFSET_P1, (short) ISO7816.SW_CONDITIONS_NOT_SATISFIED);
				return (0);
			}//catch application
			destino.processData(comando, (short) 0, inLength);
			//Si el applet no puso el SW, lo pongo yo para no colgar el sistema
			Util.setShort(comando, (short) ISO7816.OFFSET_P1, (short) ISO7816.SW_NO_ERROR);
			respuesta = systemService.wrap(comando, (short) 0, (short) 0);
                        if (respuesta == (short) 0xFFFF) {// error
                            respuesta = Util.getShort(comando,  ISO7816.OFFSET_P1);
                            ISOException.throwIt(respuesta);
                        }
			return respuesta;
		}//catch personalization

		
		respuesta = destinoP.processData(comando, (short) 0, inLength, comando, (short) ISO7816.OFFSET_CDATA);
//              
		//If the P1 parameter indicates that this command is an ISO case 3 command, then:
		//* If the target Application or Security Domain indicates that response data are available, a response of '6A86' shall be returned.
		//* The data field of the response message shall not be present.
		if(respuesta != 0x0000){
			if(!ISOCase4){
				ISOException.throwIt( ISO7816.SW_INCORRECT_P1P2);
			}                       
		}
// 
                //Si el applet no puso el SW, lo pongo yo para no colgar el sistema
		Util.setShort(comando, (short) ISO7816.OFFSET_P1, (short) ISO7816.SW_NO_ERROR);
		respuesta = systemService.wrap(comando, (short) 0, respuesta);
                if (respuesta == (short) 0xFFFF) {// error
                    respuesta = Util.getShort(comando,  ISO7816.OFFSET_P1);
                    ISOException.throwIt(respuesta);
                }

		return respuesta;
	}//processStoreData

	/**
	 * Processes an incoming APDU.
	 *
	 * @see	APDU
	 * @param apdu the incoming APDU
	 */
	@Override
	public void process(APDU apdu) {
		boolean hayClaveActiva = false;

		byte[] bufferDatos = apdu.getBuffer();
		byte instruccion = bufferDatos[ISO7816.OFFSET_INS];
		short respuesta = 0;
		short swGetStatus = 0;
// 



		respuesta = systemService.procesaCabeceraComando(bufferDatos);
		if (respuesta != 0) {
			ISOException.throwIt(respuesta);
		}

		//
		if (this.selectingApplet()) {

			respuesta = systemService.procesaSelectISD(bufferDatos);

			if (respuesta == (short) 0) {
				ISOException.throwIt(Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1));
			}
			systemService.resetSecurity();
			return;
		}
// 




















		switch (bufferDatos[ISO7816.OFFSET_INS]) {
			case INITIALIZE:
			case EXTERNAL:
				hayClaveActiva = systemService.hayClave();

				// Initilize Update
				// Creamos la claves de sesion
				if (hayClaveActiva) {
					respuesta = this.processSecurity(apdu);
				} else {
					// Utilizamos el canal seguro del SD asociado  para abrir una sesion segura
					respuesta = GPSystem.getSecureChannel().processSecurity(apdu);
				}
				break;
			default:

				respuesta = systemService.procesaComando(bufferDatos, (short) 0);

// 











				// ejcutamos el store data en java
				if ((instruccion == STORE_DATA) && (respuesta != (short) 0)) {
					respuesta = procesaStoreDataCommand(bufferDatos);
				}

		}

// 













































































		// construimos la respuesta
		// obtenemos el error si existe en p1p2
		swGetStatus = Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1);
		//Analizamos la longitud de los datos de la respuesta
		if (respuesta != (short) 0) {
			// Enviamos los datos de la respuesta
			apdu.setOutgoing();
			apdu.setOutgoingLength(respuesta);
			apdu.sendBytesLong(bufferDatos, (short) ISO7816.OFFSET_CDATA, respuesta);
			if (swGetStatus == (short) 0x6310) {
				ISOException.throwIt(swGetStatus);
			}
			if (swGetStatus == (short) 0x6400) {
				ISOException.throwIt(swGetStatus);
			}
		} //Si hay que devolver algun SW sin datos
		else {   //Enviamos el SW
			ISOException.throwIt(swGetStatus);
		}
	}

	@Override
        public short processData(byte[] inBuffer, short inOffset, short inLength, byte[] outBuffer, short outOffset) {
            short respuesta;

            //Escenarios
            if (((inBuffer[(byte) (inOffset + ISO7816.OFFSET_P1)] & 0x08) == 0x08) && ((Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x00B8)
                    || (Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x00DE) || (Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x00A6))) {

                if (CASD == null) {
                    //El CASD debe firmar todos estos datos antes de enviarlos
                    try {
                        GS = GPSystem.getService(null, (short) (GPSystem.FAMILY_AUTHORITY << 8));
                    } catch (Exception e) {
                        ISOException.throwIt((short) 0x6400);
                    }
                    if (GS == null) {
                        ISOException.throwIt((short) 0x6985);
                    }
                    //Ahora el CASD
                    try {
                        CASD = (Authority) GS.getServiceInterface(GPSystem.getRegistryEntry(JCSystem.getAID()), (short) (GPSystem.FAMILY_AUTHORITY << 8), null, (short) 0, (short) 0);
                    } catch (Exception e) {
                        ISOException.throwIt((short) 0x6400);
                    }
                    if (CASD == null) {
                        ISOException.throwIt((short) 0x6A80);
                    }
                }
                respuesta = systemService.procesaStoreData(inBuffer, CASD);
            } else {
                respuesta = systemService.procesaStoreData(inBuffer, null);
            }
            Util.arrayCopyNonAtomic(inBuffer, (short) 0, outBuffer, (short) 0, (short) inBuffer.length);

            if ((short) (respuesta & 0xFF00) == (short) (0x0000) || (short) (respuesta & 0xFF00) == (short) (0x9000)) {
                return (short) (respuesta & 0x00FF);
            } else {
                //Enviamos el SW
                ISOException.throwIt(respuesta);
            }

            return 0;
        }

	@Override
	public void deselect(boolean appInstStillActive) {
	}

	@Override
	public boolean select(boolean appInstAlreadyActive) {
		return (true);
	}

	@Override
	public short processSecurity(APDU apdu) throws ISOException {
		short res = (short) 0x6985;
		byte[] buffer = apdu.getBuffer();
		res = systemService.processSecurityGP22(buffer);
        //BRs: V.PERT.SkipExceptionOnSCProcessSecurity
//		if (res == (short) 0xFFFF) {// error
//			res = Util.getShort(buffer, ISO7816.OFFSET_P1);
//			ISOException.throwIt(res);
//		}// salida con datos
//		return (res);

        //BRs: V.PERT.SkipExceptionOnSCProcessSecurity v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

        //if ((res == (short) 0x001C) || (res == (short) 0x0020) || (res == (short) 0x001D) || (res == (short) 0x0000))
        if (((res == (short) 0x001C) && (invResul == (short) 0xFFE3)) || 
            ((res == (short) 0x0020) && (invResul == (short) 0xFFDF)) || 
            ((res == (short) 0x001D) && (invResul == (short) 0xFFE2)) || 
            ((res == (short) 0x0000) && (invResul == (short) 0xFFFF)))
        {
            return (res);
        }
        
        // Error
        res = Util.getShort(buffer, ISO7816.OFFSET_P1);
        ISOException.throwIt(res);
        return (res);
	}
	
	@Override
	public short processSecurity(byte []baBuffer,short sInOffset, short sInLength,short sOutOffset)throws ISOException{
		short res = (short) 0x6985;
		//byte[] buffer = apdu.getBuffer();
		res = systemService.processSecurityX2GP(baBuffer, sInOffset,sInLength,sOutOffset);
		if (res == (short) 0xFFFF) {// error
			short offset =(short)ISO7816.OFFSET_P1;
			offset+=sInOffset;
		   // res = Util.getShort(baBuffer, ISO7816.OFFSET_P1);
			res = Util.getShort(baBuffer, offset);
		   ISOException.throwIt(res);
		}// salida con datos
		return (res);
	}

	@Override
	public short wrap(byte[] baBuffer, short sOffset, short sLength) throws ArrayIndexOutOfBoundsException, ISOException {
		return 0;
	}

	@Override
	public short unwrap(byte[] baBuffer, short sOffset, short sLength) throws ISOException {
		short res = systemService.unwrap(baBuffer, sOffset, sLength);
		//Un valor negativo indica un error
		if (res == (short) 0xFFFF) {// error

			res = Util.getShort(baBuffer, (short) (sOffset + ISO7816.OFFSET_P1));
			ISOException.throwIt(res);
		}
		return (res);
	}

	@Override
	public short decryptData(byte[] baBuffer, short sOffset, short sLength) throws ISOException {
		short res;
		res = systemService.decryptData(baBuffer, sOffset, sLength);
		//Un valor negativo indica un error
		if (res == (short) 0xFFFF) {// error

			res = Util.getShort(baBuffer, ISO7816.OFFSET_P1);
			ISOException.throwIt(res);
		}
		return (res);
	}

	@Override
	public short encryptData(byte[] baBuffer, short sOffset, short sLength) throws ArrayIndexOutOfBoundsException {
		return (0);
	}

	@Override
	public void resetSecurity() {
		systemService.resetSecurity();
	}

	@Override
	public byte getSecurityLevel() {
		return (systemService.getSecurityLevel());
	}

	@Override
	public void setSecurityLevel(byte bSecurityLevel) {

		if (systemService.setSecurityLevel(bSecurityLevel) == (short) 0x00) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}
	}

	@Override
	public void uninstall() {
	}

	@Override
	public Shareable getShareableInterfaceObject(AID clientAID, byte parameter) {

		if (parameter == org.globalplatform.GPSystem.GLOBAL_SERVICE_IDENTIFIER) {
			return (this);
		} else {
			return null;
		}
	}
	
	// Amendment B SCP81
//
	@Override
	public void requestHTTPAdministrationSession(byte[] triggeringParameters, short offset, short length) {

		// Obtenemos el contexto de la applicacion que ha invocado al metodo de disparo
		short contexto_cliente = systemService.getPreviousContext();
		short contexto_current = systemService.getCurrentFrameContext();

		systemService.switchContextSD(CONTEXTO_JCRE);

		// Obtenemos la entrada en la tabla de applets al cliente
		short entrada = systemService.findAppletByContext(contexto_cliente);
		Applet obj_cliente = (Applet) systemService.getObjetoApplet(entrada);

		// Chequeamos los parametros de entrada.
		systemService.verificaArray(triggeringParameters, offset, length);

		short status = systemService.requestHTTPsConnection(triggeringParameters, offset, length, entrada, (short) 0);

		// Chequeamos si hay que lanzar Isoexception (Definidas en el API)
		if ((status == ISO7816.SW_CONDITIONS_NOT_SATISFIED) || (status == ISO7816.SW_WRONG_DATA)) {
			ISOException.throwIt(status);
		}
		// El canal HTTPS se abrio correctamente
		// Hay que chequear si tiene listener asociado

		try {
			// Intentamos obtener el objeto shareable para invocar al listener
			HTTPReportListener obj_listener = (HTTPReportListener) obj_cliente.getShareableInterfaceObject(null, GPSystem.FAMILY_HTTP_REPORT);

			// Establecemos el objeto listener a bajo nivel para las posibles notificaciones que debe hacer el OPEN
			systemService.estableceHTTPReportListener(obj_listener);

		} catch (Exception ex) {
		}

		systemService.switchContextSD(contexto_current);
	}
// // Amendment B SCP81
}

