/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package org.mifare4mobile.hostinterface;

import mmar.nativojc.*;
import javacard.framework.*;

/**
 *
 * @author javier.priego.sec
 */
public class VirtualCardManagementInstance implements VirtualCardManagement{
    short VCX;
    byte[] UID;
    byte formatoUID;

    byte[] ATQA;
    byte SAK;

    @Override
    public void deleteVC(byte bDeleteVCOption) throws MifareException {
        short res;
        res = InternalNativoJavaCard.deleteVC(bDeleteVCOption, VCX);
        if(res != (short)(Constants.STATUS_SW_OK & 0x00FF)){
            MifareException.throwIt(res);
        }
    }

    @Override
    public void enableVC(byte bEnableVCOption) throws MifareException {
        short res;
        res = InternalNativoJavaCard.enableVC(bEnableVCOption, VCX, UID, formatoUID, ATQA, SAK);
        if(res != (short)(Constants.STATUS_SW_OK & 0x00FF)){
            MifareException.throwIt(res);
        }
    }

    @Override
    public short getVCInfo(byte bGetVCInfoOption, byte[] baVCInfo, short sVCInfoOffset) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
        short res;
        short longGetVCInfo;
        byte[] bufferComun = InternalNativoJavaCard.getJCREObjects((byte)0);

//        InternalNativoJavaCard.verificaArray(baVCInfo, sVCInfoOffset, (short)baVCInfo.length);
//        res = InternalNativoJavaCard.getVCInfo(bGetVCInfoOption, baVCInfo, sVCInfoOffset, VCX, VC_TYPE, VC_SIZE, VC_STATE, VC_SUBSTATE);
//        if((res == MifareException.CONTACTLESS_SESSION) || (res == MifareException.VCX_NOT_SUPPORTED)
//                || (res == MifareException.VCX_INVALID) || (res == MifareException.PARAM_ERROR)){
//            MifareException.throwIt(res);
//            return 0;
//        }
        res = InternalNativoJavaCard.MiFareGetVCInfo(bGetVCInfoOption, baVCInfo, sVCInfoOffset, VCX, UID, ATQA, SAK);
        if(res != (short)(Constants.STATUS_SW_OK & 0x00FF)){
            MifareException.throwIt(res);
        }
        longGetVCInfo = Util.makeShort(bufferComun[0], bufferComun[1]);
        return  longGetVCInfo;
    }

    @Override
    public short swapIn(byte bSwapInOption, byte[] baSwapImage, short sImgOffset, short sImgLength) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
        MifareException.throwIt(MifareException.SWAP_NOT_SUPPORTED);
        return 0;
    }

    @Override
    public short swapOut(byte bSwapOutOption, byte[] baSwapImage, short sImgOffset) throws ArrayIndexOutOfBoundsException, NullPointerException, MifareException {
        MifareException.throwIt(MifareException.SWAP_NOT_SUPPORTED);
        return 0;
    }

    @Override
    public void unassociateVC() throws MifareException {
        short res;
        res = InternalNativoJavaCard.unassociateVC(VCX);
        if(res != (short)(Constants.STATUS_SW_OK & 0x00FF)){
            MifareException.throwIt(res);
        }
    }

}
