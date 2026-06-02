/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package org.globalplatform.contactless;

import javacard.framework.Shareable;

/**
 *
 * @author Roberto.Castillo
 */
public interface CLAppletActivationPolicy extends Shareable{
    //  The Application cannot be activated because its business policy conflicts with some Applications that are already activated.
    public static final short REASON_BUSINESS_POLICY_CONFLICT =(short)0x0001 ;
    // A successful user verification (ex: PIN validation) is required prior to the Application being activated.
    public static final short REASON_USER_NOT_VERIFIED =(short)0x0002;


     //        Checks whether the Application exposing this interface accepts an activation request for itself or, if the Application implementing this interface is a CREL Application, for a referencing Application.
     boolean acceptActivation() ;
     //Retrieves the reason code describing the conflict and the list of currently activated Applications that would conflict with the Application implementing this interface if it was activated.
     short getNextApplicationConflictInfo(byte[] out, short outOffset) ;













}
