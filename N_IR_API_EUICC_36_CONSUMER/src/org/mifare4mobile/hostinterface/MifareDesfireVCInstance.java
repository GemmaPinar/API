/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package org.mifare4mobile.hostinterface;

import javacard.framework.*;
import mmar.nativojc.*;

/**
 *
 * @author javier.priego.sec
 */
public class MifareDesfireVCInstance extends VirtualCardManagementInstance implements MifareDesfireVC{    
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
    private byte[] datosVC;
    MifareDesfireVCInstance(short VCx, byte[] outBuffer, short offsetOutBuff, byte[] comando, short offsetComando){

        UID = new byte[7];
        ATQA = new byte[2];
        datosVC = new byte[30];
        short res;

        InternalNativoJavaCard.MiFareObtenerDatosComando(comando, offsetComando, datosVC);

        res = InternalNativoJavaCard.MiFareDESFireCreateInstance(VCx, datosVC[0], UID);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
        
        VCX = VCx;
        formatoUID = datosVC[1];
        Util.arrayCopy(datosVC, (short)6, ATQA, (short)0, (short)2);
        SAK = datosVC[8];
        outBuffer[offsetOutBuff] = (byte)UID.length;
        Util.arrayCopy(UID, (short)0, outBuffer, (short)(offsetOutBuff+1), (short)UID.length);
    }

    /**
   * Retrieves information on a MIFARE DESFire application.
   * The following information can be retrieved:<ul>
   * <li>Authentication Counters</li>
   * <li>VC Update Indicators</li>
   * <li>Application Update Indicators</li>
   * <li>MIFARE DESFire application enable state</li>
   * </ul>
   *
   * <p>Notes:<ul>
   * <li><em>For the retrieval of MIFARE DESFire application Enable state, the AID must not be equal to 0x000000.</em>
   * <li><em>When the information requested is the Authentication Counter or Update Indicator, and the AID is equal to 0x000000,
   * the VC Authentication Counter or the VC Update Counter is returned.</em>
   * <li><em>The Authentication Counter, Update Indicators and application Enable State can only be requested for a Virtual Card that is
   * swapped-in in the MIFARE Implementation.</em>
   * </ul>
   *
   * @param baAID Byte array where the MIFARE DESFire Application AID is to be stored. When the AID is equal to 0x000000, the Virtual Card's Authentication
   *              Counter, Update Indicator is returned. <br>Otherwise, the MIFARE DESFire application Authentication Counter, Update Indicator
   *              or Enable State is returned.
   *              The length of the application AID is 3 bytes, and the coding of it is indentical to that of the MIFARE
   *              DESFire AID coding (LSB first).
   * @param sAIDOffset Start offset of the MIFARE DESFire Application AID in baAID.
   * @param bGetMFDFInfoOption Option to indicate if the operation to be performed is to get the Authentication Counter, Update Indicator,
   *                           or the MIFARE DESFire application Enable State.
   *                       <br>The only possible options are {@link Constants#OPTION_MFDF_UPDATE_INDICATOR OPTION_MFDF_UPDATE_INDICATOR}, {@link Constants#OPTION_MFDF_AUTH_COUNTER OPTION_MFDF_AUTH_COUNTER}
   *                           and {@link Constants#OPTION_MFDF_ENABLE_STATE OPTION_MFDF_ENABLE_STATE}.
   * @param baBuffer Byte array where the Authentication Counter value, the Update Indicator or the Enable State,
   *                 the response of this method, is returned. The format of the return data is specified in <a href="#doc">[MFDF Host]</a>.
   * @param sBufferOffset Start offset in <code>baBuffer</code> where the requested Authentication Counter value, Update Indicator or the Enable State,
   *                      is returned.
   *
   * @return The length, of the response data in <code>baBuffer</code>.
   * <ul><li>The length of the Update Indicator is always 1 byte.
   *     <li>The length of the Authentication Counter is always 3 bytes.
   *     <li>The length of the Application's Enable State is always 1 byte.</ul>
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the MIFARE DESFire Application AID bytes or storing the data into the <code>baBuffer</code> value bytes would cause access
   *             outside array bounds, the <code>offset</code> is negative, or the length of the MIFARE DESFire Application AID is less than 3 bytes.
   * @throws <code>NullPointerException</code>
   *             if <code>baAID</code> or <code>baBuffer</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#APPLICATION_NOT_FOUND APPLICATION_NOT_FOUND}</code> - if the given AID does not exist.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if another value other than {@link Constants#OPTION_MFDF_UPDATE_INDICATOR OPTION_MFDF_UPDATE_INDICATOR},
   *                                                                                    {@link Constants#OPTION_MFDF_AUTH_COUNTER OPTION_MFDF_AUTH_COUNTER} and {@link Constants#OPTION_MFDF_ENABLE_STATE OPTION_MFDF_ENABLE_STATE}
   *                                                                                      was given as <code>bGetMFDFInfoOption</code>,
   *                                                                                    or getMFDFInfo was called with <code>bGetMFDFInfoOption</code> equals
   *                                                                                    {@link Constants#OPTION_MFDF_ENABLE_STATE OPTION_MFDF_ENABLE_STATE} and AID equals 0x000000.
   *
   */
    @Override
  public byte getMFDFInfo (byte[] baAID, short sAIDOffset, byte bGetMFDFInfoOption, byte[] baBuffer, short sBufferOffset) throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
      return 0;
  }

   /**
   * Resets the targeted MIFARE DESFire Application's Update Indicator(AUI) or the VC Update Indicator(VCUI).
   *
   * <p>Notes:<ul>
   * <li><em>When the AID is equal to 0x000000, the VC Update Indicator is reset. Otherwise, the MIFARE DESFire Application Update Indicator
   *         with the given AID is reset</em>
   * </ul>
   *
   * @param baAID Byte array where the MIFARE DESFire AID of the Application, to be reset, is stored.
   *              If the AID equals 0x000000, then VCUI is reset.
   *              The length of the application AID is 3 bytes, and the coding of it is indentical to that of the MIFARE
   *              DESFire AID coding (LSB first).
   * @param sAIDOffset Start offset of the MIFARE DESFire Application AID in <code>baAID</code>.
   *                       The length of the application AID is 3 bytes.
   * @param bResetMFDFOption Option to indicate if the operation to be performed is to reset the Update Indicator.
   *                     <br>The only possible option is {@link Constants#OPTION_MFDF_RESET OPTION_MFDF_RESET}.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the Application AID bytes would cause access
   *             outside array bounds, <code>sAIDOffset</code> is negative, or the length of the MIFARE DESFire Application AID is less than 3 bytes.
   * @throws <code>NullPointerException</code>
   *             if <code>baAID</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *            <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *            <li><code>{@link MifareException#APPLICATION_NOT_FOUND APPLICATION_NOT_FOUND}</code> - if the given AID does not exist.
   *            <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if another value other than {@link Constants#OPTION_MFDF_RESET OPTION_MFDF_RESET}(0x01) was given as <code>bResetMFDFOption</code>.
   *
   */
    @Override
  public void resetMFDF (byte[] baAID, short sAIDOffset, byte bResetMFDFOption) throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
  }

  /**
   * Sets the state of a MIFARE DESFire Application to ENABLED or DISABLED.
   *
   *
   * <p>Notes:<ul>
   * <li><em>If the targeted MIFARE DESFire Application is already in the requested state,
   * the state remains unchanged and no error is returned.</em></li>
   * <li><em>The state of a MIFARE DESFire Application can be set to ENABLED or DISABLED independently of the state of its associated Virtual Card.
   * A DISABLED MIFARE DESFire Application will not be available on the contactless interface.
   * An ENABLED or DISABLED MIFARE DESFire Application is accessible on the Host Interface.
   * A MIFARE DESFire Application is exposed on the contactless interface when the states of the MIFARE DESFire Virtual Card
   * and the MIFARE DESFire Application are both ENABLED.
   * A MIFARE DESFire Application is not exposed on the contactless interface when the state of the MIFARE DESFire Virtual Card
   * or the MIFARE DESFire Application or both are DISABLED.</em></li>
   * </ul>
   *
   * @param baAID Byte array where the MIFARE DESFire AID of the Application, to be ENABLED/DISABLED, is stored.
   *              The length of the application AID is 3 bytes, and the coding of it is indentical to that of the MIFARE
   *              DESFire AID coding (LSB first).
   * @param sAIDOffset Start offset of the MIFARE DESFire Application AID in <code>baAID</code>.
   * @param bEnableOption The state that the targeted Application is set to.
   *                       The only possible states are {@link Constants#OPTION_MFDF_STATE_APP_ENABLED OPTION_MFDF_STATE_APP_ENABLED} and {@link Constants#OPTION_MFDF_STATE_APP_DISABLED OPTION_MFDF_STATE_APP_DISABLED}. Other values are RFU.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the Application AID bytes would cause access outside array bounds,
   *             the <code>sAIDOffset</code> is negative, or the length of the MIFARE DESFire Application AID is less than 3 bytes.
   * @throws <code>NullPointerException</code>
   *             if <code>baAID</code>is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                        VC management object is {@link Constants#VC_STATE_EMPTY EMPTY},
   *                                                        {@link Constants#VC_STATE_DEAD DEAD} or
   *                                                        {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#APPLICATION_NOT_FOUND APPLICATION_NOT_FOUND}</code> - if the given AID does not exist.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if another value other than
   *               											{@link Constants#OPTION_MFDF_STATE_APP_ENABLED OPTION_MFDF_STATE_APP_ENABLED} and
   *               											{@link Constants#OPTION_MFDF_STATE_APP_DISABLED OPTION_MFDF_STATE_APP_DISABLED} was
   *                                                        given as <code>bEnableOption</code>, or the given AID was 0x000000
   *
   */
    @Override
  public void enableMFDF (byte[] baAID, short sAIDOffset, byte bEnableOption) throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
  }


  /**
   * Permanently deletes a MIFARE DESFire Application.
   *
   * <p>Notes:<ul>
   * <li><em>The VC Update Indicator is set after a successful deletion.</em></li>
   * <li><em>The Application's Authentication Counter and Application's Update Indicator cannot be
   * retrieved anymore after the successful execution of the delete method.</em></li>
   * <li><em>The memory is released only after a native MIFARE DESFire FormatPICC command is issued.</em></li>
   * </ul>
   *
   * @param baAID Byte array where the AID of the MIFARE DESFire Application, to be deleted, is stored.
   *              The length of the application AID is 3 bytes, and the coding of it is indentical to that of the MIFARE
   *              DESFire AID coding (LSB first).
   * @param sAIDOffset Start offset of the MIFARE DESFire Application AID in <code>baAID</code>.
   *
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the Application AID bytes would cause access outside array bounds,
   *             the <code>sAIDOffset</code> is negative, or the length of the MIFARE DESFire Application AID is less than 3 bytes.
   * @throws <code>NullPointerException</code>
   *             if <code>baAID</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY},
   *                                                                      {@link Constants#VC_STATE_DEAD DEAD} or
   *                                                                      {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#APPLICATION_NOT_FOUND APPLICATION_NOT_FOUND}</code> - if the given AID does not exist.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if the given AID is 0x000000.
   *
   */
    @Override
  public void deleteMFDFApplication (byte[] baAID, short sAIDOffset)
		  throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
  }


  /**
   * Initiates the reading process of a standard/backup data, linear/cyclic record or value file.
   *
   * <p>Notes:<ul>
   * <li><em>This method is protected by a password that has been defined in <a href="#doc">[MFDF Host]</a>. </em>
   * <li><em>A byteMask may be applied to restrict reading to the bits defined by the bytemask. The byte mask structure has been defined in <a href="#doc">[MFDF Host]</a></em>
   * <li><em>The starting read position is incremented by the number of returned bytes if there are remaining data to be retrieved.</em>
   * </ul>
   *
   * @param baMFDFAccessParams Byte array specifying the data within a file to be retrieved.
   *                               The content of this field is the concatenation of TLV(Tag + Length + Value) objects, encoded as follows:
   *           <ul><li>For data file:</li>
   *           <ul><li>[D8]+[03]+[Start byte position in data file]+[DF]+[03]+[Number of bytes to read]</li></ul>
   *
   *           <li>For record file:</li>
   *           <ul><li>[D8]+[03]+[Record Number]+[DA]+[03]+[Start byte position in Record]+[DF]+[03]+[Number of bytes to read]</li></ul>
   *
   *          <li>For value file:</li>
   *           <ul><li>This field must be empty (zero length).</li></ul></ul> <p>
   *           All start byte positions, number of bytes to be read and record number are 3 bytes in length.
   *           All tag, length and values are hexadecimal numbers.
   *
   * @param sMFDFAccessParamsOffset Start offset AccessParams in <code>baMFDFAccessParams</code>.
   * @param sMFDFAccessParamsLength Length of the byte array in <code>baMFDFAccessParams</code>.
   * @param baPassword Byte array containing the password that allows reading data in the file.
   * @param sPasswordOffset Start offset of the password in <code>baPassword</code>.
   * @param sPasswordLength Length of the password in <code>baPassword</code>.
   * @param baAccCond Byte array where the Access Conditions TLV structure is stored.
   *                  The possible tags for the MIFARE DESFire Access conditions are
   *                  {@link Constants#MFDF_ACCESS_COND_VCUID_TAG MFDF_ACCESS_COND_VCUID_TAG},
   *                  {@link Constants#MFDF_ACCESS_COND_ACCESS_RIGHTS_TAG MFDF_ACCESS_COND_ACCESS_RIGHTS_TAG},
   *                  {@link Constants#MFDF_ACCESS_COND_AID_TAG MFDF_ACCESS_COND_AID_TAG},
   *                  {@link Constants#MFDF_ACCESS_COND_FILE_NO_TAG MFDF_ACCESS_COND_FILE_NO_TAG},
   *                  {@link Constants#MFDF_ACCESS_COND_LOWER_LIMIT_TAG MFDF_ACCESS_COND_LOWER_LIMIT_TAG},
   *                  {@link Constants#MFDF_ACCESS_COND_UPPER_LIMIT_TAG MFDF_ACCESS_COND_UPPER_LIMIT_TAG} and
   *                  {@link Constants#MFDF_ACCESS_COND_BYTE_MASK_TAG MFDF_ACCESS_COND_BYTE_MASK_TAG}.
   * @param sAccCondOffset Start offset in <code>baAccCond</code> where the Access Conditions TLV structure is stored.
   * @param sAccCondLength Length of the Access Conditions TLV structure in <code>baAccCond</code>.
   * @param baResponse Byte array where the content of the file being read is returned.
   *                   The content of the file being read is returned in LV format (a 1-byte length followed by the readBytes, of the
   *                   specified length, containing the content of the read file). The format of the readBytes of this response is
   *                   specified in <a href="#doc">[MFDF Host]</a>.
   *                   The content that is read is in LSB first ordering.
   * @param sRespOffset Start offset in <code>baResponse</code> where the content of the file being read is returned.
   *
   * @return <ul><li>{@link Constants#STATUS_SW_OK STATUS_SW_OK} is returned when the method is successfully executed and all data requested has been
   *                                                 successfully read from the VC and is written in the provided buffer.
   *               <li>{@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} is returned when the method successfully executed but there's still data
   *                                                          pending to be read</ul>
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the Application AID bytes or information related to the file being read or
   *             password and the Access Conditions TLV structure bytes or
   *             storing the content of the file being read would cause access outside array bounds,
   *             the <code>offset</code> is negative, or the length of the MIFARE DESFire Application AID is less than 3 bytes.
   * @throws <code>NullPointerException</code>
   *             if <code>baMFDFAccessParams</code>
   *             or <code>baPassword</code> or <code>baAccCond</code> or <code>baResponse</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED}</code> - if the<ul>
   *                                              <li>given password is invalid or
   *                                              <li>access rights do not allow to read out data from the given file.
   *                                              </ul>
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - <ul>
   *                                          <li>There is a format error in <code>baMFDFAccessParams</code>. This error is thrown if a mandatory
   *                                              parameter of the TLV structure is missing, if a parameter order or a parameter length is incorrect.
   *                                              This verification is performed for all TLVs of the provided Access Conditions.
   *                                          <li>Or there is inconsistency in lowerLimit, upperLimit, lowerLimitInRecord or upperLimitInRecord.
   *                                          <ul>
   *                                          <li>lowerLimit is greater than upperLimit
   *                                          <li>LowerLimitInRecord is greater than upperLimitInRecord.
   *                                          </ul>
   *                                          <li>Or the byteMask length exceeds the maximum length specified in <a href="#doc">[MFDF Host]</a>.
   *                                          <li>Or
   *                                          <ul>
   *                                          <li>For a data file: <ul>
   *                                          <li>Offset is out of the allowed range [lowerLimit,UpperLimit]
   *                                          <li>Offset+Length is larger than UpperLimit </ul>
   *                                          <li>For a record file: <ul>
   *                                          <li>Offset is out of allowed range [lowerLimit,UpperLimit]
   *                                          <li>byteOffsetInRecord  or byteOffsetInRecord + Length is out of the range [lowerLimitInRecord, upperLimitInRecord]<p>
   *                                            lowerLimit, upperLimit, lowerRecordLimit, lowerLimitInRecord and upperLimitInRecord  are specified in <a href="#doc">[MFDF Host]</a></ul>
   *                                          </ul>
   *                                          </ul>
   *               <li><code>{@link MifareException#VCUID_ERROR VCUID_ERROR}</code> - if the given VCUID is incorrect.
   *               <li><code>{@link MifareException#APPLICATION_NOT_FOUND APPLICATION_NOT_FOUND}</code> - if the given AID does not exist or is 0x000000.
   *               <li><code>{@link MifareException#FILE_NOT_FOUND FILE_NOT_FOUND}</code> - if the file does not exist.
   *               <li><code>{@link MifareException#BOUNDARY_ERROR BOUNDARY_ERROR}</code> -
   *                                                <ul>For a data file:
   *                                                <li>The lowerLimit or upperLimit is larger than the file size.
   *                                                </ul>
   *                                                <ul>For a record file:
   *                                                <li>The lowerLimit or upperLimit is larger than the maximum number of records.
   *                                                <li>The lowerLimitInRecord or upperLimitInRecord is greater than the record size.
   *                                                    Offset is larger than the maximum of existing records.
   *                                                </ul>
   *                                                <ul><li>The byteMask length is greater than the size of the addressed data file or
   *                                                    of the addressed record.
   *                                                </ul>
   *
   */
    @Override
  public short readMFDFStart (byte[] baMFDFAccessParams, short sMFDFAccessParamsOffset, short sMFDFAccessParamsLength, byte[] baPassword, short sPasswordOffset, short sPasswordLength,
                            byte[] baAccCond, short sAccCondOffset, short sAccCondLength, byte[] baResponse, short sRespOffset)throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
      return 0;
  }


  /**
   * Retrieves bytes from a file that could not be read out by a previous call of readMFDFStart or readMFDFNext.
   * This method can be called several times until there are no more remaining bytes to be fetched.
   *
   * <p>Notes:<ul>
   * <li><em>If there is no prior successful call to readMFDFStart method being made that initiates the whole reading process or
   * there are no more remaining bytes to be read, the read request is rejected.</em>
   * <li><em>For this command to succeed several conditions are necessary:</em><ul>
   * <li><em>Not all bytes have been read. </em>
   * <li><em>The provided password is the password computed by the previous ReadMFDFStart call and has not been reset. </em>
   * <li><em>The starting read position is incremented by the number of returned bytes if there are remaining data to be retrieved.</em>
   * </ul>
   *
   * @param baPassword Byte array containing the password that allows reading data from the file.
   * @param sPasswordOffset Start offset of the password in <code>baPassword</code>.
   * @param sPasswordLength Length of the password in <code>baPassword</code>.
   * @param baResponse Byte array where the remaining bytes of the content of the file being read is returned.
   *                   The remaining bytes of the content of the file being read is returned in LV format (a 1-byte length followed by the readBytes, of the
   *                   specified length, containing the remaining contents of the read file). The format of the readBytes of this response is
   *                   specified in <a href="#doc">[MFDF Host]</a>.
   *                   The content that is read is in LSB first ordering.
   * @param sRespOffset Starting offset in <code>baResponse</code> where the remaining bytes of the content of the file being read is returned.
   *
   * @return <ul><li>{@link Constants#STATUS_SW_OK STATUS_SW_OK} is returned when the method is successfully executed and all data requested has been
   *                                                 successfully read from the VC and is written in the provided buffer.
   *               <li>{@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} is returned when the method successfully executed but there's still data
   *                                                          pending to be read</ul>
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the password bytes or storing the remaining bytes of the content of the file being read
   *             would cause access outside array bounds or <code>sRespOffset</code> or <code>sPasswordOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baPassword</code> or <code>baResponse</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED}</code> - if the given password is invalid. Or
   *                         ReadMFDFNext was called without any prior call to ReadMFDFStart to initiate the reading procedure or
   *                         the password has been reset. This error is returned if a byteMask is defined in the Access Condition TLV structure</ul>
   */
    @Override
  public short readMFDFNext (byte[] baPassword, short sPasswordOffset, short sPasswordLength, byte[] baResponse, short sRespOffset)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        MifareException.throwIt(MifareException.GENERAL_ERROR);
      return 0;
  }

  /**
   * Transfers a native MIFARE command to the MIFARE Implementation.
   *
   * <p>Notes:<ul>
   * <li><em>Any change of the caller Secure Element application using the Host Interface or change of the interface receiving the
   * MIFARE DESFire commands (change from non contactless to contactless or vice versa) will void an existing authentication
   * that might have been established with the targeted VC and void all data related to the targeted VC and buffered in the
   * MIFARE Implementation is cleared </em>
   * <li><em>The native MIFARE DESFire commands which are transferred to the MIFARE Implementation in this method, must be secured
   * with MIFARE DESFire secure messaging. The authentication process has been modified, so that the MIFARE DESFire three-pass authentication is replaced by
   * a MIFARE DESFire authentication with predictable challenge in the context of this interface and is described in <a href="#doc">[MFDF Host]</a>.</em>
   * <li><em>This excludes the wrapping of native
   * MIFARE DESFire commands as a case 4 7816-4 APDU. ISO/IEC 7816-4 commands (SELECT FILE, READ/UPDATE BINARY, READ/UPDATE RECORD, APPEND RECORD,
   * GET CHALLENGE, INTERNAL/EXTRENAL AUTHENTICATE) are also not supported.</em>
   * </ul>
   *
   * @param baMifareCmd Byte array where the native MIFARE command is stored.
   *                    The byte ordering is as if the command is transferred over the contactless interface, so LSB first.
   * @param sMifareCmdOffset Start offset in <code>baMifareCmd</code> where the native MIFARE command is stored.
   * @param sMifareCmdLength Length of the native MIFARE command in <code>baMifareCmd</code>.
   * @param baResponse Byte array where the response of the native MIFARE command is returned.
   * @param sRespOffset Start offset in <code>baResponse</code> where the response of native MIFARE command is returned.
   *
   * @return The length, of the response data in <code>baResponse</code>.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the native MIFARE command bytes or
   *             storing the reponse bytes of the native MIFARE command would cause access outside array bounds or
   *             the <code>offset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baMifareCmd</code> or <code>baResponse</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#GENERAL_ERROR GENERAL_ERROR}</code> - if the execution of the MIFARE command failed.
   *               																		  When this exception is thrown, the response data to the
   *               																		  MIFARE DESFire command will still be returned in
   *               																		  <code>baResponse</code>.
   *
   */
    @Override
  public short execNativeCommand (byte[] baMifareCmd, short sMifareCmdOffset, short sMifareCmdLength, byte[] baResponse, short sRespOffset)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
      short res;
      short longRes;
      byte[] bufferComun = InternalNativoJavaCard.getJCREObjects((byte)0);
        
      res = InternalNativoJavaCard.MiFareDESFireExecNativeCommand(VCX, baMifareCmd, sMifareCmdOffset, sMifareCmdLength, baResponse, sRespOffset);
      if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){

          chequeaResultado(res);

      }
      longRes = Util.makeShort(bufferComun[0], bufferComun[1]);
      return  longRes;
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

//    @Override
//    public void deleteVC(byte bDeleteVCOption) throws MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//    }
//
//    @Override
//    public void enableVC(byte bEnableVCOption) throws MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//    }
//
//    @Override
//    public short getVCInfo(byte bGetVCInfoOption, byte[] baVCInfo, short sVCInfoOffset) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//        return 0;
//    }
//
//    @Override
//    public short swapIn(byte bSwapInOption, byte[] baSwapImage, short sImgOffset, short sImgLength) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//        return 0;
//    }
//
//    @Override
//    public short swapOut(byte bSwapOutOption, byte[] baSwapImage, short sImgOffset) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//        return 0;
//    }
//
//    @Override
//    public void unassociateVC() throws MifareException {
//        //throw new UnsupportedOperationException("Not supported yet.");
//    }



}
