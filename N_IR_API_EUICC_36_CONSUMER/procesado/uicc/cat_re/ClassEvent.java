package uicc.cat_re;

import uicc.connection.*;
import mmar.nativo.*;

/**
 * The super interface for all events which are signaling a state change
 * to the observing application.
 *
 */
public class ClassEvent implements Event
{
    /**
     * Used to get information about the object whose state has changed.
     *
     * @return Returns the observed object associated with this event
     */
    public Observable getObservable()
    {
    	return ((Observable)InternalNativo.CatTpObserverObject());
    }
}

