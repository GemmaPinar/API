// -----------------------------------------------------------------------------
// PACKAGE DEFINITION
// -----------------------------------------------------------------------------
package uicc.scws;


import mmar.nativo.*;
import mmar.nativojc.*;

// -----------------------------------------------------------------------------
// IMPORTS
// -----------------------------------------------------------------------------
/**
 * Class implementing the <code> ScwsExtension</code> interface.
 * This class can be extended by other classes in order to define SCWS extensions.
 */

public class ScwsExtensionService implements ScwsExtension
{
    
    
    // Se anade una campo de clase privado --> para no danar a los export files
    private short contexto;
    
    // Se da codigo al constructor por defecto --> para inicializar el contexto del applet sobre el que se esta ejecutando
    
    public ScwsExtensionService(){
     
        contexto = InternalNativoJavaCard.getCurrentFrameContext();
    }
    
    
    
    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doDelete(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doGet(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doHead(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doOptions(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doPost(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doPut(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

    /**
     * @param request
     * @param response
     * @throws ScwsException
     */
    public void doTrace(HttpRequest request, HttpResponse response)
        throws ScwsException
    {
        ScwsException.throwIt(ScwsException.METHOD_NOT_SUPPORTED);

    }

}


