package uicc.connection;


/**
 * <code>ConnectionConstants</code> encapsulates constants related to the connection services.
 */
public interface ConnectionConstants
{

    /**
     * <code>UICCTransportLink.connect()</code> method result:
     * if the connect operation has failed: 0
     */
    public final static short CONNECT_OPERATION_FAILED = (short) 0;

    /**
     * <code>UICCTransportLink.connect()</code> method result:
     * if the connect operation has been performed successfully: 1
     */
    public final static short CONNECT_OPERATION_PERFORMED_SUCCESSFULLY = (short) 1;

    /**
     * <code>UICCTransportLink.connect()</code> method result:
     * if the connect operation has been performed with modifications: 2
     */
    public final static short CONNECT_OPERATION_PERFORMED_WITH_MODIFICATIONS = (short) 2;

}

