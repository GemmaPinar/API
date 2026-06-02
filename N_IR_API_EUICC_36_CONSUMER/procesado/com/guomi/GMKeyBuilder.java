package com.guomi;



import javacard.security.Key;
import javacard.security.CryptoException;


/**
 * The <code>GMKeyBuilder</code> class is a SM key object factory.
 *
 */
public  class GMKeyBuilder {
   
    /**
     * <code>Key</code> object which implements interface type
     * <code>SM4Key</code> with CLEAR_ON_RESET transient key data.
     * <p>
     * This <code>Key</code> object implicitly performs a
     * <code>clearKey()</code> on power on, card reset and applet deselection.
     */
    public static final byte TYPE_SM4_TRANSIENT_RESET = (byte) 0x84;
    /**
     * <code>Key</code> object which implements interface type
     * <code>SM4Key</code> with CLEAR_ON_DESELECT transient key data.
     * <p>
     * This <code>Key</code> object implicitly performs a
     * <code>clearKey()</code> on power on, card reset and applet deselection.
     */
    public static final byte TYPE_SM4_TRANSIENT_DESELECT = (byte) 0x85;
    /**
     * <code>Key</code> object which implements interface type
     * <code>SM4Key</code> with persistent key data.
     */
    public static final byte TYPE_SM4 = (byte) 0x86;

    /**
     * Key object which implements the interface type <code>SM2PublicKey</code>
     * for SM2 operations over large prime fields.
     */
    public static final byte TYPE_SM2_PUBLIC = (byte) 0x8D;
    /**
     * Key object which implements the interface type <code>SM2PrivateKey</code>
     * for SM2 operations over large prime fields.
     */
    public static final byte TYPE_SM2_PRIVATE = (byte) 0x8E;

    /**
     * SM4 Key Length <code>LENGTH_SM4</code> = 128.
     */
    public static final short LENGTH_SM4 = 128;

    /**
     * SM2 Key Length <code>LENGTH_SM2_FP_256</code> = 256.
     */
    public static final short LENGTH_SM2_FP_256 = 256;
   
    /**
     * constructor
     */
    protected GMKeyBuilder() {}      
    /**
     * Creates uninitialized cryptographic keys for signature and cipher algorithms. Only instances created
     * by this method may be the key objects used to initialize instances of
     * <code>Signature</code>, <code>Cipher</code> and <code>KeyPair</code>.
     * Note that the object returned must be cast to their appropriate key type interface.
     * @param keyType the type of key to be generated. Valid codes listed in <code>TYPE_*</code> constants.
     * See {@link #TYPE_SM4_TRANSIENT_RESET TYPE_SM4_TRANSIENT_RESET}.
     * @param keyLength the key size in bits. The valid key bit lengths are key type dependent. Some common
     * key lengths are listed above above in the <code>LENGTH_*</code> constants. See {@link #LENGTH_SM4 LENGTH_SM1}.
     * @param keyEncryption if <code>true</code> this boolean requests a key implementation
     * which implements the <code>javacardx.crypto.KeyEncryption</code> interface.
     * The key implementation returned may implement the <code>javacardx.crypto.KeyEncryption</code>
     * interface even when this parameter is <code>false</code>.
     * @return the key object instance of the requested key type, length and encrypted access
     * @exception CryptoException with the following reason codes:<ul>
     * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested algorithm
     * associated with the specified type, size of key and key encryption interface is not supported.</ul>
     */
    public static Key buildKey(byte keyType, short keyLength, boolean keyEncryption) throws CryptoException
    {	  
	//todo
        return null;
    }
   

}

