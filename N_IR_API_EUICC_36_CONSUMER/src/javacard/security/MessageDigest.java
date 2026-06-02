package javacard.security;
// Version 3.0.5
//#if $ant:JC_305 == true
import javacard.framework.JCSystem;
import javacard.framework.SystemException;
import mmar.nativojc.*;
//#endif

/**
  * Esta clase es la clase base para todos los algoritmos hashing.<p>
  * En esta clase tan solo se implementa el metodo estatico <code>getInstance</code>, el resto son abstractos,
  * se implementan en una clase que herada de esta que se llama <code>NormalMessageDigest</code>.<p>
  * A esta clase no le afecta las transacciones.
  * <p>
  */
public abstract class MessageDigest{

    // Constantes de los algoritmos
    public static final byte ALG_SHA       = (byte) 1;
    public static final byte ALG_MD5       = (byte) 2;
    public static final byte ALG_RIPEMD160 = (byte) 3;

    // Constantes version 2.2.2
    public static final byte ALG_SHA_256    = (byte) 4;
    public static final byte ALG_SHA_384    = (byte) 5;
    public static final byte ALG_SHA_512    = (byte) 6;
    public static final byte LENGTH_MD5     = (byte) 16;
    public static final byte LENGTH_SHA     = (byte) 20;
    public static final byte LENGTH_RIPEMD160 = (byte) 20;
    public static final byte LENGTH_SHA_256 = (byte) 32;
    public static final byte LENGTH_SHA_384 = (byte) 48;
    public static final byte LENGTH_SHA_512 = (byte) 64;
		
    // Constantes version 3.0
    public static final byte ALG_SHA_224 = 7;
		
// Version 3.0.5
//#if $ant:JC_305 == true
    public static final byte ALG_NULL = 0;
	public static final byte ALG_SHA3_224 = 8;
	public static final byte ALG_SHA3_256 = 9;
	public static final byte ALG_SHA3_384 = 10;
	public static final byte ALG_SHA3_512 = 11;
	public static final byte LENGTH_SHA_224 = (byte) 28;
	public static final byte LENGTH_SHA3_224 = (byte) 28;
	public static final byte LENGTH_SHA3_256 = (byte) 32;
	public static final byte LENGTH_SHA3_384 = (byte) 48;
	public static final byte LENGTH_SHA3_512 = (byte) 64;
//#endif	
	private static final short SIZE_ORH_MD5 = 89;
	private static final short SIZE_ORH_SHA1_RIPEMD = 93;
	private static final short SIZE_ORH_SHA224_256 = 169;
	private static final short SIZE_ORH_SHA384_512 = 329;
        
		
    /**
    * Constructor.
    */
    protected MessageDigest(){

    }


    /**
    * Crea un objeto MessageDigest del algoritmo seleccionado.
    *
    *  @param algorithm el algoritmo seleccionado para crear el objeto
    *  @param externalAccess si es true indica que la instancia sera compartida entre multiples instancias de applet
    *         y la instancia sera accedida cuando el poseedor de la instancia no es el applet actualmente
    *         seleccionado
    *  @return El objeto MessageDigest creado
    *  @exception CryptoException con el codigo CryptoException.NO_SUCH_ALGORITHM si no se soporta el algoritmo
    */
    public static final MessageDigest getInstance(byte algorithm, boolean externalAccess) throws CryptoException{

        NormalMessageDigest instancia = null;
        short size = 0;
        byte length = 0;

        switch ( algorithm ){
//ALG_SHA_1
//#if $ant:SHA_1 == true
			case ALG_SHA :
				size = SIZE_ORH_SHA1_RIPEMD + 1;
				length = LENGTH_SHA; 
				break;
//#endif
//ALG_MD5
//#if $ant:MD5 == true
			case ALG_MD5 :
				size = SIZE_ORH_MD5;
				length = LENGTH_MD5; 
				break;
//#endif
//ALG_RIPEMD160
//#if $ant:RIPEMD160 == true
			case ALG_RIPEMD160 :
				size = SIZE_ORH_SHA1_RIPEMD;
				length = LENGTH_RIPEMD160;
				break;
//#endif
//ALG_SHA_224
//#if $ant:SHA_224 == true
			case ALG_SHA_224 : //Version 3.0
				size = SIZE_ORH_SHA224_256;
				length = LENGTH_SHA_224;
				break;
//#endif
//ALG_SHA_256
//#if $ant:SHA_256 == true
			case ALG_SHA_256 :
				size = SIZE_ORH_SHA224_256;
				length = LENGTH_SHA_256;
				break;
//#endif
//ALG_SHA_384
//#if $ant:SHA_384 == true
			case ALG_SHA_384 :
				size = SIZE_ORH_SHA384_512;
				length = LENGTH_SHA_384;
				break;
//#endif
//ALG_SHA_512
//#if $ant:SHA_512 == true
			case ALG_SHA_512 :
				size = SIZE_ORH_SHA384_512;
				length = LENGTH_SHA_512;
				break;
 //#endif
 
            default :

				CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
        }
        
        instancia = new NormalMessageDigest(algorithm);
        instancia.origenResultadoHash = JCSystem.makeTransientByteArray(size, JCSystem.CLEAR_ON_RESET);
        instancia.longitud = length;

        return (MessageDigest)(instancia);
    }


    /**
    * Devuelve el algoritmo MessageDigest.
    *
    * @return El codigo del algoritmo             
    */
    public abstract byte getAlgorithm();


    /**   
    * Devuelve la longitud del hash.
    * 
    * @return la longitud del hash.        
    */ 
    public abstract byte getLength();


    /** Genera un hash de todos/ultimos datos de entrada.
    *
    * Completa y devuelve el hash calculado despues de haber hecho operaciones como padding. El objeto
    * <code>MessageDigest</code> se resetea al estado inicial despues de la llamada.<p>
    * <b>NOTA:</b> Cuando el parametro inLength es 0, realiza de forma correcta el hash sin datos entrantes.<p>      
    *  @param inBuff    buffer de entrada                                                   
    *  @param inOffset  offset dentro de inBuffer en el cual comienza la generacion del hash
    *  @param inLength  longitud en bytes para generar                                      
    *  @param outBuff   buffer de salida, puede ser el mismo que el de entrada              
    *  @param outOffset offset dentro de outBuff donde comienza el resultado generado       
    *  @return          numero de bytes de salida hash en outBuff                                 
    */
    public abstract short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset);


    /**
    *  Acumula un hash de los datos de entrada.
    *                             
    *  Este metodo necesita almacenamiento temporal de datos. Ademas, si la longitud de los datos de entrada
    *  no esta alineado con el tamano de bloque (multiplo del tamano de bloque, 64 bytes) habra que almacenar 
    *  los datos de entrada (hasta forma otro bloque). Esto puede provocar una perdida de rendimiento.
    *  <p> Este metodo solo se deberia usar cuando los datos a hash NO esten en un array de bytes, ya que    	  
    *  si fuera asi es mejor utilizar el metodo <code>doFinal</code>.<p>
    *  @param inBuff    buffer de entrada                                                    
    *  @param inOffset  offset dentro de inBuffer en el cual comienza la generacion del hash 
    *  @param inLength  longitud en bytes para generar                                       
    */
    public abstract void update(byte[] inBuff, short inOffset, short inLength);


    /**
    * Resetea el objeto MessageDigest a su estado inicial para uso futuro.
    */
    public abstract void reset();
    
    /**
    * Crea una instancia de InitializedMessageDigest del algoritmo
    */
	public static final InitializedMessageDigest getInitializedMessageDigestInstance(byte algorithm, boolean externalAccess) throws CryptoException {
// Version 3.0.5
//#if $ant:JC_305 == true
		return (InitializedMessageDigest)getInstance(algorithm, externalAccess);
//#else		
		CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
		return (null);
//#endif
	}

	
// Version 3.0.5
//#if $ant:JC_305 == true
	  /**
   * The {@code OneShot} class is a specialization of the
   * {@code MessageDigest} class intended to support efficient one-shot hash
   * operations that may avoid persistent memory writes entirely. The
   * {@code OneShot} class uses a delegation model where calls are
   * delegated to an instance of a {@code MessageDigest}-implementing class
   * configured for one-shot use.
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
   * The following code shows a typical usage pattern for the
   * {@code OneShot} class.
   * <pre>
   * ...
   * MessageDigest.OneShot dig = null;
   * try {
   *     dig = MessageDigest.OneShot.open(MessageDigest.ALG_SHA);
   *     dig.doFinal(someInData, (short) 0, (short) someInData.length, digData, (short) 0);
   * } catch (CryptoException ce) {
   *     // Handle exception
   * } finally {
   *     if (dig != null) {
   *        dig.close();
   *        dig = null;
   *     }
   * }
   * ...
   * </pre>
   *
   * @since 3.0.5
   */
  public static final class OneShot extends MessageDigest {
	  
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
        return ((previousCtx == (short)0) || (previousCtx == InternalNativoJavaCard.getContextoByObject(actualInstance[(short)0])));
    }
    
    private void setActual(MessageDigest actual, short context){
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
     * {@code OneShot} with the selected algorithm.
     *
     * @param algorithm the desired message digest algorithm. Valid codes listed
     * in {@code ALG_*} constants above, for example, {@link #ALG_SHA ALG_SHA}.
     * @return the {@code MessageDigest} object instance of the requested
     * algorithm.
     * @throws CryptoException with the following reason codes:
     * <ul>
     * <li>{@code CryptoException.NO_SUCH_ALGORITHM} if the requested algorithm
     * or shared access mode is not supported.</li>
     * </ul>
     * @throws javacard.framework.SystemException with the following reason
     * codes:
     * <ul>
     * <li>{@code SystemException.NO_RESOURCE} if sufficient resources are not
     * available.</li>
     * </ul>
     */
    public static final OneShot open(byte algorithm)
            throws CryptoException, SystemException {
        if(systemInstance == null){
            systemInstance = new OneShot();
            InternalNativoJavaCard.setContext(systemInstance, JCRE_ENTRY_POINT_TEMPORAL);
        }
        if(opened == null){
            opened = JCSystem.makeTransientBooleanArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
            InternalNativoJavaCard.setContext(opened, JCRE_ENTRY_POINT_TEMPORAL);
        }
        if(isClosed()){
            //short currentContext = InternalNativoJavaCard.getCurrentFrameContext();
            //InternalNativoJavaCard.setContext(systemInstance, currentContext);
            systemInstance.setActual(MessageDigest.getInstance(algorithm, false), JCRE_ENTRY_POINT_TEMPORAL);
        }
        else{
            SystemException.throwIt(SystemException.NO_RESOURCE);
        }
        return systemInstance;
	//	CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
	//	return null;
    }

    /**
     * Closes and releases this JCRE owned temporary instance of the
     * {@code OneShot} object for reuse. If this method is called
     * again this method does nothing.
     * 
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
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
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
     */
    @Override
    public byte getAlgorithm() {
        if(isActualClosed()){
            CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        }
        if(!checkContext()){
            throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
        }
        return ((MessageDigest)actualInstance[(short)0]).getAlgorithm();
//		return (byte)0;
    }

    /**
     * {@inheritDoc}
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
     */
    @Override
    public byte getLength() {
        if(isActualClosed()){
            CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        }
        if(!checkContext()){
            throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
        }
        return ((MessageDigest)actualInstance[(short)0]).getLength();
//		return (byte)0;
    }

    /**
     * {@inheritDoc}
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
     */
    @Override
    public short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException {
        if(isActualClosed()){
            CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        }
        if(!checkContext()){
            throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
        }
        return ((MessageDigest)actualInstance[(short)0]).doFinal(inBuff, inOffset, inLength, outBuff, outOffset);
//		return (short)0;
    }

    /**
     * Always throws a {@code CryptoException}.This method is not supported by
     * {@code OneShot}.
     *
     * @param inBuff
     *            the input buffer of data to be hashed
     * @param inOffset
     *            the offset into the input buffer at which to begin hash
     *            generation
     * @param inLength
     *            the byte length to hash
     * @throws CryptoException with the following reason codes:
     * <ul>
     * <li>{@code CryptoException.ILLEGAL_USE} always.</li>
     * </ul>
     */
    @Override
    public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException {
        CryptoException.throwIt(CryptoException.ILLEGAL_USE);
    }

    /**
     * {@inheritDoc}
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
     */
    @Override
    public void reset() {
        if(isActualClosed()){
            CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        }
        if(!checkContext()){
            throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
        }
        ((MessageDigest)actualInstance[(short)0]).reset();
		return;
    }
  }
//#endif	
    
}
