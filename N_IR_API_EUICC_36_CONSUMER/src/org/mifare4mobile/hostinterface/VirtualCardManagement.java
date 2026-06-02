package org.mifare4mobile.hostinterface;

/**
 * This interface exposes methods for the management of a Virtual
 * Card. Prior to using this interface, a JavaCard Application shall invoke one
 * of these methods: {@link M4MSystem#createVC createVC} or
 * {@link M4MSystem#associateVC associateVC} to get a handle in order to use the
 * exposed methods.
 *
 * The MIFARE Virtual Card Management supports the following functionalities:<ul>
 * <li><b>Virtual Card Delete.</b> To delete the Virtual Card.</li>
 * <li><b>Virtual Card Enable.</b> To enable or disable the Virtual Card. An enabled Virtual Card is available over the contactless
 * interface using ISO/IEC 14443 protocol. A disabled VC is not available over the contactless interface.</li>
 * <li><b>Virtual Card Swapping.</b> This is the optional mechanism that enables the MIFARE Implementation to support more Virtual Cards
 * than it can hold at a single time.
 * <li><b>Virtual Card Information Retrieval.</b> To retrieve the Virtual Card information.</li>
 * <li><b>Virtual Card Disassociate.</b> To disassociate the Virtual Card without deleting the MIFARE data.</li>
 * </ul>
 *
 * <p><b>Notes:</b>
 * <ul>
 * <li>None of the functionalities of this API are available through the contactless interface of the mobile phone.
 * <li>All these exposed methods except getVCInfo change the state of the Virtual Card. See the state diagram in <a href="#doc">[VC Management]</a>.
 * </ul>
 *
 *
 * </ul>
 * <p><b>General rule:</b> <ul>
 * <li>If an exception is thrown, the method execution is stopped.</li>
 * <li>For the priority of the thrown exceptions, refer to the <a href="#doc">[VC Management]</a> document. </li>
 * <li>All parameters will be encoded with big endian convention, unless indicated otherwise. The principle is MSB
 *     first, except for parameters that usually flow over the contactless interface.</li>
 * </ul>
 * <p>
 * <a name="doc"></a>
 * <b>Set of documents referenced in this API:</b> <ul>
 * <li><b>[VC Management]</b> - MIFARE Virtual Card Management</li>
 * </ul>
 * @see MifareException
 * @author MIFARE4Mobile industry group
 *
 */
public interface VirtualCardManagement {

  /**
   * Deletes the Virtual Card.
   *
   * <p>Notes:<ul>
   * <li><em>The deletion is only allowed if the targeted Virtual Card entry state is {@link Constants#VC_STATE_CREATED CREATED} or any sub-state of {@link Constants#VC_STATE_CREATED CREATED}.</em>
   * <li><em>It is the responsibility of the application owner to manage this object, for example, setting the object reference to null after calling this method.</em>
   * <li><em>The state of the VC, after a call to this method, will be changed to {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD}, if no exception was thrown. </em>
   *</ul>
   *
   * @param bDeleteVCOption The option indicates whether the targeted Virtual Card entry is deleted permanently or not.
   *                        A permanently deleted Virtual Card entry cannot be used anymore.
   *                        The only possible deletion options are {@link Constants#OPTION_DELETE_VC_DEFAULT OPTION_DELETE_VC_DEFAULT} and {@link Constants#OPTION_DELETE_VC_PERMANENT OPTION_DELETE_VC_PERMANENT}.
   *
   * @throws <code>MifareException</code> -
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> if a Contactless session is ongoing.
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> if the state of the VC that is represented by this VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}. No VC has been created in the VC that is represented by this VC management object  or
   *                                  the VC has been deleted. This status code is only supported by DeleteVC[DEFAULT].
   *                <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> if there is an error in passed parameter. This error is returned if the <code>bDeleteVCOption</code>
   *                                 is different from {@link Constants#OPTION_DELETE_VC_DEFAULT OPTION_DELETE_VC_DEFAULT} or {@link Constants#OPTION_DELETE_VC_PERMANENT OPTION_DELETE_VC_PERMANENT}.
   *            </ul>
   */
  public void deleteVC (byte bDeleteVCOption) throws MifareException;


  /**
   * Enables or disables the Virtual Card.
   * An ENABLED Virtual Card is available over the contactless interface using the ISO/IEC 14443 protocols.
   * A DISABLED Virtual Card is not available over the contactless interface.
   *
   * <p>Notes:<ul>
   * <li><em>If the targeted Virtual Card entry is already in the targeted state in the MIFARE Implementation,
   * the state remains unchanged and no error is returned.</em>
   * </ul>
   *
   * @param bEnableVCOption The option indicates the requested Virtual Card entry state.
   *                          The only possible options are {@link Constants#OPTION_ENABLE_VC OPTION_ENABLE_VC } and {@link Constants#OPTION_DISABLE_VC OPTION_DISABLE_VC}.
   *
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - A Contactless session is ongoing.
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - The state of the VC that is represented by this VC management object  is {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - The  VC entry linked to this object is swapped-out.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code>  Another value other than {@link Constants#OPTION_ENABLE_VC OPTION_ENABLE_VC } or {@link Constants#OPTION_DISABLE_VC OPTION_DISABLE_VC} is given in <code>bEnableVCOption</code>.
   *               <li><code>{@link MifareException#EMUL_FULL EMUL_FULL}</code> - The given VC cannot be enabled. E.g. a MIFARE Classic is already enabled, MFI only supports a single VC to be enabled, or a single MIFARE DESFire can be enabled..
   *            </ul>
   */
  public void enableVC (byte bEnableVCOption) throws MifareException;


  /**
   * Retrieves information related to the Virtual Card swapped in the MIFARE Implementation.
   * The following information of a Virtual Card can be retrieved:<ul>
   * <li>The Virtual Card's ImplementationType, lifecycle state and enable state</li>
   * <li>The Virtual Card's ISO 14443 activation parameters (VC UID, ATQA, SAK, ATS)</li>
   * </ul>
   *
   * <p>Notes:<ul>
   * <li><em>The format of the return data in baVCInfo has been specified in <a href="#doc">[VC Management]</a>.</em>
   *
   * </ul>
   *
   * @param bGetVCInfoOption The option to indicate what kind of information will be retrieved from the targeted
   *                          Virtual Card entry. The only possible options are {@link Constants#OPTION_VC_INFO_IMPL_TYPE_ENABLED_STATE OPTION_VC_INFO_IMPL_TYPE_ENABLED_STATE},
   *                         {@link Constants#OPTION_VC_INFO_ACTIVATION_PARAMS OPTION_VC_INFO_ACTIVATION_PARAMS}.
   * @param baVCInfo The byte array where the requested information of the targeted Virtual Card entry will
   *                  be returned. It only contains the information that is to be returned, without its length.
   *                  The length of the information in <code>baVCInfo</code>, is returned by the method during its successful execution.
   *                  The format of the data in <code>baVCInfo</code> is specified in <a href="#doc">[VC Management]</a>.
   *                  In case ATQA, UID or ATS are returned, they are coded as LSB first.
   * @param sVCInfoOffset The starting offset in <code>baVCInfo</code> at which the requested Virtual Card entry information will be returned.
   *
   * @return The length of the response data in <code>baVCInfo</code>.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if storing the Virtual Card entry information would cause access outside
   *             array bounds or <code>sVCInfoOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baVCInfo</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> if a contactless session is ongoing.
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> if the state of the VC that is represented by this VC management object  is {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> if the VC that is represented by this VC management object  is swapped-out.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> if another value other than {@link Constants#OPTION_VC_INFO_IMPL_TYPE_ENABLED_STATE OPTION_VC_INFO_IMPL_TYPE_ENABLED_STATE} or
   *                                                                                    {@link Constants#OPTION_VC_INFO_ACTIVATION_PARAMS OPTION_VC_INFO_ACTIVATION_PARAMS}
   *                                                                                    was given as <code>bGetVCInfoOption</code>.
   *            </ul>
   */
  public short getVCInfo (byte bGetVCInfoOption, byte[] baVCInfo, short sVCInfoOffset) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException;


  /**
   * Swaps-in the Virtual Card image (swap image)
   * from outside of the MIFARE Implementation into the MIFARE Implementation.
   *
   * <p>Notes:<ul>
   * <li><em>If {@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} was previously returned, the following expected option should be {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT}.</em>
   * <li><em>This swap method is optional and will return an error if the MIFARE Implementation does not support the swapping mechanism.</em>
   * </ul>
   *
   * @param bSwapInOption The option to indicate the beginning/start of the swap-in operation or the subsequent swap-in operations.
   *                       The only possible options are {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} and {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT}.
   * @param baSwapImage The byte array where the Virtual Card entry image to be swapped-in is stored.
   * @param sImgOffset The starting offset in <code>baSwapImage</code> at which the Virtual Card entry image is stored.
   * @param sImgLength The length of the Virtual Card entry image in <code>baSwapImage</code>.
   *
   * @return <ul><li>{@link Constants#STATUS_SW_OK STATUS_SW_OK} is returned when the method is successfully executed and the entire VC image has been swapped-in.
   *               <li>{@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} is returned when the method is successfully executed but more data is expected.</ul>
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the Virtual Card entry image bytes would cause
   *             access outside array bounds or the <code>sImgOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baSwapImage</code> is <code>null</code>.
   * @throws <code>MifareException</code> with the following reason code:
   *               <li><code>{@link MifareException#SWAP_NOT_SUPPORTED SWAP_NOT_SUPPORTED}</code> if the MIFARE implementation does not support swapping.
   *               <li><code>{@link MifareException#SWAP_ERROR SWAP_ERROR}</code> if a swap operation is ongoing. The interrupted ongoing swap operation may be a
   *                                swap out operation or a swap in operation with a different VC entry.
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> if a Contactless session is ongoing.
   *            <p> Specifically for Swap In with <code>bSwapInOption</code> {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} the following reason codes could be thrown:<ul>
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if
   *                                                                    <ul>
   *                                                                    <li>Another value other than {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} or {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} was given as <code>bSwapInOption</code>
   *                                                                    <li>The given <code>sImgLength</code> is not supported by the MIFARE Implementation.
   *                                                                    <li>The size of the SwapImagePart is not equal to the value specified by <code>sImgLength</code>.
   *                                                                    </ul>
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> if the VC that is represented by this VC management object  is already swapped-in, not yet created,
   *                                deleted or does not match with the VC entry of the presented image.
   *               <li><code>{@link MifareException#SWAPCOUNT_MAX SWAPCOUNT_MAX}</code> if the SwapCountVCx of the VC that is represented by this VC management object  is equal to the maximum value.
   *               <li><code>{@link MifareException#EMUL_NOT_SUPPORTED}</code> if an error was detected in the image header: the ImplementationType or image length is not supported by the MIFARE Implementation or a wrong MasterUID.
   *               <li><code>{@link MifareException#EMUL_FULL EMUL_FULL}</code> if the MIFARE Implementation does not have sufficient resources (e.g. memory)
   *                                to support the given VC.
   *               <li><code>{@link MifareException#SWAPCOUNT_INVALID SWAPCOUNT_INVALID}</code> if the SwapCountVCx of the header does not match the value of the VC that is represented by this VC management object.
   *
   *           </ul>
   *
   *           <p>Specifically for Swap In with <code>bSwapInOption</code> {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} the following reason codes could be thrown:<ul>
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> if
   *                                                                    <ul>
   *                                                                    <li>Another value other than {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} or {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} was given as <code>bSwapInOption</code>.
   *                                                                    <li>The given <code>sImgLength</code> is not supported by the MIFARE Implementation.
   *                                                                    <li>The size of the SwapImagePart is not equal to the value specified by <code>sImgLength</code>.
   *                                                                    </ul>
   *               <li><code>{@link MifareException#PRECONDITION_FAILED PRECONDITION_FAILED}</code> if the option is set to {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} while {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} has not been executed for the targeted VCx entry.
   *               <li><code>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED}</code> if the received MAC and the MAC computed by the MIFARE implementation over the received image
   *                                    do not match.
   *
   *           </ul>
   */
  public short swapIn (byte bSwapInOption, byte[] baSwapImage, short sImgOffset, short sImgLength)
		  throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException;


  /**
   * Swaps-out the Virtual Card image (swap image)
   * from the MIFARE Implementation to outside of the MIFARE Implementation.
   *
   * <p>Notes:<ul>
   * <li><em>The swap image of the swapped-out Virtual Card entry will only be present in the baSwapImage
   * if the swap-out option is either {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} or {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT}. When the swap-out option is
   * {@link Constants#OPTION_SWAP_FINAL OPTION_SWAP_FINAL}, there will be no swap image being returned as the whole swap image has been returned prior
   * to this option and this option is used just to conclude the whole swapping-out procedure.</em>
   * <li><em>This swap method is optional and will return an error if the MIFARE Implementation does not support the swapping mechanism.</em>
   * </ul>
   *
   * @param bSwapOutOption The option to indicate the beginning/start of the swap-out operation, the subsequent
   *                        swap-out operations, or the final swap-out operation.
   *                        The only possible options are {@link Constants#OPTION_SWAP_START OPTION_SWAP_START}, {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} and {@link Constants#OPTION_SWAP_FINAL OPTION_SWAP_FINAL}.
   * @param baSwapImage The byte array where the Virtual Card entry image of the swapped-out Virtual Card is
   *                     to be returned. The Virtual Card entry image is written in LV format as specified in <a href="#doc">[VC Management]</a>.
   * @param sImgOffset The starting offset in <code>baSwapImage</code> at which the Virtual Card entry image is to be returned.
   *
   * @return <ul><li>{@link Constants#STATUS_SW_OK STATUS_SW_OK} is returned when the method is successfully executed and the entire VC image has been swapped-out.
   *             <li>{@link Constants#STATUS_SW_OK_MORE_DATA STATUS_SW_OK_MORE_DATA} is returned when the method is successfully executed but more data is expected.</ul>
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if storing the swapped-out Virtual Card entry image
   *             would cause access outside array bounds or the <code>sImgOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baSwapImage</code> is <code>null</code>.
   *
   * @throws <code>MifareException</code> with the following reason code:
   *                <li><code>{@link MifareException#SWAP_NOT_SUPPORTED SWAP_NOT_SUPPORTED}</code> if the MIFARE implementation does not support swapping.
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> if a contactless session is ongoing.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> if another value other than {@link Constants#OPTION_SWAP_START OPTION_SWAP_START}, {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} or {@link Constants#OPTION_SWAP_FINAL OPTION_SWAP_FINAL} was given as <code>bSwapOutOption</code>.
   *
   *               <li><code>{@link MifareException#SWAP_ERROR SWAP_ERROR}</code> if an ongoing swap operation is interrupted by this command. The interrupted
   *                                ongoing swap operation may be a swap out operation or a swap in operation with
   *                                a different VCx entry.
   *            <p>Specifically for Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} the following reason codes could be thrown:<ul>
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> if the VC that is represented by this VC management object  is swapped-out.
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> if the state of the VC that is represented by this VC management object  is {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#SWAPCOUNT_MAX SWAPCOUNT_MAX}</code> if the SwapCountVCx is set to its maximum value or SwapCountVCx after
   *                                   having been increased is set to its maximum value.
   *            </ul>
   *
   *            <p>Specifically for Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_NEXT OPTION_SWAP_NEXT} the following reason codes could be thrown:<ul>
   *               <li><code>{@link MifareException#PRECONDITION_FAILED PRECONDITION_FAILED}</code> if Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} has not been executed for
   *                                         the VC that is represented by this VC management object or Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_FINAL OPTION_SWAP_FINAL} is expected
   *                                         by the VC that is represented by this VC management object.
   *            </ul>
   *
   *            <p>Specifically for Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_FINAL OPTION_SWAP_FINAL} the following reason codes could be thrown:<ul>

   *               <li><code>{@link MifareException#PRECONDITION_FAILED PRECONDITION_FAILED}</code> if Swap Out with <code>bSwapOutOption</code> {@link Constants#OPTION_SWAP_START OPTION_SWAP_START} has not been executed for
   *                                         the VC that is represented by this VC management object or there are still data
   *                                         available of the swap image for the VC that is represented by this VC management object.
   *
   *            </ul>
   */
  public short swapOut (byte bSwapOutOption, byte[] baSwapImage, short sImgOffset)
          throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException;


  /**
   * Disassociates the Virtual Card.
   * The invocation of this method does not implicate the deletion of
   * the Virtual Card associated to the Virtual Card Management object owned by this JavaCard application.
   *
   * <p>Notes:<ul>
   * <li><em>The targeted Virtual Card must currently be associated.</em>
   * <li><em>The state of the Virtual Card is changed after the successful execution of this method to {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.</em>
   * <li><em>It is responsibility of the application owner to manage this object, for example, setting the object reference to null after calling this method.
   * All method invocations after unassociation will fail, thus it is strongly recommended to set this object to null</em>
   * </ul>
   * @throws <code>MifareException</code> with reason code:
   * <ul>
   * <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> if a contactless session is ongoing.
   * <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> if the given VCx entry state is {@link Constants#VC_STATE_EMPTY EMPTY} or {@link Constants#VC_STATE_DEAD DEAD}.</li>
   * <li><code>{@link MifareException#PRECONDITION_FAILED PRECONDITION_FAILED}</code> if the VC is {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   * </ul>
   */
    public void unassociateVC()
            throws MifareException;

}
