package uicc.usim.geolocation;

import mmar.nativo.InternalNativo;
import uicc.cat_re.ClassGeoLocation;
import uicc.toolkit.*;

/**
 * The <code>GeoLocationBuilder</code> class is a <code>GeoLocation</code> object factory.
 */
public class GeoLocationBuilder 
{
// #if $ant:GEOLOCATION_REL8 == true
    /**
     * Create an instance of the <code>GeoLocation</code> interface. Initialises the <code>GeoLocation</code>
     * object with the information given in the <code>TerminalProfile</code> about the ME capabilities and performs the
     * necessary registration to the <code>ToolkitRegistry</code> object of the Applet instance.
     *
     * @see uicc.toolkit.ToolkitRegistry;
     * @see uicc.toolkit.TerminalProfile;
     *
     * @return <code>GeoLocation</code> object;
     */
    public static GeoLocation buildGeoLocation(TerminalProfile profile, ToolkitRegistry registry) {
        
        // Se crea el unico objeto GeoLocalizacion que hay en la tarjeta... 
        GeoLocation geol = (GeoLocation)InternalNativo.GEO_API_get_set_GeoLocationObject((byte)0, (Object)null); 
        if (geol == null){
            geol = new ClassGeoLocation(); 
            InternalNativo.GEO_API_get_set_GeoLocationObject((byte)1, (Object)geol); 
        }
        
        geol.setVerticalCoordinate((byte)0);
        geol.setHorizontalAccuracy((byte)0);
        geol.setVelocity((byte)0);
        geol.setAcceptedGADShapes((byte)0);
        
        return geol;
    }
// #endif
    
// #if $ant:GEOLOCATION_REL13 == true
    /**
     * Create an instance of the <code>GeoLocation</code> interface. Initialises the <code>GeoLocation</code>
     * object with the information given in the <code>TerminalProfile</code> about the ME capabilities and performs the
     * necessary registration to the <code>ToolkitRegistry</code> object of the Applet instance.
     *
     * @see uicc.toolkit.ToolkitRegistry;
     * @see uicc.toolkit.TerminalProfile;
     *
     * @return <code>GeoLocation</code> object;
     */
    public static GeoLocation buildGeoLocation() 
    {        
        // Se crea el unico objeto GeoLocation que hay en la tarjeta.
        GeoLocation _geolocation = (GeoLocation)InternalNativo.GEO_API_get_set_GeoLocationObject((byte)0, (Object)null); 
        if (_geolocation == null)
        {
            _geolocation = new ClassGeoLocation(); 
            InternalNativo.GEO_API_get_set_GeoLocationObject((byte)1, (Object)_geolocation); 
        }
        
        // Se inicializan los atributos con valores por defecto.
        _geolocation.setHorizontalAccuracy((byte)0x00);
        _geolocation.setVerticalCoordinate(GeoLocation.VERTICAL_COORDINATE_NOT_REQUESTED);
        _geolocation.setVelocity((byte)0x00);
        _geolocation.setAcceptedGADShapes((byte)0x00);
        _geolocation.setAlphaIdentifier(null);
        _geolocation.setIconIdentifier((short)0x00);
        _geolocation.setPreferredMaximumResponseTime((byte)0x02);
        _geolocation.setPreferredNMEASentences((byte)0x00);
        
        return _geolocation;
    }
// #endif
}
