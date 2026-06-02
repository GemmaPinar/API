//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit.test;

//-----------------------------------------------------------------------------
// IMPORTS
//-----------------------------------------------------------------------------
import uicc.toolkit.ToolkitException;
import uicc.toolkit.ToolkitRegistrySystem;

/**
 * The <code>ToolkitTestRegistrySystem</code> class provides the means to
 * retrieve an instance of an Object implementing the
 * <code>ToolkitTestRegistry</code> interface.
 *
 * @see ToolkitTestRegistry
 */
public final class ToolkitTestRegistrySystem {

	// ------------------------------- Constructors ---------------------------
	/**
	 * Constructor
	 */
	private ToolkitTestRegistrySystem() {
	}

	// ------------------------------- Public methods -------------------------
	/**
	 * This method is used by the Toolkit Applet to get a reference to its
	 * Toolkit Test Registry entry, so that it can handle its registration state
	 * to the toolkit test events.
	 * <p>
	 * This method returns <code>null</code> if the
	 * <code>Applet.register()</code> has not yet been invoked or if the server
	 * does not exist or if the server returns <code>null</code>.
	 *
	 * @return reference to the applet ToolkitTestRegistry object
	 * @exception ToolkitException with the following reason codes: <ul>
	 * <li>REGISTRY_ERROR in case of register error</ul>
	 */
	public static ToolkitTestRegistry getEntry() throws ToolkitException {

		ToolkitTestRegistry toolkitTestRegister;

		toolkitTestRegister = (ToolkitTestRegistry) ToolkitRegistrySystem.getEntry();

		return (toolkitTestRegister);
	}

}
