package uicc.utilremoto;

import mmar.nativo.*;



public class ToolkitFrameworkUtil
{
// #if $ant:RESPONDE_BUSY == true
	public static void respondeBusy(byte restauraContador){
		InternalNativo.respondeBusy(restauraContador);	
	}
// #endif
	
// #if $ant:WIB == true
	public static void setAsPlugInWib (byte[] bufferName, short offset, short length){
		InternalNativo.setAsPlugInWib((byte[]) bufferName, (short)offset, (short)length);
	}
// #endif

// #if $ant:BLOCK_ALL_COMMANDS == true
	public static void setFlagToBlockAllCmds(short status){
		InternalNativo.setFlagToBlockAllCmds((short) status);
	}
// #endif
	
// #if $ant:SYSTEM_PROACTIVE_CMDS_BY_APP == true
	public static byte sendSetUpMenu(){
	
		return(InternalNativo.sendSetUpMenu());
	}
	
	public static byte sendSetUpEventList(){
	
		return(InternalNativo.sendSetUpEventList());
	}
	
	public static byte sendPollInterval(){
	
		return(InternalNativo.sendPollInterval());
	}
	
// #endif
	
// #if $ant:NETWORK_ATTACHMENT == true
	public static void sendEUICCNotification(byte mode, byte[] IMEIvalue, byte IMEIlength, byte incSeqNumber, short interval){
		InternalNativo.sendEUICCNotification(mode,IMEIvalue, IMEIlength, incSeqNumber, interval);
	}
	
	public static byte getSetProtocolPriority(byte mode, byte protocol)
	{
		return(InternalNativo.getSetProtocolPriority(mode, protocol));
	}
	
	public static byte getSetConfirmationFirstNotif(byte mode, byte value)
	{
		return(InternalNativo.getSetConfirmationFirstNotif(mode, value));
	}
	
	public static byte getSetConfigParam(byte mode, byte config_param_byte, byte value, byte field)
	{
		return(InternalNativo.getSetConfigParam(mode, config_param_byte, value, field));
	}
    
    public static short enableProfile_API(byte profile)
    {
        return(InternalNativo.enableProfile_API(profile));
    }
    
    public static byte getProfileByMode_API(byte mode, javacard.framework.AID aid)
    {
        return(InternalNativo.getProfileByMode_API(mode, aid));
    }
// #endif
	
// #if $ant:IPAE_POLLING_APPLET == true    
	public static short IPAe(byte type, byte[] inArray, short inOffset, short inLength)
    {
        return InternalNativo.IPAe(type, inArray, inOffset, inLength);
    }
// #endif    
}

