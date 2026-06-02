package org.mifare4mobile.hostinterface;

import javacard.framework.*;
import mmar.nativojc.*;


/**
 * This class exposes methods for the M4M framework.
 *
 *
 * The M4MSystem class exposes the following methods:
 * <ul>
 * <li><b>Virtual Card creation</b>. To create a Virtual Card after issuance of the
 * Secure Element.</li>
 * <li><b>Virtual Card association</b>. To associate an existing Virtual Card in {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED} state of the
 * Secure Element with an Application.</li>
 * <li><b>MIFARE Implementation Retrieval</b>. To retrieve MIFARE Implementation information.</li>
 * </ul>
 * The create and associate methods create a new Virtual Card Management object with the context of the caller application.
 * This Virtual Card Management object can be used to
 * manage the associated Virtual Card entry used in the create/associate method.
 * <p><b>It is recommended that this object is not deleted(i.e. set to null) before the Virtual Card is unassociated or deleted.</b>
 * <p><b>Note:</b>
 * <ul>
 * <li>In MIFARE4Mobile framework the JavaCard application which owns the Virtual Card Management object is the Virtual Card Manager.
 * </ul>
 *
 * <p><b>General rule:</b> <ul>
 * <li>If an exception is thrown, the method execution is stopped.</li>
 * <li>For the priority of the thrown exceptions, refer to the <a href="#doc">[VC Creation]</a> and <a href="#doc">[VC Management]</a> documents. </li>
 * <li>All parameters will be encoded with big endian convention, unless indicated otherwise.</li>
 * </ul>
 *
 * <a name="doc"></a>
 * <b>Set of documents referenced in this API:</b> <ul>
 * <li><b>[VC Creation]</b> - MIFARE Virtual Card Creation</li>
 * <li><b>[VC Management]</b> - MIFARE Virtual Card Management</li>
 * </ul>
 * @see MifareException
 * @author MIFARE4Mobile industry group
 *
 */
public class M4MSystem {

    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
    //private static final short JCRE_ENTRY_POINT_PERMANENTE = (short)0x0382;

    //private static Object[] instancias;

    /**
     * Creates a Virtual Card in the MIFARE Implementation and associates it with the Virtual Card Management
     * Object that is owned by the JavaCard Application that is calling this method.
     * <p>Notes:
     * <ul>
     * <li><em>The format and meaning of the input command parameters in <code>baBuffer</code>
     * is specified in <a href="#doc">[VC Creation]</a>. The response of this method
     * is stored in the output buffer <code>baOutBuffer</code>.
     * The following fields are coded in LSB first: MasterUID, newVCUID, ATQA, ATS and the Initial keys. </li></em>
     * <li><em>The complete VC creation parameters in baBuffer should be provided by the TSM to the M4M Framework.</li></em>
     * <li><em>The response of the Virtual Card creation is given in LV format (a
     * length byte followed by a byte string of the specified length containing
     * the Virtual Card UID of the newly created Virtual Card).</li></em>
     * <li><em>The state of the Virtual Card after a successful invocation of this method is {@link Constants#VC_STATE_CREATED CREATED}.</li></em>
     * </ul>
     * @param sVCEntry
     *            The entry number of the Virtual Card to be created in the
     *            MIFARE Implementation.
     * @param baBuffer
     *            byte array containing the Virtual Card parameters coded as TLVs of which tag are listed below.
     *            The format and meaning of these parameters are specified in
     *            <a href="#doc">[VC Creation]</a> and shall be provided in ascending order.
     *            The tags available are,
     *            {@link Constants#CREATE_VC_MASTER_UID_TAG CREATE_VC_MASTER_UID_TAG},
     *            {@link Constants#CREATE_VC_IMPL_TYPE_TAG CREATE_VC_IMPL_TYPE_TAG},
     *            {@link Constants#CREATE_VC_VCUID_OPTION_TAG CREATE_VC_VCUID_OPTION_TAG},
     *            {@link Constants#CREATE_VC_NEW_VCUID_TAG CREATE_VC_NEW_VCUID_TAG},
     *            {@link Constants#CREATE_VC_ATQA_TAG CREATE_VC_ATQA_TAG},
     *            {@link Constants#CREATE_VC_SAK_TAG CREATE_VC_SAK_TAG},
     *            {@link Constants#CREATE_VC_UID_HANDLING_TAG CREATE_VC_UID_HANDLING_TAG},
     *            {@link Constants#CREATE_VC_ATS_TAG CREATE_VC_ATS_TAG},
     *            {@link Constants#CREATE_VC_WHOLESALE_LICENSE_TAG CREATE_VC_WHOLESALE_LICENSE_TAG},
     *            {@link Constants#CREATE_VC_MAC_TAG CREATE_VC_MAC_TAG},
     *            {@link Constants#CREATE_VC_ENC_INITIAL_KEY_SET_TAG CREATE_VC_ENC_INITIAL_KEY_SET_TAG},
     *            {@link Constants#CREATE_VC_MAC_INITIAL_KEY_SET_TAG CREATE_VC_MAC_INITIAL_KEY_SET_TAG}.
     * @param sBufferOffset
     *            start offset of the VC creation parameter list in <code>baBuffer</code>.
     * @param sBufferLength
     *            length(in byte) of the Virtual Card creation parameter list in <code>baBuffer</code>.
     * @param baOutBuffer
     *            Byte array containing the length and VC UID value, of the created VC (LSB first).
     * @param sOutBufferOffset
     *            start offset of the VC UID in <code>baBuffer</code>.
     * @return VirtualCardManagement object to manage the Virtual Card, see
     *         {@link VirtualCardManagement}, {@link MifareDesfireVC},
     *         {@link MifareClassicVC} interfaces for more details.
     * @throws java.lang.ArrayIndexOutOfBoundsException
     *             if accessing the Virtual Card creation parameter bytes would
     *             cause access outside array bounds or storing the response of
     *             the successful Virtual Card creation would cause access
     *             outside array bounds or the <code>sBufferOffset</code> or <code>sOutBufferOffset</code>is negative.
     * @throws java.lang.NullPointerException
     *             if <code>baBuffer</code> or <code>baOutBuffer</code> are
     *             null.
     * @throws <code>MifareException</code>
     *             with the following
     *             <ul>
     *             <li>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION} if
     *             a contactless session is ongoing.</li>
     *             <li>{@link MifareException#EMUL_FULL EMUL_FULL} if an image
     *             of the given ImplementationType cannot be created as the
     *             required memory space is already occupied by swapped-in
     *             VC(s).</li>
     *             <li>{@link MifareException#PARAM_ERROR PARAM_ERROR} if an
     *             error in passed parameter(s). This error is returned if a
     *             mandatory parameter is missing, if the parameter order is
     *             incorrect, if parameter length is incorrect or if there are
     *             inconsistencies (e.g. VCUIDOption set to 0x01 and no newVCUID
     *             presented) or MAC tag is missing or wrong format.</li>
     *             <li>{@link MifareException#VCX_INVALID VCX_INVALID} if the
     *             given command cannot be executed on the targeted VC entry as the
     *             entry is already occupied by a created VC or the VC entry
     *             has been permanently deleted.</li>
     *             <li>{@link MifareException#SWAPCOUNT_MAX SWAPCOUNT_MAX} if the
     *             given command cannot be executed because the swap counter of
     *             the targeted entry reached its maximum.</li>
     *             <li>{@link MifareException#VCX_NOT_SUPPORTED VCX_NOT_SUPPORTED} if
     *             the targeted VCx entry is not supported by this
     *             implementation</li>
     *             <li>{@link MifareException#MASTERUID_ERROR MASTERUID_ERROR} if the
     *             given MasterUID is incorrect.</li>
     *             <li>{@link MifareException#EMUL_NOT_SUPPORTED EMUL_NOT_SUPPORTED} if
     *             the given ImplementationType or size is not supported by
     *             this implementation</li>
     *             <li>{@link MifareException#VCUID_ERROR VCUID_ERROR} if the given VCUID is not supported or
     *                incorrect or the UIDHandling option is not
     *                supported or VCUID length is not supported by
     *                the targeted MIFARE VC type.</li>
     *             <li>{@link MifareException#ATS_ERROR ATS_ERROR} if an ATS is
     *             passed while this is not supported by the targeted
     *             ImplementationType (in case of MIFARE Classic).</li>
     *             <li>{@link MifareException#LICENSE_ERROR LICENSE_ERROR} if the
     *             given command is not allowed as it is not covered by the
     *             wholesale license.</li>
     *             <li>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED} if the
     *             given command is not allowed due to invalid MAC.</li>
     *             <li>{@link MifareException#GENERAL_ERROR GENERAL_ERROR} if the
     *             given command is not allowed due to invalid Initial Key Set
     *             MAC.</li>
     *             </ul>
     */

    public static VirtualCardManagement createVC(short sVCEntry,
            byte[] baBuffer, short sBufferOffset, short sBufferLength, byte[] baOutBuffer,
            short sOutBufferOffset) throws java.lang.ArrayIndexOutOfBoundsException,
            java.lang.NullPointerException, MifareException {
        
//        byte numMaxInstances;
        //byte[] datosSalida = new byte[7];
        //byte[] datosSalida = new byte[33];
        byte typeVC;
        short offsetType = 11;
        short res;
        Object[] instancias = InternalNativoJavaCard.getTablaMifare();

//        if(instancias == null){
//            numMaxInstances = InternalNativoJavaCard.getMaxInstancesTotal();
//            instancias = new Object[numMaxInstances];
//            //InternalNativoJavaCard.setContext(instancias, (short)0x0381);
//        }
        
        //res = InternalNativoJavaCard.compruebaComandoCreateMifare(sVCEntry, baBuffer, sBufferOffset, sBufferLength, datosSalida);
        res = InternalNativoJavaCard.compruebaComandoCreateMifare(sVCEntry, baBuffer, sBufferOffset, sBufferLength);
        if(res != (short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }

        typeVC = baBuffer[(short)(offsetType+sBufferOffset)];

        if(typeVC==Constants.CREATE_VC_IMPL_TYPE_MIFARE_CLASSIC){
            MifareClassicVC classicVC = new MifareClassicVCInstance(sVCEntry, baOutBuffer, sOutBufferOffset, baBuffer, sBufferOffset);
            instancias[sVCEntry] = classicVC;
            return classicVC;
        }
        else{
            MifareDesfireVC desfireVC = new MifareDesfireVCInstance(sVCEntry, baOutBuffer, sOutBufferOffset, baBuffer, sBufferOffset);
            instancias[sVCEntry] = desfireVC;
            return desfireVC;
        }
    }

    /**
     * Associates an {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED} or {@link Constants#VC_STATE_CREATED CREATED}
     * Virtual Card with the Virtual Card Management Object that is owned by the JavaCard Application that is
     * calling this method.
     *
     * <p>Notes:
     * <ul>
     * <li><em>The targeted Virtual Card state must be {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED} or
     * {@link Constants#VC_STATE_CREATED CREATED}.</em>
     * <li><em>The state of the Virtual Card is changed after the successful execution of this method to:
     * <ul>
     * <li>The Disabled substate of {@link Constants#VC_STATE_CREATED CREATED} if the VC is swapped in.
     * <li>The SwappedOut_Disabled substate of {@link Constants#VC_STATE_CREATED CREATED} if the VC is swapped out.
     * </em>
     * </ul>
     * </ul>
     *
     * @param sVCEntry
     *            The entry number of the Virtual Card to be associated in the
     *            MIFARE Implementation.
     * @param baToken
     *            The byte array where the Token is stored.
     *            The format of this parameter has been specified in <a href="#doc">[VC Management]</a>.
     * @param sTokenOffset
     *            The starting offset in <code>baToken</code> at which the Token is stored.
     * @param sTokenLength
     *            The length of the Token in <code>baToken</code>.
     *
     * @return VirtualCardManagement object to manage the Virtual Card, see
     *         {@link VirtualCardManagement}, {@link MifareDesfireVC},
     *         {@link MifareClassicVC} interfaces for more details.
     * @throws java.lang.ArrayIndexOutOfBoundsException
     *             if accessing the <code>baToken</code> parameter bytes
     *             would cause access outside array bounds or
     *             <code>sTokenOffset</code> is negative.
     * @throws java.lang.NullPointerException
     *             if <code>baToken</code> is null.
     * @throws <code>MifareException</code>
     *             with the following reason code:
     *             <ul>
     *             <li>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION} if
     *             a contactless session is ongoing.</li>
     *             <li>{@link MifareException#VCX_NOT_SUPPORTED VCX_NOT_SUPPORTED} if the given VCx entry is not
     *             supported by the MIFARE Implementation.
     *             <li>{@link MifareException#VCX_INVALID VCX_INVALID} if the given VCx entry state is
     *             {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD}.</li>
     *             <li>{@link MifareException#PARAM_ERROR PARAM_ERROR} if a mandatory TLV is missing, the order is
     *             incorrect or the TLV length is incorrect.
     *             <li>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED} if the MAC in the token is invalid.</li>
     *             <li>{@link MifareException#MASTERUID_ERROR MASTERUID_ERROR} if the
     *             given MasterUID is incorrect.</li>
     *             <li>{@link MifareException#LICENSE_ERROR LICENSE_ERROR} if the given
     *             command is not allowed as it is not covered by the Wholesale License.</li>
     *             </ul>
     */
    public static VirtualCardManagement associateVC(short sVCEntry, byte[] baToken, short sTokenOffset, short sTokenLength)
            throws java.lang.ArrayIndexOutOfBoundsException,
            java.lang.NullPointerException, MifareException {

        byte type;
        short res;
        Object[] instancias = InternalNativoJavaCard.getTablaMifare();

        res = InternalNativoJavaCard.compruebaComandoAssociateMifare(sVCEntry, baToken, sTokenOffset, sTokenLength);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }

        type = InternalNativoJavaCard.getTypeMifare(sVCEntry);

        if(type==Constants.CREATE_VC_IMPL_TYPE_MIFARE_CLASSIC){
            return (MifareClassicVC)instancias[sVCEntry];
        }
        else{
            return (MifareDesfireVC)instancias[sVCEntry];
        }
    }

    /**
     * Retrieves the information related to the parameters of
     * the MIFARE Implementation. The following information of the MIFARE
     * Implementation can be retrieved:
     * <ul>
     * <li>The maximum number of Virtual Card entries supported</li>
     * <li>The MIFARE ImplementationTypes (see <a href="#doc">[VC Create]</a> for more details) supported</li>
     * <li>The supported optional functionalities :</li>
     *     <ul>
     *     <li> Swap functionality.
     *     <li> MIFARE Classic Random Identifier support.
     *     <li> MIFARE DESFire card concurrency support.
     *     </ul>
     * <li>The Manufacturer ID together with a manufacturer SW version of the MIFARE Implementation</li>
     * <li>The Master UID</li>
     * <li>The available memory</li>
     * </ul>
     *
     * <p>Notes:
     * <ul>
     * <li><em>The format of the returned data has been specified in <a href="#doc">[VC Management]</a>. </li></em>
     * </ul>
     *
     * @param bGetEmulationInfoOption
     *            The option to indicate what kind of information will be
     *            retrieved from the MIFARE Implementation. The options are:
     *            {@link Constants#OPTION_EMUL_INFO_MAX_VCENTRY OPTION_EMUL_INFO_MAX_VCENTRY},
     *            {@link Constants#OPTION_EMUL_INFO_IMPL_TYPE OPTION_EMUL_INFO_IMPL_TYPE},
     *            {@link Constants#OPTION_EMUL_INFO_MANUFACTURER_ID_SW_VERSION OPTION_EMUL_INFO_MANUFACTURER_ID_SW_VERSION},
     *            {@link Constants#OPTION_EMUL_INFO_CAPABILITIES OPTION_EMUL_INFO_CAPABILITIES},
     *            {@link Constants#OPTION_EMUL_INFO_MASTER_UID OPTION_EMUL_INFO_MASTER_UID} and
     *            {@link Constants#OPTION_EMUL_INFO_AVAILABLE_MEM OPTION_EMUL_INFO_AVAILABLE_MEM}.
     * @param baEmulationInfo
     *            Byte array containing the getEmulationInfo response.
     *            The format and the description of the return data are specified in <a href="#doc">[VC Management]</a>.
     *            The option {@link Constants#OPTION_EMUL_INFO_MASTER_UID OPTION_EMUL_INFO_MASTER_UID} consists of the length
     *            in the first byte followed by the MasterUID in LSB first format.
     *            Other options return the information in MSB first format.
     * @param sEmulationInfoOffset
     *            Start offset of getEmulationInfo response in <code>baEmulationInfo</code>.
     * @return Length of the getEmulationInfo response stored in <code>baEmulationInfo</code>.
     * @throws java.lang.ArrayIndexOutOfBoundsException
     *             if storing the MIFARE Implementation information would cause
     *             access outside array bounds or the <code>sEmulationInfoOffset</code> is negative.
     * @throws java.lang.NullPointerException
     *             if <code>baEmulationInfo</code> is null
     * @throws <code>MifareException</code>
     *             with the following reason code:
     *             <ul>
     *             <li>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION} - A contactless session is ongoing.</li>
     *             <li>{@link MifareException#PARAM_ERROR PARAM_ERROR} - Another
     *             value other than {@link Constants#OPTION_EMUL_INFO_MAX_VCENTRY OPTION_EMUL_INFO_MAX_VCENTRY},
     *             {@link Constants#OPTION_EMUL_INFO_IMPL_TYPE OPTION_EMUL_INFO_IMPL_TYPE},
     *             {@link Constants#OPTION_EMUL_INFO_MANUFACTURER_ID_SW_VERSION OPTION_EMUL_INFO_MANUFACTURER_ID_SW_VERSION},
     *             {@link Constants#OPTION_EMUL_INFO_CAPABILITIES OPTION_EMUL_INFO_CAPABILITIES},
     *             {@link Constants#OPTION_EMUL_INFO_MASTER_UID OPTION_EMUL_INFO_MASTER_UID} and
     *             {@link Constants#OPTION_EMUL_INFO_AVAILABLE_MEM OPTION_EMUL_INFO_AVAILABLE_MEM} was given as
     *             <code>bGetEmulationInfoOption</code>.</li>
     *             </ul>
     */
    public static short getEmulationInfo(byte bGetEmulationInfoOption,
            byte[] baEmulationInfo, short sEmulationInfoOffset)
            throws java.lang.ArrayIndexOutOfBoundsException,
            java.lang.NullPointerException, MifareException {
        short res;
        short longEmulationInfo = 0;
        byte[] bufferComun = InternalNativoJavaCard.getJCREObjects((byte)0);

        res = InternalNativoJavaCard.getEmulationInfo(bGetEmulationInfoOption, baEmulationInfo, sEmulationInfoOffset);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
        longEmulationInfo = Util.makeShort(bufferComun[0], bufferComun[1]);
        return  longEmulationInfo;
    }


    /**
     * Retrieves the information related with the MIFARE JavaCard API.
     * <p>
     * <ul>
     * <li>The concatenation of the Manufacturer ID with the Software Version of the implementation of the MIFARE JavaCard API.
     * <li>MIFARE JavaCard Specification Version.
     * </ul>
     * <p>
     * All versions are coded in two bytes, the most significant byte represents the major version and the least significant byte
     * the minor version.
     * @param bOption
     *             The option to indicate what kind of information will be retrieved:{@link Constants#GET_VERSION_OPTION_MIFARE_SW_VERSION GET_VERSION_OPTION_MIFARE_SW_VERSION} or {@link Constants#GET_VERSION_OPTION_JC_SPEC_VERSION GET_VERSION_OPTION_JC_SPEC_VERSION}
     * @param baOutBuffer The byte array that will be used to store the response of the method.
     * @param sOutBufferOffset The starting offset in <code>baOutBuffer</code>, where the response of the method is stored.
     * @return length of the response stored in <code>baOutBuffer</code>
     * @throws java.lang.ArrayIndexOutOfBoundsException
     *             if storing the response of
     *             the method would cause access
     *             outside array bounds or the <code>sOutBufferOffset</code> is negative.
     * @throws java.lang.NullPointerException
     *             if <code>baOutBuffer</code> is null.
     * @throws <code>MifareException</code> with reason code {@link MifareException#PARAM_ERROR PARAM_ERROR} - Another
     *             value other than {@link Constants#GET_VERSION_OPTION_MIFARE_SW_VERSION GET_VERSION_OPTION_MIFARE_SW_VERSION} or {@link Constants#GET_VERSION_OPTION_JC_SPEC_VERSION GET_VERSION_OPTION_JC_SPEC_VERSION} was given as <code>bOption</code>.
     */
    public static short getVersion(byte bOption, byte[] baOutBuffer,
            short sOutBufferOffset)
                    throws java.lang.ArrayIndexOutOfBoundsException,
                    java.lang.NullPointerException, MifareException{

        //ArrayIndexOutOfBoundsException
        //NullPointerException
        InternalNativoJavaCard.verificaArray(baOutBuffer, sOutBufferOffset, (short)baOutBuffer.length);

        if(bOption == Constants.GET_VERSION_OPTION_MIFARE_SW_VERSION)
        {
            Util.setShort(baOutBuffer,sOutBufferOffset,Constants.M4M_API_VERSION);
            return 2;
        }
        else if(bOption == Constants.GET_VERSION_OPTION_JC_SPEC_VERSION)
        {
            Util.setShort(baOutBuffer,sOutBufferOffset,JCSystem.getVersion());
            return 2;
        }
        else
        {
            MifareException.throwIt(MifareException.PARAM_ERROR);
            return 0;
        }
    }


    /**
     * Retrieves a list of VCs matching a filter criteria in a search space defined by a lowest and a highest VCx entry.
     * @param sVCxFirst lowest VCx entry of the search
     * @param sVCxLast highest VCx entry of the search
     * @param sFilterCriteria Filter criteria. The MSB byte is used to filter the VC type and the LSB byte is used to filter the state of the VCx entry.
     *                         See <a href="#doc">[VC Management]</a> for more details.
     * @param baOutBuffer The byte array that will be used to store the response of the method.
     *                    The response is coded in LV format (a 1-byte length followed by the list of VC entries that
     *                    match the filter criteria within the search space). See <a href="#doc">[VC Management]</a> for more details.
     * @param sOutBufferOffset The starting offset in <code>baOutBuffer</code>, where the response of the method is stored.
     * @return <ul><li>{@link Constants#STATUS_SW_OK STATUS_SW_OK} is returned when the method is successfully executed.
     *             <li>{@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} is returned when the method is successfully executed
     *                 but more data is expected.</ul>
     * @throws java.lang.ArrayIndexOutOfBoundsException if storing the response of the method would cause
     *             access outside array bounds or <code>sOutBufferOffset</code> is negative.
     * @throws java.lang.NullPointerException  if <code>baOutBuffer</code> is null.
     * @throws <code>MifareException</code>
     * with the following reason code:
     *             <ul>
     *             <li>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION} if
     *             a contactless session is ongoing.</li>
     *             <li>{@link MifareException#PARAM_ERROR PARAM_ERROR} if:
     *             <ul>
     *             <li>The filter criteria LSB is {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD}
     *             and the MSB is NOT set to ‘FF’
     *             <li>VCxFirst is greater than VCxLast
     *             <li>VCxLast is greater than the maximum number of VCx entries supported by the MIFARE Implementation.
     *             <li>Invalid Filter Criteria.
     *             </ul>
     *             </ul>
     */
    public static short getVCList(short sVCxFirst, short sVCxLast, short sFilterCriteria,
            byte[] baOutBuffer, short sOutBufferOffset)
                    throws java.lang.ArrayIndexOutOfBoundsException,
                    java.lang.NullPointerException, MifareException{

        short res;                

        res = InternalNativoJavaCard.getVCList(sVCxFirst, sVCxLast, sFilterCriteria, baOutBuffer, sOutBufferOffset);
        if((res != (short)(Constants.STATUS_SW_OK & 0x00FF)) && (res != (short)(Constants.STATUS_SW_OK_MORE_DATA & 0x00FF)))
        {
            chequeaResultado(res);
        }
        return(res);
    }


    /*****************************************************************************************************************/
    /* Metodo           : chequeaResultado.                                                                          */
    /* Descripcion      :                                                                                            */
    /* Parametros       :                                                                                            */
    /*  resul           : codigo de excepcion                                                                        */
    /*****************************************************************************************************************/
    private static void chequeaResultado(short resul){

        switch(resul){

            case ((short)0xC000):
                throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

            case ((short)0x9900):
                throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

            default:
                MifareException.throwIt(resul);
        }
    }
}
