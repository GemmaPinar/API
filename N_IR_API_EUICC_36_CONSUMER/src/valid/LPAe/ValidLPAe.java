/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package valid.LPAe;

import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author Diego.Demiguel.sec
 */
public final class ValidLPAe {
	public static final short ES10_RAW_T0(byte[] input, short bInputOffset, short bInputLength, byte[]output, short bOutputOffset, byte[] SW) throws NullPointerException, ArrayIndexOutOfBoundsException  {
		return(InternalNativoJavaCard.ES10_RAW_T0(input, bInputOffset, bInputLength, output, bOutputOffset, (short)output.length, SW));		
	}
}
