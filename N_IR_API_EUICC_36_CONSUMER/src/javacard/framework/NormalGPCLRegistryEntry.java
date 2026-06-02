/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package javacard.framework;

import javacard.framework.*;
import org.globalplatform.*;
import org.globalplatform.contactless.*;
import  mmar.nativojc.*;



/**
 *
 * @author pablo.deantonio
 */
class NormalGPCLRegistryEntry implements org.globalplatform.GPRegistryEntry, org.globalplatform.contactless.GPCLRegistryEntry{


    public short entrada;

    public static final byte DEREGISTER     = (byte) 0x00;
    public static final byte GETPRIVILEGES  = (byte) 0x01;
    public static final byte GETSTATE       = (byte) 0x02;
    public static final byte ISASSOCIATED   = (byte) 0x03;
    public static final byte ISPRIVILEGED   = (byte) 0x04;
    public static final byte REGISTER       = (byte) 0x05;
    public static final byte SETSTATE       = (byte) 0x06;

   //Nuevas constantes CL.
    //Nativo_1
    public static final byte NEXT_CONFLICT_APP  = (byte) 0x10;
    public static final byte NEXT_CREL_APP      = (byte) 0x11;
    public static final byte NEXT_GROUP_MEMBER  = (byte) 0x12;
    public static final byte NEXT_REF_APP       = (byte) 0x13;
    public static final byte JOIN_GROUP         = (byte) 0x14;
    public static final byte GET_CRS_APP_OBJECT = (byte) 0x15;
    public static final byte GET_CREL_APP       = (byte) 0x16;
    public static final byte GET_CL_APP         = (byte) 0x17;
    public static final byte FINAL_LISTA_CREL   = (byte) 0x18;
    public static final byte ESTA_EN_CREL_LIST  = (byte) 0x19;
    /*Del 30 al 3F lo dejo reservado para las llamadas desde la GPCLSystem
     *public static final byte GET_NEXT_FAMILY_MODE_A   = (byte) 0x30;
     *public static final byte GET_NEXT_FAMILY_MODE_B   = (byte) 0x31;
     *public static final byte SET_VOLATILE_PRIORITY    = (byte) 0x32;
     */
    // Nativo_2
    public static final byte ADD_CREL           = (byte) 0x00;
    public static final byte ADD_GAL            = (byte) 0x01;
    public static final byte GET_CL_STATE       = (byte) 0x02;
    public static final byte GET_INFO           = (byte) 0x03;
    public static final byte IS_GROUP_HEAD      = (byte) 0x04;
    public static final byte IS_GROUP_MEMBER    = (byte) 0x05;
    public static final byte REMOVE_CREL        = (byte) 0x06;
    public static final byte REMOVE_GAL         = (byte) 0x07;
    public static final byte SET_CL_STATE       = (byte) 0x08;
    public static final byte SET_INFO           = (byte) 0x09;
    public static final byte SET_PARTIAL_SELECT = (byte) 0x0A;
    public static final byte GET_PARTIAL_ORDER  = (byte) 0x0B;
    /*Del 30 al 3F lo dejo reservado para las llamadas desde la GPCLSystem
     * public static final byte GET_CARD_INFO           = (byte) 0x33;
     * public static final byte SET_COM_INTERFACE       = (byte) 0x34;
     */

    //Constantes para el metodo setCLstate
    public static final byte CONDITIONS_NOT     = (byte) 0x20;
    public static final byte WRONG_DATA         = (byte) 0x21;

    //Constantes
    private static final short CONTEXTO_JCRE=(short)0x0300;
	private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte)0x01;

    NormalGPCLRegistryEntry(short entradaTabla){
        entrada = entradaTabla;
    }


    /**
    * This method allows a Global Services Application (e.g. a CVM Application) to deregister a service name.
    * <p>Notes:<ul>
    * <li><em>The OPEN checks that the requesting on-card entity has the Global Service Privilege and is associated
    * with this registry entry;</em>
    * <li><em>The OPEN checks that the service name is registered as unique for the requesting on-card entity.</em>
    * </ul>
    * @param sServiceName the unique service name to deregister.
    * @exception ISOException with the following reason code:
    * <li><code>ISO7816.SW_CONDITIONS_NOT_SATISFIED</code>
    */
    public void deregisterService(short sServiceName) throws ISOException{

				short res;

        res = InternalNativoJavaCard.GPRegistry((byte)entrada, DEREGISTER, null, null, sServiceName, (byte)0x00);

        if (res == 0x00){
					ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

    }

    /**
    * This method returns the Application's AID registered in the current GlobalPlatform Registry's entry.
    * <p>Notes:<ul>
    * <li><em>The OPEN checks that the requesting on-card entity has the Global Service Privilege and is associated
    * with this registry entry;</em>
    * <li><em>The OPEN checks that the service name is registered as unique for the requesting on-card entity.</em>
    * </ul>
    * @return the <code>AID</code> object.
    */
    public AID getAID(){

        return InternalNativoJavaCard.getAIDGPRegistryEntry((byte)entrada);
    }

    /**
    * This method returns all the Privileges bytes registered in the current GlobalPlatform registry entry.
    * @param baBuffer The byte array where Privileges bytes are to be stored.
    * @param sOffset The offset in baBuffer at which to begin the Privileges bytes.
    * @return sOffset + Length of the Privileges.
    * @exception ArrayIndexOutOfBoundsException <li>if storing the Privileges bytes would
    * cause access outside array bounds or the sOffset is negative.
    */
    public short getPrivileges(byte[] baBuffer, short sOffset) throws ArrayIndexOutOfBoundsException{

        short temp;

        temp = InternalNativoJavaCard.GPRegistry((byte)entrada, GETPRIVILEGES, null, baBuffer, sOffset, (byte)0x00);
        return (short)(temp + sOffset);
    }

    /**
    * This method returns the Life Cycle State registered in the current GlobalPlatform Registry entry.
    * @return The Life Cycle State as defined in section 11.11.
    */
    public byte getState(){

        return (byte)InternalNativoJavaCard.GPRegistry((byte)entrada, GETSTATE, null, null, (short)0x00, (byte)0x00);
    }

    /**
    * This method allows to verify if the entity whose AID is provided in the input parameters is registered
    * as the associated Security Domain of this GPRegistryEntry.
    * <p>Notes:<ul>
    * <li><em>The OPEN determines if the SDAID is registered in the current GlobalPlatform Registry's entry as
    * the associated Security Domain.</em>
    * </ul>
    * @param SDAID object of the investigated Security Domain.
    * @return True if the GP Registry references the Security Domain as being associated with this GPRegistryEntry, or
    *         False otherwise
    */
    public boolean isAssociated(AID SDAID){

        short temp;

        temp = InternalNativoJavaCard.GPRegistry((byte)entrada, ISASSOCIATED, SDAID, null, (short)0x00, (byte)0x00);

        if(temp == 0x01){
            return true;
        }
        else{
            return false;
        }
    }

    /**
    * This method allows an Application (e.g. a CVM Application) to verify if a given Privilege is registered
    * in this GPRegistryEntry (e.g. check the CVM Management privilege of another Application invoking
    * the CVM.update() method).
    * @param bPrivilege the privilege number to verify, as defined in Table 6-1.
    * @return True  if at least the referenced Privilege is registered in the GP Registry entry, or
    *         False if the referenced Privilege is not registered in the GP Registry entry.
    */
    public boolean isPrivileged(byte bPrivilege){

        short temp;

        temp = InternalNativoJavaCard.GPRegistry((byte)entrada, ISPRIVILEGED, null, null, (short)0x00, bPrivilege);

        if(temp == 0x01){
            return true;
        }
        else{
            return false;
        }
    }

    /**
    * This method allows a Global Services Application (e.g. a CVM Application) to register a unique service
    * identifier within the GlobalPlatform Registry.
    * <p>Notes:<ul>
    * <li><em>The OPEN checks that the requesting on-card entity has the Global Service Privilege and is associated
    * with the current GlobalPlatform Registry entry;</em>
    * <li><em>The OPEN checks that the requested service identifier matches with (one of) the Service Parameter(s)
    * recorded in the current GlobalPlatform Registry entry;</em>
    * <li><em>The OPEN checks that the service identifier is not already registered as unique by any other entry in
    * the GlobalPlatform Registry.</em>
    * </ul>
    * @param sServiceName the unique service name to register.
    * @exception ISOException with the following reason code:
    * <li><code>ISO7816.SW_CONDITIONS_NOT_SATISFIED</code>
    */
    public void registerService(short sServiceName) throws ISOException{

				short res;

        res = InternalNativoJavaCard.GPRegistry((byte)entrada, REGISTER, null, null, sServiceName, (byte)0x00);

        if (res == 0x00){
					ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

    }

    /**
    * This method allows the Life Cycle state of this GPRegistryEntry to be transitioned to the
    * requested target state.
    * <p>Notes:<ul>
    * <li><em>A transition request to the Life Cycle State INSTALLED shall be rejected;</em>
    * <li><em>A transition request to Life Cycle state other than APPLICATION_LOCKED and APPLICATION_UNLOCKED
    * shall be accepted only if the invoking Application  corresponds to this GPRegistryEntry;</em>
    * <li><em>An Application shall be able to lock and shall not be able to unlock itself;</em>
    * <li><em>Only an Application with GlobalLock privilege or the directly or indirectly associated Security Domain
    * of this GPRegistryEntry shall be able to lock or unlock this GPRegistry Entry;</em>
    * <li><em>This method shall fail if this GPRegsitryEntry corresponds to the Issuer Security Domain.</em>
    * </ul>
    * @param bState the target state for this GPRegistryEntry.
    * @return True  if the transition is successful, or
    *         False otherwise.
    */
    public boolean setState(byte bState){

        short temp;

        if (bState == GPSystem.APPLICATION_INSTALLED){
            return false;
        }

        temp = InternalNativoJavaCard.GPRegistry((byte)entrada, SETSTATE, null, null, (short)0x00, bState);

        if(temp == 0x01){
            return true;
        }
        else{
            return false;
        }
    }


    /*=========================================================================
     * PARTE CONTACTLESS
     =========================================================================*/
    //    Throws:
    //ISOException - with reason
    //•ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller of this method
    //  ◦is not the Security Domain directly associated with the applet represented by this entry, and
    //  ◦is not the Application represented by this entry.
    public void addToCRELApplicationList(byte[]baAID, short offsetAID, short lengthAID){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(baAID);

        if(InternalNativoJavaCard.GPCLRegistryEntry_2(baAID, offsetAID, lengthAID, (short)entrada, ADD_CREL)==0){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        return;
    }

    //    Throws:
    //ISOException - with reason
    //•ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller of this method
    //  ◦is not the Security Domain directly associated with the applet represented by this entry, and
    //  ◦is not the Application represented by this entry.
    public void addToGroupAuthorizationList(byte[] baAID, short offsetAID, short lengthAID){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(baAID);

        if(InternalNativoJavaCard.GPCLRegistryEntry_2(baAID, offsetAID, lengthAID, (short)entrada, ADD_GAL)==0){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return;
    }

    public byte getCLState(){
        return (byte)InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)entrada, (short)entrada, (short)entrada, GET_CL_STATE);
    }

    /*
     * Returns the contents of the Application Information entry in the GlobalPlatform registry.

        Parameters:
            buffer - where requested information shall be written. For the coding of the data see the documentation of the constants INFO_XX.
            offset - within buffer, where requested information shall be written.
            info - is any constant with name INFO_XX which is defined in this interface.
        Returns:
            (offset + length of data written in buffer)
        Throws:
        ISOException - with reason
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller
                ◦is not the Application itself, and
                ◦does not have the GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY privilege, and
                ◦is not a Security Domain directly associated to the Application referenced by this entry, and
                ◦is not a CREL Application registered in the CREL list of the Application referenced by this entry.
            •ISO7816.SW_WRONG_DATA if the value of info is unknown.
            •ISO7816.SW_RECORD_NOT_FOUND if the info is not present.
        ArrayIndexOutOfBoundsException - if storing the Application Information bytes would cause access outside array bounds or the offset is negative.
        NullPointerException - if buffer is null


     */
    public short getInfo(byte[] buffer, short offset, short info){

                
        // NullPointerException - if buffer is null
        if(buffer==null){
            throw new NullPointerException();
        }

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);

        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller!=this){
          if(caller.isPrivileged(org.globalplatform.GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY)==false){
              if(this.isAssociated(caller.getAID())==false){
                if(InternalNativoJavaCard.GPCLRegistryEntry_1(caller.getAID(), entrada, ESTA_EN_CREL_LIST)==null){
                    ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
                }
              }
            }
        }//if chequeo de condiciones

        switch(info){
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_CONTINUOUS_PROCESS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_COUNTER_UPDATE:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISCRETIONARY_DATA:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISPLAY_MESSAGE:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISPLAY_REQUIREMENT:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_FAMILY_IDENTIFIER:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_IMPLICIT_SELECTION_PROTOCOLS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_LOGO:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_POLICY_RESTRICTED_APPLICATIONS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_A:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_B:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_F:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_URI:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_IMPLICIT_SELECTION_RECOGNITION_ALGORITHM:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_SELECTION_PRIORITY:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_GROUP_HEAD_APPLICATION:
                break;
            default:
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                break;
        }

        short respuesta = InternalNativoJavaCard.GPCLRegistryEntry_2(buffer, (short)offset, (short)entrada, (short)info, GET_INFO);
        if((short)(respuesta-offset)==(short)0){
            ISOException.throwIt(ISO7816.SW_RECORD_NOT_FOUND);
        }
        //Chequeamos otras excepciones
        if((respuesta > (short)255)||(offset<(short)0)){
            //throw new ArrayIndexOutOfBoundsException();
			throw (ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
        }
        return respuesta;
    }

    /*
     * Retrieves the list of CREL Applications referenced by this entry.

        Parameters:
            oEntry - GPCLRegistryEntry
        Returns:
            •If the list is empty, this method returns null.
            •If oEntry is null, this method returns the first entry of the list.
            •If oEntry is not null and belongs to the list, this method returns the next entry of the list following oEntry.
            •If oEntry is not null and points to the last entry of the list, this method returns null.
            •If oEntry is not null but does not belong to the list, this method returns null.
        Throws:
        ISOException - with reason
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller has not PRIVILEGE_CONTACTLESS_ACTIVATION
     */
    public GPCLRegistryEntry getNextCRELApplication(GPCLRegistryEntry oEntry){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(oEntry);

        //Chequeo del privilegio de acuerdo al API
        GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());
        if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return((GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, entrada, (short)NEXT_CREL_APP));
        
    }

//    Retrieves the list of currently activated Contactless Applications that would conflict if the Contactless Application represented by this entry was activated.


    //Parameters:
    //oEntry - GPCLRegistryEntry
    //Returns:
    //  •If the list is empty, this method returns null.
    //  •If oEntry is null, this method returns the first entry of the list.
    //  •If oEntry is not null and belongs to the list, this method returns the next entry of the list following oEntry.
    //  •If oEntry is not null and points to the last entry of the list, this method returns null.
    //  •If oEntry is not null but does not belong to the list, this method returns null.
    //Throws:
    //ISOException - with reason
    //  •ISO7816.SW_CONDITIONS_NOT_SATISFIED if caller does not have the PRIVILEGE_CONTACTLESS_ACTIVATION privilege.
    public GPCLRegistryEntry getNextConflictingApplication(GPCLRegistryEntry oEntry){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(oEntry);

        //Chequeo del privilegio de acuerdo al API
        GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());
        if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return((GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, entrada, (short)NEXT_CONFLICT_APP));
    }

    /*
     * Retrieves the list of member Applications belonging to the Application Group represented by this entry (Head Application).

        Parameters:
            oEntry - GPCLRegistryEntry
        Returns:
            •If this entry does not represent a Head Application, this method returns null.
            •If the list is empty, this method returns null.
            •If oEntry is null, this method returns the first entry of the list.
            •If oEntry is not null and belongs to the list, this method returns the next entry of the list following oEntry.
            •If oEntry is not null and points to the last entry of the list, this method returns null.
            •If oEntry is not null but does not belong to the list, this method returns null.
        Throws:
        ISOException - with reason
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED
                ◦if the caller has not PRIVILEGE_CONTACTLESS_ACTIVATION and
                ◦is not a CRELApplication associated to this entry
    */
    public GPCLRegistryEntry getNextGroupMember(GPCLRegistryEntry oEntry){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(oEntry);

        //Obtenemos registry entry del caller
//        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        //Chequeamos que es un H.A.
        //if(this.isGroupHead()==false) return null;
        if(InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)0, (short)0, (short)entrada, IS_GROUP_HEAD)==0) return null;

        //Chequeamos el privilegio
//        if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
//            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
//        }

        GPCLRegistryEntry registro=(GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, entrada, NEXT_GROUP_MEMBER);
        
        return registro;
    }

    //Retrieves the list of Applications that reference this entry as one of their CREL Applications.

    //Parameters:
    //oEntry - GPCLRegistryEntry
    //Returns:
    //  •If the list is empty, this method returns null.
    //  •If oEntry is null, this method returns the first entry of the list.
    //  •If oEntry is not null and belongs to the list, this method returns the next entry of the list following oEntry.
    //  •If oEntry is not null and points to the last entry of the list, this method returns null.
    //  •If oEntry is not null but does not belong to the list, this method returns null.
    //Throws:
    //ISOException - with reason
    //  •ISO7816.SW_CONDITIONS_NOT_STATISFIED if the caller is not the Application represented by this entry.
    public GPCLRegistryEntry getNextReferencingApplication(GPCLRegistryEntry oEntry){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(oEntry);

        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller!=this){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        return((GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(oEntry, entrada, NEXT_REF_APP));

    }

    //Retrieves the list of CREL Applications referenced by this entry.

    //Parameters:
    //oEntry - GPCLRegistryEntry
    //Returns:
    //  •If the list is empty, this method returns null.
    //  •If oEntry is null, this method returns the first entry of the list.
    //  •If oEntry is not null and belongs to the list, this method returns the next entry of the list following oEntry.
    //  •If oEntry is not null and points to the last entry of the list, this method returns null.
    //  •If oEntry is not null but does not belong to the list, this method returns null.
    //Throws:
    //ISOException - with reason
    //  •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller has not PRIVILEGE_CONTACTLESS_ACTIVATION
    public short getPartialSelectionOrder(){

         GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller.isPrivileged(org.globalplatform.GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        
         return InternalNativoJavaCard.GPCLRegistryEntry_2(null, entrada, entrada, entrada, GET_PARTIAL_ORDER);
    }

    //Whether this entry represents a Group Head.

    //Returns:
    //  true true if this Application is a Group Head, false otherwise (either a Group Member or a standalone Application).
    //Throws:
    //ISOException - with reason
    //  •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller has not GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY
    public boolean isGroupHead(){

        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller.isPrivileged(org.globalplatform.GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        if(InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)0, (short)0, (short)entrada, IS_GROUP_HEAD)==0)
            return false;
        else return true;
    }

    //Whether this entry represents a Group Head.

    //Returns:
    //  true true if this Application is a Group Head, false otherwise (either a Group Member or a standalone Application).
    //Throws:
    //ISOException - with reason
    //  •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller has not GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY
    public boolean isGroupMember(){

        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller.isPrivileged(org.globalplatform.GPRegistryEntry.PRIVILEGE_GLOBAL_REGISTRY)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        if(InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)0, (short)0, (short)entrada, IS_GROUP_MEMBER)==0)
            return false;
        else return true;
    }

   /* Sets up this entry as a member of the Application Group with specified Head Application.

    Parameters:
        oHead - Head Application's AID. The null value shall be used to leave any Application Group to which this entry may belong (the method returns with no error if .
    Throws:
    ISOException - with reason
        •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller
            ◦is not the Application represented by this entry, or
            ◦is already associated to another Head Application and the
            oHead parameter is not null, or
            ◦is a Head application.
    */
    public void joinGroup(AID oHead){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(oHead);

        GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller!=this){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        //Si soy head
        if(this.isGroupHead()==true){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        if(InternalNativoJavaCard.GPCLRegistryEntry_1(oHead, entrada, JOIN_GROUP)==null){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return;
    }

    /*
     * Removes an AID from the CREL Application list referenced by this entry.

        Parameters:
        baAID - byte array containing the AID value
        offsetAID - start offset of the AID value
        lengthAID - length of the AID value
        Throws:
        ISOException - with reason
        •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller of this method
            ◦is not the Security Domain directly associated with the applet represented by this entry, and
            ◦is not the Application represented by this entry.
    */
    public void removeFromCRELApplicationList(byte[]baAID, short offsetAID, short lengthAID){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(baAID);

        //Chequeamos en C
        if(InternalNativoJavaCard.GPCLRegistryEntry_2(baAID, offsetAID, lengthAID, entrada, REMOVE_CREL)==0){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return;
    }

    /*
     * Removes an AID from the Group Authorization List. If the application represented by this entry is not a Head Application, or the specified AID does not belong to the Group Authorization List, then the method simply returns with no error.

        Parameters:
        baAID - byte array containing the AID value
        offsetAID - start offset of the AID value
        lengthAID - length of the AID value
        Throws:
        ISOException - with reason
        •ISO7816.SW_CONDITIONS_NOT_SATISFIED
            ◦if the caller application is neither the application represented by this entry or its associated Security Domain.
     */
    public void removeFromGroupAuthorizationList(byte[] baAID, short offsetAID, short lengthAID){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(baAID);

        //Chequeamos en C
        if(InternalNativoJavaCard.GPCLRegistryEntry_2(baAID, offsetAID, lengthAID, entrada, REMOVE_GAL)==0){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        return;
    }

    public byte setCLState(byte state){

        byte notificacion=0;
        short respuesta=0;
        short evento=0;
		GPCLRegistryEntry regAux = null;
        //Si intento cambiar al mismo estado-->no hago nada
        if(state==this.getCLState()) return state;
        
         GPCLRegistryEntry caller=(GPCLRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());
        /*
         * When this entry is a Group Member and is in STATE_CL_NON_ACTIVATABLE state then this entry
         follows the activation state of the Head Application when state transition of this entry
         is to STATE_CL_ACTIVATED or to STATE_CL_DEACTIVATED.
         */
        //if(this.isGroupMember()==true){
         if(InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)0, (short)0, (short)entrada, IS_GROUP_MEMBER)==1){
            if(this.getCLState()==org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE){
                //return org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE;
            }
        }

        /*
         * Only the application associated to this entry may transition to the STATE_CL_NON_ACTIVATABLE state.
         */
        if(state==org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE){
            if(this.isAssociated(InternalNativoJavaCard.getPreviousContextAID())==false){
                //if(caller!=this){
               if(caller.equals(this) == false){
                    return this.getCLState();
                }
            }
            //Cambiamos a NON_ACTIVATABLE
            respuesta = InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)state, entrada, (short)0, SET_CL_STATE);
            if(respuesta==CONDITIONS_NOT){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }
            else if(respuesta==WRONG_DATA){
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }

            if((respuesta & 0x10) == 0x10)
            {
                notificacion=1;
                evento=org.globalplatform.contactless.CLAppletEvent.EVENT_NON_ACTIVATABLE;
            }
        }

        /*
         * The application associated to this entry, or the Application with the
         PRIVILEGE_CONTACTLESS_ACTIVATION privilege, or CREL Applications registered in
         the CREL list of the associated applet may transition this entry to the STATE_CL_DEACTIVATED
         */
        if(state==org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_DEACTIVATED){
            //if(this.isAssociated(InternalNativoJavaCard.getPreviousContextAID())==false){
			if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
				if(caller.equals(this) == false){
					boolean encontrado = false;
					while ((regAux = (GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(regAux, entrada, (short)NEXT_CREL_APP)) != null){
						if(caller.equals(regAux) == true){
							encontrado = true;
							break;
						}
					}
					if (encontrado == false){
						return this.getCLState();
					}
				}
			}
            //}

            //Ya podemos llamar a C para chequear la ultima condicion y cambiar el estado
            respuesta = InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)state, entrada, (short)0, SET_CL_STATE);

            if(respuesta==CONDITIONS_NOT){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }
            else if(respuesta==WRONG_DATA){
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }

            if((respuesta & 0x10) == 0x10)
            {
                notificacion=1;
                evento=org.globalplatform.contactless.CLAppletEvent.EVENT_DEACTIVATED;
            }
        }

        //ESTADO ACTIVATE-->Empieza la fiesta
        if(state==org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_ACTIVATED){

						//VISA REQUIREMENT
						if(this.getCLState() == org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE){
								ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
						}

						/*
             * When the state transition of this entry is to STATE_CL_ACTIVATED,

                •the caller must have the PRIVILEGE_CONTACTLESS_ACTIVATION privilege, or
                •the caller must be the application associated with this entry and have the PRIVILEGE_CONTACTLESS_SELF_ACTIVATION privilege,
                •otherwise
                    ◦The OPEN will locate the CRSApplication.
                    ◦The OPEN will call the CRSApplication.processCLRequest(GPRegistryEntry, GPCLRegistryEntry, short)
                    ◦The CRSApplication shall use setCLState(byte) to change the application state on the contactless interface.

             */
            if(caller.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
                if(caller==this){
                    if(this.isPrivileged(org.globalplatform.contactless.GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_SELF_ACTIVATION)==false){
                        //otherwise
                        CRSApplication CRSapplet=(CRSApplication)InternalNativoJavaCard.GPCLRegistryEntry_1(null, (short)0, GET_CRS_APP_OBJECT);
                        CRSapplet.processCLRequest(caller, this, org.globalplatform.contactless.CLAppletEvent.EVENT_ACTIVATED);
                        return(this.getCLState());
                    }
                }
            }

            //The OPEN is responsible to notify all Application(s) implementing
            //CRELApplication.notifyCLEvent(GPCLRegistryEntry, short). If the Application associated
            //to this entry, implements the interface CLApplet and the Application is not at the origin
            //of the request then OPEN shall notify the application by calling CLApplet.notifyCLEvent(short)

            respuesta=(byte)InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)state, entrada, (short)0, SET_CL_STATE);

            if(respuesta==CONDITIONS_NOT){
                ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
            }
            else if(respuesta==WRONG_DATA){
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
            }

            if((respuesta & 0x10) == 0x10)
            {
                notificacion=1;
                evento=org.globalplatform.contactless.CLAppletEvent.EVENT_ACTIVATED;
            }
        }
         //Si ha habido cambio de estado-->Notifico
         if(notificacion!=0){

            CRELApplication listener=null;
            byte flag=1;

            //Obtenemos el contexto en curso actual
             short contextoActual=InternalNativoJavaCard.getCurrentFrameContext();

            //Reseteamos la marca para empezar a devolver las CREL desde el inicio
            InternalNativoJavaCard.GPCLRegistryEntry_1(null, (short)0, FINAL_LISTA_CREL);

            //Bucle para notificar a sus listeners
            while(flag!=0){
               try{
                //Cambiamos a contexto del JCRE
                InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);

                Applet appListener = (Applet)InternalNativoJavaCard.GPCLRegistryEntry_1(null, entrada, GET_CREL_APP);
                //Obtenemos el listener
                listener=(CRELApplication)appListener.getShareableInterfaceObject(null, GPCLSystem.GPCL_CREL_APPLICATION);

                if(listener!=null){
                    listener.notifyCLEvent(this, evento);
                }
               }catch(Exception e){

                }finally{
                    if(InternalNativoJavaCard.GPCLRegistryEntry_1(null, entrada, FINAL_LISTA_CREL)==null) flag=0;
                    //Restauramos el contexto
                    InternalNativoJavaCard.switchContext(contextoActual);
                }
            }//while
            CLApplet yo=null;
            //Si no soy el origen
            if(caller!=this){
                try{
                    //Cambiamos a contexto del JCRE
                    InternalNativoJavaCard.switchContext(CONTEXTO_JCRE);
                    //Obtenemos el objeto app
                    Applet appYo=(Applet)InternalNativoJavaCard.GPCLRegistryEntry_1(null, entrada, GET_CL_APP);
                    //Obtenemos el ClApplet
                    yo=(CLApplet)appYo.getShareableInterfaceObject(null, GPCLSystem.GPCL_CL_APPLICATION);
                    if(yo!=null){
                       yo.notifyCLEvent(evento);
                    }
                }catch(Exception e){

                }finally{
                   //Restauramos el contexto
                    InternalNativoJavaCard.switchContext(contextoActual);
                }
            }//caller!=this
         }//notificacion

         //En caso de desactivar/activar una HEAD, debo activar todas sus members
        //if(this.isGroupHead()==true){
//-+-//
//         if(InternalNativoJavaCard.GPCLRegistryEntry_2(null, (short)0, (short)0, (short)entrada, IS_GROUP_HEAD)==1){
//            GPCLRegistryEntry member;
//            //member=this.getNextGroupMember(null);
//            member=(GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(null, entrada, NEXT_GROUP_MEMBER);
//
//            byte newState=state;
//            //Si paso la head a non activable todas las member pasan a deactivated
//            if(state==org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE){
//                newState=org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_DEACTIVATED;
//            }
//            //inicializo locales
//            short ind=0;
//            short flag=0;
//            //Si tiene members
//            while(member!=null){
//                //Si la aplicaion miembro está en no activable paso a la siguiente
//                if(member.getCLState()!=org.globalplatform.contactless.GPCLRegistryEntry.STATE_CL_NON_ACTIVATABLE){
//                    //Set nuevo estado, capturo las excepciones para seguir con el bucle
//                    try{
//                        //member.setCLState(newState);
//                        InternalNativoJavaCard.GPCLRegistryEntry_1((Object)member, (short)newState, (short)0x35);
//                    }catch(ISOException e){
//
//                   }
//                }
//                //Obtenemos la siguiente member
//                try{
//                    //member=this.getNextGroupMember(member);
//                    member=(GPCLRegistryEntry)InternalNativoJavaCard.GPCLRegistryEntry_1(member, entrada, NEXT_GROUP_MEMBER);
//                }catch(ISOException e){
//                    member=null;
//                }
//                
//            }
//        }
//-+-//
         //Aqui solo llegamos cuando se ha cambiado el estado correctamente!!!
         return state;
    }

    /*
     * Updates the contents of the Information associated to this GPCLRegistryEntry.

        Parameters:
            buffer - contains the updated information. For the coding of the data see the documentation of the constants INFO_XX.
            offset - within buffer, where updated information can be found
            length - of the updated information
            info - is any constant with name INFO_XX which is defined in this interface.
        Returns:
            (offset + length)
        Throws:
        ISOException - with reason
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller
                ◦is not the Application referenced by this entry, and
                ◦is not a Security Domain directly or indirectly associated to the Application referenced by this entry.
            •ISO7816.SW_WRONG_DATA if the value of info is unknown.
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the info indicates a READ ONLY information.
     *
        ArrayIndexOutOfBoundsException - if storing the Application Information bytes would cause access outside array bounds or the offset is negative.
        NullPointerException - if buffer is null
     */
    public short setInfo(byte[] buffer, short offset,short length, short info){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);

        GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());
        
        if(caller!=this){
            if(this.isAssociated(caller.getAID())==false){
                if(InternalNativoJavaCard.GPCLRegistryEntry_1(caller.getAID(), entrada, ESTA_EN_CREL_LIST)==null){
                    ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
                }
              }
        }
        
        switch(info){
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_CONTINUOUS_PROCESS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_COUNTER_UPDATE:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISCRETIONARY_DATA:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISPLAY_MESSAGE:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_DISPLAY_REQUIREMENT:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_FAMILY_IDENTIFIER:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_IMPLICIT_SELECTION_PROTOCOLS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_LOGO:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_POLICY_RESTRICTED_APPLICATIONS:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_A:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_B:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_PROTOCOL_DATA_TYPE_F:
            case org.globalplatform.contactless.GPCLRegistryEntry.INFO_URI:
                break;
            default:
                ISOException.throwIt(ISO7816.SW_WRONG_DATA);
                break;
        }

        short respuesta=InternalNativoJavaCard.GPCLRegistryEntry_2(buffer, offset, length, info, SET_INFO);

        //Si no es un Sd asociado a la app
        if(respuesta==0){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        return respuesta;
    }

    /*
     * Manages the order of the GlobalPlatform Registry used by application selection by AID matching.
        If this entry is a Head Application, all Group Members are moved together with the Head Application in the same order.


        Parameters:
            TopBottom -
        •true: this entry (and associated Group Members, possibly) acquires highest priority for partial selection (i.e. first selected).
        •false: this entry (and associated Group Members, possibly) acquires lowest priority for partial selection (i.e. last selected).
        Throws:
        ISOException - with reason
            •ISO7816.SW_CONDITIONS_NOT_SATISFIED if the caller has not PRIVILEGE_CONTACTLESS_ACTIVATION

     */
    public void setPartialSelectionOrder(boolean TopBottom){
        //Paso en offset el boolean
        short boleano=0;
        if(TopBottom==true){
            boleano=1;
        }

        GPRegistryEntry caller=(GPRegistryEntry)InternalNativoJavaCard.getRegistryEntry(InternalNativoJavaCard.getPreviousContextAID());

        if(caller.isPrivileged(GPCLRegistryEntry.PRIVILEGE_CONTACTLESS_ACTIVATION)==false){
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }

        InternalNativoJavaCard.GPCLRegistryEntry_2(null, boleano, (short)entrada, (short)0, SET_PARTIAL_SELECT);

        return;
    }
}
