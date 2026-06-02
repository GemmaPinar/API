/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package javacard.framework;

import org.globalplatform.*;
import  mmar.nativojc.*;



/**
 *
 * @author pablo.deantonio
 */
class NormalGPRegistryEntry implements org.globalplatform.GPRegistryEntry{

    public short entrada;

    public static final byte DEREGISTER     = (byte) 0x00;
    public static final byte GETPRIVILEGES  = (byte) 0x01;
    public static final byte GETSTATE       = (byte) 0x02;
    public static final byte ISASSOCIATED   = (byte) 0x03;
    public static final byte ISPRIVILEGED   = (byte) 0x04;
    public static final byte REGISTER       = (byte) 0x05;
    public static final byte SETSTATE       = (byte) 0x06;


    NormalGPRegistryEntry(short entradaTabla){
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

}

