package com.guomi;



import javacard.security.CryptoException;
import javacard.security.Signature;

/**
 * <p>The term "pad" is used in the public key signature algorithms below to refer to all the
 * operations specified in the referenced scheme to transform the message digest into
 * the encryption block size.
 * <p> A tear or card reset event resets an initialized 
 * <code>Signature</code> object to the state it was in when previously initialized
 * via a call to <code>init()</code>. 
 * <p> Even if a transaction is in progress, update of intermediate result state in the implementation
 * instance shall not participate in the transaction.<br>
 */
public abstract class GMSignature{

	public static final byte ALG_SM4_MAC4_NOPAD = (byte)0x89;
    
    public static final byte ALG_SM4_MAC8_NOPAD = (byte)0x8A;
    
    public static final byte ALG_SM4_MAC4_ISO9797_M1 = (byte)0x8B;
    
    public static final byte ALG_SM4_MAC8_ISO9797_M1 = (byte)0x8C;
    
    public static final byte ALG_SM4_MAC4_ISO9797_M2 = (byte)0x8D;
    
    public static final byte ALG_SM4_MAC8_ISO9797_M2 = (byte)0x8E;
    
    public static final byte ALG_SM4_MAC4_PKCS5 = (byte)0x8F;
    
    public static final byte ALG_SM4_MAC8_PKCS5 = (byte)0x90; 

  
    /**
     * Signature algorithm <code>ALG_SM2_SM3_256</code> generates
     * a 32-byte SM3 digest, and calculate 64 bytes signature result according to SM2
     * algorithm, which format could be r||s
     */  
      
    public static final byte ALG_SM2_SM3_256 = (byte)0xA1;
    /**
     * Signature algorithm <code>ALG_SM2_SM3_256_INPUT_E</code> 
     * calculate 64 bytes signature result according to SM2
     * algorithm, which format could be r||s
     */  
    public static final byte ALG_SM2_SM3_256_INPUT_E = (byte)0xB0;
     
    public static final byte ALG_SM4_MAC16_NOPAD = (byte)0xAA; 
     
    public static final byte ALG_SM4_MAC16_ISO9797_M1 = (byte)0xAB; 
    
    public static final byte ALG_SM4_MAC16_ISO9797_M2 = (byte)0xAC;
    
    public static final byte ALG_SM4_MAC16_PKCS5 = (byte)0xAD;
     
     	
    /**
     *  Constructor
     */
    protected GMSignature() {
    	
    }
	/**
     * Creates a <code>Signature</code> object instance of the selected algorithm.
     * @param algorithm the desired Signature algorithm. Valid codes listed in
     * <code>ALG_*</code> constants above e.g. {@link #ALG_SM2_SM3_256 ALG_SM2_SM3_256}.
     * @param externalAccess <code>true</code> indicates that the instance will be shared among
     * multiple applet instances and that the <code>Signature</code> instance will also be accessed (via a <code>Shareable</code>
     * interface) when the owner of the <code>Signature</code> instance is not the currently selected applet.
     * If <code>true</code> the implementation must not allocate CLEAR_ON_DESELECT transient space for internal data.
     * @return the <code>Signature</code> object instance of the requested algorithm
     * @exception CryptoException with the following reason codes:<ul>
     * <li><code>CryptoException.NO_SUCH_ALGORITHM</code> if the requested algorithm
     * or shared access mode is not supported.</ul>
     */    
    public static final Signature getInstance(byte algorithm, boolean externalAccess) 
    		throws CryptoException 
    {
        //todo
    	return null;
    }
      
}

