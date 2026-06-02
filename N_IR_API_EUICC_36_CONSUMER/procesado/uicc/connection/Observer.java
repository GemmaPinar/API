package uicc.connection;

/**
 * Used by the notification mechanism: objects which are used to observe state changes
 * have to implement this interface.
 * 
 */
public interface Observer 
{
    /**
     * This method is invoked by the observed object when a state change occurs.
     * 
     * @param theEvent the event which caused the state change.
     */
    public void eventObserved(Event theEvent);
}

