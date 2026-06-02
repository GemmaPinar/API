package com.guomi;


import javacard.security.CryptoException;
import javacardx.crypto.Cipher;


/**
 * <p> A tear or card reset event resets an initialized
 * <code>Cipher</code> object to the state it was in when previously initialized
 * via a call to <code>init()</code>. For algorithms which support keys with transient
 * key data sets, such as SM4
 * the <code>Cipher</code> object key becomes
 * uninitialized on clear events associated with the <code>Key</code>
 * object used to initialize the <code>Cipher</code> object.
 * <p> Even if a transaction is in progress, update of intermediate result state in the implementation
 * instance shall not participate in the transaction.
 * <li><em>On a tear or card reset event, the  SM4  algorithms in CBC mode
 * reset the initial vector(IV) to 0. The initial vector(IV) can be re-initialized using the
 * </em><code>init(Key, byte, byte[], short, short)</code><em> method.</em>
 * </ul>
 */
public abstract class GMCipher {
    
    public static final byte ALG_SM4_CBC_NOPAD = (byte) 0x89;
    
    public static final byte ALG_SM4_CBC_ISO9797_M1 = (byte) 0x8A;
    
    public static final byte ALG_SM4_CBC_ISO9797_M2 = (byte) 0x8B;
    
    public static final byte ALG_SM4_CBC_PKCS5 = (byte) 0x8C;
    
    public static final byte ALG_SM4_ECB_NOPAD = (byte) 0x8D;
    
    public static final byte ALG_SM4_ECB_ISO9797_M1 = (byte) 0x8E;
    
    public static final byte ALG_SM4_ECB_ISO9797_M2 = (byte) 0x8F;
    
    public static final byte ALG_SM4_ECB_PKCS5 = (byte) 0x90;
  
    public static final byte ALG_SM2_WITH_SM3_NOPAD =(byte)0xA1;
 
    /**
     *  constructor.
     */
    protected GMCipher() {
    }

    /**
    * Creates a <code>Cipher</code> object instance of the selected algorithm.
    * @param algorithm the desired Cipher algorithm. Valid codes listed in
    * <code>ALG_*</code> constants above, for example, {@link #ALG_SM4_CBC_NOPAD ALG_SM4_CBC_NOPAD}.
    * @param externalAccess <code>true</code> indicates that the instance will be shared among
    * multiple applet instances and that the <code>Cipher</code> instance will also be accessed (via a <code>Shareable</code>
    * interface) when the owner of the <code>Cipher</code> instance is not the currently selected applet.
    * If <code>true</code> the implementation must not allocate CLEAR_ON_DESELECT transient space for internal data.
    * @return the <code>Cipher</code> object instance of the requested algorithm
    * @exception CryptoException with the following reason codes:<ul>
    * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested algorithm is not supported
    * or shared access mode is not supported.</ul>
    */
    public static final Cipher getInstance(byte algorithm,
            boolean externalAccess) throws CryptoException {
        //todo
        return null;
    }
}

