
package javacard.security;
// Version 3.0.5
//#if $ant:JC_305 == true
import javacard.framework.JCSystem;
import javacard.framework.SystemException;
import mmar.nativojc.*;
//#endif

public abstract class InitializedMessageDigest extends MessageDigest{

	// Constructor
	protected InitializedMessageDigest(){
				
	}

	public abstract void setInitialDigest(byte[] initialDigestBuf, short
                initialDigestOffset, short initialDigestLength, byte[] digestedMsgLenBuf, short
                digestedMsgLenOffset, short digestedMsgLenLength)
                throws CryptoException;

// Version 3.0.5
//#if $ant:JC_305 == true
  /**
   * The {@code OneShot} class is a specialization of the
   * {@code InitializedMessageDigest} class intended to support efficient one-shot
   * hash operations that may avoid persistent memory writes entirely. The
   * {@code OneShot} class uses a delegation model where
   * calls are delegated to an instance of a
   * {@code InitializedMessageDigest}-implementing class configured for one-shot
   * use.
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
   * InitializedMessageDigest.OneShot dig = null;
   * try {
   *     dig = InitializedMessageDigest.OneShot.open(MessageDigest.ALG_SHA);
   *     dig.setInitialDigest(initialDigData, (short) 2, (short) initialDigData.length, initialDigData, (short) 0, (short) 2);
   *     dig.doFinal(someInData, (short) 0, (short) someInData.length, digData, (short) 0);
   * } catch (CryptoException ce) {
   *     // Handle exception
   * } finally {
   *     if (dig != null) {
   *         dig.close();
   *         dig = null;
   *     }
   * }
   * ...
   * </pre>
   *
   * @since 3.0.5
   */
  public static final class OneShot extends InitializedMessageDigest {
	  
	// Constante que indica el indice dentro de la tabla de excepciones
    private static final byte SECURITY_EXCEPTION = (byte)0x06;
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
    
    private void setActual(InitializedMessageDigest actual, short context){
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
     * Closes and acquires a JCRE owned temporary Entry Point Object instance of
     * {@code OneShot} with the selected algorithm.
     *
     * @param algorithm the desired message digest algorithm. Valid codes listed
     * in {@code ALG_*} constants above, for example, {@link #ALG_SHA ALG_SHA}.
     * @return the {@code InitializedMessageDigest} object instance of the
     * requested algorithm.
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
            throws CryptoException {
        if(systemInstance == null){
            systemInstance = new OneShot();
            //InternalNativoJavaCard.setAsJCREEntryPoint(systemInstance, (byte)0, (byte)0);
			InternalNativoJavaCard.setContext(systemInstance, JCRE_ENTRY_POINT_TEMPORAL);
        }
        if(opened == null){
            opened = JCSystem.makeTransientBooleanArray((short)1, JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT);
            //InternalNativoJavaCard.setAsJCREEntryPoint(opened, (byte)0, (byte)0);
			InternalNativoJavaCard.setContext(opened, JCRE_ENTRY_POINT_TEMPORAL);
        }
        if(isClosed()){
            //short currentContext = InternalNativoJavaCard.getCurrentFrameContext();
            //InternalNativoJavaCard.setContext(systemInstance, currentContext);
            //systemInstance.setActual(InitializedMessageDigest.getInitializedMessageDigestInstance(algorithm, false), currentContext);
			systemInstance.setActual(InitializedMessageDigest.getInitializedMessageDigestInstance(algorithm, false), JCRE_ENTRY_POINT_TEMPORAL);
        }
        else{
            SystemException.throwIt(SystemException.NO_RESOURCE);
        }
        return systemInstance;
//		CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
//		return null;		
    }

    /**
     * Closes and releases this JCRE owned temporary instance of the
     * {@code OneShot} object for reuse. If this method is
     * called again this method does nothing.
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
        systemInstance=null;
        actualInstance=null;
        opened=null;
	return;
    }

    /**
     * {@inheritDoc}
     * @throws SecurityException if this JCRE owned temporary instance of the
     * {@code OneShot} object was opened in a context different from that of the caller. 
     */
    @Override
    public void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset, short initialDigestLength, byte[] digestedMsgLenBuf, short digestedMsgLenOffset, short digestedMsgLenLength) throws CryptoException {
        if(isActualClosed()){
            CryptoException.throwIt(CryptoException.ILLEGAL_USE);
        }
        if(!checkContext()){
            throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
        }
        ((InitializedMessageDigest)actualInstance[(short)0]).setInitialDigest(initialDigestBuf, initialDigestOffset, initialDigestLength, digestedMsgLenBuf, digestedMsgLenOffset, digestedMsgLenLength);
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
        return ((InitializedMessageDigest)actualInstance[(short)0]).getAlgorithm();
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
        return ((InitializedMessageDigest)actualInstance[(short)0]).getLength();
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
        return ((InitializedMessageDigest)actualInstance[(short)0]).doFinal(inBuff, inOffset, inLength, outBuff, outOffset);
//		return (short)0;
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
        ((InitializedMessageDigest)actualInstance[(short)0]).reset();
//		return;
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
  }	
//#endif

}