package com.guomi;


public  class GMSM2KeyExchange {

	
    public static final byte SEND_MODE = (byte) 1;

    public static final byte RECIVE_MODE = (byte) 0;

    public static final byte KEY_LEN_8 = (byte) 8;

    public static final byte KEY_LEN_16 = (byte) 0x10;
    
    public static final byte PARAM_THIS_ID = (byte) 1;   

    public static final byte PARAM_OTHER_ID = (byte) 2; 

    public static final byte PARAM_THIS_FIX_PUBLICKEY = (byte) 3; 

    public static final byte PARAM_THIS_FIX_PRIVATEKEY = (byte) 4; 

    public static final byte PARAM_THIS_TEMP_PUBLICKEY_X = (byte) 7;   
    
    public static final byte PARAM_THIS_TEMP_PRIVATEKEY = (byte) 5; 
    
    public static final byte PARAM_OTHER_FIX_PUBLICKEY  = (byte) 6;  
    
    public static final byte PARAM_OTHER_TEMP_PUBLICKEY = (byte) 8; 
    /**
     *  Constructor
     */
    protected GMSM2KeyExchange() {
    }

  
    public static  GMSM2KeyExchange getInstance() {
        return null;
        
    }

    public  void resetParam() 
    {
        
    }
    
    public  boolean isInitialized()
    {
        return false;
    }
    
    public  void setParam(byte[] bDataBuf, short sDataOffset, short sDataLen, byte bKind) 
    {

    }
    
    public  short getParam(byte[] bDataBuf, short sDataOffset, byte bKind) 
    {
        return (short)0;
    }  
    
    
    public void SM2KeyExchange(byte[] bDesBuf, short sDesOffset, byte bKeyLen, byte bMod)
    {
    	
    }
    
    
}

