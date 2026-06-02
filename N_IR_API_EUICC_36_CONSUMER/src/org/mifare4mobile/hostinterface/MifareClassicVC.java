package org.mifare4mobile.hostinterface;

import javacard.framework.*;


/**
 * This interface exposes methods for the management of a MIFARE Classic VC sector. <p>
 * These functionalities are exposed by a MIFARE Implementation host interface, and used to manage the contents of a
 * MIFARE Classic Virtual Card, by a JavaCard Application.
 * <p>
 * Prior to using this interface, a JavaCard Application shall invoke one
 * of these methods: {@link M4MSystem#createVC createVC} or
 * {@link M4MSystem#associateVC associateVC} to get a handle in order to use these methods.
 * <p>
 * Existing applications making use of the MIFARE Classic JavaCard interface (JavaCard v2.2.2: javacardx.external.MemoryAccess interface),
 * e.g. MIFARE4Mobile v1.0 application, will operate on VCx entry number 0.
 * <p>
 * The MIFARE Classic VC supports the following functionalities:<ul>
 * <li><b>MIFARE Classic Sector Reset.</b> To reset a list of MIFARE Classic Sectors.</li>
 * <li><b>MIFARE Classic Sector Read.</b> To read blocks of a MIFARE Classic Sector.</li>
 * <li><b>MIFARE Classic Sector Writing.</b> To write to the blocks of a MIFARE Classic Sector.</li>
 * </ul>
 *
 * <p>
 * MIFARE Classic Sector ranges: <ul>
 * <li>For a MIFARE Classic VC size 1kByte, the sector number range is from 0 to 15.</li>
 * <li>For a MIFARE Classic VC size 4kByte, the sector number range is from 0 to 39.</li>
 * </ul>
 *
 * <p>
 * <b>General rule:</b> <ul>
 * <li>If an exception is thrown, the method execution is stopped.</li>
 * <li>For the priority between the reasons of the thrown MIFARE exceptions, refer to the <a href="#doc">[MFC Host]</a> document. </li>
 * <li>All parameters will be encoded with big endian convention, except parameters that exist on the contactless interface. In the
 *     latter case LSB coding will be used. Those cases will be indicated.</li>
 * </ul>
 * <a name="doc"></a>
 * <b>Set of documents referenced in this API:</b> <ul>
 * <li><b>[MFC Host]</b> - MIFARE Classic Host Interface</li>
 * <li><b>[VC Creation]</b> - MIFARE Virtual Card Creation</li>
 * <li><b>[VC Management]</b> - MIFARE Virtual Card Management host interface</li>
 * <li><b>[AN02105]</b> - Secure Access to MIFARE Memory on Dual interface Smart Card ICs</li>
 * </ul>
 *
 * @see MifareException
 * @author MIFARE4Mobile industry group
 */
public interface MifareClassicVC extends VirtualCardManagement
{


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
    public void resetSector (byte[] baSectorList, short sSectorOffset, byte bNumberOfSectors)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException  ;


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
    public byte readSector (byte bSectorNumber, short sBlockBitmap, byte[] baPassword, short sPasswordOffset, byte[] baBlockData, short sBlockDataOffset)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException  ;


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
    public void writeSector (byte bSectorNumber, short sBlockBitmap, byte[] baPassword, short sPasswordOffset, byte[] baBlockData,
    		short sBlockDataOffset, short sBlockDataLength)throws ArrayIndexOutOfBoundsException, MifareException, NullPointerException  ;

}
