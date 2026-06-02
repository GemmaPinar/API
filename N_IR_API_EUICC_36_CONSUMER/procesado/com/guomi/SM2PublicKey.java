package com.guomi;

import javacard.security.CryptoException;
import javacard.security.PublicKey;

/**
 * The <CODE>SM2PublicKey</CODE> interface is used to verify signatures on signed data
 * using the SM2 algorithm. An implementation of <CODE>SM2PublicKey</CODE> interface must also implement
 * the <CODE>SM2Key</CODE> interface methods.
 *
 * <p>When all components of the key (W, A, B, G, R, Field) are
 * set, the key is initialized and ready for use.
 *
 */
public interface SM2PublicKey extends PublicKey, SM2Key {
	
    /**
     * Sets the point of the curve comprising the public key. The point
     * could be specified as an octet string as X||Y format.
     *
     * The plain text data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     * Input parameter data is copied into the internal representation.
     *
     * @param buffer the input buffer
     * @param offset     the offset into the input buffer at which the
     *                  point specification begins
     * @param length     the byte length of the point specification
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.ILLEGAL_VALUE</code> if the input parameter
     * data format is incorrect, or if the input parameter data is inconsistent with the key length.
     * </ul>
     */
    public void setW(byte[] buffer, short offset, short length)  throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;
    /**
     * Returns the point of the curve comprising the public key in plain text form.
     * The point is represented as an octet string asd X||Y format.
     *
     * The data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     *
     * @param buffer the output buffer
     * @param offset     the offset into the output buffer at which the
     *                  point specification data is to begin
     * @return the byte length of the point specification
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the point of the curve
     * comprising the public key has not been
     * successfully initialized since the
     * time the initialized state of the key was set to false.
     * </ul>
     * @see Key Key
     */
    public short getW(byte[] buffer, short offset)  throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException;

}

