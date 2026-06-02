package uicc.connection;

/**
 * The super interface for all events which are signaling a state change
 * to the observing application.
 *
 */
public interface Event
{
    /**
     * Used to get information about the object whose state has changed.
     *
     * @return Returns the observed object associated with this event
     */
    public Observable getObservable();
}

