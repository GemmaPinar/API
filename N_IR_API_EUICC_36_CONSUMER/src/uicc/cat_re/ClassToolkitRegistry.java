package uicc.cat_re;

import uicc.toolkit.*;
import javacard.framework.*;
import uicc.access.*;
import mmar.nativo.*;
import mmar.nativojc.*;
// #if $ant:TOOLKIT_TEST == true
import uicc.toolkit.test.*;
// #endif

/**
 * The <code>ToolkitRegistry</code> interface offers basic services and methods to allow
 * any Toolkit applet to register its configuration (supported events) during
 * the install phase and possibly to change it during all the applet life time.
 * Each toolkit applet will get a reference to its registry entry with the static
 * method <code>getEntry</code> from the <code>ToolkitRegistrySystem</code> class
 * The initial state of all the events is cleared. The registry entry object implementing
 * the <code>ToolkitRegistry</code> interface is a permanent JCRE entry point object<p>
 *
 * All updates performed on the <code>ToolkitRegistry</code> are atomic. The <code>ToolkitRegistry</code>
 * update operations are subject to atomic commit capacity limitations. If the commit
 * capacity is exceeded, no update is performed and a <code>TransactionException</code> exception is thrown.<p>
 *
 * Note: the constants related to the events are defined in the <code>ToolkitConstants
 * </code> interface.<p>
 *
 * @see        ToolkitInterface
 * @see        ToolkitRegistrySystem
 */

public class ClassToolkitRegistry implements ToolkitRegistry
// #if $ant:TOOLKIT_TEST == true
     , ToolkitTestRegistry
// #endif
{

	short context;
	
	// Constructor
	public ClassToolkitRegistry(short contexto){
	
		context = contexto;
		
	}
	
	/**
	 * Sets an event in the Toolkit Registry entry of the applet.
	 * No exception shall be thrown if the applet registers more than once to the same event.
	 *
	 * @param  event                     value of the new event to register (between -32768 and 32767)
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>EVENT_NOT_SUPPORTED if the event is not supported
	 *      <li>EVENT_ALREADY_REGISTERED if the event has already been registered (for limited event like Call Control)
	 *	<li>EVENT_NOT_ALLOWED if event is EVENT_MENU_SELECTION, EVENT_MENU_SELECTION_HELP_REQUEST, 
	 *                                        EVENT_TIMER_EXPIRATION, EVENT_STATUS_COMMAND, 
	 *					  EVENT_EVENT_ DOWNLOAD_LOCAL_CONNECTION</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public void setEvent(short event) throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.setEvent(event, (byte)1));
	}


	/**
	 * Sets an event list in the Toolkit Registry entry of the applet.
	 * In case of any exception the state of the registry is undefined. The toolkit applet has to include this
	 * call within a transaction if necessary.
	 *
	 * @param  eventList                           buffer containing the list of the new events to register
	 * @param  offset                              offset in the eventlist buffer for event registration
	 * @param  length                              length in the eventlist buffer for event registration
	 * @exception  NullPointerException            if <code>eventlist</code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>offset</code> or <code>length</code> or both would cause access outside array bounds
	 * @exception  ToolkitException                with the following reason codes: <ul>
	 *      <li>EVENT_NOT_SUPPORTED if one event is not supported
	 *      <li>EVENT_ALREADY_REGISTERED if one event has already been registered
	 *         (for limited event like Call Control)
	 *	<li>EVENT_NOT_ALLOWED if eventList contains EVENT_MENU_SELECTION,
	 *		                                    EVENT_MENU_SELECTION_HELP_REQUEST, 
	 *                                                  EVENT_TIMER_EXPIRATION, EVENT_STATUS_COMMAND, 
	 *                                                  EVENT_EVENT_ DOWNLOAD_LOCAL_CONNECTION</ul>
	 * @exception  TransactionException            Description of the Exception
	 */
	public void setEventList(short[] eventList, short offset, short length) throws NullPointerException,
			ArrayIndexOutOfBoundsException,
			ToolkitException,
			TransactionException
	{
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(eventList);

		Dispatcher.lanzaExcepcion3G(InternalNativo.setEventList(eventList, offset, length, (byte)1));
	}

	/**
	 * Clears an event in the Toolkit Registry entry of the applet.
	 *
	 * @param  event                     the value of the event to unregister (between -32768 and 32767)
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *		<li>EVENT_NOT_ALLOWED if event is EVENT_MENU_SELECTION,
	 *			                          EVENT_MENU_SELECTION_HELP_REQUEST, 
	 *                                                EVENT_TIMER_EXPIRATION, EVENT_STATUS_COMMAND, 
	 *                                                EVENT_EVENT_ DOWNLOAD_LOCAL_CONNECTION</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public void clearEvent(short event) throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.clearEvent(event, (byte)1));
	}
	
	/**
	 * Allows to know if an event is set in the Toolkit Registry entry of the applet.
	 *
	 * @param  event  the value of the event (between -32768 and 32767)
	 * @return        true if the event is set in the Toolkit Registry entry of the applet, false otherwise
	 */
	public boolean isEventSet(short event){
        
		InternalNativoJavaCard.switchContext(context);

		if(Dispatcher.lanzaExcepcion3G(InternalNativo.isEventSet(event, (byte)1))==0)

			return(false);

		return(true);
	}
	
	
	/**
	 * Disables a menu entry.
	 * This method doesn't modify the registration state to the EVENT_MENU_SELECTION
	 * and EVENT_MENU_SELECTION_HELP_REQUEST. After invocation of this method, during the current card session, the SIM
	 * Toolkit Framework shall dynamically update the menu stored in the ME.
	 *
	 * @param  id                        the menu entry identifier supplied by the <code>initMenuEntry()</code> method
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>ENTRY_NOT_FOUND if the menu entry does not exist for this applet</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public void disableMenuEntry(byte id) throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.disableMenuEntry(id));		
	}
		
	/**
	 * Enables a menu entry.
	 * This method doesn't modify the registration state to the EVENT_MENU_SELECTION
	 * and EVENT_MENU_SELECTION_HELP_REQUEST. After invocation of this method, during the current card session, the SIM
	 * Toolkit Framework shall dynamically update the menu stored in the ME.
	 *
	 * @param  id                        the menu entry identifier supplied by the <code>initMenuEntry()</code> method
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>MENU_ENTRY_NOT_FOUND if the menu entry does not exist for this applet</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public void enableMenuEntry(byte id) throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.enableMenuEntry(id));
	}

	/**
	 * Initialises the next menu entry allocated at loading. The default state of the menu entry is
	 * 'enabled'. The value of the <code>helpSupported</code> boolean parameter
	 * defines the registration status of the applet to the event
	 * EVENT_MENU_SELECTION_HELP_REQUEST. The applet is registered to
	 * the EVENT_MENU_SELECTION. The icon identifier provided will be added to
	 * the icon identifier list of the item icon identifier list Comprehension TLV if
	 * all the applets registered to the EVENT_MENU_SELECTION provide it.
	 * The Icon list qualifier transmitted to the ME will be 'icon is not self
	 * explanatory' if one of the applet registered prefers this qualifier.
	 * This method shall be called by the applet in the same order than the
	 * order of the item parameters defined at the applet loading if the applet
	 * has several menu entries. The applet shall initialise all its loaded
	 * menu entries during its installation.
	 *
	 * @param  menuEntry                           a reference on a byte array, containing the menu entry string
	 * @param  offset                              offset of the menu entry string in the buffer
	 * @param  length                              length of the menu entry string
	 * @param  nextAction                          a byte coding the next action indicator for the menu entry (or 0)
	 * @param  helpSupported                       equals true if help is available for the menu entry
	 * @param  iconQualifier                       the preferred value for the icon list qualifier
	 * @param  iconIdentifier                      the icon identifier for the menu entry  (0 means no icon)
	 * @return                                     the identifier attached to the initialised menu entry
	 * @exception  NullPointerException            if <code>menuEntry</code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>offset</code> or <code>length</code> or both would cause access outside array bounds
	 * @exception  ToolkitException                with the following reason codes: <ul>
	 *      <li>REGISTRY_ERROR if the menu entry cannot be initialised (eg no more item data in applet loading parameter)
	 *	    <li>ALLOWED_LENGTH_EXCEEDED if the menu entry string is bigger than the alloacted space</ul>
	 * @exception  TransactionException            Description of the Exception
	 */
	public byte initMenuEntry(byte[] menuEntry,
			short offset,
			short length,
			byte nextAction,
			boolean helpSupported,
			byte iconQualifier,
			short iconIdentifier) throws NullPointerException,
			ArrayIndexOutOfBoundsException,
			ToolkitException, TransactionException			
	{

		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(menuEntry);

		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.initMenuEntry(menuEntry, offset, length, nextAction, helpSupported, iconQualifier, iconIdentifier)));
	}
	


	/**
	 * Changes the value of a menu entry. The default state of the changed menu
	 * entry is 'enabled'. The value of the <code>helpSupported</code> boolean
	 * parameter defines the registration status of the EVENT_MENU_SELECTION_HELP_REQUEST
	 * event. The icon identifier provided will be added to the icon identifier list
	 * of the item icon identifier list Comprehension TLV if all the applets registered
	 * to the EVENT_MENU_SELECTION provide it.
	 * The Icon list qualifier transmitted to the ME will be 'icon is not self
	 * explanatory' if one of the applet registered prefers this qualifier.
	 * After the invocation of this method, during the current card session, the SIM Toolkit Framework
	 * shall dynamically update the menu stored in the ME.
	 *
	 * @param  id                                  the menu entry identifier supplied by the <code>initMenuEntry()</code> method
	 * @param  menuEntry                           a reference on a byte array, containing the menu entry string
	 * @param  offset                              the position of the menu entry string in the buffer
	 * @param  length                              the length of the menu entry string
	 * @param  nextAction                          a byte coding the next action indicator for the menu entry (or 0)
	 * @param  helpSupported                       equals true if help is available for the menu entry
	 * @param  iconQualifier                       the preferred value for the icon list qualifier
	 * @param  iconIdentifier                      the icon identifier for the menu entry  (0 means no icon)
	 * @exception  NullPointerException            if <code>menuEntry</code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>offset</code> or <code>length</code> or both would cause access outside array bounds
	 * @exception  ToolkitException                with the following reason codes: <ul>
	 *      <li>MENU_ENTRY_NOT_FOUND if the menu entry does not exist for this applet
	 *	<li>ALLOWED_LENGTH_EXCEEDED if the menu entry string is bigger than the alloacted space</ul>
	 * @exception  TransactionException            Description of the Exception
	 */
	public void changeMenuEntry(byte id,
			byte[] menuEntry,
			short offset,
			short length,
			byte nextAction,
			boolean helpSupported,
			byte iconQualifier,
			short iconIdentifier) throws NullPointerException,
			ArrayIndexOutOfBoundsException,
			ToolkitException, TransactionException			
	{

		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(menuEntry);

		Dispatcher.lanzaExcepcion3G(InternalNativo.changeMenuEntry(id ,menuEntry, offset, length, nextAction, helpSupported, iconQualifier, iconIdentifier));
	}
	
	/**
	 * Asks the Toolkit framework to allocate a Timer that the applet can manage.
	 * By calling this method the applet is registered to the
	 * EVENT_TIMER_EXPIRATION of the allocated timer.
	 * The timer is allocated by the applet until it explicitly releases it.
	 * So it can then issue the Timer Management proactive command to start,
	 * stop or get the value of its allocated timer.
	 *
	 * @return                           the identifier of the Timer allocated to the applet
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>NO_TIMER_AVAILABLE if all the timers are allocated or the maximum number
	 *		of timers have been allocated to this applet</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public byte allocateTimer() throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.allocateTimer()));
	}
	
	/**
	 * Release a Timer that has been allocated to the calling applet.
	 * The applet is deregistered of the EVENT_TIMER_EXPIRATION
	 * for the indicated Timer Identifier.
	 *
	 * @param  timerIdentifier           the identifier of the Timer to be released
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>INVALID_TIMER_ID if the timerIdentifierd is not allocated to this applet.</ul>
	 * @exception  TransactionException  Description of the Exception
	 */
	public void releaseTimer(byte timerIdentifier) throws ToolkitException, TransactionException{	
 
		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.releaseTimer(timerIdentifier));
	}
	

	/**
	 * Requests a duration for the EVENT_STATUS_COMMAND event of the registering
	 * toolkit applet. Due to different duration requested by other toolkit
	 * applets or due to restriction of the ME, the SIM Toolkit Framework may
	 * adjust another duration.
	 * This method can be used at every time to request a new duration.
	 *
	 * @param  duration                  specifies the number of seconds requested for proactive polling.
	 *			The maximum value of <code>duration</code> is <code>15300</code> (255 minutes).
	 *			If <code>duration<code> is equal to <code>POLL_NO_DURATION</code>,
	 *			the calling applet deregisters from EVENT_STATUS_COMMAND, and
	 *			the SIM Toolkit Framework may issue the POLLING OFF proactive command.
	 *			If <code>duration<code> is equal to <code>POLL_SYSTEM_DURATION</code>,
	 *			the calling applet registers to the EVENT_STATUS_COMMAND and let
	 *			the SIM Toolkit Framework define the duration.
	 * @exception  ToolkitException      with the following reason codes: <ul>
	 *      <li>REGISTRY_ERROR 	 if <code>duration</code> is greater than the maximum value.</ul>
	 * @exception  TransactionException  Description of the Exception	 
	 */
	public void requestPollInterval(short duration) throws ToolkitException, TransactionException
	{
		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.requestPollInterval(duration));		
	}
	
	/**
	 * Returns the number of seconds of the adjusted duration for the calling
	 * toolkit applet.
	 * If the returned duration is equal to <code>POLL_NO_DURATION<code>, the toolkit
	 * applet is not registered to EVENT_STATUS_COMMAND event.
	 * The returned duration may :
	 *		- be a multiple of the real adjusted poll interval time at the ME.
	 * 		- differ from the requested duration due to request of other toolkit
	 *			applets or due to restrictions of the current ME.
	 *		- be changed during the card session due requests from other toolkit applets.
	 *		- be wrong due to direct generation of the proactive command POLL INTERVAL or POLLING OFF.
	 * 		- not correspond to the ellasped time due to additional STATUS commands send by the ME.
	 *
	 * @return    the number of seconds of the adjusted duration for the applet
	 */
	public short getPollInterval(){
		
		InternalNativoJavaCard.switchContext(context);
		return(Dispatcher.lanzaExcepcion3G(InternalNativo.getPollInterval()));
	}
	
   
	public byte allocateServiceIdentifier() throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		return((byte)Dispatcher.lanzaExcepcion3G(InternalNativo.allocateServiceIdentifier()));
	}
	
	
	public void releaseServiceIdentifier(byte serviceIdentifier) throws ToolkitException, TransactionException{

		InternalNativoJavaCard.switchContext(context);
		Dispatcher.lanzaExcepcion3G(InternalNativo.releaseServiceIdentifier(serviceIdentifier));		
	}

	public void registerFileEvent(short evento, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException{
		
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baFileList);

		Dispatcher.lanzaExcepcion3G(InternalNativo.registerFileEvent( evento, baFileList, sOffset1, sLength1, baADFAid, sOffset2, bLength2));
	}
	
	public void deregisterFileEvent(short evento, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException{
		
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baFileList);

		Dispatcher.lanzaExcepcion3G(InternalNativo.deregisterFileEvent( evento, baFileList, sOffset1,  sLength1,  baADFAid,  sOffset2,  bLength2));
	}
	
	public void registerFileEvent(short evento, FileView aFileView) throws ToolkitException, NullPointerException, TransactionException{
	
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(aFileView);
                
		Dispatcher.lanzaExcepcion3G(InternalNativo.registerFileEventFileView( evento, aFileView));
	}

	public void deregisterFileEvent(short evento, FileView aFileView) throws ToolkitException, NullPointerException, TransactionException{
	
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(aFileView);

		Dispatcher.lanzaExcepcion3G(InternalNativo.deregisterFileEventFileView( evento,  aFileView));
	}
	
	public void setMenuEntryTextAttribute(byte id, byte[] textAttribute, short offset, short length) throws NullPointerException,
			ArrayIndexOutOfBoundsException,
			ToolkitException, TransactionException
	{
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(textAttribute);

		Dispatcher.lanzaExcepcion3G(InternalNativo.setMenuEntryTextAttribute( id, textAttribute, offset, length));
	}
	
// #if $ant:TOOLKIT_TEST == true
	public void registerTestEventFileRead(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException{
		
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baFileList);

		Dispatcher.lanzaExcepcion3G(InternalNativo.registerTestEventFileRead(event, baFileList, sOffset1,  sLength1,  baADFAid,  sOffset2,  bLength2));
	}



	public void deregisterTestEventFileRead(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException, SystemException{

		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baFileList);

		Dispatcher.lanzaExcepcion3G(InternalNativo.deregisterTestEventFileRead(event, baFileList, sOffset1,  sLength1,  baADFAid,  sOffset2,  bLength2));
	}


	public void registerTestEventRXApdu(short event, byte[] baInsCode, short sOffset1, short sLength1) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException{
		
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baInsCode);

		Dispatcher.lanzaExcepcion3G(InternalNativo.registerTestEventRxApdu(event, baInsCode, sOffset1,  sLength1));
	}


	public void deregisterTestEventRXApdu(short event, byte[] baInsCode, short sOffset1, short sLength1) throws ToolkitException, NullPointerException, ArrayIndexOutOfBoundsException, TransactionException{
		
		InternalNativoJavaCard.switchContext(context);

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(baInsCode);

		Dispatcher.lanzaExcepcion3G(InternalNativo.deregisterTestEventRxApdu(event, baInsCode, sOffset1,  sLength1));
	}
// #endif

}

