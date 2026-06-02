package com.guomi;

import javacard.security.CryptoException;
import javacard.security.SecretKey;

/**
 * <code>SM4Key</code> contains an 16-byte key for SM4 Key
 * operations.
 * In SM4 operations, AKey is the auxiliary Key.
 * <p>When the key data is set, the key is initialized and ready for use.
 *<p>
 */
public interface SM4Key extends SecretKey
{
   /**
    * Returns the <code>Key</code> data in plain text. The length of output key data is 16 bytes for SM4 Akey,
    * The data format is big-endian and right-aligned (the least significant bit is the least significant
    * bit of last byte).
    * @param keyData byte array to return key data
    * @param kOff offset within <code>keyData</code> to start
    * @return the byte length of the key data returned
    * @exception CryptoException with the following reason code:<ul>
    * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the key data has not been
    * successfully initialized since the
    * time the initialized state of the key was set to false.
    * </ul>
    * @see Key Key
    */	
    public byte getKey(byte[] keyData, short kOff)throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;
    /**
    * Sets the <code>Key</code> data. The plain text length of input key data is 16 bytes for SM4 Akey,
    * The data format is big-endian and right-aligned (the least significant bit is the least significant
    * bit of last byte). Input key data is copied into the internal representation.
    * @param keyData byte array containing key initialization data
    * @param kOff offset within keyData to start
    * @exception CryptoException with the following reason code:<ul>
    * <li><code>CryptoException.ILLEGAL_VALUE</code> if input data decryption is required and fails.</ul>
    * @exception ArrayIndexOutOfBoundsException if <CODE>kOff</CODE> is negative
    * or the <CODE>keyData</CODE> array is too short
    * @exception NullPointerException if the <CODE>keyData</CODE> parameter is <CODE>null</CODE>
    */
    public void setKey(byte[] keyData, short kOff)throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;
  
}
