//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.toolkit;

//-----------------------------------------------------------------------------
// IMPORTS
//-----------------------------------------------------------------------------

import javacard.framework.*;
import uicc.cat_re.*;
import mmar.nativo.*;
import mmar.nativojc.*;

/**
 * The <code>ToolkitRegistrySystem</code> class provides the means to retrieve an instance of
 * an Object implementing the <code>ToolkitRegistry</code> interface.
 *
 * @see        ToolkitInterface
 * @see        ToolkitRegistry
 */
public final class ToolkitRegistrySystem {

	// ------------------------------- Constructors ---------------------------
	/**
	 * Constructor
	 */
	private ToolkitRegistrySystem() { }


	// ------------------------------- Public methods -------------------------
	/**
	 * This method is used by the Toolkit Applet to get a reference to its
	 * Toolkit Registry entry, so that it can handle its registration state to
	 * the toolkit events.
	 * <p>This method returns <code>null</code>
	 * if the <code>Applet.register()</code> has not yet been invoked or
	 * if the server does not exist or if the server returns <code>null</code>.
	 *
	 * @return                       reference to the applet ToolkitRegistry object
	 * @exception  ToolkitException  with the following reason codes: <ul>
	 * 		<li>REGISTRY_ERROR in case of register error</ul>
	 */
	public static ToolkitRegistry getEntry() throws ToolkitException {
		 
		 // Indica el indice del applet dentro de la tabla del JCRE
        short idJCRE;
        short contexto;

        ToolkitRegistry auxToolkitRegistry;
        
        // Se comprueba que el metodo se ejecute cuando ya se ha procesado el metodo register
        if (InternalNativo.registerOK()==(short)0x0001)
        {
        	return null;
        }

        // Obtengo el contexto en curso
        contexto = InternalNativoJavaCard.getCurrentFrameContext();
		
		// Obtengo el indice en  la tabla de applet
		idJCRE = InternalNativoJavaCard.findAppletByContext(contexto);

        if(idJCRE==(short)0x0000){
        	
            ToolkitException.throwIt(ToolkitException.REGISTRY_ERROR);
        }

        // Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

        auxToolkitRegistry = (ToolkitRegistry)InternalNativo.obtenerEntradaRegistro(idJCRE, Dispatcher.OFFSET_REF_TOOLKIT_REG_3G);
		
		if(auxToolkitRegistry==null){
        	
			InternalNativoJavaCard.switchContext(contexto);
			auxToolkitRegistry = new ClassToolkitRegistry(contexto);
			InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
			InternalNativo.almacenaEntradaRegistro((Object)auxToolkitRegistry, idJCRE, Dispatcher.OFFSET_REF_TOOLKIT_REG_3G);
			InternalNativoJavaCard.setAsJCREEntryPoint(auxToolkitRegistry, (byte)0, (byte)1);
        }

		// devuelvo la referencia al toolkitRegistry
        return(auxToolkitRegistry);
	}
        
// #if $ant:API_REL7_CATRE == true
        /**
	 * Allows to find out if another applet with higher or the same priority 
	 * level has registered for EVENT_PROACTIVE_HANDLER_AVAILABLE. 
	 *
	 * @return      true if another applet with higher or the same priority
	 *              level is registered for EVENT_PROACTIVE_HANDLER_AVAILABLE,
	 *              false otherwise
	 */
	public static boolean isPrioritizedProactiveHandlerAvailableEventSet(){
	
		if(InternalNativo.isPrioritizedProactiveHandlerAvailableEventSet()==0)
		
			return(false);

		return(true);
	}
// #endif

}

