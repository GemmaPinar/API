package org.globalplatform.contactless;

import javacard.framework.*;
import mmar.nativojc.InternalNativoJavaCard;
import mmar.nativo.InternalNativo;
import org.globalplatform.*;
//import org.globalplatform.openprocessor.OpenEntryPoint;
import uicc.cat_re.Dispatcher;


/**
*
* The GPCLSystem class exposes a subset of the behavior of the CRS (OPEN extension)
* to other on-card components.
* The class is composed of static methods visible to all applets importing the
* org.globalplatform.contactless package.
*
* Static methods are provided to:
* <ul>
* <li>Retrieve Contactless Registry Objects
* <li>Configure access to ISO 14443 interface
* <li>Set Volatile Priority
* <li>Retrieve the OPEN's Default and Current Protocol Parameters
* <ul>
* <li>Default Protocol Parameter,
* <li>Current Protocol Parameters,
* </ul>
* </ul>
*/
public class GPCLSystem {

	private GPCLSystem() {
		// empty
	}

  /**
	 * The OPEN uses this identifier to retrieve the {@link CLApplet} interface implemented by an applet.
	 */
	public static final byte GPCL_CL_APPLICATION=(byte)0x86;
	/**
	 * The OPEN uses this identifier to retrieve the {@link CRSApplication} interface implemented by an applet.
	 */
	public static final byte GPCL_CRS_APPLICATION=(byte)0x84;
	/**
	 * The OPEN uses this identifier to retrieve the {@link CRELApplication} interface implemented by an applet.
	 */
	public static final byte GPCL_CREL_APPLICATION=(byte)0x85;

	/**
	 * Gets a reference to a {@link GPCLRegistryEntry} interface.
	 * <p>
	 * If no AID is input (i.e. <code>entry</code> is <code>null</code>),
	 * this method provides the {@link GPCLRegistryEntry} of the
	 * requesting applet.
	 * <p>
	 * Contactless applets are those applets that have access to the contactless interface, as defined by Communication Interface Access Parameters (see INSTALL system parameter Tag 'A5' or, if not present, implementation-dependent default OPEN values ).
	 *
	 * @param oAID identifies the applet for which the {@link GPCLRegistryEntry} interface should be
	 * retrieved, or <code>null</code>.
	 *
	 * @return the {@link GPCLRegistryEntry} interface object, or
	 *         <code>null</code>
	 *      	                    <li>if there is no applet with the specified AID or,
	 * 			<li>if the caller
	 * 				<ul>
	 * 					<li>has not GLOBAL REGISTRY privilege, and
	 * 					<li>has not CONTACTLESS ACTIVATION privilege, and
	 * 					<li>is not the Security Domain directly associated with the applet being investigated, and
	 * 					<li>is not the investigated applet itself, and
	 * 					<li>is a not CREL Application registered in the investigated applet's CREL list
	 * 				</ul>
	 */
	public static GPCLRegistryEntry getGPCLRegistryEntry(AID oAID) {

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(oAID);

            return (GPCLRegistryEntry)InternalNativoJavaCard.getCLRegistryEntry(oAID);
	}
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for all Contactless applications that belong to any family
	 */
	public static final short AFI_ANY = (short)0x0000;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Transport family
	 */
	public static final short AFI_TRANSPORT=(short)0x10;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Financial family
	 */
	public static final short AFI_FINANCIAL=(short)0x20;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Identification family
	 */
	public static final short AFI_IDENTIFICATION=(short)0x30;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Telecommunication family
	 */
	public static final short AFI_TELECOMMUNICATION=(short)0x40;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Medical family
	 */
	public static final short AFI_MEDICAL=(short)0x50;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Multimedia family
	 */
	public static final short AFI_MULTIMEDIA=(short)0x60;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Gaming family
	 */
	public static final short AFI_GAMING=(short)0x70;
	/**
	 * Constant to use with {@link #getNextGPCLRegistryEntry(GPCLRegistryEntry, short)}
	 * to look for applications that belong to the Data Storage family
	 */
	public static final short AFI_DATA_STORAGE=(short)0x80;
	/**
	 * Iterates over contactless Applications belonging to a particular application family.
	 *
	 * The OPEN maintains an internal list of contactless applets. This method
	 * returns the {@link GPCLRegistryEntry} object for the next contactless applet that
	 * matches the search criteria.
	 * <p>
	 * Contactless applets are those applets that have access to the contactless interface, as defined by Communication Interface Access Parameters (see INSTALL system parameter Tag 'A5' or, if not present, implementation-dependent default OPEN values ).
	 * <p>
	 * <ul>
	 * <li>Application with GLOBAL REGISTRY privilege can iterate over all contactless Applications.
	 * <li>Application with CONTACTLESS ACTIVATION privilege can iterate over all contactless Applications.
	 * <li>A CREL Application can only iterate over its referencing contactless Applications.
	 * <li>Security Domain can only iterate on its directly or indirectly associated contactless Application(s)
	 *     unless it has the GLOBAL REGISTRY privilege.
	 * </ul>
	 * @param oEntry
	 * <ul>
	 * 	<li>if <code>oEntry</code> is null, this method returns the first Entry matching the specified family.
	 *	<li>If the list is empty, the method shall return null.
	 *	<li>If <code>oEntry</code> is not null, and represents an application matching the specified family,
	 *	this method retrieves the next application matching the specified family, otherwise it shall return null.
	 *	<li>If <code>oEntry</code> points to the last application matching the specified family, the method shall return null.
	 *</ul>
	 * @param sFamily the Family Identifier to look for.
	 *
	 * @return the reference to the {@link GPCLRegistryEntry} interface object of the contactless applet matching the search
	 * criteria; <code>null</code> is returned if no application is matching or the end of the list is reached.
	 *
	 * @exception ISOException with reason code
	 * <ul>
	 * <li> <code>ISO7816.SW_CONDITIONS_NOT_SATISFIED</code> if
	 * <ul>
	 * <li>the caller has not GLOBAL REGISTRY privilege, and
	 * <li>the caller has not CONTACTLESS ACTIVATION privilege, and
	 * <li>the caller is not a Security Domain or is a Security Domain but the <code>oEntry</code> is not
	 *     directly associated with this Security Domain, and
	 * <li>the caller is not a CREL Application, or is a CRELApplication but the <code>oEntry</code> is not
	 *     referencing this CREL Application.
	 * </ul>
	 * </ul>
	 * @exception SecurityException if <code>oEntry</code> is not a JCRE-owned instance of {@link GPCLRegistryEntry}.
	 *
	 * @see #AFI_ANY
	 * @see #AFI_TRANSPORT
	 * @see #AFI_TELECOMMUNICATION
	 * @see #AFI_MULTIMEDIA
	 * @see #AFI_MEDICAL
	 * @see #AFI_IDENTIFICATION
	 * @see #AFI_GAMING
	 * @see #AFI_FINANCIAL
	 * @see #AFI_DATA_STORAGE
	 */
	public static GPCLRegistryEntry getNextGPCLRegistryEntry(GPCLRegistryEntry oEntry, short sFamily) {

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(oEntry);

            //Chequeamos las condiciones
            if(InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, sFamily, (short)0x30)==null){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }

            return((GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, sFamily, (short)0x31));
        }


	/**
	 * Sets up or discards the volatile priority.
	 *
	 * @param oEntry
	 * <ul>
	 * 	<li><code>null</code> value discards the volatile priority</li>
	 *  <li>The {@link GPCLRegistryEntry} to set in the volatile priority
	 *  If this entry corresponds to a Head Application, then
	 *  all applications of corresponding group are part of the volatile priority
	 *  in the same order as in the GlobalPlatform registry.</li>
	 *  </ul>
	 * @exception ISOException with reason code
	 * <ul>
	 * <li><code>ISO7816.SW_CONDITIONS_NOT_SATISFIED </code>
	 * 	if the caller has not {@link GPCLRegistryEntry#PRIVILEGE_CONTACTLESS_ACTIVATION} or the {@link GPCLRegistryEntry} corresponds to a Member Application</li>
	 * </ul>
	 * @exception SecurityException if <code>oEntry</code> is not a JCRE-owned instance of {@link GPCLRegistryEntry}.
	 */
	public static void setVolatilePriority(GPCLRegistryEntry oEntry){

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(oEntry);

            //Obtenemos registry entry del caller
            GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getAID());

            //Chequeamos el privilegio
            if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }
            //Llamada al nativo
            InternalNativoJavaCard. GPCLRegistryEntry_1(oEntry, (short)0, (short)0x32);

            return;
	}
	/**
	 * The requested information is the DEFAULT_PROTOCOL_DATA_TYPE_A  (i.e. content of INSTALL system parameter Tag '86' when sent to update OPEN parameters).
	 */
	public final static short CARD_INFO_DEFAULT_PROTOCOL_DATA_TYPE_A=(short)0x01;
	/**
	 * The requested information is the DEFAULT_PROTOCOL_DATA_TYPE_B  (i.e. content of INSTALL system parameter Tag '87' when sent to update OPEN parameters).
	 */
	public final static short CARD_INFO_DEFAULT_PROTOCOL_DATA_TYPE_B=(short)0x02;
	/**
	 * The requested information is the DEFAULT_PROTOCOL_DATA_TYPE_F (reserved for future usage).
	 */
	public final static short CARD_INFO_DEFAULT_PROTOCOL_DATA_TYPE_F=(short)0x03;
	/**
	 * The requested information is the CURRENT_PROTOCOL_DATA_TYPE_A (i.e. encoded as the content of sub tag 'A0' of INSTALL system parameter Tag '86').
	 */
	public final static short CARD_INFO_CURRENT_PROTOCOL_DATA_TYPE_A=(short)0x04;
	/**
	 * The requested information is the CURRENT_PROTOCOL_DATA_TYPE_B (i.e. encoded as the content of sub tag 'A0' of INSTALL system parameter Tag '87').
	 */
	public final static short CARD_INFO_CURRENT_PROTOCOL_DATA_TYPE_B=(short)0x05;
	/**
	 * The requested information is the CURRENT_PROTOCOL_DATA_TYPE_F (reserved for future usage).
	 */
	public final static short CARD_INFO_CURRENT_PROTOCOL_DATA_TYPE_F=(short)0x06;

	/**
	 * The Card GPCLentry update counter.
	 * Each time a {@link GPCLRegistryEntry} information is updated this counter is incremented.
	 * Used to synchronize the CRS/CREL application list.
	 */
	public final static short CARD_INFO_COUNTER_UPDATE=0x07;

	/**
	 * Retrieve the OPEN's conctactless parameters.
	 *
	 * @param buffer where requested information shall be written
	 * @param offset within <code>buffer</code>, where requested information shall be written
	 * @param info any CARD_INFO_XX constant.
	 *
	 * @return (<code>offset</code> + length of data written in <code>buffer</code>)
	 *
	 * @exception  <code>ArrayIndexOutOfBoundsException</code>
	 * if storing the Application Information bytes would cause access
	 * outside array bounds or the <code>offset</code> is negative.
	 *
	 * @exception NullPointerException
	 * if <code>buffer</code> is <code>null</code>
	 */
	public static short getCardCLInfo(byte[] buffer,short offset,short info){

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(buffer);

            offset=InternalNativoJavaCard.GPCLRegistryEntry_2(buffer, offset, info, info, (short)0x33);
            return offset;
	}

	/**
	 * This constant is used with  {@link #setCommunicationInterface(short, boolean)}
	 * to manage a ISO14443 based communication interface. deprecated
	 */
	public final static short GPCL_INTERFACE_ISO14443=(short)0x01;
	/**
	 * Switches ON or OFF persistently the specified communication interface at
	 * GlobalPlatform card level.  The technical means for switching an interface
	 * ON and OFF are implementation dependent.
	 * When the contactless interface is switched off, a reset of the contactless
	 * interface shall be performed.
	 * @param sInterface the interface identifier: 	GPCL_INTERFACE_ISO14443.
	 *
	 * @param onOff <code>true</code> to switch ON, <code>false</code> to switch OFF
	 *
	 * @exception ISOException with reason code
	 * <ul>
	 * <li><code>ISO7816.SW_CONDITIONS_NOT_SATISFIED</code> if the caller has not
	 * {@link GPCLRegistryEntry#PRIVILEGE_CONTACTLESS_ACTIVATION} when managing the {@link #GPCL_INTERFACE_ISO14443}
	 * <li><code>ISO7816.SW_WRONG_DATA</code>if sInterface identifier does not exist.
	 * </ul>
	 */
	public static void setCommunicationInterface(short sInterface,boolean onOff){

            //Obtenemos registry entry del caller
            GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getAID());

            //Chequeamos el privilegio
            if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }

            //Comprobamos que sea un interfaz valido
            if(sInterface!=GPCL_INTERFACE_ISO14443){
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }

            short estado=0;
            if(onOff==true){
                estado=1;
            }

            InternalNativoJavaCard.GPCLRegistryEntry_2(null, sInterface, estado, estado, (short)0x0C);

            return;
	}

	/**
   * Checks whether a {@link GPRegistryEntry} can be accessed through specified communication interface.
	 * @param sInterface {@link #GPCL_INTERFACE_ISO14443}
	 * @exception ISOException with reason code <ul>
	 * <li><code>ISO7816.SW_WRONG_DATA</code> if <code>sInterface</code> identifier is not defined.
	 * </ul>
   * @since export file version 1.1
   */
  public static boolean checkCommunicationInterfaceAccess(GPRegistryEntry entry, short sInterface) {
    //return false;

    //Chequeamos el identificador
    if(sInterface!=GPCL_INTERFACE_ISO14443){
      ISOException.throwIt((short)ISO7816.SW_WRONG_DATA);
    }

    // Firewall Java Card
    InternalNativoJavaCard.accesoGrupo2Native(entry);

    if(InternalNativoJavaCard.GPCLRegistryEntry_1(entry.getAID(), sInterface, (short)0x34)==null) return false;
    return true;
  }
    //  The Secure Element is of type UICC.
    public static final byte SECURE_ELEMENT_UICC = (byte)0x01;
    //  The Secure Element is of type Embedded Secure Element.
    public static final byte SECURE_ELEMENT_EMBEDDED = (byte)0x02;
    // The Secure Element is of type SD Card.
    public static final byte SECURE_ELEMENT_SDCARD = (byte)0x03;
    //The Secure Element type is of unknown type.
    public static final byte SECURE_ELEMENT_UNKNOWN =  (byte)0x00;
    //This constant is used with setCommunicationInterface(short, boolean) to manage the availability of the proximity based communication interface.
    public static final short GPCL_PROXIMITY_IO_INTERFACE = (byte)0x01;
    //    The handset display is available.
    public static final byte HOST_DEVICE_DISPLAY_AVAILABLE  = (byte)0x01;
    //    The handset display is not available.
    public static final byte HOST_DEVICE_DISPLAY_NOT_AVAILABLE = (byte)0x00;
    // The OPEN uses this identifier to retrieve the CLAppletActivationPolicy interface implemented by an applet.
    public static final byte GPCL_CL_APPLICATION_ACTIVATION_POLICY = (byte) 0x83;



    public static void launchHostDeviceApplication(byte[] parameters, short offset, short length)  {


        // verifica integridad array
        InternalNativoJavaCard.accesoGrupo2Native(parameters);
        //java.lang.SecurityException - if parametersis not accessible in the caller's context e.g. parameters is not a global array nor an array belonging to the caller context.
        Dispatcher.lanzaExcepcionHCI(InternalNativo.HCI_API_prepareAndSendTransactionEvent2(parameters, offset, length));
    }

    public static byte getSecureElementType() {

        return SECURE_ELEMENT_UICC;

    }

    public static byte getHostDeviceDisplayState(){

        return  HOST_DEVICE_DISPLAY_NOT_AVAILABLE;
    }






 }



