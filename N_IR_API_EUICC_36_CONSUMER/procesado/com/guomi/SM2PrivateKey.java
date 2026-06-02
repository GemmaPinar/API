package com.guomi;

import javacard.security.CryptoException;
import javacard.security.PrivateKey;

/**
 * The <CODE>SM2PrivateKey</CODE> interface is used to generate signatures on data using
 * the SM2 Signature Algorithm) . An implementation of
 * <CODE>SM2PrivateKey</CODE> interface must also implement
 * the <CODE>SM2Key</CODE> interface methods.
 *
 * <p>When all components of the key (S, A, B, G, R, Field) are
 * set, the key is initialized and ready for use.
 *
 *
 */
public interface SM2PrivateKey extends PrivateKey, SM2Key {

    /**
     * Sets the value of the secret key.
     *
     * The plain text data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     * Input parameter data is copied into the internal representation.
     *
     * @param buffer the input buffer
     * @param offset     the offset into the input buffer at which the
     *                  secret value is to begin
     * @param length     the byte length of the secret value
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.ILLEGAL_VALUE</code> if the input key data is inconsistent
     * with the key length.
     * </ul>
     */
    public void setS(byte[] buffer, short offset, short length) throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;
    /**
     * Returns the value of the secret key in plaintext form.
     *
     * The data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     *
     * @param buffer the output buffer
     * @param offset     the offset into the input buffer at which the
     *                  secret value is to begin
     * @return the byte length of the secret value
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the value of the secret key
     * has not been
     * successfully initialized since the
     * time the initialized state of the key was set to false.
     * </ul>
     * @see Key Key
     */    
    public short getS(byte[] buffer, short offset) throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;

}

