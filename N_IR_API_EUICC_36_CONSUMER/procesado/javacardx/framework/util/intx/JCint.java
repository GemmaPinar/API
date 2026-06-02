package javacardx.framework.util.intx;

import javacard.framework.*;//.TransactionException;
//import javacard.framework.SystemException;
import mmar.nativojc.InternalNativoJavaCard;

/**
 * The <code>JCint</code> class contains common utility functions using ints.
 * Some of the methods may be implemented as native functions for performance
 * reasons. All the methods in <code>JCint</code> class are static methods.
 * <p>
 * The methods <code>makeTransientIntArray()</code> and and
 * <code>setInt()</code>, refer to the persistence of array objects. The term
 * <em>persistent</em> means that arrays and their values persist from one CAD
 * session to the next, indefinitely. The <code>makeTransientIntArray()</code>
 * method is used to create transient int arrays. Constants related to
 * transience control are available in the <code>JCSystem</code> class.
 * 
 * @see javacard.framework.JCSystem javacard.framework.JCSystem
 * @since 2.2.2
 */

public final class JCint {

    //This event code indicates that the content of a transient object
    //is cleaned to their values by default at the event card reset.
    private  static final byte  CLEAR_ON_RESET = (byte) 0x01;
    //This event code indicates that the content of a transient object
    //is cleaned to their values by default in applet deselect event or
    //in the cases of CLEAR_ON_RESET.
    //The transient object CLEAR_ON_DESELECT can be accessed only when
    //the applet that make the object is the current selected applet.
    //The JCRE will throw an SecurityException if a transient object
    //CLEAR_ON_DESELECT is acessed when the current selected applet is not
    //the applet that made the object.
    private  static final byte CLEAR_ON_DESELECT = (byte) 0x02;
    // This constant set the index into the exception table
    private static final byte  	NEGATIVE_ARRAY_SIZE = (byte)0x04;
    // This constant indicates the type
    private static final byte  T_INT = (byte)0x04;

    /**
     * Only the Java Card runtime environment can use constructor. No need to
     * construct this class anyway, since it is all static methods.
     */
    JCint() {
    }


    /**
     * Concatenates four bytes in a byte array to form a int value.
     *
     * @param bArray
     *            byte array
     * @param bOff
     *            offset within byte array containing first byte (the high order
     *            byte)
     * @return the int value the concatenated result
     * @throws NullPointerException
     *             if the <CODE>bArray</CODE> parameter is <CODE>null</CODE>
     * @throws ArrayIndexOutOfBoundsException
     *             if the <CODE>bOff</CODE> parameter is negative or if
     *             <CODE>bOff+4</CODE> is greater than the length of
     *             <CODE>bArray</CODE>
     */
    public static final int getInt(byte[] bArray, short bOff) throws    NullPointerException,
                                                                        ArrayIndexOutOfBoundsException {

        InternalNativoJavaCard.verificaArray(bArray, bOff, (short)4);

        return (int)(makeInt(bArray[bOff], bArray[(short) (bOff + 1)], bArray[(short) (bOff + 2)], bArray[(short) (bOff + 3)]));
    }


    /**
     * Concatenates the four parameter bytes to form an int value.
     * 
     * @param b1
     *            the first byte ( high order byte )
     * @param b2
     *            the second byte
     * @param b3
     *            the third byte
     * @param b4
     *            the fourth byte ( low order byte )
     * @return the int value the concatenated result
     */
    public static final int makeInt(byte b1, byte b2, byte b3, byte b4) {
        return (int)(((int)b1 << 24) + (((int)b2 << 16) & 0xFF0000) + (((int)b3 << 8) & 0xFF00) + ((int)b4 & 0xFF));
    }
    
    
    /**
     * Concatenates the two parameter short values to form an int value.
     * 
     * @param s1
     *            the first short value ( high order short value )
     * @param s2
     *            the second short value ( low order short value )
     * @return the int value the concatenated result
     */
    public static final int makeInt(short s1, short s2) {
        return (int)(((int)s1 << 16) + ((int)s2 & 0xFFFF));
    }


    /**
     * Creates a transient int array with the specified array length.
     *
     * @param length
     *            the length of the int array
     * @param event
     *            the <code>CLEAR_ON...</code> event which causes the array
     *            elements to be cleared
     * @throws NegativeArraySizeException
     *             if the <CODE>length</CODE> parameter is negative
     * @exception SystemException
     *                with the following reason codes:
     *                <ul>
     *                <li><code>SystemException.ILLEGAL_VALUE</code> if event
     *                is not a valid event code.
     *                <li><code>SystemException.NO_TRANSIENT_SPACE</code> if
     *                sufficient transient space is not available.
     *                <li><code>SystemException.ILLEGAL_TRANSIENT</code> if
     *                the current applet context is not the currently selected
     *                applet context and <code>CLEAR_ON_DESELECT</code> is
     *                specified.
     *                </ul>
     * @return the new transient int array
     * @see javacard.framework.JCSystem javacard.framework.JCSystem
     */
    public static int[] makeTransientIntArray(short length, byte event) throws  NegativeArraySizeException,
                                                                                SystemException{

        Object tArray = null;

        if(length < (short)0){
            throw (NegativeArraySizeException)InternalNativoJavaCard.getSystemException(NEGATIVE_ARRAY_SIZE);
      	}

        if ((event!=CLEAR_ON_RESET) && (event!=CLEAR_ON_DESELECT)){

            SystemException.throwIt(SystemException.ILLEGAL_VALUE);
        }

        if ((event==CLEAR_ON_DESELECT)){

            //It is not necessary to change the context of the JCRE because the applets table is native
            //neither i need the currentAppletContext variable, or restore the context

            //byte currentAppletContext = InternalNativo.getCurrentFrameContext();

            //Change the context of the JCRE
            //InternalNativo.switchContext(AppletTable.JCRE_CONTEXT);

            //if ((JCRE.currentAppIndex[0] != NUM_ENT_INST) &&
            //    (currentAppletContext != AppletTable.applets[JCRE.currentAppIndex[0]].context))
            if (InternalNativoJavaCard.getCurrentFrameContext() != InternalNativoJavaCard.getContextoAppletSelected()){

                SystemException.throwIt(SystemException.ILLEGAL_TRANSIENT);
            }

            //Restore the context of the caller applet
            //InternalNativo.switchContext(currentAppletContext);
        }

        tArray = InternalNativoJavaCard.makeTransientArray(length, event, T_INT);

        if (tArray == null){

            SystemException.throwIt(SystemException.NO_TRANSIENT_SPACE);
        }

        return((int[])tArray);
    }


    /**
     * Deposits the int value as four successive bytes at the specified offset
     * in the byte array.
     * 
     * @param bArray
     *            byte array
     * @param bOff
     *            offset within byte array to deposit the first byte (the high
     *            order byte)
     * @param iValue
     *            the short value to set into array.
     * @return <code>bOff+4</code>
     *         <p>
     *         Note:
     *         <ul>
     *         <li><em>If the byte array is persistent, this operation is performed atomically.
     * If the commit capacity is exceeded, no operation is performed and a </em><code>TransactionException</code><em>
     * exception is thrown.</em></li>
     *         </ul>
     * @exception TransactionException
     *                if the operation would cause the commit capacity to be
     *                exceeded
     * @see javacard.framework.JCSystem#getUnusedCommitCapacity()
     *      javacard.framework.JCSystem.getUnusedCommitCapacity()
     * @throws NullPointerException
     *             if the <CODE>bArray</CODE> parameter is <CODE>null</CODE>
     * @throws ArrayIndexOutOfBoundsException
     *             if the <CODE>bOff</CODE> parameter is negative or if
     *             <CODE>bOff+4</CODE> is greater than the length of
     *             <CODE>bArray</CODE>
     */
    public static final short setInt(byte[] bArray, short bOff, int iValue) throws  TransactionException,
                                                                                    NullPointerException,
                                                                                    ArrayIndexOutOfBoundsException{
        InternalNativoJavaCard.verificaArray(bArray, bOff, (short)4);

        bArray[bOff]=(byte)((iValue>>24)&0xFF);
        bArray[(short)(bOff+1)]=(byte)((iValue>>16)&0xFF);
        bArray[(short)(bOff+2)]=(byte)((iValue>>8)&0xFF);
        bArray[(short)(bOff+3)]=(byte)(iValue&0xFF);
        return (short)(bOff+4);
        
    }
}

