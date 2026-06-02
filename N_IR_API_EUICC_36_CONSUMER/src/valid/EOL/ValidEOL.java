/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package valid.EOL;

import javacard.framework.*;
import mmar.nativojc.*;

/**
 *
 * @author Valid JavaCardGroup
 */
public final class ValidEOL {

 ValidEOL() {
	}

	public static final void enable() throws SystemException {

		InternalNativoJavaCard.enableEOL();
	}

	public static final void disable() throws SystemException {

		InternalNativoJavaCard.disableEOL();
	}

	public static final int getUsagePercentage() throws SystemException {

		return InternalNativoJavaCard.getUsagePercentageEOL();
	}

	public static final int getThreshold() throws SystemException {

		return InternalNativoJavaCard.getThresholdEOL();
	}

	public static final void setThreshold(int newThreshold) throws SystemException {

		InternalNativoJavaCard.setThresholdEOL(newThreshold);
	}
	
	public static final int getMemoryUsageLimitValue() throws SystemException {
		
		return InternalNativoJavaCard.getMemoryUsageLimitValue();
	}
		
	public static final void setMemoryUsageLimitValue(int newMemoryUsageLimit) throws SystemException {
		
		InternalNativoJavaCard.setMemoryUsageLimitValue(newMemoryUsageLimit);
	}

}
