
package javacard.security;
// Version 3.0.5
//#if $ant:JC_305 == true
import javacard.framework.JCSystem;
import javacard.framework.SystemException;
import mmar.nativojc.*;
//#endif

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa la clase base para la generacion de numeros aleatorios.                       */
/*********************************************************************************************************************/
public abstract class RandomData{

	/** @deprecated As of release 3.0.5. */
    public static final byte ALG_PSEUDO_RANDOM = (byte) 1;
	/** @deprecated As of release 3.0.5. */
    public static final byte ALG_SECURE_RANDOM = (byte) 2;

// Version 3.0.5
//#if $ant:JC_305 == true	
	public static final byte ALG_TRNG = 3;
	public static final byte ALG_PRESEEDED_DRBG = 4;
	public static final byte ALG_FAST = 5;
	public static final byte ALG_KEYGENERATION = 6;
//#endif

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    protected RandomData(){

    }


    /*****************************************************************************************************************/
    /* Metodo        : getInstance.                                                                                  */
    /* Descripcion   : Devuelve un objeto RandomData del tipo del algoritmo pasado como parametro.                   */
    /* Parametros    :                                                                                               */
    /*  algorithm    : Algoritmo de generacion de numero aleatorio.                                                  */
    /* Retorna       : Referencia al objeto RandomData.                                                              */
    /*****************************************************************************************************************/
    public static final RandomData getInstance(byte algorithm) throws CryptoException {

        if ((algorithm != ALG_PSEUDO_RANDOM) && (algorithm != ALG_SECURE_RANDOM) && (algorithm != ALG_TRNG) &&
				(algorithm != ALG_PRESEEDED_DRBG) && (algorithm != ALG_FAST) && (algorithm != ALG_KEYGENERATION)){

            CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
        }

        return((RandomData)new Random(algorithm));

    }


    /*****************************************************************************************************************/
    /* Metodo         : generateData.                                                                                */
    /* Descripcion    : Genera un numero aleatorio copiandose en el buffer pasado como parametro desde el offset y   */
    /*                  y longitud indicadas.                                                                        */
    /* Parametros     :                                                                                              */
    /*  buffer        : Referencia al buffer sobre el que copiar el numero aleatorio.                                */
    /*  offset        : Offset dentro del buffer a partir de donde se debe copiar el numero de aleatorio.            */
    /*  length        : Longitud del numero aleatorio a generar.                                                     */
    /*****************************************************************************************************************/
    /** @deprecated As of release 3.0.5, replaced by {@link #nextBytes}. */
    public abstract void generateData(byte[] buffer, short offset, short length)throws CryptoException;


    /*****************************************************************************************************************/
    /* Metodo        : setSeed.                                                                                      */
    /* Descripcion   : Establece la semilla para generar los numeros aleatorios.                                     */
    /* Parametros    :                                                                                               */
    /*  buffer       : Referencia al buffer donde se encuentra la semilla del numero aleatorio.                      */
    /*  offset       : Offset dentro del buffer a partir de donde se debe obtener la semilla.                        */
    /*  length       : Longitud de la semilla.                                                                       */
    /*****************************************************************************************************************/
    public abstract void setSeed(byte[] buffer, short offset, short length);
	
// Version 3.0.5
//#if $ant:JC_305 == true
    /**
     * Generates random data.
     * <p />
     * In addition to returning a {@code short} result, this method sets the
     * result in an internal state which can be rechecked using assertion methods
     * of the {@link javacardx.security.SensitiveResult SensitiveResult} class,
     * if supported by the platform.
     * 
     * @param buffer
     *            the output buffer
     * @param offset
     *            the offset into the output buffer
     * @param length
     *            the length of random data to generate
     * @throws CryptoException
     *                with the following reason codes:
     *                <ul>
     *                <li><code>CryptoException.ILLEGAL_VALUE</code> if the
     *                <code>length</code> parameter is zero.
     *                </ul>
     * @return <code>offset+length</code>
     * @since 3.0.5
     */
    public abstract short nextBytes(byte[] buffer, short offset, short length) throws CryptoException;
	
    /**
     * Gets the random number generation algorithm. Valid codes listed in <code>ALG_*</code>
     * constants above, for example,
     * {@link #ALG_PRESEEDED_DRBG ALG_PRESEEDED_DRBG}.
     * <p />
     * In addition to returning a {@code byte} result, this method sets the
     * result in an internal state which can be rechecked using assertion methods
     * of the {@link javacardx.security.SensitiveResult SensitiveResult} class,
     * if supported by the platform.
     * 
     * @return the algorithm code defined above
     * @since 3.0.5
     */
    public abstract byte getAlgorithm();	
	
  /**
   * The {@code OneShot} class is a specialization of the {@code RandomData}
   * class intended to support efficient one-shot random data generation
   * operations that may avoid persistent memory writes entirely. The
   * {@code OneShot} class uses a delegation model where calls are delegated to
   * an instance of a {@code RandomData}-implementing class configured for
   * one-shot use.
   * <p />
   * Note:
   * <ul>
   * <li><em>Instances of </em>{@code OneShot}<em> are JCRE owned temporary
   * Entry Point Object instances and references to these temporary objects
   * cannot be stored in class variables or instance variables or array
   * components. See Runtime Environment Specification, Java Card Platform,
   * Classic Edition, section 6.2.1 for details.</em></li>
   * <li><em>The platform must support at least one instance of
   * </em>{@code OneShot}<em>. Support for several </em>{@code OneShot}<em>
   * instances is platform dependent. To guarantee application code portability,
   * acquiring/opening and then releasing/closing
   * </em>{@code OneShot}<em> instances should be performed within tight
   * {@code try-catch-finally} blocks (as illustrated in the code sample below)
   * in order to avoid unnecessarily keeping hold of instances and to prevent
   * interleaving invocations - hence enforcing the <b>One-Shot</b> usage
   * pattern. Additionally, any local variable holding a reference to a
   * </em>{@code OneShot}<em> instance should be set to {@code null} once the
   * instance is closed in order to prevent further use attempts.</em></li>
   * <li><em>Upon return from any {@code Applet} entry point method, back to the JCRE, and
   * on tear or card reset events any {@code OneShot} instances in use are
   * released back to the JCRE.</em>
   * <li><em>The internal state associated with an instance of
   * </em>{@code OneShot}<em> must be bound to the initial calling context
   * (owner context) as to preclude use/calls on that instance from other
   * contexts.</em></li>
   * <li><em>Unless otherwise specified, after an instance of
   * </em>{@code OneShot}<em> is released back to the JCRE, calls to any of the
   * instance methods of the </em>{@code OneShot}<em> class results in an
   * </em>{@code CryptoException}<em> being thrown with reason code
   * </em>{@code CryptoException.ILLEGAL_USE}<em>.</em></li>
   * </ul>
   * <p>
   * The following code shows a typical usage pattern for the {@code OneShot}
   * class.
   * <pre>
   * ...
   * RandomData.OneShot rng = null;
   * try {
   *     rng = RandomData.OneShot.open(RandomData.ALG_TRNG);
   *     rng.nextBytes(rndData, (short) 0, (short) rndData.length);
   * } catch (CryptoException ce) {
   *     // Handle exception
   * } finally {
   *     if (rng != null) {
   *        rng.close();
   *        rng = null;
   *     }
   * }
   * ...
   * </pre>
   *
   * @since 3.0.5
   */
	public static final class OneShot extends RandomData {
	  
		// Constante que indica el indice dentro de la tabla de excepciones
		private static final byte  	SECURITY_EXCEPTION	= (byte)0x06;
		private static final short JCRE_ENTRY_POINT_TEMPORAL = (short)0x0381;
		
		private static OneShot systemInstance = null;
		private static boolean[] opened;
	 
		private Object[] actualInstance;
		
		private static boolean isClosed(){
			return (!opened[(short)0]);
		}
		
		private boolean isActualClosed(){
			return (actualInstance[(short)0] == null);
		}
		
		private boolean checkContext(){
			short previousCtx = InternalNativoJavaCard.getPreviousContext();
			return ((previousCtx == (byte)0) || (previousCtx == InternalNativoJavaCard.getContextoByObject(actualInstance[(short)0])));
		}
		
		private void setActual(RandomData actual, short context){
			InternalNativoJavaCard.setContext(actualInstance, context);
			actualInstance[(short)0] = actual;
			opened[(short)0] = true;
			return;
		}

		/**
		 * Protected Constructor
		 */
		private OneShot() {
			//actualInstance = JCSystem.makeTransientObjectArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
			actualInstance = JCSystem.makeTransientObjectArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_RESET);
		}

		/**
		 * Opens/acquires a JCRE owned temporary Entry Point Object instance of
		 * {@code OneShot} with the selected algorithm. The pseudo random
		 * {@code RandomData.OneShot} instance's seed is initialized to a internal
		 * default value.
		 *
		 * @param algorithm the desired random number algorithm. Valid codes listed
		 * in {@code ALG_*} constants above, for example
		 * {@link #ALG_PRESEEDED_DRBG ALG_PRESEEDED_DRBG}.
		 * @return the {@code RandomData.OneShot} object instance of the requested
		 * algorithm.
		 *
		 * @throws CryptoException with the following reason codes:
		 * <ul>
		 * <li>{@code CryptoException.NO_SUCH_ALGORITHM} if the requested algorithm
		 * is not supported.</li>
		 * </ul>
		 * @throws javacard.framework.SystemException with the following reason
		 * codes:
		 * <ul>
		 * <li>{@code SystemException.NO_RESOURCE} if sufficient resources are not
		 * available.</li>
		 * </ul>
		 */
		public static final OneShot open(byte algorithm)
				throws CryptoException {
			if(systemInstance == null){
				systemInstance = new OneShot();
				//InternalNativoJavaCard.setAsJCREEntryPoint(systemInstance, (byte)0, (byte)0);
				InternalNativoJavaCard.setContext(systemInstance, JCRE_ENTRY_POINT_TEMPORAL);
			}
			if(opened == null){
				opened = JCSystem.makeTransientBooleanArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
				//InternalNativoJavaCard.setAsJCREEntryPoint(opened, (byte)0,(byte)0);
				InternalNativoJavaCard.setContext(opened, JCRE_ENTRY_POINT_TEMPORAL);
			}
			if(isClosed()){
				//short currentContext = InternalNativoJavaCard.getCurrentFrameContext();
				//InternalNativoJavaCard.setContext(systemInstance, currentContext);
				//systemInstance.setActual(RandomData.getInstance(algorithm), currentContext);
				systemInstance.setActual(RandomData.getInstance(algorithm), JCRE_ENTRY_POINT_TEMPORAL);
			}
			else{
				SystemException.throwIt(SystemException.NO_RESOURCE);
			}
			return systemInstance;
//			CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
//			return null;
		}

		/**
		 * Closes and releases this JCRE owned temporary instance of the
		 * {@code OneShot} object for reuse. If this method is called again this
		 * method does nothing.
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of the
		 * {@code OneShot} object was opened in a context different from that of the
		 * caller.
		 */
		public void close() {
			if(isClosed() || isActualClosed()){
				return;
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			
			actualInstance[(short)0] = null;
			opened[(short)0] = false;
			
			if(JCSystem.isObjectDeletionSupported()){
				JCSystem.requestObjectDeletion();
			}
			
			return;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of the
		 * {@code OneShot} object was opened in a context different from that of the
		 * caller.
		 */
		@Override
		public byte getAlgorithm() {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((RandomData)actualInstance[(short)0]).getAlgorithm();
//			return (byte)0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of the
		 * {@code OneShot} object was opened in a context different from that of the
		 * caller.
		 * 
		 * @deprecated As of release 3.0.5, replaced by {@link #nextBytes}. 
		 */
		@Override
		public void generateData(byte[] buffer, short offset, short length) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			((RandomData)actualInstance[(short)0]).generateData(buffer, offset, length);
			return;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of the
		 * {@code OneShot} object was opened in a context different from that of the
		 * caller.
		 */
		@Override
		public short nextBytes(byte[] buffer, short offset, short length) throws CryptoException {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			return ((RandomData)actualInstance[(short)0]).nextBytes(buffer, offset, length);
//			return(short)0;
		}

		/**
		 * {@inheritDoc}
		 *
		 * @throws SecurityException if this JCRE owned temporary instance of the
		 * {@code OneShot} object was opened in a context different from that of the
		 * caller.
		 */
		@Override
		public void setSeed(byte[] buffer, short offset, short length) {
			if(isActualClosed()){
				CryptoException.throwIt(CryptoException.ILLEGAL_USE);
			}
			if(!checkContext()){
				throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
			}
			((RandomData)actualInstance[(short)0]).setSeed(buffer, offset, length);
			return;
		}
	}	
//#endif	
	
}
