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
public class ISDP extends ISDx{

	private byte[] ProfileMetaData = null;
	
	private byte[] Nickname = null;
        
        private byte CINumber = 0x00; 
	
	public ISDP() {
		super(isdp);
	}
	
}

