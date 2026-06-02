/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package internal;

//BRs: V.LOG.GPMissingFirewallCheck
import java.nio.ByteBuffer;
import javacard.framework.*;
import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;
import org.globalplatform.*;
import sim.toolkit.ToolkitConstants;
import sim.toolkit.ToolkitException;

/**
 *
 * @author globalPlatform.Group
 */
public class MNOSD extends ISDx implements SecureChannel, SecureChannelx, SecureChannelx2, CVM
//CDV
//#if $ant:CDV == true         
        , HTTPAdministration 
//#endif
//CDV         

{

//CDV
//#if $ant:CDV == true    
	public MNOSD() {
		super(mnosd);
	}
//#else
	public MNOSD(byte type) {
		super(type);
	}
//#endif
//CDV        

	/**
	 * Install
	 *
	 * @param bArray
	 * @param bOffset
	 * @param bLength
	 */
	public static void install(byte[] bArray, short bOffset, byte bLength) {
	}// install	

	/*
	 *	Sobreescribimos el metodo getServiceInterface del interfaz Global Service para incluir el servicio FAMILY_HTTP_ADMINISTRATION
	 */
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
		} 
// Amendment B SCP81
//#if $ant:SCP_81 == true
		else if ((byte) (sServiceName >>> 8) == GPSystem.FAMILY_HTTP_ADMINISTRATION) {

			return (this);
		} 
// #endif 
// Amendment B SCP81
		else {

			return (null);
		}
	}

	/*
	 *	Sobreescribimos el metodo processToolkit del interfaz Global Service para incluir el evento EVENT_MENU_SELECTION
	 */
	@Override
	public void processToolkit(byte event) throws ToolkitException {

		if (event == EVENT_PROCESA_OPEN_COMMAND) {

			// Llamamos al punto de entrada del OPEN
			short result = entryPointRemoto();

			// Devolvemos el status de respuesta
			ISOException.throwIt(result);
		} 
// Amendment B SCP81
// #if $ant:SCP_81 == true
		else if (event == ToolkitConstants.EVENT_MENU_SELECTION) {
			// El ISD es el encargado de iniciar una conexion HTTPS
			InternalNativoJavaCard.requestHTTPsConnection(null, (short) 0, (short) 0, (short) 0, (short) 0);

		}
// #endif
// Amendment B SCP81
	}

	public void processData(byte[] baBuffer, short sOffset, short sLength) {

		short respuesta = InternalNativoJavaCard.procesaStoreData(baBuffer, null);

		if (respuesta != (short) 0x9000) {
			//Enviamos el SW
			ISOException.throwIt(respuesta);
		}
	}

	@Override
	public short processSecurity(APDU apdu) throws ISOException {
		//Analizamos clase, nivel de seguridad, tipo de comando,...
		short res = (short) 0x6985;
		byte[] buffer = apdu.getBuffer();

		res = InternalNativoJavaCard.processSecurityGP22(buffer);
		if (res == (short) 0xFFFF) {// error
			res = Util.getShort(buffer, ISO7816.OFFSET_P1);
			ISOException.throwIt(res);
		}// salida con datos
		return (res);
	}
	
	//SecureChannelx2
	@Override
	public short processSecurity(byte []baBuffer,short sInOffset, short sInLength,short sOutOffset)throws ISOException{
		short res = (short) 0x6985;
		//BRs: V.LOG.GPMissingFirewallCheck
		short hBuffer = InternalNativo.handleT_a_short(baBuffer);
		short checkSecValue = (short)((short)hBuffer ^ (short)sInOffset ^ (short)sInLength ^ (short)sOutOffset);

		//byte[] buffer = apdu.getBuffer();
		res = InternalNativoJavaCard.processSecurityX2GP(baBuffer,sInOffset,sInLength,sOutOffset, checkSecValue);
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

		short res = InternalNativoJavaCard.wrap(baBuffer, sOffset, sLength);
		if (res == (short) 0xFFFF) {
			res = Util.getShort(baBuffer, (short) (sOffset + ISO7816.OFFSET_P1));
			ISOException.throwIt(res);
		}
                res-=2;
		return (res);
	}

	@Override
	public short unwrap(byte[] baBuffer, short sOffset, short sLength) throws ISOException {

		short res = InternalNativoJavaCard.unwrap(baBuffer, sOffset, sLength);
		//Un valor negativo indica un error
		if (res == (short) 0xFFFF) {
			res = Util.getShort(baBuffer,(short) (sOffset + ISO7816.OFFSET_P1));
			ISOException.throwIt(res);
		}
		return (res);
	}

	@Override
	public short decryptData(byte[] baBuffer, short sOffset, short sLength) throws ISOException {

		short res = InternalNativoJavaCard.decryptData(baBuffer, sOffset, sLength);
		//Un valor negativo indica un error
		if (res == (short) 0xFFFF) {
			res = Util.getShort(baBuffer, ISO7816.OFFSET_P1);
			ISOException.throwIt(res);
		}
		return (res);
	}

	@Override
	public short encryptData(byte[] baBuffer, short sOffset, short sLength) throws ArrayIndexOutOfBoundsException {

		short res = InternalNativoJavaCard.encryptData(baBuffer, sOffset, sLength);
		//Un valor negativo indica un error
		if (res == (short) 0xFFFF) {
			res = Util.getShort(baBuffer, ISO7816.OFFSET_P1);
			ISOException.throwIt(res);
		}
		return (res);
	}

	@Override
	public void resetSecurity() {

		InternalNativoJavaCard.resetSecurity();
	}

	@Override
	public byte getSecurityLevel() {

		return InternalNativoJavaCard.getSecurityLevel();
	}

	@Override
	public void setSecurityLevel(byte bSecurityLevel) {

		if (InternalNativoJavaCard.setSecurityLevel(bSecurityLevel) == (short) 0x00) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}
	}

	@Override
	public boolean isActive() {

		return (InternalNativoJavaCard.CVM_Aux((short) -1, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean isSubmitted() {

		return (InternalNativoJavaCard.CVM_Aux((short) -2, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean isVerified() {

		return (InternalNativoJavaCard.CVM_Aux((short) -3, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean isBlocked() {

		return (InternalNativoJavaCard.CVM_Aux((short) -4, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public byte getTriesRemaining() {

		return (InternalNativoJavaCard.CVM_Aux((short) -5, null, (short) 0, (byte) 0, (byte) 0));
	}

	@Override
	public boolean update(byte[] baBuffer, short sOffset, byte bLength, byte bFormat) {

		return (InternalNativoJavaCard.CVM_Aux((short) -6, baBuffer, sOffset, bLength, bFormat) == (byte) OK);
	}

	@Override
	public boolean resetState() {

		return (InternalNativoJavaCard.CVM_Aux((short) -7, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean blockState() {

		return (InternalNativoJavaCard.CVM_Aux((short) -8, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean resetAndUnblockState() {

		return (InternalNativoJavaCard.CVM_Aux((short) -9, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public boolean setTryLimit(byte bTryLimit) {

		if (bTryLimit < 0) {
			return false;
		}

		return (InternalNativoJavaCard.CVM_Aux((short) bTryLimit, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}

	@Override
	public short verify(byte[] baBuffer, short sOffset, byte bLength, byte bFormat) {

		if (InternalNativoJavaCard.CVM_Aux((short) -10, baBuffer, sOffset, bLength, bFormat) == (byte) OK) {
			return CVM.CVM_SUCCESS;
		} else {
			return CVM.CVM_FAILURE;
		}
	}

//CDV
//#if $ant:CDV == true
        
// Amendment B SCP81
//#.if $ant:SCP_81 == true
	@Override
	public void requestHTTPAdministrationSession(byte[] triggeringParameters, short offset, short length) {

		// Obtenemos el contexto de la applicacion que ha invocado al metodo de disparo
		short contexto_cliente = InternalNativoJavaCard.getPreviousContext();
		short contexto_current = InternalNativoJavaCard.getCurrentFrameContext();

		InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);

		// Obtenemos la entrada en la tabla de applets al cliente
		short entrada = InternalNativoJavaCard.findAppletByContext(contexto_cliente);
		Applet obj_cliente = (Applet) InternalNativoJavaCard.getObjetoApplet(entrada);

		// Chequeamos los parametros de entrada.
		InternalNativoJavaCard.verificaArray(triggeringParameters, offset, length);

		short status = InternalNativoJavaCard.requestHTTPsConnection(triggeringParameters, offset, length, entrada, (short) 0);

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
//#.endif 
// Amendment B SCP81
        
//#endif
//CDV         

	@Override
	public void deselect(boolean appInstStillActive) {
		
	}

	@Override
	public boolean select(boolean appInstAlreadyActive) {
		return true;
	}
}
