/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package valid.DSTimer;

import mmar.nativojc.*;

/**
 *
 * @author Valid
 */
public final class ValidDSTimer {
	
	byte index;

	ValidDSTimer(byte timerIndex) {
		index = timerIndex;
	}

	/**
	 * Gets a new reference to the ValidDSTimer object
	 * 
	 * @return                                     reference to the ValidDSTimer object
	 * 
	 * @exception  NullPointerException            if H_DSTIMER_ARRAY (internal buffer) is null
	 * @exception  RuntimeException                if there are not free blocks to stored new timers in H_DSTIMER_ARRAY
	 */
	public static final ValidDSTimer getInstance() throws NullPointerException, RuntimeException {

		// Get the first free index in the H_DSTIMER_ARRAY and returns the new ValidDSTimer object
		return (new ValidDSTimer(InternalNativoJavaCard.getDSTimerIndex()));
	}

	/**
	 * Sets the start time, the remaining lock time(throttle time) and starts the Low Level timer if it is necessary  array with the remaining lock time (4 bytes)
	 * 
     * @param remainingTimeBuffer                  buffer containing the remaining lock time
	 * @param offset                               offset in the remainingTimeBuffer buffer
	 * 
	 * @exception  NullPointerException            if <code>remainingTimeBuffer</code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>offset</code> would cause access outside array bounds
	 */
	public void startTimer(byte[] remainingTimeBuffer, short offset) throws NullPointerException, ArrayIndexOutOfBoundsException {

		InternalNativoJavaCard.startTimer(index, remainingTimeBuffer, offset);
	}

	public void stopTimer() throws NullPointerException, ArrayIndexOutOfBoundsException {

		InternalNativoJavaCard.stopTimer(index);
	}

	/**
	 * Calculates the remaining lock time(throttle time) of the current block index (mode != 1) or the current time of the low level timer (mode = 1)
	 * 
     * @param remainingTimeBuffer                  buffer with the remaining lock time (4 bytes) updated in this method
	 * @param offset                               offset in the remainingTimeBuffer buffer
	 * @param mode                                 if mode == 1 the current time of the low level timer is returned; if mode != 1 the remaining lock time(throttle time) of the current block index is returned
	 * 
	 * @exception  NullPointerException            if <code>remainingTimeBuffer</code> is <code>null</code>
	 * @exception  ArrayIndexOutOfBoundsException  if <code>offset</code> would cause access outside array bounds
	 */
	public void getRemainingTime(byte[] remainingTimeBuffer, short offset, byte mode) throws NullPointerException, ArrayIndexOutOfBoundsException {

		InternalNativoJavaCard.getRemainingTime(index, remainingTimeBuffer, offset, mode);
	}
}
