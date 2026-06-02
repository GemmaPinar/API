package uicc.toolkit.test;

import javacard.framework.*;
import uicc.access.*;
import uicc.toolkit.*;

/**
 * The <code>ToolkitTestRegistry</code> interface offers basic services and methods to allow
 * any Toolkit Applet to register its configuration (supported events) during
 * the install phase and possibly to change it during all the applet life time.
 * Each Toolkit Applet will get a reference to its registry entry with the static
 * method <code>getEntry</code> from the <code>ToolkitTestRegistrySystem</code> class
 * The initial state of all the events is cleared. The registry entry object implementing
 * the <code>ToolkitTestRegistry</code> interface is a permanent JCRE entry point object<p>
 *
 * All updates performed on the <code>ToolkitTestRegistry</code> are atomic. The <code>ToolkitTestRegistry</code>
 * update operations are subject to atomic commit capacity limitations. If the commit
 * capacity is exceeded, no update is performed and a <code>TransactionException</code> exception is thrown.<p>
 *
 * Note: the constants related to the events are defined in the <code>ToolkitTestConstants
 * </code> interface.
 *
 * @see        ToolkitInterface
 * @see        ToolkitRegistrySystem
 */

public interface ToolkitTestRegistry extends ToolkitRegistry{
	
	/**
         * Register a ToolkitTestRegistry object to the <code>EVENT_TEST_EXTERNAL_FILE_READ</code> for a file list.
         * @param fileEvent Indicates the File event to be registered
         * @param baFileList		array containing the file list. The baFileList shall be coded as the value part of the COMPREHENSION-TLV File List defined in TS 102 223
         *                              If the path provided indicates a dedicated file (DF), the Applet shall be triggered when an elementary file that is an immediate child of the DF is updated.
         * @param  sOffset1          offset in the <code>baFileList </code>  buffer for event registration
         * @param  sLength1        length in the <code>baFileList </code>  buffer for event registration
         * @param baADFAid	array containing the AID of the ADF. The <code>baADFAid</code> shall be coded as the value part of the COMPREHENSION-TLV AID defined in TS 102 223. If <code>baADFAid</code>  is <code>null</code>null, it indicates that the file is located under the MF and not located under an ADF .
         * @param  sOffset2          offset in the <code>baADFAid</code>  buffer for event registration
         * @param  bLength2        length in the <code>baADFAid</code>  buffer for event registration
	 * @exception  NullPointerException            if <code> baFileList </code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>sOffset</code> or <code>sLength</code> or both would cause access outside array bounds
	 * @exception  TransactionException   if the operation would cause the commit capacity to be exceeded
	 * @exception SystemException with the following reason code:<ul>
	 * <li><code>SystemException.ILLEGAL_VALUE</code> if <code>bLength2</code> is not in the range of 5 - 16 bytes. </ul>
         * @exception ToolkitException with the following reason code:<ul>
	 *     <li><code>EVENT_NOT_ALLOWED</code> if the event is one of the following events: EVENT_MENU_SELECTION, EVENT_MENU_SELECTION_HELP_REQUEST, EVENT_TIMER_EXPIRATION, EVENT_STATUS_COMMAND
         *      <li><code>EVENT_NOT_SUPPORTED</code> if the event is not one of the following event: EVENT_TEST_EXTERNAL_FILE_READ.</ul>
         * @exception  UICCException                   in case of error<ul>
	 *          <li><code> COMMAND_NOT_ALLOWED </code> if the referenced file is terminated
	 </ul>

	 */
         void registerTestEventFileRead(short fileEvent, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException;


        /**
         * Deregister a ToolkitTestRegistry object from the <code>EVENT_TEST_EXTERNAL_FILE_READ</code> for a file list.
         * @param fileEvent Indicates the File event to be deregistered
         * @param baFileList		array containing the file list. The <code> baFileList </code> shall be coded as the value part of the COMPREHENSION-TLV File List defined in TS 102 223
         * If a file in <code>baFileList</code> is a dedicated file the deregistration shall not affect the monitoring of an elementary file within the dedicated file that was individually registered.
         * If a file in <code>baFileList</code> is an elementary file the deregistration will not affect the monitoring of the parent dedicated file that was individually registered.
         * @param  sOffset1          offset in the <code> baFileList </code>  buffer for event registration
         * @param  sLength1        length in the <code> baFileList </code>  buffer for event registration
         * @param baADFAid	array containing the AID of the ADF. The <code>baADFAid</code> shall be coded as the value part of the COMPREHENSION-TLV AID defined in TS 102 223. If <code>baADFAid</code> is <code>null</code>, it indicates that the file is located under the MF and not located under an ADF .
         * @param  sOffset2          offset in the <code>baADFAid</code>  buffer for event registration
         * @param  bLength2        length in the <code>baADFAid</code>  buffer for event registration
	 * @exception NullPointerException            if <code> baFileList </code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>sOffset</code> or <code>sLength</code> or both would cause access outside array bounds
	 * @exception  TransactionException   if the operation would cause the commit capacity to be exceeded
	 * @exception SystemException with the following reason codes:<ul>
	 * <li><code>SystemException.ILLEGAL_VALUE</code> if <code>bLength2</code> is not in the range of 5 - 16 bytes. </ul>
         * @exception ToolkitException with the following reason code:<ul>
	 *     <li><code>EVENT_NOT_ALLOWED</code> if the event is one of the following events: EVENT_MENU_SELECTION, EVENT_MENU_SELECTION_HELP_REQUEST, EVENT_TIMER_EXPIRATION, EVENT_STATUS_COMMAND
         *     <li><code>EVENT_NOT_SUPPORTED</code> if the event is not one of the following event: EVENT_TEST_EXTERNAL_FILE_READ.</ul>	
         	 * @exception  UICCException                   in case of error<ul>
	 *          <li><code> COMMAND_NOT_ALLOWED </code> if the referenced file is terminated
	 </ul>

	 */
         void deregisterTestEventFileRead(short fileEvent, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException;

         /**
          * Register a ToolkitTestRegistry object to the <code>EVENT_TEST_RX_APDU</code> for an instruction code. INS=78 (GET IDENTITY) and INS=88 (AUTHENTICATION) 
          * @param fileEvent Indicates the File event to be registered
          * @param baInsCode		array containing the instruction code list.
          * @param  sOffset1          offset in the <code> baInsCode </code>  buffer for event registration
          * @param  sLength1        length in the <code> baInsCode </code>  buffer for event registration
	  * @exception NullPointerException            if <code> baInsCode </code> is <code>null</code>
	  * @exception  ArrayIndexOutOfBoundsException  if <code>sOffset</code> or <code>sLength</code> or both would cause access outside array bounds
	  * @exception  TransactionException   if the operation would cause the commit capacity to be exceeded
	  * @exception ToolkitException with the following reason code:<ul>
	      *      <li><code>EVENT_NOT_SUPPORTED</code> if the event is not one of the following event: EVENT_TEST_RX_APDU.</ul>

	  */
          void registerTestEventRXApdu(short fileEvent, byte[] baInsCode, short sOffset1, short sLength1) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException;

         /**
          * Deregister a ToolkitTestRegistry object to the <code>EVENT_TEST_RX_APDU</code> for an instruction code. INS=78 (GET IDENTITY) and INS=88 (AUTHENTICATION) 
          * @param fileEvent Indicates the File event to be deregistered
          * @param baInsCode		array containing the instruction code list.
          * @param  sOffset1          offset in the <code> baInsCode </code>  buffer for event registration
          * @param  sLength1        length in the <code> baInsCode </code>  buffer for event registration
	  * @exception NullPointerException            if <code> baInsCode </code> is <code>null</code>
	  * @exception  ArrayIndexOutOfBoundsException  if <code>sOffset</code> or <code>sLength</code> or both would cause access outside array bounds
	  * @exception  TransactionException   if the operation would cause the commit capacity to be exceeded
	  * @exception ToolkitException with the following reason code:<ul>
	      *      <li><code>EVENT_NOT_SUPPORTED</code> if the event is not one of the following event: EVENT_TEST_RX_APDU.</ul>

	  */
          void deregisterTestEventRXApdu(short fileEvent, byte[] baInsCode, short sOffset1, short sLength1) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException;
}
