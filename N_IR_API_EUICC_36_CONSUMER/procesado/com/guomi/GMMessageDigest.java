package com.guomi;


import javacard.security.CryptoException;
import javacard.security.MessageDigest;


/**
 * The <code>MessageDigest</code> class is the base class for SM3 algorithms. 
 * <p> A tear or card reset event resets a
 * <code>MessageDigest</code> object to the initial state (state upon construction).
 * <p> Even if a transaction is in progress, update of intermediate result state in the implementation
 * instance shall not participate in the transaction.
 */
public abstract class GMMessageDigest {

    /**
     * Message Digest algorithm SM3_256.
     * The block size used by this algorithm is 64 bytes.
    */
    public static final byte ALG_SM3_256 = (byte) 0x81;

    /**
    * Length of digest in bytes for SM3-256
    **/
    public static final byte LENGTH_SM3_256 = (byte) 32; 

    /**
     *  Protected Constructor
     */
    protected GMMessageDigest() {
    }

    /**
    * Creates a <code>MessageDigest</code> object instance of the selected algorithm.
    * @param algorithm the desired message digest algorithm.
    * Valid codes listed in <code>ALG_*</code> constants above, for example, {@link #ALG_SM3 ALG_SM3}.
    * @param externalAccess <code>true</code> indicates that the instance will be shared among
    * multiple applet instances and that the <code>GMMessageDigest</code> instance will also be accessed (via a <code>Shareable</code>.
    * interface) when the owner of the <code>GMMessageDigest</code> instance is not the currently selected applet.
    * If <code>true</code> the implementation must not allocate CLEAR_ON_DESELECT transient space for internal data.
    * @return the <code>MessageDigest</code> object instance of the requested algorithm
    * @exception CryptoException with the following reason codes:<ul>
    * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested algorithm
    * or shared access mode is not supported.</ul>
    */
    public static final MessageDigest getInstance(byte algorithm,
        boolean externalAccess) throws CryptoException {
        //todo
        return null;
    }
}

