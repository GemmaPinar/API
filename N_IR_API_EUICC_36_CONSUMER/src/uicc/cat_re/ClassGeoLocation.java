package uicc.cat_re;

import mmar.nativo.InternalNativo;
import uicc.toolkit.ProactiveHandler;
import uicc.usim.geolocation.GeoLocation;
import uicc.usim.geolocation.GeoLocationException;
import uicc.usim.geolocation.GeoLocationInfo;
// #if $ant:GEOLOCATION_REL13 == true
import uicc.usim.geolocation.GeoLocationEventListener;
// #endif

/**
 * @author antonio.lopez
 * @author daniel.mancebo
 */
public class ClassGeoLocation implements GeoLocation 
{   
// #if $ant:GEOLOCATION_REL8 == true
    private static byte HorizontalAccuracy; 
    private static byte VerticalCoordinate;
    private static byte Velocity; 
    private static byte AcceptedGADShapes; 
    
    /**
     * Set horizontal accuracy parameter for this object as defined in 3GPP TS 31.111 [7].
     */
    @Override
    public void setHorizontalAccuracy(byte horizontalAccuracy){
        HorizontalAccuracy = horizontalAccuracy;
    }

    /**
     * Set vertical coordinate parameter for this object as defined in 3GPP TS 31.111 [7].
     */
    @Override
    public void setVerticalCoordinate(byte verticalCoordinate){
        VerticalCoordinate = verticalCoordinate; 
    }

    /**
     * Set velocity parameter for this object as defined in 3GPP TS 31.111 [7].
     */
    @Override
    public void setVelocity(byte velocity){
        Velocity = velocity; 
    }

    /**
     * Set accepted GAD shapes parameter for this object as defined in 3GPP TS 31.111 [7].
     */
    @Override
    public void setAcceptedGADShapes(byte acceptedGADShapes){
        AcceptedGADShapes = acceptedGADShapes; 
    }

    /**
     * Request a geographical location operation, using parameters defined in the object.
     * If the ME has indicated in its Terminal Profile that it supports "class n"
     * ("Geographical Location Request" see TS 31.111[7] for more details) the system will first send out
     * a "Geographical Location Request" proactive command.<br>
     * <ul>
     *    <li>If the Terminal Responds from the ME indicates that the commands can be performed successfully the
     *        actual Geo Location information is made available through a <code>GeoLocationInformation</code> object.
     *    </li>
     *    <li>If the Terminal Responds from the ME indicates that it can not perform this command, the system
     *        will send out a Proactive command "Provide Local Information".
     * <ul>
     * <br>
     * If the ME does not support "class n" only the proactive command "Provide Local Information" shall be sent
     *
     * @return a <code>GeoLocationInfo</code> object that provides the geo information received from the ME to the Applet
     * @exception  NullPointerException if <code>proHandler</code> is <code>null</code>
     *
     * @exception  GeoLocationException with the following reason codes: <ul>
     *      <li><code>INCORRECT_PARAMETERS</code>
     *      <li><code>FUNCTION_DISABLED</code>
     *      <li><code>UNABLE_TO_PROCESS_COMMAND</code>
     *      <li><code>UNABLE_TO_ACHIEVE_ACCURACY</code>
     * </ul>
     */
    @Override
    public GeoLocationInfo performGeoLocationRequest(ProactiveHandler proHandler) throws NullPointerException, GeoLocationException {
    
        if (proHandler == null){
            Dispatcher.lanzaExcepcionGEO((short)0xC000);
        }
        
        Dispatcher.lanzaExcepcionGEO(InternalNativo.GEO_API_performGeoLocationRequest(HorizontalAccuracy, VerticalCoordinate, Velocity, AcceptedGADShapes) );
        
        GeoLocationInfo geol = (GeoLocationInfo)InternalNativo.GEO_API_get_set_GeoLocationObject((byte)2, (Object)null); 
        if (geol == null){
            geol = new ClassGeoLocationInfo(); 
            InternalNativo.GEO_API_get_set_GeoLocationObject((byte)3, (Object)geol); 
        }
        
        return geol;
    }
// #endif
    
// #if $ant:GEOLOCATION_REL13 == true
    private static byte _horizontalAccuracy; 
    private static byte _verticalCoordinate;
    private static byte _velocity; 
    private static byte _acceptedGADShapes; 
    private static byte _preferredNMEASentences;
    private static byte _preferredMaximumResponseTime;
    
    private static short _iconIdentifier;
    
    private static byte[] _alphaIdentifier;
    
    /**
     * Set horizontal accuracy parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param horizontalAccuracy Horizontal Accuracy to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setHorizontalAccuracy(byte horizontalAccuracy)
    {
        if ((horizontalAccuracy != HORIZONTAL_ACCURACY_BEST_EFFORT) 
                && (((short)0x00 > (int)horizontalAccuracy) || (int)0x7F < (short)horizontalAccuracy))
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _horizontalAccuracy = horizontalAccuracy;
    }

    /**
     * Set vertical coordinate parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param verticalCoordinate Vertical Coordinate to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setVerticalCoordinate(byte verticalCoordinate)
    {
        if ((verticalCoordinate != VERTICAL_COORDINATE_NOT_REQUESTED) && (verticalCoordinate != VERTICAL_COORDINATE_REQUESTED_BEST_EFFORT)
                && (((short)0x00 > (short)verticalCoordinate) || (short)0x7F < (short)verticalCoordinate))
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _verticalCoordinate = verticalCoordinate; 
    }

    /**
     * Set velocity parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param velocity Velocity to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setVelocity(byte velocity)
    {
        // b8, b7, b6, and b5 must be 0, therefore, 00001111 must be the highest value allowed.
        if (((short)velocity > (short)0x0F) || ((short)velocity < (short)0x00))
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _velocity = velocity; 
    }

    /**
     * Set accepted GAD shapes parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param acceptedGADShapes Preferred GAD Shape(s) to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setAcceptedGADShapes(byte acceptedGADShapes)
    {
        // b8 must be 0, therefore, 01111111 must be the highest value allowed.
        if (((short)acceptedGADShapes > (short)0x7F) || ((short)acceptedGADShapes < (short)0x00))
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _acceptedGADShapes = acceptedGADShapes; 
    }

    /**
     * Set alpha identifier parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param alphaIdentifier Alpha identifier to set in geographical location request.
     */
    @Override
    public void setAlphaIdentifier(byte[] alphaIdentifier) 
    {
        _alphaIdentifier = alphaIdentifier;
    }

    /**
     * Set icon identifier parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param iconIdentifier Icon identifier to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setIconIdentifier(short iconIdentifier) 
    {
        if (iconIdentifier < 0)
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _iconIdentifier = iconIdentifier;
    }

    /**
     * Set Preferred NMEA sentences parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param preferredNMEASentences Preferred NMEA Sentence(s) to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setPreferredNMEASentences(byte preferredNMEASentences) 
    {
        // b8, b7, b6, and b5 must be 0, therefore, 00001111 must be the highest value allowed.
        if (((short)preferredNMEASentences > (short)0x0F) || ((short)preferredNMEASentences < (short)0x00))
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _preferredNMEASentences = preferredNMEASentences;
    }

    /**
     * Set Preferred Maximum Response Time parameter for this object as defined in 3GPP TS 31.111 [7].
     * @param preferredMaximumResponseTime Preferred Max Response Time to set in geographical location request.
     * @exception  GeoLocationException with the following reason codes:
     *      <code>INCORRECT_PARAMETERS</code> in case of bad parameter is set.
     */
    @Override
    public void setPreferredMaximumResponseTime(byte preferredMaximumResponseTime) 
    {
        if (((short)0x02 > (short)preferredMaximumResponseTime) || (short)0x07 < (short)preferredMaximumResponseTime)
        {
            Dispatcher.lanzaExcepcionGEO((short)(GeoLocationException.INCORRECT_PARAMETERS * (short)-1));
        }
        
        _preferredMaximumResponseTime = preferredMaximumResponseTime;
    }

    /**
     * Request a geographical location operation, using parameters defined in the object.
     * A callback mechanism is used to retrieve the result, when available, using
     * the <code>geoLocationEvent</code> object. <br>
     * If the ME has indicated in its Terminal Profile that it supports "class n"
     * ("Geographical Location Request" see TS 31.111[7] for more details) the system will first send out
     * a "Geographical Location Request" proactive command.<br>
     * <ul>
     *    <li>If the Terminal Responds from the ME indicates that the commands can be performed successfully the
     *        actual Geo Location information will be made available through a <code>GeoLocationInformation</code> object.
     *    </li>
     * </ul>
     * @param geoLocationEventListener the callback object to be invoked once the result is available.
     *
     * @exception  NullPointerException if <code> geoLocationEvent </code>
     * is <code>null</code>
     *
     * @exception  GeoLocationException with the following reason codes: <ul>
     *      <li><code>FUNCTION_DISABLED</code> if the ME does not support "class n."
     *      <li><code>UNABLE_TO_PROCESS_COMMAND</code> if Terminal Response from the ME indicates that it cannot perform this command.
     *      <li><code>LOCATION_REQUEST_PROCESSING</code> if there is an on-going location request
     *          (i.e. after sending of Geographical Location Request and before reception of Geographical Location Reporting)
     *      <li><code>HANDLER_NOT_AVAILABLE</code> if there is on-going proactive session
     * </ul>
     */
    @Override
    public void performGeoLocationRequest(GeoLocationEventListener geoLocationEventListener) throws GeoLocationException, uicc.toolkit.ToolkitException
    {    
        if (geoLocationEventListener == null)
        {
            Dispatcher.lanzaExcepcionGEO((short)0xC000);
        }
        
        Dispatcher.lanzaExcepcionGEO(InternalNativo.GEO_API_performGeoLocationRequest(_horizontalAccuracy
                                                                        , _verticalCoordinate
                                                                        , _velocity
                                                                        , _acceptedGADShapes
                                                                        , _preferredNMEASentences
                                                                        , _alphaIdentifier
                                                                        , _iconIdentifier
                                                                        , _preferredMaximumResponseTime));
        
        GeoLocationInfo _geolocationInfo = (GeoLocationInfo)InternalNativo.GEO_API_get_set_GeoLocationObject((byte)2, (Object)null); 
        if (_geolocationInfo == null)
        {
            _geolocationInfo = new ClassGeoLocationInfo(); 
            InternalNativo.GEO_API_get_set_GeoLocationObject((byte)3, (Object)_geolocationInfo); 
        }
        
        InternalNativo.GEO_API_get_set_GeoLocationObject((byte)4, (Object)geoLocationEventListener); 
    }
// #endif    
}
