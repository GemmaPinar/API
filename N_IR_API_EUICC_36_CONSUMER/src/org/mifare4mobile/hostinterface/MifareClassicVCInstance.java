/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package org.mifare4mobile.hostinterface;

import javacard.framework.*;
import mmar.nativojc.*;

/**
 *
 * @author javier.priego.sec
 */
public class MifareClassicVCInstance extends VirtualCardManagementInstance implements MifareClassicVC  {
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
    private byte[] numBloques;
    private byte[] datosVC;
    
    MifareClassicVCInstance(short VCx, byte[] outBuffer, short offsetOutBuff, byte[] comando, short offsetComando){        

        ATQA = new byte[2];
        datosVC = new byte[9];
        numBloques = new byte[1];
        short offsetVCUIDOption = 1;
        short res;

        InternalNativoJavaCard.MiFareObtenerDatosComando(comando, offsetComando, datosVC);

        if((datosVC[offsetVCUIDOption]==Constants.CREATE_VC_VCUID_OPTION_NEW_VCUID)
                ||(datosVC[offsetVCUIDOption]==Constants.CREATE_VC_VCUID_OPTION_FNUID)){
            UID = new byte[4];
        }else if(datosVC[offsetVCUIDOption]==3){
            UID = new byte[7];
        }else if(datosVC[offsetVCUIDOption]==4){
            //UID = JCSystem.makeTransientByteArray((short)4, JCSystem.MEMORY_TYPE_TRANSIENT_RESET);
            UID = new byte[4];
        }else{
            MifareException.throwIt(MifareException.VCUID_ERROR);
        }

        //InternalNativoJavaCard.MiFareObtenerDatosComando(comando, offsetComando, datosVC);
        res = InternalNativoJavaCard.MiFareClassicCreateInstance(VCx, datosVC, UID);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
        
        VCX = VCx;
        formatoUID = datosVC[1];
        Util.arrayCopy(datosVC, (short)6, ATQA, (short)0, (short)2);
        SAK = datosVC[8];
        outBuffer[offsetOutBuff] = (byte)UID.length;
        Util.arrayCopy(UID, (short)0, outBuffer, (short)(offsetOutBuff+1), (short)UID.length);
        
    }

    /**
   * Restores the given sectors to its default values set when the VC has been created.
   *
   * <p>Notes:<ul>
   * <li><em>The default value of a data block is '00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00'.</em>
   * <li><em>The default values of the sector trailer (Access Condition and CRYPTO1 keys) are the values set when the VC
   * has been created, e.g. with {@link M4MSystem#createVC createVC} command, specified in <a href="#doc">[VC Creation]</a>.</em>
   * <li><em>Upon successful execution of this method on sector 0, the manufacturers block, i.e block 0 of sector 0, is not modified,
   * while all other blocks are restored to their default values.</em>
   * <li><em>The update of blocks during this reset process is not atomic. Meaning that if the reset operation is interrupted,
   * e.g. because of a power loss or reset of the chip, then some blocks may have been updated, but not all.</em>
   * </ul>
   *
   * @param baSectorList List of concatenated sectors numbers, specifying targeted sectors to be restored to their default values.
   *                     Each sector number is coded on one byte.
   * @param sSectorOffset Start offset in <code>baSectorList</code>.
   * @param bNumberOfSectors Number of sectors to reset (i.e. the length of the sector list).
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing <code>baSectorList</code>, would cause access outside array bounds or
   *             the <code>sSectorOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baSectorList</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if at least one sector number listed in <code>baSectorList</code> is greater
   *                                                than the maximum sector number of the given VC.
   *
   */
    @Override
    public void resetSector (byte[] baSectorList, short sSectorOffset, byte bNumberOfSectors)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        short res;

        res = InternalNativoJavaCard.MiFareClassicResetSector(VCX, baSectorList, sSectorOffset, bNumberOfSectors);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
    }


  /**
   * Reads the content, of multiple non consecutive blocks, of a single sector in a MIFARE Classic VC
   *
   * <p>Notes:<ul>
   * <li><em>In the case that a sector trailer is queried, 16 bytes are returned, but byte 0 to 5 and byte 10 to 15, where CRYPTO1
   * keys are stored, are zeroed.</em>
   * <li><em>The targeted sector number must be in the range of valid sector numbers as specified in <a href="#doc">[MFC Host]</a> .</em>
   * <li><em>The access conditions defined in the sector trailer are ignored by this method.</em>
   * <li><em>The MIFARE Classic Access Condition Matrix is ignored by this method.</em>
   * <li><em>The combination of sectorNumber and blockBitmap allows reading multiple non consecutive blocks.</em>
   * <li><em>This method is protected by a password derived from the CRYPTO1 key (i.e. Key A and B of the targeted sector)
   * as defined in <a href="#doc">[AN02105]</a>.</em>
   * </ul>
   *
   *
   * @param bSectorNumber Targeted sector. This number must be in the range of valid sector numbers as specified in
   * 										<a href="#doc">[MFC Host]</a>.
   * @param sBlockBitmap Block Bitmap parameter that encodes the sequence of blocks addressed by the command.
   *                     '0001' represents the first block (block 0) and '0080' represents block 7.
   *                     The format of the input is specified in <a href="#doc">[MFC Host]</a>.
   * @param baPassword Byte array containing the CRYPTO1 password as defined in <a href="#doc">[AN02105]</a> (LSB first).
   * 				   The Length of the CRYPTO1 password is 8 bytes.
   * @param sPasswordOffset Start offset of the CRYPTO1 password in <code>baPassword</code>.
   * @param baBlockData Byte array containing the read blocks. The byte array length in bytes is 16*the number of read blocks.
   * 					Byte ordering is LSB first.
   * @param sBlockDataOffset Start offset of the read block array, in <code>baBlockData</code>.
   *
   * @return The number of read blocks.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the <code>baBlockData</code> or the password, would cause access outside array bounds or
   *             <code>sPasswordOffset</code> or <code>sBlockDataOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baPassword</code> or <code>baBlockData</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY}, {@link Constants#VC_STATE_DEAD DEAD} or {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> if:
   *                                                             <ul><li>	<code>bSectorNumber</code> exceeds the maximum number of sectors of the given VC.</li>
   *                                                                <li>Or a block indicated by the block <code>sBlockBitmap</code> exceeds the range of the given sector.
   *                                                                    (e.g. <code>sBlockBitmap</code> is greater than '000F' for a sector made of four blocks).</li>
   *                                                                <li>Or blockBitmap equals ‘0000’
   *                                                                <li>Or blockBitmap length is different from 2
   *                                                                    </ul>
   *               <li><code>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED}</code> - if the given password is invalid.
   *
   *
   *
   */
    @Override
    public byte readSector (byte bSectorNumber, short sBlockBitmap, byte[] baPassword, short sPasswordOffset, byte[] baBlockData, short sBlockDataOffset)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        short res;

        res = InternalNativoJavaCard.MiFareClassicReadSector(VCX, bSectorNumber, sBlockBitmap, baPassword, sPasswordOffset, baBlockData, sBlockDataOffset, numBloques);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
        return(numBloques[0]);
    }


  /**
   * Writes the content, of multiple non consecutive blocks, of a single sector, in a MIFARE Classic VC.
   * This includes the sector trailer.
   *
   * <p>Notes:<ul>
   * <li><em>The access conditions defined in the sector trailer are ignored by this method.</em>
   * <li><em>The MIFARE Classic Access Condition Matrix is ignored by this method.</em>
   * <li><em>The update of blocks is not atomic. Meaning that if the Write Data command is interrupted, e.g. because of a power loss or
   * reset of the chip, then some blocks may have been updated but not all.</em>
   * <li><em>The combination of sectorNumber and blockBitmap allows updating multiple non consecutive blocks.</em>
   * <li><em>The method is protected by a password derived from the CRYPTO1 key (i.e. Key A and B of the targeted sector)
   * as defined in <a href="#doc">[AN02105]</a>.</em>
   * <li><em>The manufacturers block, block 0 of sector 0, cannot be modified.</em>
   * </ul>
   *
   * @param bSectorNumber Targeted sector. This number must be in the range of valid sector numbers as specified in
   * 										<a href="#doc">[MFC Host]</a>.
   * @param sBlockBitmap Block Bitmap parameter that encodes the sequence of blocks addressed by the command.
   *                     '0001' represents the first block (block 0) and '0080' represents block 7.
   *                     The format of the input is specified in <a href="#doc">[MFC Host]</a>.
   * @param baPassword Byte array containing the CRYPTO1 password as defined in <a href="#doc">[AN02105]</a> (LSB first). The Length of the CRYPTO1 password is 8 bytes.
   * @param sPasswordOffset Start offset of the CRYPTO1 password in <code>baPassword</code>.
   * @param baBlockData Byte array containing the new 16-byte block values. The coding of this byte array is identical to the
   *                    coding of a MIFARE Classic Sector (LSB first).
   * @param sBlockDataOffset Start offset of the new block value in <code>baBlockData</code>.
   * @param sBlockDataLength Length of the data in <code>baBlockData</code>.
   *
   * @throws <code>ArrayIndexOutOfBoundsException</code>
   *             if accessing the <code>baBlockData</code> or the password, would cause access outside array bounds or if
   *             <code>sPasswordOffset</code> or <code>sBlockDataOffset</code> is negative.
   * @throws <code>NullPointerException</code>
   *             if <code>baPassword</code> or <code>baBlockData</code> is <code>null</code>.
   * @throws <code>MifareException</code>
   *             with the following reason code:<ul>
   *               <li><code>{@link MifareException#CONTACTLESS_SESSION CONTACTLESS_SESSION}</code> - if a Contactless session is ongoing .
   *               <li><code>{@link MifareException#VCX_INVALID VCX_INVALID}</code> - if the state of the VC that is represented by this
   *                                                                      VC management object is {@link Constants#VC_STATE_EMPTY EMPTY},
   *                                                                      {@link Constants#VC_STATE_DEAD DEAD} or
   *                                                                      {@link Constants#VC_STATE_UNASSOCIATED UNASSOCIATED}.
   *               <li><code>{@link MifareException#VCX_SWAPPED_OUT VCX_SWAPPED_OUT}</code> - if the VC that is represented by this
   *                                                                          VC management object is swapped out.
   *               <li><code>{@link MifareException#PARAM_ERROR PARAM_ERROR}</code> - if:
   *                                                <ul><li><code>bSectorNumber</code> exceeds the maximum number of sectors of the given VC.</li>
   *                                                    <li>Or a block indicated in <code>sBlockBitmap</code> exceeds the range of
   *                                                        the given sector. For example, <code>sBlockBitmap</code> is greater than '000F'
   *                                                        for a sector made of four blocks. </li>
   *                                                    <li>Or Block 0 of sector 0 was given
   *                                                    <li>Or the number of blocks in
   *                                                        <code>baBlockData</code> does not match the number of blocks referenced in
   *                                                        <code>sBlockBitmap</code>.</li>
   *                                                    <li>Or blockBitmap equals ‘0000’
   *                                                    <li>Or blockBitmap length is different from 2
   *                                                        </ul>
   *               <li><code>{@link MifareException#NOT_AUTHORIZED NOT_AUTHORIZED}</code> - if the given password is invalid.
   *
   *
   */
    @Override
    public void writeSector (byte bSectorNumber, short sBlockBitmap, byte[] baPassword, short sPasswordOffset, byte[] baBlockData,
    		short sBlockDataOffset, short sBlockDataLength)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException{
        short res;

        res = InternalNativoJavaCard.MiFareClassicWriteSector(VCX, bSectorNumber, sBlockBitmap, baPassword, sPasswordOffset, baBlockData, sBlockDataOffset, sBlockDataLength);
        if(res!=(short)(Constants.STATUS_SW_OK & 0x00FF)){
            chequeaResultado(res);
        }
    }

    /*****************************************************************************************************************/
    /* Metodo           : chequeaResultado.                                                                          */
    /* Descripcion      :                                                                                            */
    /* Parametros       :                                                                                            */
    /*  resul           : codigo de excepcion                                                                        */
    /*****************************************************************************************************************/
    private static void chequeaResultado(short resul){

        switch(resul){

            case ((short)0xC000):
                throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

            case ((short)0x9900):
                throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

            default:
                MifareException.throwIt(resul);
        }
    }
}
