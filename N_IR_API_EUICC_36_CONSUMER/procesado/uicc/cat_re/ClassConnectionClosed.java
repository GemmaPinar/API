package uicc.cat_re;

import uicc.connection.*;
import mmar.nativo.*;

/**
 * Notification about closing of a connection.
 * <code>BIPLink</code> and <code>UICCTransportLink</code> may be notified by that.
 *
 * The object implementing <code>ConnectionClosed</code> interface is a <b>Temporary Entry Point Object</b>.
 *
 */
public class ClassConnectionClosed extends ClassEvent implements ConnectionClosed
{
}

