package com.guomi;

import javacard.security.CryptoException;
/**
 * The <CODE>SM2Key</CODE> interface is the base interface for the SM2 algorithm's private
 * and public key implementations. An SM2 private key implementation must also
 * implement the <CODE>SM2PrivateKey</CODE> interface methods. An SM2 public key
 * implementation must also implement the <CODE>SM2PublicKey</CODE> interface methods.
 *
 */
public interface SM2Key {
    /**
     * Returns the first coefficient of the curve of the key.
     *
     * For keys of type <CODE>TYPE_SM2_FP_PRIVATE</CODE> or <CODE>TYPE_SM2_FP_PUBLIC</CODE>,
     * this is the value of A as an integer modulo the field specification
     * parameter p, that is, an integer in the range <CODE>0</CODE> to p-1.
     *
     * The plain text data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     *
     * @param buffer the output buffer
     * @param offset the offset into the output buffer at which the
     * coefficient value is to begin
     * @return the byte length of the coefficient
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the coefficient of the curve
     * of the key has not been
     * successfully initialized since the
     * time the initialized state of the key was set to false.
     * </ul>
     * @see Key 
     */
    public short getA(byte[] buffer, short offset) throws CryptoException;
    /**
     * Returns the second coefficient of the curve of the key.
     *
     * For keys of type <CODE>TYPE_SM2_FP_PRIVATE</CODE> or <CODE>TYPE_SM2_FP_PUBLIC</CODE>,
     * this is the value of B as an integer modulo the field specification
     * parameter p, that is, an integer in the range 0 to p-1.
     *
     * The plain text data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     *
     * @param buffer the output buffer
     * @param offset the offset into the output buffer at which the
     * coefficient value is to begin
     * @return the byte length of the coefficient
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the second coefficient of the curve
     * of the key has not been
     * successfully initialized since the
     * time the initialized state of the key was set to false.
     * </ul>
     * @see Key 
     */
    public short getB(byte[] buffer, short offset) throws CryptoException;
    /**
     * Returns the fixed point of the curve.
     * The point is represented as an octet string as X||Y format.
     *
     * The plain text data format is big-endian and right-aligned
     * (the least significant bit is the least significant bit of last byte).
     *
     * @param buffer the output buffer
     * @param offset the offset into the output buffer at which the
     * point specification data is to begin
     * @return the byte length of the point specification
     * @exception CryptoException with the following reason code:<ul>
     * <li><code>CryptoException.UNINITIALIZED_KEY</code> if the fixed point of
     * the curve of the key has not been
     * successfully initialized since the
     * time the initialized state of the key was set to false.
     * </ul>
     * @see Key Key
     */
    public short getG(byte[] buffer, short offset) throws CryptoException;
}


