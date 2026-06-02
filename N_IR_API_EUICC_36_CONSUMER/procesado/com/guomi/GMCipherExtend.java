package com.guomi;


public  class  GMCipherExtend{


    public static final byte PARAM_FP_256 = (byte) 0x1;

    public GMCipherExtend() {

    }

    public static short getZa(byte[] IDBuffer, short IDOffset, short IDLength, byte[] PubKeyBuffer, short PubKeyOffset, byte[] destBuffer, short destOffset, byte type) {
        //todo
        return 0;
    }

    public static short getZa(byte[] IDBuffer, short IDOffset, short IDLength, SM2PublicKey PubKey, byte[] destBuffer, short destOffset, byte type) {
        //todo
        return 0;
    }

    public static short generateSM2Pubkey(SM2PublicKey public_key, SM2PrivateKey private_key) {
        //todo
        return 0;
    }

    public static short generateSM2Pubkey(byte[] pubKey, short offset, SM2PrivateKey private_key) {
        //todo
        return 0;
    } 
   
}

