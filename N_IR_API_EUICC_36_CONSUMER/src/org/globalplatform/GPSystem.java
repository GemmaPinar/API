package org.globalplatform;

// #if $ant:GP22 == true
import javacard.framework.*;
import mmar.nativojc.InternalNativoJavaCard;
//import org.globalplatform.openprocessor.OpenEntryPoint;

/**
 *
 * The GPSystem class exposes a subset of the behavior of the OPEN to the
 * outside world. The OPEN implements and enforces a Card Issuer's security
 * policy relating to these services. This OPEN class provides functionality at
 * the same level as the JCRE, i.e. the "system" context with special
 * privileges. This class is composed of static methods visible to all applets
 * importing the globalplatform package.
 */

public class GPSystem {

	//Field Summary
	public static final byte APPLICATION_INSTALLED = (byte) 0x03;
	public static final byte APPLICATION_LOCKED = (byte) 0x80;
	public static final byte APPLICATION_SELECTABLE = (byte) 0x07;
	public static final byte CARD_INITIALIZED = (byte) 0x07;
	public static final byte CARD_LOCKED = (byte) 0x7F;
	public static final byte CARD_OP_READY = (byte) 0x01;
	public static final byte CARD_SECURED = (byte) 0x0F;
	public static final byte CARD_TERMINATED = (byte) 0xFF;
	public static final byte CVM_GLOBAL_PIN = (byte) 0x11;
	public static final byte FAMILY_AUHTORITY = (byte) 0x83;
	public static final byte FAMILY_AUTHORITY = (byte) 0x83;
	public static final byte FAMILY_CVM = (byte) 0x82;
	public static final byte FAMILY_HTTP_ADMINISTRATION = (byte) 0x84;
	public static final byte FAMILY_HTTP_REPORT = (byte) 0x85;
	public static final byte FAMILY_SECURE_CHANNEL = (byte) 0x81;
	public static final byte FAMILY_USSM = (byte) 0xA0;
	public static final byte GLOBAL_SERVICE_IDENTIFIER = (byte) 0x80;
	public static final byte SECURITY_DOMAIN_PERSONALIZED = (byte) 0x0F;

	// Internal family
	//public static final byte FAMILY_HTTP_ADMINISTRATION_ISDR = (byte)0x7F;
	//Internal final fields
	private static final byte NULL_POINTER_EXCEPTION = (byte) 0x05;
	private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;

	//Internal fields
	private static SecureChannel ISD = null; // Campo estatico que contiene la referencia al ISD (modelado como un objeto)
	private static CVM CVM = null; 			// Campo estatico que contiene la referencia al CVM (modelado como un objeto)
	//Constantes
	private static final short CONTEXTO_JCRE = (short) 0x0300;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 1 (0x01).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_1 = (byte) 0x01;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 2 (0x02).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_2 = (byte) 0x02;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 3 (0x03).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_3 = (byte) 0x03;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 4 (0x04).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_4 = (byte) 0x04;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 5 (0x05).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_5 = (byte) 0x05;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 6 (0x06).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_6 = (byte) 0x06;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 7 (0x07).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_7 = (byte) 0x07;

	/**
	 * Indicates that the CVM interface required is the ETSI PIN App 8 (0x08).
	 *
	 * @since export file version 1.5
	 */
	public static final byte CVM_ETSI_PIN_APP_8 = (byte) 0x08;

	/**
	 * This method returns the Life Cycle State of the current applet context.
	 * <p>
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * Open Platform Registry and retrieves the Life Cycle State.</em>
	 * </ul>
	 * <p>
	 * @return the Life Cycle State of the current applet context.
	 * @see
	 * <code>APPLICATION_INSTALLED, APPLICATION_SELECTABLE, SECURITY_DOMAIN_PERSONALIZED</code>
	 */
	public static byte getCardContentState() {

		return InternalNativoJavaCard.getCardContentState();
	}

	/**
	 * This method returns the Life Cycle State of the card.
	 * <p>
	 * @return the Life Cycle State of the card
	 * @see <code>CARD_OP_READY, CARD_INITIALIZED, CARD_SECURED, CARD_LOCKED,
	 * CARD_TERMINATED</code>
	 */
	public static byte getCardState() {

		return InternalNativoJavaCard.getCardState();
	}

	/**
	 * This method returns a handle to the CVM interface.
	 * <p>
	 * <p>
	 * Notes:<ul>
	 * <li><em>OPEN searches the GlobalPlatform Registry for the CVM Application
	 * that has the Global Service privilege and is uniquely registered with
	 * <code>FAMILY_CVM</code> and this <code> bCVMIdentifier</code> or is
	 * uniquely registered for the entire <code>FAMILY_CVM</code>;</em>
	 * <li><em>OPEN invokes the
	 * <code>Applet.getShareableInterfaceObject()</code> method of the
	 * corresponding CVM Application . OPEN provides the following parameters to
	 * the <code>Applet.getShareableInterfaceObject()</code> method: �clientAID�
	 * is set to the AID of the current applet context (i.e. the requesting
	 * on-card entity) and �parameter� is set to
	 * <code>GLOBAL_SERVICE_IDENTIFIER</code>;</em>
	 * <li><em>The CVM Application returns the reference of the Shareable
	 * Interface Object implementing the GlobalService interface. OPEN invokes
	 * the <code>GlobalService.getServiceInterface()</code> method with the
	 * following parameters: <code>�GPRegistryEntry�</code> is set to the
	 * GPRegistryEntry interface of the current applet context (i.e. the
	 * requesting on-card entity), <code>�sServiceName�</code> first byte is set
	 * to <code>FAMILY_CVM</code> and second byte to
	 * <code>bCVMIdentifier</code>, baBuffer is set to null (indicating no
	 * buffer), sOffset and sLength are set to zero;</em>
	 * <li><em>The CVM Application returns the reference of the Shareable
	 * Interface Object implementing the CVM interface corresponding to
	 * <code>bCVMIdentifier</code>. This handle is then returned by OPEN to the
	 * requesting applet.</em>
	 * </ul>
	 *
	 * @param bCVMIdentifier identifies the required CVM interface.
	 * @return the CVM interface object reference. <code>null</code> if there is
	 * no matching CVM Interface in the GlobalPlatform Registry.
	 * @see <code>CVM_GLOBAL_PIN</code>
	 */
	public static CVM getCVM(byte bCVMIdentifier) {

		short entrada;
		short serviceName;
		AID AIDCurrentApp;
		Applet CVMApp;
		CVM CVMObj;

		// Buscamos la aplicacion del contexto actual.
		entrada = InternalNativoJavaCard.findAppletByContext(InternalNativoJavaCard.getCurrentFrameContext());
		AIDCurrentApp = InternalNativoJavaCard.AIDDominio(entrada);

		// Componemos el identificador del servicio que queremos.
		serviceName = (short) (((short) FAMILY_CVM << 8) + (short) (0x00FF & bCVMIdentifier));

		// Buscamos la aplicacion que ofrece el servicio que queremos.
		CVMApp = InternalNativoJavaCard.ServiceAppRef(serviceName, (short)00);

		// Chequeamos que algun App tiene este privilegio
		if (CVMApp == null) {
			return null;
		}

		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(InternalNativoJavaCard.getContextoByObject(CVMApp));

		// Obtenemos la referencia del 'Shareable Interface Object' que implementa el interfaz 'GlobalService'.
		GlobalService SIO = (GlobalService) CVMApp.getShareableInterfaceObject(AIDCurrentApp, GLOBAL_SERVICE_IDENTIFIER);
		// Obtenemos la referencia del 'Shareable Interface Object' que implementa el interfaz 'CVM'.
		CVMObj = (CVM) SIO.getServiceInterface(getRegistryEntry(AIDCurrentApp), serviceName, null, (short) 0x00, (short) 0x00);

		// Retornamos la referencia al objeto CVM.
		return (CVMObj);
	}

	/**
	 * This method returns a handle to the SecureChannel interface.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * Open Platform Registry to determine the application's associated Security
	 * Domain,</em>
	 * <li><em>This method may be implemented using a similar mechanism as
	 * described for the <code>getCVM</code> method.</em>
	 * </ul>
	 * <p>
	 * @return the SecureChannel interface object reference.
	 */
	public static SecureChannel getSecureChannel() {

		short offDominio;
		short serviceName;
		AID AIDDominio;
		Applet SCApp;
		SecureChannel SCObj;

		// Obtenemos el AID del cliente
		AID AIDcliente = JCSystem.getAID();

		// Buscamos el SD asociado.
		offDominio = InternalNativoJavaCard.entradaDominioAsociado();
		AIDDominio = InternalNativoJavaCard.AIDDominio(offDominio);
		SCApp = InternalNativoJavaCard.getObjetoApplet(offDominio);

		// Componemos el identificador del servicio que queremos.
		serviceName = (short) (((short) FAMILY_SECURE_CHANNEL << 8) & (short) 0xFF00);

		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(InternalNativoJavaCard.getContextoByObject(SCApp));

		// Obtenemos la referencia del 'Shareable Interface Object' que implementa el interfaz 'GlobalService'.
		GlobalService SIO = (GlobalService) SCApp.getShareableInterfaceObject(AIDcliente, GLOBAL_SERVICE_IDENTIFIER);
		// Obtenemos la referencia del 'Shareable Interface Object' que implementa el interfaz 'SecureChannel'.
		SCObj = (SecureChannel) SIO.getServiceInterface(getRegistryEntry(AIDcliente), serviceName, null, (short) 0x00, (short) 0x00);

		// Retornamos la referencia al objeto SecureChannel.
		return (SCObj);
	}

	/**
	 * This method locks the card.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * Open Platform Registry and verifies that the application has the card
	 * lock privilege.</em>
	 * </ul>
	 * <p>
	 * @return <code>true</code> if card locked, <code>false</code> otherwise
	 */
	public static boolean lockCard() {

		byte result;

		result = InternalNativoJavaCard.lockCard();

		if (result == (byte) 0x01) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method terminates the card.
	 * <p>
	 * Notes:<ul>
	 * <li><em>This method shall not be invoked from the
	 * <code>Applet.install()</code> method.</em>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * Open Platform Registry and verifies that the application has the card
	 * terminate privilege.</em>
	 * </ul>
	 * <p>
	 * @return <code>true</code> if card terminated, <code>false</code>
	 * otherwise.
	 */
	public static boolean terminateCard() {

		byte result;

		if (!InternalNativoJavaCard.comprobarAcceso()) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		result = InternalNativoJavaCard.terminateCard();

		if (result == (byte) 0x01) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method sets the historical bytes of the ATR (Answer To Reset)
	 * string. The sequence of bytes will be visible on a subsequent power-up or
	 * cold reset.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * Open Platform Registry and verifies that the application has the "Card
	 * Reset" privilege for the current card I/O interface;</em>
	 * <li><em>The OPEN is responsible for synchronizing the length of
	 * historical bytes in Format Character T0 of the ATR.</em>
	 * </ul>
	 * <p>
	 * @param baBuffer the source byte array containing the ATR historical
	 * bytes.
	 * @param sOffset offset of the ATR historical bytes within source byte
	 * array.
	 * @param bLength the number of historical bytes.
	 * @return <code>true</code> if ATR bytes set, <code>false</code> otherwise.
	 */
	public static boolean setATRHistBytes(byte[] baBuffer, short sOffset, byte bLength) {

		short result;

		if (baBuffer == null) {
			throw (NullPointerException) InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
		}

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baBuffer);

		result = InternalNativoJavaCard.setATRHistBytes(baBuffer, sOffset, bLength);
		if ((result != (short) 0) && (result != (short) 1)) {
			if (result == ((short) 0x9900)) {
				throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
			}
			ISOException.throwIt(result);
		}

		if (result == (short) 0) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * This method sets the application specific Life Cycle State of the current
	 * applet context. Application specific Life Cycle States range from 0x07 to
	 * 0x7F as long as the 3 low order bits are set.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN shall reject any transition request to the Life Cycle
	 * State INSTALLED</em>
	 * <li><em>The OPEN shall reject any transition request to the Life Cycle
	 * State LOCKED.</em>
	 * <li><em>The OPEN locates the entry of the current applet context in the
	 * GlobalPlatform Registry and modifies the value of the Life Cycle
	 * State.</em>
	 * </ul>
	 * <p>
	 * @param bState the application specific state.
	 * @return true if the operation is successful, <code>false</code>
	 * otherwise.
	 * @see <code>SECURITY_DOMAIN_PERSONALIZED</code>
	 */
	public static boolean setCardContentState(byte bState) {

		short result;

		if ((result = InternalNativoJavaCard.setCardContentState(bState)) == (short) 0x0003) {
			TransactionException.throwIt(result);
		}

		if (result == (short) 0x0001) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * This method allows an Application (e.g. a CVM) to access the GP Registry
	 * entry of another Application. If no AID is input, this method provides
	 * the GP Registry entry of the requesting Application. It returns a handle
	 * to the GPRegistryEntry interface.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The OPEN verifies that the requesting Application has the Global
	 * Registry privilege, or is the Security Domain associated with the
	 * Application being investigated, or is the investigated Application
	 * itself.</em>
	 * </ul>
	 * <p>
	 * @param reqAID identifies the required GPRegistryEntry interface.
	 * @return The <code>GPRegistryEntry</code> interface reference
	 * corresponding to the input AID, or <code>null</code> if there is no
	 * Application in the GP Registry that corresponds to the input AID or if
	 * the requesting Application is not authorized to access the corresponding
	 * GP Registry entry.
	 * @see <code>AID</code>
	 */
	public static GPRegistryEntry getRegistryEntry(AID reqAID) {

		return (GPRegistryEntry) InternalNativoJavaCard.getRegistryEntry(reqAID);
	}

	/**
	 * This method returns a handle to the Global Services interface of a Global
	 * Services Application.
	 * <p>
	 * Notes:<ul>
	 * <li><em>The <code>serverAID</code> parameter is optional: if not known by
	 * the requesting on-card entity, it is set to <code>null</code>;</em>
	 * <li><em>The <code>sServiceName</code> parameter is mandatory. When the
	 * serverAID is Null, the OPEN searches the GlobalPlatform Registry for the
	 * Global Services Application corresponding to this unique
	 * <code>sServiceName</code> or to this entire service family. When the
	 * <code>serverAID</code> is not <code>null</code>, the OPEN checks that the
	 * <code>sServiceName</code> or to this entire service family is recorded in
	 * the GP Registry for this <code>serverAID</code>;</em>
	 * <li><em>OPEN invokes
	 * <code>the Applet.getShareableInterfaceObject()</code> method of the
	 * corresponding Global Services Application. OPEN provides the following
	 * parameters to the <code>Applet.getShareableInterfaceObject()</code>
	 * method: <code>clientAID</code> is set to the AID of the current applet
	 * context (i.e. the requesting on-card entity) and parameter is set to
	 * <code>GLOBAL_SERVICE_IDENTIFIER<code>;</em>
	 * <li><em>The Global Services Application returns the reference of the
	 * Shareable Interface Object implementing the GlobalService interface. This
	 * handle to the GlobalService interface is then returned by OPEN to the
	 * requesting applet.</em>
	 * </ul>
	 * <p>
	 * @param serverAID identifies the required Global Service Application AID
	 * or is null.
	 * @param sServiceName identifies the required Global Service Service Name
	 * or the entire Service Family.
	 * @return the GlobalService interface object reference or null.
	 * @see <code>AID</code>
	 * @see <code>GLOBAL_SERVICE_IDENTIFIER</code>, <code>FAMILY_CVM</code>,
	 * <code>FAMILY_SECURE_CHANNEL</code>, <code>FAMILY_USSM</code>
	 */
	public static GlobalService getService(AID serverAID, short sServiceName) {

		short entradaCurrent;
		AID AIDCurrentApp;
		//Applet ServiceApp;
		Applet auxApp;

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(serverAID);

		// Buscamos la aplicacion del contexto actual.
		entradaCurrent = InternalNativoJavaCard.findAppletByContext(InternalNativoJavaCard.getCurrentFrameContext());
		AIDCurrentApp = InternalNativoJavaCard.AIDDominio(entradaCurrent);
		if (serverAID==null){
			entradaCurrent = 0;

		}else{   
			// Buscamos la aplicacion que se corresponde con el servicio requerido o con su familia completa.
			entradaCurrent = InternalNativoJavaCard.findApplet(serverAID);
			if(entradaCurrent==0)
			   return null;
		}
		auxApp = InternalNativoJavaCard.ServiceAppRef(sServiceName,entradaCurrent);
		if (auxApp == null) {
			return null;
		}

		// Cambiamos el contexto
		InternalNativoJavaCard.switchContext(InternalNativoJavaCard.getContextoByObject(auxApp));

		// Obtenemos la referencia del 'Shareable Interface Object' que implementa el interfaz 'GlobalService'.
		GlobalService SIO = (GlobalService) auxApp.getShareableInterfaceObject(AIDCurrentApp, GLOBAL_SERVICE_IDENTIFIER);
		return SIO;
	}

}
//#else
// ESTA CLASE ES LA DE GP 2.1.1
import javacard.framework.*;
import mmar.nativojc.*;


import uicc.cat_re.*;


public class GPSystem extends java.lang.Object {

	public static final byte APPLICATION_INSTALLED = (byte) 0x03;
	public static final byte APPLICATION_SELECTABLE = (byte) 0x07;
	public static final byte SECURITY_DOMAIN_PERSONALIZED = (byte) 0x0F;
	public static final byte CARD_OP_READY = (byte) 0x01;
	public static final byte CARD_INITIALIZED = (byte) 0x07;
	public static final byte CARD_SECURED = (byte) 0x0F;
	public static final byte CARD_LOCKED = (byte) 0x7F;
	public static final byte CARD_TERMINATED = (byte) 0xFF;
	public static final byte CVM_GLOBAL_PIN = (byte) 0x11;

	private static final byte NULL_POINTER_EXCEPTION = (byte) 0x05;
	private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;

	private static SecureChannel ISD = null; // Campo estatico que contiene la referencia al ISD (modelado como un objeto)

	private static CVM CVM = null; 			// Campo estatico que contiene la referencia al CVM (modelado como un objeto)

	public static byte getCardContentState() {

		if (!InternalNativoJavaCard.comprobarAcceso()) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		return InternalNativoJavaCard.getCardContentState();
	}

	public static byte getCardState() {

		return InternalNativoJavaCard.getCardState();
	}

	public static org.globalplatform.CVM getCVM(byte bCVMIdentifier) {

		if (bCVMIdentifier != (byte) CVM_GLOBAL_PIN) {
			return null;
		}

		if (CVM == null) {			// Si todavia no se ha creado el objeto CVM --> Se crea

			CVM = new CVM_Class();

			InternalNativoJavaCard.cambiaaContextoJCRE(CVM);
		}

		return (CVM);				// Se retorna la referencia al objeto CVM
	}

	public static org.globalplatform.SecureChannel getSecureChannel() {

		short offDominio;

		if (!InternalNativoJavaCard.comprobarAcceso()) {

			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		offDominio = InternalNativoJavaCard.entradaDominioAsociado();

		if (offDominio == (byte) 0x00) {	// Es el ISD

			if (ISD == null) {			// Si todavia no se ha creado el objeto ISD --> Se crea

				ISD = new IssuerSecurityDomain();
			}

			return (ISD);				// Se retorna la referencia al objeto ISD
		} else {

			if (InternalNativoJavaCard.estadoCorrecto(offDominio) == (byte) 0) {

				ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
			}

			return (SecureChannel) JCSystem.getAppletShareableInterfaceObject(InternalNativoJavaCard.AIDDominio(offDominio), (byte) 0x01);
		}
	}

	public static boolean lockCard() {

		byte result;

		if (!InternalNativoJavaCard.comprobarAcceso()) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		result = InternalNativoJavaCard.lockCard();

		if (result == (byte) 0x01) {

			return true;
		} else {

			return false;
		}
	}

	public static boolean terminateCard() {

		byte result;

		if (!InternalNativoJavaCard.comprobarAcceso()) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		result = InternalNativoJavaCard.terminateCard();

		if (result == (byte) 0x01) {

			return true;
		} else {

			return false;
		}
	}

	public static boolean setATRHistBytes(byte[] baBuffer, short sOffset, byte bLength) {

		short result;

		if (!InternalNativoJavaCard.comprobarAcceso()) {

			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		if (baBuffer == null) {

			throw (NullPointerException) InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
		}

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baBuffer);

		result = InternalNativoJavaCard.setATRHistBytes(baBuffer, sOffset, bLength);

		if ((result != (short) 0) && (result != (short) 1)) {

			if (result == ((short) 0x9900)) {

				throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
			}

			ISOException.throwIt(result);
		}

		if (result == (short) 0) {

			return false;
		}

		return true;
	}

	public static boolean setCardContentState(byte bState) {

		short result;

		if (!InternalNativoJavaCard.comprobarAcceso()) {
			ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}

		if ((result = InternalNativoJavaCard.setCardContentState(bState)) == (short) 0x0003) {
			TransactionException.throwIt(result);
		}

		if (result == (short) 0x0001) {

			return true;
		}

		return false;
	}
}
//#endif
