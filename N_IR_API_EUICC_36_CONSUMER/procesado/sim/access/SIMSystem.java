//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package sim.access;

//-----------------------------------------------------------------------------
// IMPORTS
//-----------------------------------------------------------------------------
import java.lang.Object;
import mmar.nativo.*;
import mmar.nativojc.*;
import uicc.cat_re.*;


/**
 * The <b>SIMSystem class</b> provides a way to get a view of the GSM File system.
 * In any case, the client applet (SIM Tookit or other) will only access to methods
 * of the SIMView interface. No instance of this class is needed.<p>
 *
 * Applet example :<pre><code>
 * public class MyApplet extends Applet {
 *
 *     private SIMView theGsmApplet;
 *     private byte[] buffer;
 *
 *     public MyApplet () {
 *         // get a reference to the GSM interface
 *         theGsmApplet = SIMSystem.getTheSIMView();
 *         // create the exchange buffer
 *         buffer = new byte[32];
 *     }
 *
 *     public static void install(byte bArray[],short bOffset, byte bLength) throws ISOException {
 *         // create and register the applet
 *         MyApplet myAppletRef = new MyApplet();
 *         myAppletRef.register();
 *     }
 *
 *     public void getADN(short adnNumber) {
 *         // select EF ADN in DF GSM
 *         theGsmApplet.select((short)SIMView.FID_DF_TELECOM);
 *         theGsmApplet.select((short)SIMView.FID_EF_ADN);
 *         // reads the record from EF ADN and put it in the exchange buffer
 *         theGsmApplet.readRecord((short)adnNumber,
 *                                 (byte)SIMView.REC_ACC_MODE_ABSOLUTE_CURRENT,
 *                                 (short)0,
 *                                 (byte[])buffer,
 *                                 (short)0,
 *                                 (short)32);
 *     }
 * }
 * </code></pre>
 *
 *
 */
public class SIMSystem extends Object {
    
    
    private static final short JCRE_CONTEXT = (short) 0x0300;
    
    
    
    

    // ------------------------------- Constructors ---------------------------
    /**
	 * constructor
     */
    private SIMSystem() {
    }

    // ------------------------------- API methods ----------------------------
    /**
     * Return a reference to the GSM interface
     *
     * @return a reference to a class which implements the SIMView interface
     */
    public static SIMView getTheSIMView() {

        // Indica el indice del applet dentro de la tabla del JCRE
        short idJCRE;
        short contexto;
        byte tipoAplicacion;
       
    	

        FileSystem auxFileSystem;

        // Obtengo el contexto en curso
        contexto = InternalNativoJavaCard.getCurrentFrameContext();
		
				// Obtengo el indice en  la tabla de applet
				idJCRE = InternalNativoJavaCard.findAppletByContext(contexto);

        if(idJCRE==(short)0x0000){
        	
            return(null);
        }

        // Cambio contexto a JCRE
        InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);

        auxFileSystem = (FileSystem)InternalNativo.obtenerEntradaRegistro(idJCRE, Dispatcher.OFFSET_FILE_SYSTEM_2G);
		
		if(auxFileSystem==null){
			
			InternalNativoJavaCard.switchContext(contexto);
			
			byte[] AD = new byte[4];
        	
        	tipoAplicacion = InternalNativo.getTipoAplicacion(null, (short)0, (short)1/* Tipo GSM */);
    		if (tipoAplicacion == (byte)0xFF)
    		{
    			return null;
    		}
        	
        	if ((InternalNativo.setAccessRight(null, (short)0, (short)1 /*Tipo GSM*/, AD, (byte)0 /* no ADM */)) == (byte)0)
    		{
    			return null;
    		}
    		
			auxFileSystem = new FileSystem(tipoAplicacion, AD);
			
			InternalNativoJavaCard.switchContext(Dispatcher.JCRE_CONTEXT);
			InternalNativo.almacenaEntradaRegistro((Object)auxFileSystem, idJCRE, Dispatcher.OFFSET_FILE_SYSTEM_2G);
        }

		// Devuelvo la referencia al toolkitRegistry
        return(auxFileSystem);



    }
}

