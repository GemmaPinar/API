package uicc.connection;

import mmar.nativo.*;
import mmar.nativojc.*;
import uicc.cat_re.*;

/**
 * This <code>ConnectionServer</code> factory class provides methods to create
 * objects implementing <code>Connection</code>, <code>BIPLink</code> and <code>UICCTransportLink</code>.
 * or <code>SCP81Connction</code>.<br>
 *
 * Any object instanciated by the <code>ConnectionServer</code> is a Permanent Entry Point Object.
 *
 */
public class ConnectionServer
{
    /** Indicating the usage of CAT_TP as transport protocol: 0 */
    public final static byte CAT_TP = (byte) 0x00;

    private ConnectionServer()
    {
    }

    /**
     * Returns an instance providing a data link connection.
     * This instance has to be configured by providing connection parameters before usage.
     * The returned object is a Permanent Entry Point Object.
     * <code>Connection</code> objects created by this methods implictly does not allow multiplexing.
     *
     * @return <code>Connection</code> instance or <code>null</code> if the connection resources are exceeded
     */
    public static Connection getConnection()
    {
    	// Returns a instance of a Connection Object
        Connection connection = (Connection)InternalNativo.getCatTpObject((byte)0);
        if (connection == null){
            connection = new ClassConnection();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(connection, (byte)0);
        }
        
    	// Returns a instance of a BIPLink Object
        BIPLink bipLink = (BIPLink)InternalNativo.getCatTpObject((byte)1);
        if (bipLink == null){
            bipLink = new ClassBIPLink();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(bipLink, (byte)1);
        } 
        
    	// Returns a instance of a UICCTransportLink Object
        UICCTransportLink uicctrnspLink = (UICCTransportLink)InternalNativo.getCatTpObject((byte)2);
        if (uicctrnspLink == null){
            uicctrnspLink = new ClassUICCTransportLink();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(uicctrnspLink, (byte)2);
        }
         
    	// Returns a instance of a Event Object
        Event event = (Event)InternalNativo.getCatTpObject((byte)3);
        if (event == null){
            event = new ClassEvent();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(event, (byte)3);
        }
        
    	// Returns a instance of a ConnectionClosed Object
        ConnectionClosed connClosed = (ConnectionClosed)InternalNativo.getCatTpObject((byte)4);
        if (connClosed == null){
            connClosed = new ClassConnectionClosed();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(connClosed, (byte)4);
        } 
        
    	// Returns a instance of a DataReceived Object
        DataReceived dataRcvd = (DataReceived)InternalNativo.getCatTpObject((byte)5);
        if (dataRcvd == null){
            dataRcvd = new ClassDataReceived();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(dataRcvd, (byte)5);
        }
        
    	// Returns a instance of a UICCTransportLinkDisconnected Object
        UICCTransportLinkDisconnected uiccTrnspLinkDisc = (UICCTransportLinkDisconnected)InternalNativo.getCatTpObject((byte)6);
        if (uiccTrnspLinkDisc == null){
            uiccTrnspLinkDisc = new ClassUICCTransportLinkDisconnected();
            InternalNativo.setCatTpObjectAsJCREEntryPoint(uiccTrnspLinkDisc, (byte)6);
        }        
        
        return (Connection)InternalNativo.catTpAPI_getConnection();
    }

    /**
     * Returns an instance providing a data link connection.
     * This instance is configured according to the provided connection parameters.
     * The returned object is a Permanent Entry Point Object.
     *
     * @param baConnectionParameters the parameters to build up an OPEN CHANNEL command according to ETSI TS 102 223
     * @param sOffset the offset to the parameters in the byte array
     * @param sLength the length of the parameters
     * @param multiplexingAllowed if <code>true</code>, indicates whether an already existing <code>Connection</code>
     * 					with the same parameters can be returned, or if the newly created
     *					<code>Connection</code> object can be re-used by another entity.
     *					If <code>false</code>, an new <code>Connection</code> object
     *					is created.
     *
     * @exception NullPointerException if <code>baConnectionParameters</code> is equal to <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if <code>sOffset</code> and <code>sLength</code> are causing access
     *         outside of <code>baConnectionParameters</code> array bounds
     *
     * @return a <code>Connection</code> instance or <code>null</code> if the connection resources are exceeded
     */
    public static Connection getConnection(
    				byte[] baConnectionParameters,
    				short sOffset,
    				short sLength,
    				boolean multiplexingAllowed)
    		throws ArrayIndexOutOfBoundsException,
    		       NullPointerException
    {	
		InternalNativoJavaCard.verificaArray(baConnectionParameters, sOffset, sLength);
		
    	Connection connection = ConnectionServer.getConnection();
    	
    	if (connection == null)
    	{
			return null;
		}	
		else 
			connection.updateConnectionParameters(baConnectionParameters, sOffset, sLength);
		
		return connection;
    }

    /**
     * Returns an instance providing a connection service which implements a reliable
     * transport protocol.
     * The returned object is a Permanent Entry Point Object.
     *
     * @param bLinkType the kind of reliable mechanism which shall be used for that link
     * @param oConnection the connection to create the reliable link on
     * @param oObserver the Observer to be used for notification about state changes
     *
     * @return a <code>UICCTransportLink</code> instance based on the
     *          delivered connection or <code>null</code> if the connection ressources are exceeded
     *
     * @exception ConnectionException with the following reason code:
     *         <ul>
     *         		<li><code>TRANSPORT_PROTOCOL_NOT_SUPPORTED</code>if the requested
     *         transport protocol type <code>bLinkType</code> is not supported.</li>
     *			<li><code>INVALID_PARAMETERS</code> if <code>oConnection</code> is already in use
     *				and does not support multiplexing.
     *			<li><code>RESOURCE_NOT_AVAILABLE</code> if there are not sufficient
     *                resources available (on the UICC or on the terminal).
     *         </ul>
     * @exception NullPointerException if <code>oConnection</code> or <code>oObserver</code> is equal to <code>null</code>
     */
    public static UICCTransportLink createUICCTransportLink(byte bLinkType, Connection oConnection,
                Observer oObserver)
    		throws ArrayIndexOutOfBoundsException,
    		       ConnectionException,
    		       NullPointerException
    {
    	if ((oConnection == null) || (oObserver == null)) 
    	{	
		    throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)5));
		}
		
		if (oConnection.isConnected() == true) 
    	{	
			ConnectionException.throwIt((short)ConnectionException.INVALID_PARAMETERS);
		}
		
		if (bLinkType != CAT_TP) 
    	{	
			ConnectionException.throwIt((short)ConnectionException.TRANSPORT_PROTOCOL_NOT_SUPPORTED);
		}
    		
		return ((UICCTransportLink)InternalNativo.catTpAPI_createUICCTransportLink());
    }

   /**
     * Returns an instance providing a connection service without any additional reliable protocol.
     * The returned object is a Permanent Entry Point Object.
     *
     * @param oConnection the connection to create the reliable link on
     * @param oObserver the Observer to be used for notification about state changes
     *
     * @return a <code>BIPLink</code> instance based on the
     *          delivered connection or <code>null</code> if the connection resources are exceeded
     *
     * @exception ConnectionException with the following reason code:
     *         <ul>
     *			<li><code>INVALID_PARAMETERS</code> if <code>oConnection</code> is already in use
     *				or it supports multiplexing.
     *                  <li><code>TRANSPORT_PROTOCOL_NOT_SUPPORTED</code> if this type of connection is not supported</li>
     *         </ul>
     * @exception NullPointerException if <code>oConnection</code> or <code>oObserver</code> is equal to <code>null</code>
     */
    public static BIPLink createBIPLink(Connection oConnection, Observer oObserver)
    		throws ConnectionException,
    		       NullPointerException
    {
    	if ((oConnection == null) || (oObserver == null)) 
    	{	
		    throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)5));
		}
		
		if (oConnection.isConnected() == true) 
    	{	
			ConnectionException.throwIt((short)ConnectionException.INVALID_PARAMETERS);
		}
    		
		return ((BIPLink)InternalNativo.catTpAPI_createBIPLink());
    }

// #if $ant:CATTP_API_REL11 == true 
    /**
     * Returns an instance providing an SCP81 connection.
     * The returned object is a Permanent Entry Point Object.
     *
     * @param oObserver the Observer to be used for notifications about state changes
     * @return a <code>SCP81Connection</code> instance.
     * @throws ConnectionException with the following reason code:
     *    <ul>
     *    <li><code>TRANSPORT_PROTOCOL_NOT_SUPPORTED</code> if this type of connection is not supported. </li>
     *    </ul>
     *  @throws NullPointerException if<code>oObserver</code> is equal to <code>null</code>
     */
    public static SCP81Connection createSCP81Connection(Observer oOserver) throws NullPointerException,ConnectionException
    {
        return null;
    }
// #endif
}
