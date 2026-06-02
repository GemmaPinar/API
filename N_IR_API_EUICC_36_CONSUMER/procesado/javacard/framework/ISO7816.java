
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Este interface encapsula constantes relacionadas con ISO7816-3 e ISO7816-4.                         */
/*********************************************************************************************************************/
public interface ISO7816 {

    /*****************************************************************************************************************/
    /* Nmemonicos para SW1,SW2.                                                                                      */
    /*****************************************************************************************************************/

    //Response status : No Error = (short)0x9000
    public static final short SW_NO_ERROR = (short)0x9000;

    //Response status : Response bytes remaining = 0x6100
    public static final short SW_BYTES_REMAINING_00 = (short) 0x6100;

    //Response status : Wrong length = 0x6700
    public static final short SW_WRONG_LENGTH = (short) 0x6700;

    //Response status : Security condition not satisfied = 0x6982
    public static final short SW_SECURITY_STATUS_NOT_SATISFIED = (short) 0x6982;

    //Response status : File invalid = 0x6983
    public static final short SW_FILE_INVALID = (short) 0x6983;

    //Response status : Data invalid = 0x6984
    public static final short SW_DATA_INVALID = (short) 0x6984;

    //Response status : Conditions of use not satisfied = 0x6985
    public static final short SW_CONDITIONS_NOT_SATISFIED = (short) 0x6985;

    //Response status : Command not allowed (no current EF) = 0x6986
    public static final short SW_COMMAND_NOT_ALLOWED      = (short) 0x6986;

    //Response status : Applet selection failed = 0x6999;
    public static final short SW_APPLET_SELECT_FAILED     = (short) 0x6999;

    //Response status : Wrong data = 0x6A80
    public static final short SW_WRONG_DATA               = (short) 0x6A80;

    //Response status : Function not supported = 0x6A81
    public static final short SW_FUNC_NOT_SUPPORTED       = (short) 0x6A81;

    //Response status : File not found = 0x6A82
    public static final short SW_FILE_NOT_FOUND           = (short) 0x6A82;

    //Response status : Record not found = 0x6A83
    public static final short SW_RECORD_NOT_FOUND         = (short) 0x6A83;

    //Response status : Incorrect parameters (P1,P2) = 0x6A86
    public static final short SW_INCORRECT_P1P2           = (short) 0x6A86;

    //Response status : Incorrect parameters (P1,P2) = 0x6B00
    public static final short SW_WRONG_P1P2               = (short) 0x6B00;

    //Response status : Correct Expected Length (Le) = 0x6C00
    public static final short SW_CORRECT_LENGTH_00        = (short) 0x6C00;

    //Response status : INS value not supported = 0x6D00
    public static final short SW_INS_NOT_SUPPORTED        = (short) 0x6D00;

    //Response status : CLA value not supported = 0x6E00
    public static final short SW_CLA_NOT_SUPPORTED        = (short) 0x6E00;

    //Response status : No precise diagnosis = 0x6F00
    public static final short SW_UNKNOWN   = (short) 0x6F00;

    //Response status : Not enough memory space in the file  = 0x6A84
    public static final short SW_FILE_FULL = (short) 0x6A84;

    //Response status : Card does not support logical channels  = 0x6881
    public static final short SW_LOGICAL_CHANNEL_NOT_SUPPORTED = (short) 0x6881;

    //Response status : Card does not support secure messaging  = 0x6882
    public static final short SW_SECURE_MESSAGING_NOT_SUPPORTED = (short) 0x6882;

    //Response status : Warning, card state unchanged = 0x6200
    public static final short SW_WARNING_STATE_UNCHANGED = (short) 0x6200;


    /*****************************************************************************************************************/
    /* Offsets con informacion de cabecera de APDU                                                                   */
    /*****************************************************************************************************************/

    //APDU header offset : CLA = 0
    public static final byte  OFFSET_CLA   = (byte) 0x00;

    //APDU header offset : INS = 1
    public static final byte  OFFSET_INS   = (byte) 0x01;

    //APDU header offset : P1 = 2
    public static final byte  OFFSET_P1    = (byte) 0x02;

    //APDU header offset : P2 = 3
    public static final byte  OFFSET_P2    = (byte) 0x03;

    //APDU header offset : LC = 4
    public static final byte  OFFSET_LC    = (byte) 0x04;

    //APDU command data offset : CDATA = 5
    public static final byte  OFFSET_CDATA = (byte) 0x05;


    /*****************************************************************************************************************/
    /* Comandos                                                                                                      */
    /*****************************************************************************************************************/

    //APDU command CLA : ISO 7816 = 0x00
    public static final byte  CLA_ISO7816  = (byte) 0x00;

    //APDU command INS : SELECT = 0xA4
    public static final byte  INS_SELECT   = (byte) 0xA4;

    //APDU command INS : EXTERNAL AUTHENTICATE = 0x82
    public static final byte  INS_EXTERNAL_AUTHENTICATE = (byte) 0x82;

		/********************************************************************************************************************/
		/*	Contantes version 2.2.2																																													*/
		/********************************************************************************************************************/
		
		public final static short SW_LAST_COMMAND_EXPECTED = 0x6883;
		
		public final static short SW_COMMAND_CHAINING_NOT_SUPPORTED = 0x6884;
		
		public final static byte OFFSET_EXT_CDATA = 7;
}

