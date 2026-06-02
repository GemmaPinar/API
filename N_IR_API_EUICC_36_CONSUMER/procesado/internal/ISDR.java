/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package internal;

/**
 *
 * @author globalPlatform.Group
 */
public class ISDR extends ISDx {
	
    private byte[] SM_DP_Address = null;

    private byte[] NotificationsList = null;

    public ISDR() {
            super(isdr);
    }

    @Override
    public void deselect(boolean appInstStillActive) {

    }

    @Override
    public boolean select(boolean appInstAlreadyActive) {
            return true;
    }
    
}

