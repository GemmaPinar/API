package org.globalplatform;

import mmar.nativojc.*;

class CVM_Class implements org.globalplatform.CVM{

        static final byte OK = 0x5A;

	public boolean isActive(){
		
		return (InternalNativoJavaCard.CVM_Aux((short) -1, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}
	
	public boolean isSubmitted(){
	
		return (InternalNativoJavaCard.CVM_Aux((short) -2, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}	
	
	public boolean isVerified(){
	
		return (InternalNativoJavaCard.CVM_Aux((short) -3, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);
	}
	
	public boolean isBlocked(){
	
		return (InternalNativoJavaCard.CVM_Aux((short) -4, null, (short) 0, (byte) 0, (byte) 0) == (byte) OK);

	}
	
	public byte getTriesRemaining(){
	
		return (InternalNativoJavaCard.CVM_Aux((short)-5, null, (short)0, (byte)0, (byte)0));
	}
		
	public boolean update(	byte[] baBuffer,
							short sOffset,
							byte bLength,
							byte bFormat){
	
		return (InternalNativoJavaCard.CVM_Aux((short)-6, baBuffer, sOffset, bLength, bFormat) == (byte) OK);
	}
							
	public boolean resetState(){
	
		return (InternalNativoJavaCard.CVM_Aux((short)-7, null, (short)0, (byte)0, (byte)0) == (byte) OK);
	}
	
	public boolean blockState(){
	
		return (InternalNativoJavaCard.CVM_Aux((short)-8, null, (short)0, (byte)0, (byte)0) == (byte) OK);
	}
	
	public boolean resetAndUnblockState(){
	
		return (InternalNativoJavaCard.CVM_Aux((short)-9, null, (short)0, (byte)0, (byte)0) == (byte) OK);
	}
	
	public boolean setTryLimit(byte bTryLimit){
	

		return (InternalNativoJavaCard.CVM_Aux((short)bTryLimit, null, (short)0, (byte)0, (byte)0) == (byte) OK);
		
	}
	
	public short verify(byte[] baBuffer,
						short sOffset,
						byte bLength,
						byte bFormat){
	
		if (InternalNativoJavaCard.CVM_Aux((short) -10, baBuffer, sOffset, bLength, bFormat) == (byte) OK) {
				return CVM.CVM_SUCCESS;
		} else {
				return CVM.CVM_FAILURE;
		}
	}
}