package javacardx.external;

import  mmar.nativojc.*;

class MemoryAccessMiFare implements MemoryAccess {

    private short instancia = (short)0xFFFF;
    private short numBloques = 0;
    private byte[] UID;
    private byte[] datos;
    private byte[] ATQA;
    private byte SAK;

    //Constructor
    MemoryAccessMiFare(short memorySize){

        UID = new byte[7];
        datos = new byte[7];
        datos[6] = 0x07;
        ATQA = new byte[2];

        if(memorySize == (short)1024){
            instancia = InternalNativoJavaCard.checkAvailableInstance((byte)0x08);
            if (instancia<0){
                ExternalException.throwIt(ExternalException.INTERNAL_ERROR);
            }
            ATQA[0] = 0x44;
            ATQA[1] = 0x00;
            SAK = 0x08;
            datos[1] = 0x01;
            InternalNativoJavaCard.MiFareClassicCreateInstance(instancia, datos, UID);
            //instancia = InternalNativoJavaCard.MiFareClassicCreateInstance((byte)0x08, 0, UID);
            
            numBloques = (short)64;
        }else if(memorySize == (short)4096){
            instancia = InternalNativoJavaCard.checkAvailableInstance((byte)0x18);
            if (instancia<0){
                ExternalException.throwIt(ExternalException.INTERNAL_ERROR);
            }
            ATQA[0] = 0x42;
            ATQA[1] = 0x00;
            SAK = 0x18;
            datos[1] = 0x04;
            InternalNativoJavaCard.MiFareClassicCreateInstance(instancia, datos, UID);
            //instancia = InternalNativoJavaCard.MiFareClassicCreateInstance((byte)0x18, 0, UID);
            numBloques = (short)256;
        }

    }

    /**
     * This method is used to write data into non-directly addressable memory
     * after providing the correct key(password) to authenticate.
     * <p>
     * If the authentication fails or writes are disallowed at the specified
     * memory subsystem location(s), this method returns <code>false<code>.  
     * 
     * @param src
     *            the source data byte array
     * @param src_off
     *            the byte offset into the <CODE>src</CODE> array where data
     *            begins
     * @param src_blen
     *            the byte length of the data to be written
     * @param auth_key
     *            the byte array containing the key(password)
     * @param auth_key_off
     *            the byte offset into the <CODE>auth_key</CODE> array where
     *            the key data begins
     * @param auth_key_blen
     *            the length in bytes of the key in the <CODE>auth_key</CODE>
     *            array
     * @param other_sector
     *            the external memory subsystem sector number
     * @param other_block
     *            the external memory subsystem block number
     * @return <CODE>true</CODE> if the write was successful,
     *         <CODE>false</CODE> otherwise
     * @exception ExternalException
     *                with the following reason codes:
     *                <ul>
     *                <li><code>ExternalException.INVALID_PARAM</code> if any
     *                of the input parameters are invalid.
     *                <li><code>ExternalException.INTERNAL_ERROR</code> if an
     *                unrecoverable external memory access error occurred.
     *                </ul>
     */
    @Override
    public boolean writeData(byte[] src, short src_off, short src_blen, byte[] auth_key, short auth_key_off,
                            short auth_key_blen, short other_sector, short other_block) throws ExternalException{
        short res = 0;

        if((src_blen > 16) || (auth_key_blen != 8) || (other_sector != 0) || (other_block < 0) || (other_block >= numBloques)){

            ExternalException.throwIt(ExternalException.INVALID_PARAM);

        }

        // enableVC(byte bEnableVCOption, short VCx, byte[] UID, byte formatoUID, byte[] ATQA, byte SAK)


        //if(InternalNativoJavaCard.MiFareClassicSelectInstance(instancia,UID,(byte)0) != 0){
        if(InternalNativoJavaCard.enableVC((byte)0xF0, instancia, UID, (byte)0, ATQA, SAK) != 0xA5){
            ExternalException.throwIt(ExternalException.INVALID_PARAM);
        }

        res = InternalNativoJavaCard.MiFareWriteData(auth_key, auth_key_off, other_block, src, src_off, src_blen, instancia);
        if (res < 0){
            ExternalException.throwIt(ExternalException.INVALID_PARAM);
        }else if (res > 0){
                    //InternalNativoJavaCard.MiFareClassicDeselectInstance();
                    InternalNativoJavaCard.enableVC((byte)0x0F, instancia, UID, (byte)0, ATQA, SAK);
                    return false;
              }else{
                    //InternalNativoJavaCard.MiFareClassicDeselectInstance();
                    InternalNativoJavaCard.enableVC((byte)0x0F, instancia, UID, (byte)0, ATQA, SAK);
                    return true;
              }
        return false;
    }

    /**
     * This method is used to read data from non-directly addressable memory
     * after providing the correct key(password) to authenticate.
     * <p>
     * If the authentication fails or reads are disallowed at the specified
     * memory subsystem location(s), this method returns <code>0<code>.
     * 
     * @param dest
     *            the destination data byte array
     * @param dest_off
     *            the byte offset into the <CODE>dest array</CODE> where data
     *            should begin
     * @param auth_key
     *            the byte array containing the key(password)
     * @param auth_key_off
     *            the byte offset into the <CODE>auth_key</CODE> array where
     *            the key data begins
     * @param auth_key_blen
     *            the length in bytes of the key in the <CODE>auth_key</CODE>
     *            array
     * @param other_sector
     *            the other memory subsystem sector number
     * @param other_block
     *            the other memory subsystem block number
     * @param other_len
     *            the number of bytes of memory to be read
     * @return the length in bytes of the data returned in the <CODE>dest</CODE>
     *         array. 0 if none.
     * @exception ExternalException
     *                with the following reason codes:
     *                <ul>
     *                <li><code>ExternalException.INVALID_PARAM</code> if any
     *                of the input parameters are invalid.
     *                <li><code>ExternalException.INTERNAL_ERROR</code> if an
     *                unrecoverable external memory access error occurred.
     *                </ul>
     */
    @Override
    public short readData(byte[] dest, short dest_off, byte[] auth_key, short auth_key_off, short auth_key_blen,
            						short other_sector, short other_block, short other_len) throws ExternalException{

        short res = 0;

        if((other_len > 16) || (auth_key_blen != 8) || (other_sector != 0) || (other_block < 0) || (other_block >= numBloques)){

            ExternalException.throwIt(ExternalException.INVALID_PARAM);

        }

        //if(InternalNativoJavaCard.MiFareClassicSelectInstance(instancia,UID,(byte)0) != 0){
        if(InternalNativoJavaCard.enableVC((byte)0xF0, instancia, UID, (byte)0, ATQA, SAK) != 0xA5){
            ExternalException.throwIt(ExternalException.INVALID_PARAM);
        }
        res = InternalNativoJavaCard.MiFareReadData(auth_key, auth_key_off, other_block, dest, dest_off, other_len, instancia);
        if (res < 0){
            ExternalException.throwIt(ExternalException.INVALID_PARAM);
        }else if (res > 0) {
                    //InternalNativoJavaCard.MiFareClassicDeselectInstance();
                    InternalNativoJavaCard.enableVC((byte)0x0F, instancia, UID, (byte)0, ATQA, SAK);
                    return (short)0;
              }else{
                    //InternalNativoJavaCard.MiFareClassicDeselectInstance();
                    InternalNativoJavaCard.enableVC((byte)0x0F, instancia, UID, (byte)0, ATQA, SAK);
                    return (short)other_len;
              }
        return 0;
    }
	
	
	
}