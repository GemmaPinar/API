/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package internal;

import static internal.CommonSD.CONTEXTO_JCRE;
import javacard.framework.AID;
import javacard.framework.APDU;
import javacard.framework.Applet;
import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import javacard.framework.JCSystem;
import javacard.framework.Shareable;
import javacard.framework.TransactionException;
import javacard.framework.Util;
import javacard.framework.MultiSelectable;
import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import org.globalplatform.*;
import sim.toolkit.ToolkitConstants;
import sim.toolkit.ToolkitRegistry;

// #if $ant:GPcontactless == true
import org.globalplatform.contactless.CLApplet;
import org.globalplatform.contactless.CRELApplication;
import org.globalplatform.contactless.GPCLRegistryEntry;
import org.globalplatform.contactless.GPCLSystem;
// #endif

/**
 *
 * @author globalPlatform.Group
 */
public class ISDx extends CommonSD implements Personalization, 
        
//NO CDV
//#if $ant:CDV == false 
        
// Amendment B SCP81
//#.if $ant:SCP_81 == true        
        HTTPAdministration,
//#.endif       
        
//#endif
//NO CDV        
        MultiSelectable {

	final static byte STORE_DATA = (byte) 0xE2;
	final static byte INITIALIZE = (byte) 0x50;
	final static byte EXTERNAL = (byte) 0x82;
// #if $ant:GPcontactless == true
	final static byte INSTALL = (byte) 0xE6;
	final static byte I_INSTALL = (byte) 0x04;
	final static byte I_MAKE_SELECT = (byte) 0x08;
	final static byte I_INS_SELECT = (byte) 0x0C;
	final static byte I_REGISTRY = (byte) 0x20;
	final static byte SET_STATUS = (byte) 0xF0;
	final static byte GET_CL_APP = (byte) 0x17;
// #endif

	final static byte[] ISDR_AID = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x05, (byte) 0x59,
		(byte) 0x10, (byte) 0x10, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0x89, (byte) 0x00, (byte) 0x00, (byte) 0x01, (byte) 0x00};

	final static byte[] ECASD_AID = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x05, (byte) 0x59,
		(byte) 0x10, (byte) 0x10, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0x89, (byte) 0x00, (byte) 0x00, (byte) 0x02, (byte) 0x00};

	final static byte[] ISDP_ELF = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x05, (byte) 0x59,
		(byte) 0x10, (byte) 0x10, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0x89, (byte) 0x00, (byte) 0x00, (byte) 0x0D, (byte) 0x00};

	final static byte[] ISDP_EM = {(byte) 0xA0, (byte) 0x00, (byte) 0x00, (byte) 0x05, (byte) 0x59,
		(byte) 0x10, (byte) 0x10, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF, (byte) 0x89, (byte) 0x00, (byte) 0x00, (byte) 0x0E, (byte) 0x00};

	// toolkit registry for remote application
	protected ToolkitRegistry reg;

	// ISD types
	final static byte isdr = (byte) 1;
	final static byte ecasd = (byte) 2;
	final static byte isdp = (byte) 3;
	final static byte mnosd = (byte) 4;
	byte ISDtype;

    // Offsets in dirTablaApplets
    final static byte OFFSET_ISDR = (byte) 0x02;
    final static byte OFFSET_ECASD = (byte) 0x04;
    final static byte OFFSET_ISDP = (byte) 0x08;
    final static byte OFFSET_MNOSD = (byte) 0x0A;

	Authority CASD = null;
	GlobalService GS = null;

	/**
	 * Inicializacion CVM
	 */
	byte tryLimit = 0x03;
	byte[] pin = {(byte) 0x12, (byte) 0x34, (byte) 0x5F};
	//final short GLOBAL_PIN_IDENTIFIER = 0x0011;
	static final byte OK = 0x5A;
	static final byte KO = (byte) 0xA5;

	ISDx(byte type) {
		ISDtype = type;
	}

	/**
	 * Install
	 *
	 * @param bArray
	 * @param bOffset
	 * @param bLength
	 */
	public static void install(byte[] bArray, short bOffset, byte bLength) {

		// create new applet object
		ISDx isdR = null;
		ISDx isdP = null;
		ECASD casd = null;
		MNOSD isd = null;

		//OPT tiempos
		short l_sDToBeInstalled = (short)InternalNativoJavaCard.sdToBeInstalled(); 

//CDV
//#if $ant:CDV == true                 
		if (l_sDToBeInstalled == (short)OFFSET_ISDR) {
			isdR = new ISDR();
		} else if (l_sDToBeInstalled == (short)OFFSET_ECASD) {
			casd = (ECASD) new ECASD(); 
		} else if (l_sDToBeInstalled == (short)OFFSET_ISDP) {
			isdP = new ISDP(); 
		} else if (l_sDToBeInstalled == (short)OFFSET_MNOSD) {
			isd = (MNOSD) new MNOSD();
			// inicializar servicio cvm
			InternalNativoJavaCard.CVM_Aux((short) 0x03, null, (short) 0x00, (byte) 0x00, (byte) 0x00);
			InternalNativoJavaCard.CVM_Aux((short) -6, isd.pin, (short) 0x00, (byte) 0x03, CVM.FORMAT_BCD);
		} else {
			return;
		}
//#else                
		if (l_sDToBeInstalled == (short)OFFSET_ISDR) {
			isdR = new ISDx(isdr);
		} else if (l_sDToBeInstalled == (short)OFFSET_ECASD) {
			casd = (ECASD) new ECASD(ecasd); //ECASD
		} else if (l_sDToBeInstalled == (short)OFFSET_ISDP) {
			isdP = new ISDx(isdp); //ISDP
		} else if (l_sDToBeInstalled == (short)OFFSET_MNOSD) {
			isd = (MNOSD) new MNOSD(mnosd); //MNOSD
			// inicializar servicio cvm
			InternalNativoJavaCard.CVM_Aux((short) 0x03, null, (short) 0x00, (byte) 0x00, (byte) 0x00);
			InternalNativoJavaCard.CVM_Aux((short) -6, isd.pin, (short) 0x00, (byte) 0x03, CVM.FORMAT_BCD);
		} else {
			return;
		}
//#endif                
//CDV

		if (isdR != null) {
			// registrarse a los eventos toolkit
			if (InternalNativoJavaCard.CompruebaParametrosToolkit() == true) {
				isdR.reg = ToolkitRegistry.getEntry();
				isdR.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
				isdR.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
				isdR.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
				isdR.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
				InternalNativo.inicializaAplicacionRemota((byte)1);
			}
			// registrar el applet
			isdR.register(bArray, (short) (bOffset + 1), (byte) 16);
		} else if (isdP != null) {
			// registrarse a los eventos toolkit siempre
			isdP.reg = ToolkitRegistry.getEntry();
			isdP.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
			isdP.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
			isdP.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
			isdP.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
			InternalNativo.inicializaAplicacionRemota((byte)1);

			// registrar el applet
			isdP.register(bArray, (short) (bOffset + 1), (byte) 16);
		} else if (casd != null) {
			// registrarse a los eventos toolkit
			if (InternalNativoJavaCard.CompruebaParametrosToolkit() == true) {
				casd.reg = ToolkitRegistry.getEntry();
				casd.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
				casd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
				InternalNativo.inicializaAplicacionRemota((byte)1);
			}
			// registrar el applet
			casd.register(bArray, (short) (bOffset + 1), (byte) 16);
		} else if (isd != null) {
			// registrarse a los eventos toolkit
			if (InternalNativoJavaCard.CompruebaParametrosToolkit() == true) {
				isd.reg = ToolkitRegistry.getEntry();
				isd.reg.setEvent(ToolkitConstants.EVENT_PROFILE_DOWNLOAD);
				isd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_ENV);
				isd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_PP_UPD);
				isd.reg.setEvent(ToolkitConstants.EVENT_FORMATTED_SMS_CB);
				InternalNativo.inicializaAplicacionRemota((byte)1);
			}
			// registrar el applet
			isd.register(bArray, (short) (bOffset + 1), (byte) bArray[bOffset]);
		} else {
			ISOException.throwIt((short) 6400);
		}

//#if $ant:API_REL7_CATRE == true
		uicc.toolkit.ToolkitRegistry regUSIM = uicc.toolkit.ToolkitRegistrySystem.getEntry();
		regUSIM.setEvent(uicc.usim.toolkit.ToolkitConstants.EVENT_FORMATTED_USSD);
// #endif	

		//Ponemos la tarjeta en OP_READY
		InternalNativoJavaCard.setCardState(GPSystem.CARD_OP_READY);
	}// install

	@Override
	public short entryPointRemoto() {
		short respuesta = 0;
		byte[] bufferDatos = APDU.getCurrentAPDUBuffer();

		if ((respuesta = InternalNativoJavaCard.procesaProtocolo80_81()) != 0) {
			return respuesta;
		}
		if (ISDtype == isdp) {
			switch (bufferDatos[ISO7816.OFFSET_INS]) {
				case INITIALIZE:
				case EXTERNAL:
					respuesta = InternalNativoJavaCard.processSecurityGP22(bufferDatos);
				default:
					respuesta = InternalNativoJavaCard.procesaComando(null, respuesta);
			}
		} else {
			respuesta = InternalNativoJavaCard.procesaComando(null, (short) 0);
		}
		// ejecutamos el store data en java
		if ((bufferDatos[ISO7816.OFFSET_INS] == STORE_DATA) && (respuesta != (short) 0) && 
			((respuesta != Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1)) || ((respuesta == (short) 1) && (respuesta == Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1))))) {
			respuesta = procesaStoreDataCommand(bufferDatos);
			if (respuesta == (short) 0) {
				return Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1);
			} else if ((short) (respuesta & (short) 0xFF00) == (short) 0x0000) {
				return (short) (respuesta | (short) 0x6100);
			}
		}
		return respuesta;
	}

	short procesaStoreDataCommand(byte[] comando) throws TransactionException {

		short respuesta = 0;
		short sw = ISO7816.SW_NO_ERROR;
//#if $ant:GP23 == true
		boolean ISOCase4 = true ;
		if((comando[ISO7816.OFFSET_P1]& 0x01) != 0x01)
		{
			ISOCase4 = false;
		}
// #endif
		short entrada = InternalNativoJavaCard.appletProcessaStoreData(comando);
		if (entrada >= 0) {
			Object destino = InternalNativoJavaCard.getObjetoApplet(entrada);
			short inLength = (short) ((comando[ISO7816.OFFSET_LC] & 0x00FF) + ISO7816.OFFSET_CDATA);
			// Chequeamos si implementa la interfaz perso
			if (destino instanceof Personalization) {
                //Only necessary for external applets
                if((entrada != OFFSET_ISDR) && (entrada != OFFSET_ECASD) && (entrada != OFFSET_ISDP) && (entrada != OFFSET_MNOSD)){
					// Para evitar solapamiento de los bufferes por parte del applet
					// Usamos otro buffer para no machacar los datos de entrada
					byte[] inBuffer = InternalNativoJavaCard.getJCREObjects((byte) 6); //Buffer auxiliar en NVM
					// Copiamos los datos de entrada
					Util.arrayCopyNonAtomic(comando, (short) 0, inBuffer, (short) 0, (short) inBuffer.length);
					// Borramos el buffer de salida
					Util.arrayFillNonAtomic(comando, (short) 0, (short) comando.length, (byte) 0);
					try {
						// Llamamos al processData del Applet
						respuesta = ((Personalization) destino).processData(inBuffer, (short) 0, inLength, comando, (short) ISO7816.OFFSET_CDATA);
					} catch (ISOException i) {
						ISOException.throwIt(i.getReason());
					} catch (Exception e) {
						ISOException.throwIt(ISO7816.SW_UNKNOWN);
					}

					if (respuesta > (short) (comando.length - ISO7816.OFFSET_CDATA)) {
						ISOException.throwIt(ISO7816.SW_UNKNOWN);
					}
                }else{
                    respuesta = ((Personalization) destino).processData(comando, (short) 0, inLength, comando, (short) ISO7816.OFFSET_CDATA);
                }
//#if $ant:GP23 == true		
                //If the P1 parameter indicates that this command is an ISO case 3 command, then:
                //* If the target Application or Security Domain indicates that response data are available, a response of '6A86' shall be returned.
                //* The data field of the response message shall not be present.
                if(respuesta != 0x0000){
                    if(!ISOCase4){
                        ISOException.throwIt( ISO7816.SW_INCORRECT_P1P2);
                    }                       
                }
// #endif  
                Util.setShort(comando, (short) ISO7816.OFFSET_P1, (short) ISO7816.SW_NO_ERROR);
                respuesta = InternalNativoJavaCard.wrap(comando, (short) 0, respuesta);
			} else if (destino instanceof Application) {
				((Application) destino).processData(comando, (short) 0, inLength);
	            //Si el applet no puso el SW, lo pongo yo para no colgar el sistema
	            Util.setShort(comando, (short) ISO7816.OFFSET_P1, (short) ISO7816.SW_NO_ERROR);
                respuesta = InternalNativoJavaCard.wrap(comando, (short) 0, (short) 0);
			} else {
				sw = ISO7816.SW_CONDITIONS_NOT_SATISFIED;
			}

            if (respuesta == (short) 0xFFFF) {// error
                respuesta = Util.getShort(comando,  ISO7816.OFFSET_P1);
                ISOException.throwIt(respuesta);
            }
		}
        return respuesta;
	}//processStoreData


	/**
	 * Método para personalizar el ISD, el comando que nos llega aquí ya ha
	 * pasado los filtros de seguridad, asi que esta totalmente en claro listo
	 * para ser procesado.
	 *
	 * @param baBuffer
	 * @param sOffset
	 * @param sLength
	 */
	@Override
	public short processData(byte[] inBuffer, short inOffset, short inLength, byte[] outBuffer, short outOffset) {
            
            short respuesta;

            //Escenarios
            if ((ISDtype != ecasd) && ((inBuffer[(byte) (inOffset + ISO7816.OFFSET_P1)] & 0x08) == 0x08)
                    && ((Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x3A01) || (Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x3A02)
                    || (Util.getShort(inBuffer, (short) (inOffset + ISO7816.OFFSET_CDATA)) == 0x00A6))) {

                try {
                    GS = GPSystem.getService(null, (short) (GPSystem.FAMILY_AUTHORITY << 8));
                } catch (Exception e) {
                    ISOException.throwIt((short) 0x6400);
                }
                if (GS == null) {
                    ISOException.throwIt((short) 0x6985);
                }
                //Ahora el CASD o ECASD
                try {
                    CASD = (Authority) GS.getServiceInterface(GPSystem.getRegistryEntry(JCSystem.getAID()), (short) (GPSystem.FAMILY_AUTHORITY << 8), null, (short) 0, (short) 0);
                } catch (Exception e) {
                    ISOException.throwIt((short) 0x6400);
                }
                if (CASD == null) {
                    ISOException.throwIt((short) 0x6A80);
                }

                respuesta = InternalNativoJavaCard.procesaStoreData(inBuffer, CASD);
            } else {
                respuesta = InternalNativoJavaCard.procesaStoreData(inBuffer, null);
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
	public void process(APDU apdu) throws ISOException {
		byte[] bufferDatos = apdu.getBuffer();
		byte instruccion = bufferDatos[ISO7816.OFFSET_INS];
		short respuesta = 0;
		short swGetStatus;
// #if $ant:GPcontactless == true
		short notificacion = 0;
// #endif

		respuesta = InternalNativoJavaCard.procesaCabeceraComando(bufferDatos);
		if (respuesta != 0) {
			ISOException.throwIt(respuesta);
		}
		/**
		 * Select del ISD
		 */
		if (selectingApplet()) {
			respuesta = InternalNativoJavaCard.procesaSelectISD(bufferDatos);
			if (respuesta == 0) {
				ISOException.throwIt(Util.getShort(bufferDatos, (short) ISO7816.OFFSET_P1));
			}
			//Mandamos los datos
			apdu.setOutgoing();
			apdu.setOutgoingLength((short) (respuesta - ISO7816.OFFSET_CDATA));
			apdu.sendBytes((short) ISO7816.OFFSET_CDATA, (short) (respuesta - ISO7816.OFFSET_CDATA));
			return;
		}
// #if $ant:GPcontactless == true
		// se activan las notificaciones
		switch (instruccion) {
			case INSTALL:
				//En CL, puede que tengamos que notificar a algun listener,
				//tras un install, install-make selectable o un registry update
				switch (bufferDatos[ISO7816.OFFSET_P1]) {
					case I_INSTALL:
					case I_MAKE_SELECT:
					case I_INS_SELECT:
					case I_REGISTRY:
						//Si todo ha ido bien notifico a sus listeners
						notificacion = 1;
						break;

				}
				break;
			case SET_STATUS:
				notificacion = 1;
		}
// #endif
		// other commands       
		respuesta = InternalNativoJavaCard.procesaComando(bufferDatos, (short) 0);
// #if $ant:GPcontactless == true
		//Si era un comando que requiere notificaciones
		if ((notificacion != 0) && (instruccion == INSTALL)) {
			//Comprobamos que el comando fue bien, o dio un warning en el install
			if (respuesta == 0) {
				//El unico warning que se puede dar es el 0x6200
				if (Util.getShort(bufferDatos, ISO7816.OFFSET_P1) != (short) 0x6200) {
					notificacion = 0;
				}
			}
		}
//#endif

		// ejecutamos el store data en java
		if ((instruccion == STORE_DATA) && (respuesta != (short) 0)) {
			respuesta = procesaStoreDataCommand(bufferDatos);
		}
// #if $ant:GPcontactless == true
		//Compruebo si hay que notificar
		if (notificacion != 0) {
			//Locales que necesito
			byte flag = 1;
			CLApplet CLyo = null;
			Applet yo;

			//Obtenemos el contexto en curso actual
			short contextoActual = InternalNativoJavaCard.getCurrentFrameContext();
			//Comprobamos si el applet implementa el CLApplet de GP
			try {
				InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);
				//Obtenemos el app y el objeto CLapplet
				yo = (Applet) InternalNativoJavaCard.GPCLRegistryEntry_1(null, (short) 0, GET_CL_APP);
				CLyo = (CLApplet) yo.getShareableInterfaceObject(null, GPCLSystem.GPCL_CL_APPLICATION);
			} catch (Exception e) {
			} finally {
				//Restauramos el contexto
				InternalNativoJavaCard.switchContext(contextoActual);
			}

			short evento = 0;
			if (CLyo != null) {
				//Comenzamos a notificar a la applicacion todos los eventos, salvo installed y deleted
				for (short j = 0; j < 24; j++) {
					evento = InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short) evento, (short) flag, (short) j, (short) 0x0B/*GET_EVENTO*/);
					//Si hay evento que notificar y no es ni installed ni deleted, invoco al notifyCLEvent
					if (evento != 0) {
						if ((evento != 17/*installed*/) && (evento != 21/*deleted*/)) {
							CLyo.notifyCLEvent(evento);
						}
					}
				}
			}
			CRELApplication listener;
			GPCLRegistryEntry target;
			for (short j = 0; j < 24; j++) {
				evento = InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short) evento, (short) flag, (short) j, (short) 0x0B/*GET_EVENTO*/);
				//Si hay evento que notificar
				if (evento != 0) {
					//listener = null;
					flag = 1;

					//Reseteamos la marca para empezar a devolver las CREL desde el inicio
					InternalNativoJavaCard.GPCLRegistryEntry_1(null, (short) 0, (short) 0x18/*FINAL_LISTA_CREL*/);

					//Bucle para notificar a sus listeners
					while (flag != 0) {
						try {
							//Cambiamos a contexto del JCRE
							InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);

							Applet appListener = (Applet) InternalNativoJavaCard.GPCLRegistryEntry_1(bufferDatos, (short) 0, (short) 0x16/*GET_CREL_APP*/);
							//AID serverAID = (AID)InternalNativoJavaCard.GPCLRegistryEntry_1(comando, (short)0, (short)0x16/*GET_CREL_APP*/);
							//Invoko el getShareableInterfaceObject
							listener = (CRELApplication) appListener.getShareableInterfaceObject(null, GPCLSystem.GPCL_CREL_APPLICATION);
							//Restauramos el contexto antes de continuar
							InternalNativoJavaCard.switchContext(contextoActual);
							if (listener != null) {
								//Tengo que obtener el target
								target = (GPCLRegistryEntry) InternalNativoJavaCard.GPCLRegistryEntry_1(null, j, (short) 0x1A/*GET_TARGET*/);
								listener.notifyCLEvent(target, evento);
							}
						} catch (Exception e) {
						} finally {
							//Restauramos el contexto antes de continuar
							InternalNativoJavaCard.switchContext(contextoActual);
							if (InternalNativoJavaCard.GPCLRegistryEntry_1(null, (short) 0, (short) 0x18/*FINAL_LISTA_CREL*/) == null) {
								flag = 0;
							}
						}
					}//while
				}//Si hay evento
			}//for
		}//notificacion

//#endif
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

	/**
	 *
	 * @param clientAID
	 * @param parameter
	 * @return
	 */
	@Override
	public Shareable getShareableInterfaceObject(AID clientAID, byte parameter) {

		if (parameter == GPSystem.GLOBAL_SERVICE_IDENTIFIER) {

			return (Shareable) (this);
		} else {
			return null;
		}
	}
        
//NO CDV
//#if $ant:CDV == false  

// Amendment B SCP81
//#.if $ant:SCP_81 == true
	@Override
	public void requestHTTPAdministrationSession(byte[] triggeringParameters, short offset, short length) {

		short mode;
		// Obtenemos el contexto de la applicacion que ha invocado al metodo de disparo
		short contexto_cliente = InternalNativoJavaCard.getPreviousContext();
		short contexto_current = InternalNativoJavaCard.getCurrentFrameContext();

		InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);

		// Obtenemos la entrada en la tabla de applets al cliente
		short entrada = InternalNativoJavaCard.findAppletByContext(contexto_cliente);
		Applet obj_cliente = (Applet) InternalNativoJavaCard.getObjetoApplet(entrada);

		// Chequeamos los parametros de entrada.
		InternalNativoJavaCard.verificaArray(triggeringParameters, offset, length);

		if (ISDtype == isdr) {
			mode = (short) 2;
		} else {
			mode = (short) 0;
		}

		short status = InternalNativoJavaCard.requestHTTPsConnection(triggeringParameters, offset, length, entrada, mode);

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
			InternalNativoJavaCard.estableceHTTPReportListener(obj_listener);

		} catch (Exception ex) {
		}

		InternalNativoJavaCard.switchContext(contexto_current);
	}

	/*
	 *	Sobreescribimos el metodo getServiceInterface del interfaz Global Service para incluir el servicio FAMILY_HTTP_ADMINISTRATION_ISDR
	 */
	@Override
	public Shareable getServiceInterface(GPRegistryEntry clientRegistryEntry, short sServiceName, byte[] baBuffer, short sOffset, short sLength) throws ISOException {

		if (ISDtype == isdr) {
			// Comprobamos el servicio requerido
			// Internal family
			// FAMILY_HTTP_ADMINISTRATION_ISDR = (byte)0x7F;
			if ((byte) (sServiceName >>> 8) == (byte) 0x7F) {

				return (this);
			}
		}
		return (null);
	}
//#.endif 
// Amendment B SCP81
        
//#endif
//NO CDV         

	@Override
	public void deselect(boolean appInstStillActive) {
		
	}

	@Override
	public boolean select(boolean appInstAlreadyActive) {
		return true;
	}

}
