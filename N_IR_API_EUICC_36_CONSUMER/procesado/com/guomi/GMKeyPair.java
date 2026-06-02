package com.guomi;

import javacard.security.CryptoException;
import javacard.security.PrivateKey;
import javacard.security.PublicKey;

/**
 * This class is a container for a key pair (a public key and a
 * private key,specially for SM2 Keypair). It does not enforce any security, and, when initialized,
 * should be treated like a PrivateKey.
 * <p>In addition, this class features a key generation method.
 *
 */
public final class GMKeyPair { 

  /**
   * <code>GMKeyPair</code> object containing a SM2 key pair.
   */	
    public static final byte ALG_SM2_FP = 127;
    
    private PublicKey clavePublica;
    private PrivateKey clavePrivada;
	
    /**
     * (Re)Initializes the key objects encapsulated in this <code>GMKeyPair</code> instance 
     * with new key values. The initialized public and private key objects
     * encapsulated in this instance will then be suitable for use with the
     * <code>Signature</code>, <code>Cipher</code> . 
     * An internal secure random number generator is used during new key pair generation.
     * <p>Notes:<ul>
     * <li><em>For the SM2 case, if the Field, A, B, G and R parameters of the
     * public key object are pre-initialized, then they will be retained. 
     * <li><em>If the time taken to generate the key values is excessive, the implementation may automatically
     * request additional APDU processing time from the CAD.</em>
     * </ul>
     * @exception CryptoException with the following reason codes:<ul>
     * <li><code>CryptoException.ILLEGAL_VALUE</code> if the pre-initialized Field, A, B, G and R parameter set 
     * in public SM2 key is invalid.</ul>
     */	
    public final void genSM2KeyPair() throws CryptoException
    {
    	//todo
    }
    /**
     * Constructs a <code>GMKeyPair</code> instance for the specified algorithm and keylength; 
     * the encapsulated keys are uninitialized.
     * To initialize the <code>GMKeyPair</code> instance use the 
     * <code>genGMKeyPair()</code> method.<p>
     * The encapsulated key objects are of the specified <code>keyLength</code> size and
     * implement the appropriate <code>SM2Key</code> 
     *interface associated with the specified algorithm
     * (example - <code>SM2PublicKey</code> interface for the public key and 
     * <code>SM2PrivateKey</code>
     * interface for the private key within an <code>ALG_SM2_FP</code> key pair).<p>
     * <p>Notes:<ul>
     * <li><em>The key objects encapsulated in the generated </em><code>GMKeyPair</code><em> object
     * need not support the </em><code>KeyEncryption</code><em> interface.</em>
     * </ul>
     * @param algorithm the type of algorithm whose key pair needs to be generated.
     * Valid codes listed in <code>ALG_*</code> constants above. See {@link #ALG_SM2_FP}.
     * @param keyLength the key size in bits. The valid key bit lengths are key type dependent.
     * See the <code>GMKeyBuilder</code> class.
     * @exception CryptoException with the following reason codes:<ul>
     * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested algorithm
     * associated with the specified type, size of key is not supported.</ul>
     */    
    public GMKeyPair(byte algorithm, short keyLength) throws CryptoException 
    {
    	//todo
   
    }
    
    /**
     * Constructs a new <code>GMKeyPair</code> object containing the specified 
     * public key and private key.
     *
     * <p>Note that this constructor only stores references to the public
     * and private key components in the generated <code>GMKeyPair</code> object. It
     * does not throw an exception if the key parameter objects are uninitialized. 
     *
     * @param publicKey the public key.
     * @param privateKey the private key.
     * @exception CryptoException with the following reason codes:<ul>
     * <li><code>CryptoException.ILLEGAL_VALUE</code> if the input parameter key
     * objects are mismatched - different algorithms or different key sizes.
     * Parameter values are not checked.
     * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the algorithm
     * associated with the specified type, size of key is not supported.
     * </ul>
     */  
    public GMKeyPair(PublicKey publicKey, PrivateKey privateKey) throws CryptoException 
    {
    	 //todo
    }
     /**
     * Returns a reference to the public key component of this <code>GMKeyPair</code> object.
     *
     * @return a reference to the public key.
     */   
    public PublicKey getPublic() {
        return (clavePublica);
    }
      /**
     * Returns a reference to the private key component of this <code>GMKeyPair</code> object.
     *
     * @return a reference to the private key.
     */   
    public PrivateKey getPrivate() {
        return (clavePrivada);
    }
  
}

