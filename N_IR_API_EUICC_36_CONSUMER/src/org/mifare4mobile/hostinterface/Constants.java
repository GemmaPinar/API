package org.mifare4mobile.hostinterface;

import javacard.framework.*;

/**
 * This interface encapsulates the constants related to the MIFARE4Mobile applications.
 * This includes the Host Interface for : <ul>
 * <li>M4MSystem</il>
 * <li>VirtualCardManagement</il>
 * <li>MifareClassicVC</li>
 * <li>MifareDESfireVC</li>
 * </ul>
 * <a name="doc"></a>
 * <b>Set of documents referenced in this API:</b> <ul>
 * <li><b>[VC Creation]</b> - MIFARE Virtual Card Creation</li>
 * </ul>
 * @author MIFARE4Mobile industry group
 */
public interface Constants
{

  /**
   * Status code indicating successful execution of the command and all the response data (if any) has been returned.
   */
  public final static byte STATUS_SW_OK = (byte) 0x00A5;

  /**
   * Status code indicating successful execution of the command and there is still more data to be returned.
   */
  public final static byte STATUS_SW_OK_MORE_DATA = (byte) 0x00A6;

  /**
   * MIFARE Virtual Card state indicating the virtual card state is empty.
   */
  public final static byte VC_STATE_EMPTY = (byte) 0x00;

  /**
   * MIFARE Virtual Card state indicating the virtual card state is dead.
   */
  public final static byte VC_STATE_DEAD = (byte) 0xFF;

  /**
   * MIFARE Virtual Card state indicating the virtual card state is created.
   */
  public final static byte VC_STATE_CREATED = (byte) 0x01;

  /**
   * MIFARE Virtual Card state indicating the virtual card state is unassociated.
   */
  public final static byte VC_STATE_UNASSOCIATED = (byte) 0x02;

  /**
   * Virtual Card deletion option indicating the Virtual Card shall not be deleted permanently.
   * Hence, it is possible to again create a new Virtual Card in the corresponding Virtual Card entry afterwards.
   */
  public final static byte OPTION_DELETE_VC_DEFAULT = (byte) 0x00;

  /**
   * Virtual Card deletion option indicating the Virtual Card shall be deleted permanently.
   * If permanently deleted, the Virtual Card entry cannot be used anymore and
   * no commands targeting this Virtual Card entry will ever be accepted anymore.
   */
  public final static byte OPTION_DELETE_VC_PERMANENT = (byte) 0x01;

  /**
   * {@link VirtualCardManagement#enableVC EnableVC} option indicating the targeted Virtual Card entry state to be ENABLED.
   */
  public final static byte OPTION_ENABLE_VC = (byte) 0xF0;

  /**
   * {@link VirtualCardManagement#enableVC EnableVC} option indicating the targeted Virtual Card entry state to be DISABLED.
   */
  public final static byte OPTION_DISABLE_VC = (byte) 0x0F;

  /**
   * Virtual Card swapOut option indicating the beginning or initiation of swap in and/or swap out procedure.
   */
  public final static byte OPTION_SWAP_START = (byte) 0x01;

  /**
   * Virtual Card swapOut option indicating the continuation of swap in and/or swap out procedure.
   * This option can be sent multiple times until the total swap image has been swapped in and/or swapped out.
   */
  public final static byte OPTION_SWAP_NEXT = (byte) 0x02;

  /**
   * Virtual Card swapOut  option indicating the end of swap out procedure.
   * This option is used to conclude the swap out procedure so that the related Virtual Card resource is released by the MIFARE Implementation.
   */
  public final static byte OPTION_SWAP_FINAL = (byte) 0x03;

  /**
   * Virtual Card information retrieval option indicating retrieval of ImplementationType, Lifecycle state, and Enable state.
   */
  public final static byte OPTION_VC_INFO_IMPL_TYPE_ENABLED_STATE = (byte) 0x01;

  /**
   * Virtual Card information retrieval option indicating retrieval of ISO 14443 activation parameters.
   */
  public final static byte OPTION_VC_INFO_ACTIVATION_PARAMS = (byte) 0x02;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the maximum number of Virtual Card entries.
   */
  public final static byte OPTION_EMUL_INFO_MAX_VCENTRY = (byte) 0x01;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the ImplementationTypes supported.
   */
  public final static byte OPTION_EMUL_INFO_IMPL_TYPE = (byte) 0x02;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the
   * manufacturer ID (1 byte) together with a manufacturer SW version(2 bytes).
   */
  public final static byte OPTION_EMUL_INFO_MANUFACTURER_ID_SW_VERSION = (byte) 0x04;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the capabilities of
   * the MIFARE Implementation .
   */
  public final static byte OPTION_EMUL_INFO_CAPABILITIES = (byte) 0x06;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the Master UID information.
   */
  public final static byte OPTION_EMUL_INFO_MASTER_UID = (byte) 0x07;

  /**
   * MIFARE DESFire VC GetEmulationInfo option indicating retrieval of the available memory size.
   */
  public final static byte OPTION_EMUL_INFO_AVAILABLE_MEM = (byte) 0x08;

  /**
   * MIFARE DESFire VC getMFDFInfo option indicating retrieval of a MIFARE DESFire VC update indicator.
   */
  public final static byte OPTION_MFDF_UPDATE_INDICATOR = (byte) 0x01;

  /**
   * MIFARE DESFire VC getMFDFInfo option indicating retrieval of a MIFARE DESFire VC authentication counter.
   */
  public final static byte OPTION_MFDF_AUTH_COUNTER = (byte) 0x02;

  /**
   * MIFARE DESFire VC getMFDFInfo option indicating retrieval of a MIFARE DESFire VC application enable state.
   */
  public final static byte OPTION_MFDF_ENABLE_STATE = (byte) 0x03;

  /**
   * MIFARE DESFire VC resetMFDF option indicating the reset of a MIFARE DESFire VC.
   */
  public final static byte OPTION_MFDF_RESET = (byte) 0x01;

  /**
   * MIFARE DESFire VC enableMFDF option indicating to set an application state to enabled.
   */
  public final static byte OPTION_MFDF_STATE_APP_ENABLED = (byte) 0xF0;

  /**
   * MIFARE DESFire VC enableMFDF option indicating to set an application state to disabled.
   */
  public final static byte OPTION_MFDF_STATE_APP_DISABLED = (byte) 0x0F;

  /**
   * M4M system {@link M4MSystem#getVersion getVersion} option indicating the retrieval of the Manufacturer ID
   * concatenated with the Software version of the implementation of the MIFARE JavaCard API.
   */
  public final static byte GET_VERSION_OPTION_MIFARE_SW_VERSION = (byte) 0x05;

  /**
   * M4M system {@link M4MSystem#getVersion getVersion} option indicating the retrieval
   * of the JavaCard Specifications version number.
   */
  public final static byte GET_VERSION_OPTION_JC_SPEC_VERSION = (byte) 0x04;

  /**
   * CreateVC command field tag value indicating the MasterUID of the targeted VC.
   */
  public final static byte CREATE_VC_MASTER_UID_TAG = (byte) 0x01;

  /**
   * CreateVC command field tag value indicating ImplementationType and size of the new VC.
   */
  public final static byte CREATE_VC_IMPL_TYPE_TAG = (byte) 0x02;

  /**
   * CreateVC command field tag value indicating the VCUID setting.
   */
  public final static byte CREATE_VC_VCUID_OPTION_TAG = (byte) 0x03;

  /**
   * CreateVC command field tag value indicating the new VCUID.
   */
  public final static byte CREATE_VC_NEW_VCUID_TAG = (byte) 0x04;

  /**
   * CreateVC command field tag value indicating the VC ATQA.
   */
  public final static byte CREATE_VC_ATQA_TAG = (byte) 0x05;

  /**
   * CreateVC command field tag value indicating the VC SAK.
   */
  public final static byte CREATE_VC_SAK_TAG = (byte) 0x06;

  /**
   * CreateVC command field tag value indicating the ID handling for ISO 14443 activation.
   */
  public final static byte CREATE_VC_UID_HANDLING_TAG = (byte) 0x07;

  /**
   * CreateVC command field tag value indicating the VC ATS.
   */
  public final static byte CREATE_VC_ATS_TAG = (byte) 0x08;

  /**
   * CreateVC command field tag value indicating the Wholesale License.
   */
  public final static byte CREATE_VC_WHOLESALE_LICENSE_TAG = (byte) 0x10;

  /**
   * CreateVC command field tag value indicating the MAC.
   */
  public final static byte CREATE_VC_MAC_TAG = (byte) 0x11;

  /**
   * CreateVC command field tag value indicating the Encrypted initial key(s) of the VC.
   */
  public final static byte CREATE_VC_ENC_INITIAL_KEY_SET_TAG = (byte) 0x20;

  /**
   * CreateVC command field tag value indicating the truncated MAC of the Encrypted initial key set.
   */
  public final static byte CREATE_VC_MAC_INITIAL_KEY_SET_TAG = (byte) 0x21;

  /**
   * The length of a UID from the Master_UID parameter field or the New_VCUID parameter field, in the
   * CreateVC command, indicating the length of the field to be 4 bytes.
   * This length value can be used by both the Master_UID field and also the New_VCUID field, in
   * the CreateVC command.
   */
  public final static byte CREATE_VC_UID_LEN_4 = (byte) 4;

  /**
   * The length of a UID from the Master_UID parameter field or the New_VCUID parameter field, in the
   * CreateVC command, indicating the length of the field to be 7 bytes.
   * This length value can be used by both the Master_UID field and also the New_VCUID field, in
   * the CreateVC command.
   */
  public final static byte CREATE_VC_UID_LEN_7 = (byte) 7;

  /**
   * The length of a UID from the Master_UID parameter field or the New_VCUID parameter field, in the
   * CreateVC command, indicating the length of the field to be 10 bytes.
   * This length value can be used by both the Master_UID field and also the New_VCUID field, in
   * the CreateVC command.
   */
  public final static byte CREATE_VC_UID_LEN_10 = (byte) 10;

  /**
   * The length of the ImplementationType parameter field, in the CreateVC command,
   * indicating the length of the field to be 2 bytes.
   */
  public final static byte CREATE_VC_IMPL_TYPE_LEN = (byte) 2;

  /**
   * The length of the VCUID Option parameter field, in the CreateVC command, indicating
   * the length of the field to be 1 byte.
   */
  public final static byte CREATE_VC_VCUID_OPTION_LEN = (byte) 1;

  /**
   * The length of the ATQA parameter field, in the CreateVC command, indicating the
   * length of the field to be 2 bytes.
   */
  public final static byte CREATE_VC_ATQA_LEN = (byte) 2;

  /**
   * The length of the SAK parameter field, in the CreateVC command, indicating the
   * length of the field to be 2 bytes.
   */
  public final static byte CREATE_VC_SAK_LEN = (byte) 1;

  /**
   * The length of the UID Handling parameter field, in the CreateVC command,
   * indicating the length of the field to be 1 byte.
   */
  public final static byte CREATE_VC_UID_HANDLING_LEN = (byte) 1;

  /**
   * The length of the Truncated MAC parameter field, in the CreateVC command,
   * indicating the length of the field to be 16 bytes.
   */
  public final static byte CREATE_VC_MAC_LEN = (byte) 16;

  /**
   * The length of the encrypted initial key set parameter field, in the CreateVC command,
   * for a MIFARE CLASSIC VC, indicating the length of the field to be 16 bytes.
   */
  public final static byte CREATE_VC_ENC_INITIAL_KEY_SET_LEN_CLASSIC = (byte) 16;

  /**
   * The length of the encrypted initial key set parameter field in the CreateVC command,
   * for a MIFARE DESFire VC encrypted with AES-128 encryption. This applies to all three
   * MIFARE DESFire initial key set types 3DES, 3K3DES and AES-128. The block size for AES-128
   * is 16 bytes(128-bit), therefore the length will have to be multiples of 16 bytes.
   * The length of this parameter field, as specified in <a href="#doc">[VC Creation]</a> will be 18 bytes.
   * Hence padding may be necessary for this field, bringing the length to 32 bytes, a multiple of 16 bytes.
   */
  public final static byte CREATE_VC_ENC_INITIAL_KEY_SET_LEN = (byte) 32;

  /**
   * The length of the MAC of the EncInitialKeySet parameter field, in the CreateVC command,
   * indicating the length of the field to be 8 bytes.
   */
  public final static byte CREATE_VC_MAC_INITIAL_KEY_SET_LEN = (byte) 8;

  /**
   * CreateVC command, VCUIDOption field value, indicating the VCUID setting of the Secure Element's MasterUID.
   */
  public final static byte CREATE_VC_VCUID_OPTION_MASTER_UID = (byte) 0x00;

  /**
   * CreateVC command, VCUIDOption field value, indicating the VCUID setting of a new VCUID, passed with the newVCUID parameter.
   */
  public final static byte CREATE_VC_VCUID_OPTION_NEW_VCUID = (byte) 0x01;

  /**
   * CreateVC command, VCUIDOption field value, indicating the VCUID setting of the Secure Element's FnUID.
   */
  public final static byte CREATE_VC_VCUID_OPTION_FNUID = (byte) 0x02;

  /**
   * CreateVC command, UID handling field value, indicating the UID handling option UIDF1. Meaning that
   * anti-collision and selection, with the double size UID, is according to ISO/IEC 14443-3 and has the
   * optional usage of a selection process shortcut (only for MIFARE Classic with 7-byte UID).
   */
  public final static byte CREATE_VC_UID_HANDLING_UIDF1 = (byte) 0x01;

  /**
   * CreateVC command, UID handling field value, indicating the UID handling option UIDF2. Meaning that
   * anti-collision and selection, with a single size random ID, is according to ISO/IEC 14443-3.
   */
  public final static byte CREATE_VC_UID_HANDLING_UIDF2 = (byte) 0x02;

  /**
   * CreateVC command, UID handling field value, indicating the UID handling option UIDF3. Meaning that
   * anti-collision and selection, with a single size NUID, is according to ISO/IEC 14443-3, where the NUID
   * is calculated out of the 7-byte UID(only for MIFARE Classic with 7-byte UID).
   */
  public final static byte CREATE_VC_UID_HANDLING_UIDF3 = (byte) 0x03;

  /**
   * CreateVC command, wholesale license UID permission field value, indicating that bit0 of the UID
   * permission is set and a new VCUID is allowed. When this is set, the VCUID option 0x01 (new VCUID)
   * can be accepted. Else, the VCUID option of 0x01 is not accepted.
   */
  public final static byte CREATE_VC_LICENSE_NEW_VCUID = (byte) 0x01;

  /**
   * CreateVC command, wholesale license UID permission field value, indicating that bit1 of the UID
   * permission is set and a new FnUID is allowed. When bit1 is set, the VCUID Option 0x01 (new VCUID)
   * can be accepted if the newVCUID provided by the VCUID option, falls within the FnUID range (i.e. 0xXFXXXXXX).
   */
  public final static byte CREATE_VC_LICENSE_NEW_FNUID = (byte) 0x02;

  /**
   * CreateVC command, wholesale license UID permission field value, indicating that both bit0 and
   * bit1 are set in UID permission and both a new VCUID and a new FnUID are allowed. This means that
   * the VCUID Option 0x01 (new VCUID) can be accepted using the new VCUID or the new FnUID (as long
   * the FnUID falls within the FnUID range, i.e. 0xXFXXXXXX).
   */
  public final static byte CREATE_VC_LICENSE_NEW_VCUID_AND_FNUID = (byte) 0x03;

  /**
   * CreateVC command, ImplementationType field value, indicating the ImplementationType is a
   * MIFARE Classic VC.
   */
  public final static byte CREATE_VC_IMPL_TYPE_MIFARE_CLASSIC = (byte) 0x01;

  /**
   * CreateVC command, ImplementationType field value, indicating the ImplementationType is a
   * MIFARE DESFire EV1 VC.
   */
  public final static byte CREATE_VC_IMPL_TYPE_MIFARE_DESFire = (byte) 0x02;

  /**
   * CreateVC command, ImplementationType field value, indicating the ImplementationType is a
   * MIFARE Plus card.
   */
  public final static byte CREATE_VC_IMPL_TYPE_MIFARE_PLUS = (byte) 0x10;

  /**
   * The maximum length of the ATS parameter field, in the CreateVC command, indicating the length of the
   * field to be 20 bytes.
   */
  public final static byte CREATE_VC_ATS_MAX_LEN = (byte) 20;

  /**
   * The minimum length of the ATS parameter field, in the CreateVC command, indicating the length of the
   * field to be 1 bytes.
   */
  public final static byte CREATE_VC_ATS_MIN_LEN = (byte) 1;

  /**
   * GetVCInfo command, GetVCInfoOption field value, indicating retrieval of ImplementationType,
   * lifecycle state and the Enable state.
   */
  public final static byte GET_VC_INFO_OPTION_IMPL_TYPE_LIFECYCLE_ENABLE_STATE = (byte) 0x01;

  /**
   * GetVCInfo command, GetVCInfoOption field value, indicating retrieval of the VC ISO 14443
   * activation parameters.
   */
  public final static byte GET_VC_INFO_OPTION_ACTIVATION_PARAMS = (byte) 0x02;

  /**
   * GetVCInfo command, GetVCInfo response when requesting the lifecycle state, indicating
   * that the state of the VC is DEAD or permanently deleted.
   */
  public final static byte GET_VC_INFO_STATE_DEAD = (byte) 0xFF;

  /**
   * GetVCInfo command, GetVCInfo response when requesting the lifecycle state, indicating
   * that the state of the VC is EMPTY.
   */
  public final static byte GET_VC_INFO_STATE_EMPTY = (byte) 0x00;

  /**
   * GetVCInfo command, GetVCInfo response when requesting the lifecycle state, indicating
   * that the state of the VC is UNASSOCIATED.
   */
  public final static byte GET_VC_INFO_STATE_UNASSOCIATED = (byte)0x02;

  /**
   * GetVCInfo command, GetVCInfo response when requesting the lifecycle state, indicating
   * that the state of the VC is SWAPPED IN and ENABLED.
   */
  public final static byte GET_VC_INFO_STATE_ENABLED = (byte)0xF0;

  /**
   * GetVCInfo command, GetVCInfo response when requesting the lifecycle state, indicating
   * that the state of the VC is SWAPPED IN and DISABLED.
   */
  public final static byte GET_VC_INFO_STATE_DISABLED = (byte)0x0F;


  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the VCUID of the card.
   */
  public final static byte MFDF_ACCESS_COND_VCUID_TAG = (byte) 0xD3;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the file access rights on the host interface.
   */
  public final static byte MFDF_ACCESS_COND_ACCESS_RIGHTS_TAG = (byte) 0xD4;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the AID of the MIFARE DESFire Application.
   */
  public final static byte MFDF_ACCESS_COND_AID_TAG = (byte) 0xD7;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the MIFARE DESFire application File Number.
   */
  public final static byte MFDF_ACCESS_COND_FILE_NO_TAG = (byte) 0xD8;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the lower limit in the targeted file.
   */
  public final static byte MFDF_ACCESS_COND_LOWER_LIMIT_TAG = (byte) 0xD9;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the upper limit in the targeted file.
   */
  public final static byte MFDF_ACCESS_COND_UPPER_LIMIT_TAG = (byte) 0xDA;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the lower limit in a record file.
   */
  public final static byte MFDF_ACCESS_COND_LOWER_LIMIT_IN_RECORD_TAG = (byte) 0xDB;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the upper limit in a record file.
   */
  public final static byte MFDF_ACCESS_COND_UPPER_LIMIT_IN_RECORD_TAG = (byte) 0xDC;

  /**
   * MIFARE DESFire file access conditions TLV field tag indicating the mask that is applied to the data.
   */
  public final static byte MFDF_ACCESS_COND_BYTE_MASK_TAG = (byte) 0xDD;

  /**
   * The length of the VCUID parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 4 bytes.
   */
  public final static byte MFDF_ACCESS_COND_VCUID_LEN_4 = (byte) 4;

  /**
   * The length of the VCUID parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 7 bytes.
   */
  public final static byte MFDF_ACCESS_COND_VCUID_LEN_7 = (byte) 7;

  /**
   * The length of the VCUID parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 10 bytes.
   */
  public final static byte MFDF_ACCESS_COND_VCUID_LEN_10 = (byte) 10;

  /**
   * The length of the Access Rights parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 1 byte.
   */
  public final static byte MFDF_ACCESS_COND_ACCESS_RIGHTS_LEN = (byte) 1;

  /**
   * The length of the AID parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 3 byte.
   */
  public final static byte MFDF_ACCESS_COND_AID_LEN = (byte) 3;

  /**
   * The length of the File Number parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 1 byte.
   */
  public final static byte MFDF_ACCESS_COND_FILE_NO_LEN = (byte) 1;

  /**
   * The length of the Lower Limit parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 3 byte.
   */
  public final static byte MFDF_ACCESS_COND_LOWER_LIMIT_LEN = (byte) 3;

  /**
   * The length of the Upper Limit parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 3 byte.
   */
  public final static byte MFDF_ACCESS_COND_UPPER_LIMIT_LEN = (byte) 3;

  /**
   * The length of the Lower Limit In Record parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 3 byte.
   */
  public final static byte MFDF_ACCESS_COND_LOWER_LIMIT_IN_RECORD_LEN = (byte) 3;

  /**
   * The length of the Upper Limit In Record parameter field, in the MIFARE DESFire File Access Condition,
   * indicating the length of the field to be 3 byte.
   */
  public final static byte MFDF_ACCESS_COND_UPPER_LIMIT_IN_RECORD_LEN = (byte) 3;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is EMPTY.
   */
  public final static byte GET_VC_LIST_STATE_EMPTY = (byte) 0x00;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is NOT EMPTY.
   */
  public final static byte GET_VC_LIST_STATE_NOT_EMPTY = (byte) 0xF2;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is CREATED.
   */
  public final static byte GET_VC_LIST_STATE_CREATED = (byte) 0x01;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is UNASSOCIATED.
   */
  public final static byte GET_VC_LIST_STATE_UNASSOCIATED = (byte) 0x02;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is SWAPPED IN and ENABLED.
   */
  public final static byte GET_VC_LIST_STATE_SWAPIN_ENABLED = (byte) 0xF0;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is SWAPPED IN and DISABLED.
   */
  public final static byte GET_VC_LIST_STATE_SWAPIN_DISABLED = (byte) 0x0F;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is SWAPPED OUT.
   */
  public final static byte GET_VC_LIST_STATE_SWAPPED_OUT = (byte) 0xF1;

  /**
   * GetVCList command, filter criteria LSB, indicating that the requested VC's state is DEAD.
   */
  public final static byte GET_VC_LIST_STATE_DEAD = (byte) 0xFF;

  /**
   * GetVCList command, filter criteria MSB, indicating that the requested VC type is for ALL types.
   */
  public final static byte GET_VC_LIST_VC_TYPE_ALL = (byte) 0xFF;

  /**
   * GetVCList command, filter criteria MSB, indicating that the requested VC type is MIFARE Classic.
   */
  public final static byte GET_VC_LIST_VC_TYPE_CLASSIC = (byte) 0x10;

  /**
   * GetVCList command, filter criteria MSB, indicating that the requested VC type is MIFARE DESFire.
   */
  public final static byte GET_VC_LIST_VC_TYPE_DESFIRE = (byte) 0x20;

  /**
   * GetMFDFInfo command, update indicator retrievalresponse specifying that there was no update to a MIFARE DESFire application.
   */
  public final static byte INDICATOR_NOT_UPDATED = (byte) 0xA5;

  /**
   * GetMFDFInfo command, update indicator retrieval response specifying that there was a MIFARE DESFire application update.
   */
  public final static byte INDICATOR_UPDATED = (byte) 0x5A;


  /**
   * The JavaCard api version of the <code>org.mifare4mobile.hostinterface</code> package.
   * the most significant byte represents the major version and the less significant byte
   * for the minor version.
   */
  public static final short M4M_API_VERSION = (short)0x0201;


}
