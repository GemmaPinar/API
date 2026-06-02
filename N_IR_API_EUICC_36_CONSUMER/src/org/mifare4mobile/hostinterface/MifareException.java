package org.mifare4mobile.hostinterface;

import javacard.framework.*;

/**
 * This class throws JavaCard runtime instances of MifareException related to: <ul>
 * <li>M4MSystem</il>
 * <li>VirtualCardManagement</il>
 * <li>MifareClassicVC</li>
 * <li>MifareDESfireVC</li>
 * </ul>
 * @author MIFARE4Mobile industry group
 */


public class MifareException extends CardRuntimeException {

    // initialized when created by Dispatcher
    private static MifareException systemInstance;

    /*
     * Definitions of constant fields
     */

    /**
     * Indicates that the swap procedure is interrupted.
     */
    public final static short SWAP_ERROR = (short) 0x00ED;

    /**
     * Indicates that a contactless session is ongoing.
     */
    public final static short CONTACTLESS_SESSION = (short) 0x00F3;

    /**
     * Indicates that the given command cannot be executed because the swap counter reached maximum.
     */
    public final static short SWAPCOUNT_MAX = (short) 0x00EC;

    /**
     * Indicates that the given swap count is incorrect.
     */
    public final static short SWAPCOUNT_INVALID = (short) 0x00EB;

    /**
     * Indicates that the given command is not allowed due to invalid MAC or password.
     */
    public final static short NOT_AUTHORIZED = (short) 0x00E9;

    /**
     * Indicates that an image of the given ImplementationType cannot be swapped in or created as
     * the required memory space is already occupied by swapped in VC(s).
     * Else, a MIFARE Classic VC has already been enabled.
     */
    public final static short EMUL_FULL = (short) 0x00E6;

    /**
     * Indicates that the given ImplementationType or size is not supported by this implementation.
     */
    public final static short EMUL_NOT_SUPPORTED = (short) 0x00E5;

    /**
     * Indicates that the given command cannot be executed on the targeted VCx entry as it is swapped out.
     */
    public final static short VCX_SWAPPED_OUT = (short) 0x00E3;

    /**
     * Indicates that the given command cannot be executed on the targeted VCx entry. The given VCx
     * entry state is EMPTY or DEAD
     */
    public final static short VCX_INVALID = (short) 0x00E2;

    /**
     * Indicates that the targeted VCx entry is not supported by this implementation.
     */
    public final static short VCX_NOT_SUPPORTED = (short) 0x00E1;

    /**
     * Indicates that there is an error in the passed parameter(s). The MIFARE Implementation returns this error after checking
     * the consistency of the given parameters during entry of the function
     * (e.g. VCUIDOption set to 0x01 and no newVCUID presented).
     */
    public final static short PARAM_ERROR = (short) 0x00D4;

    /**
     * Indicates that a precondition of a command was not satisfied.
     */
    public final static short PRECONDITION_FAILED  = (short) 0x00BF;

    /**
     * Indicates that the given MasterUID is incorrect.
     */
    public final static short MASTERUID_ERROR = (short) 0x00E7;

    /**
     * Indicates that the given VCUID is not supported or incorrect.
     */
    public final static short VCUID_ERROR = (short) 0x00E8;

    /**
     * Indicates that an ATS is passed while this is not supported by the targeted ImplementationType (in case of MIFARE Classic).
     */
    public final static short ATS_ERROR = (short) 0x00D3;

    /**
     * Indicates that the given command is not allowed as it is not covered by the wholesale license.
     */
    public final static short LICENSE_ERROR = (short) 0x00EA;

    /**
     * Indicates that the given command has not been successfully executed.
     */
    public final static short GENERAL_ERROR = (short) 0x00CA;

    /**
     * Indicates an authentication error that occurred during the predictable challenge.
     */
    public final static short AUTHENTICATION_ERROR = (short) 0x00AE;

    /**
     * Indicates that the command code is not supported.
     */
    public final static short ILLEGAL_COMMAND_CODE = (short) 0x001F;

    /**
     * Indicates that it was an attempt was made to read data beyond the file's/record's limit.
     */
    public final static short BOUNDARY_ERROR = (short) 0x00BE;

    /**
     * Indicates that the targeted AID does not exist.
     */
    public final static short APPLICATION_NOT_FOUND = (short) 0x00A0;

    /**
     * Indicates that the targeted file does not exist.
     */
    public final static short FILE_NOT_FOUND = (short) 0x00F0;

    /**
     * Indicates that the entry does not hold a the correct vc type (MIFARE DESFire or MIFARE Classic).
     */
    public final static short WRONG_VCTYPE = (short) 0x00F4;

    /**
     * Indicates that the current MIFARE implementation does not support swapping.
     */
    public final static short SWAP_NOT_SUPPORTED = (short) 0x00EF;

    /*
     * Definitions of constructors
     */

    /**
     * Constructs a MifareException.
     * @param reason is the reason for the exception.
     */
    public MifareException(short reason){

        super(reason);
    }


    /*
    * Definitions of public methods (standard/contract APIs)
    */

    /**
    * Throws a JCRE instance of MifareException with the specified reason.
    * @param reason the reason for the exception.
    *
    * @throws <code>MifareException</code> always throws this.
    */
    public static void throwIt(short reason) throws MifareException
    {
        systemInstance.setReason(reason);
        throw systemInstance;
    }

 }


 