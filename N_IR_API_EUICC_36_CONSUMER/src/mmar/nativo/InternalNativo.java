package mmar.nativo;

import javacard.framework.*;
// import uicc.access.*;
// import uicc.toolkit.*;
// import org.globalplatform.*;
// import uicc.hci.framework.HCIListener;
// import uicc.hci.framework.HCIService;




public final class InternalNativo{

		
		public static byte getTipoAplicacion(byte[] buffer, short boffset, short blength){
			
			return((byte)0);
		}
		
		
		public static byte setAccessRight(byte[] buffer, short boffset, short blength, byte[] buffer2, byte adm){
			
			return((byte)0);
		}
		
		
		public static void setDefaultPath(byte ta, byte[] fc){
			
			return;
		}
		
		
		public static short convertToBuffer(AID a, byte[] b){
			
			return((short)0);
		}
		
		
		public static short FVA_deleteFile(byte[] AID_AccessDomain, byte[] fileContext, short fid){
			
			return((short)0);
		}
		
		
		public static short FVA_createFile(byte[] AID_AccessDomain, byte[] fileContext, /*ViewHandler*/ Object viewHandler){
			
			return((short)0);
		}
		
		
		public static short FVA_resizeFile(byte[] AID_AccessDomain, byte[] fileContext, /*ViewHandler*/ Object viewHandler){
			
			return((short)0);
		}
		
		
		public static short FV_select1(byte[] AID_AccessDomain, byte[] fileContext, short fid, byte[] fcp, short fcpOffset, short fcpLength){
			
			return((short)0);
		}
		
		
		public static short FV_select2(byte[] AID_AccessDomain, byte[] fileContext, short fid){
			
			return((short)0);
		}
		
		
		public static short FV_select3(byte[] AID_AccessDomain, byte[] fileContext, byte fid){
			
			return((short)0);
		}
		
		
		public static short FV_status(byte[] AID_AccessDomain, byte[] fileContext, byte[] fcp, short fcpOffset, short fcpLength){
			
			return((short)0);
		}
		
		
		public static short FV_readBinary(byte[] AID_AccessDomain, byte[] fileContext, short fileOffset, byte resp[], short respOffset, short respLength){
			
			return((short)0);
		}
		
		
		public static short FV_updateBinary(byte[] AID_AccessDomain, byte[] fileContext, short fileOffset, byte data[],	short dataOffset, short dataLength){
			
			return((short)0);
		}
			
		
		public static short FV_readRecord(byte[] AID_AccessDomain, byte[] fileContext, short recNumber, byte mode, short recOffset, byte resp[], short respOffset, short respLength){
			
			return((short)0);
		}
		
		
		public static short FV_updateRecord(byte[] AID_AccessDomain, byte[] fileContext, short recNumber, byte mode, short recOffset, byte data[], short dataOffset, short dataLength){
			
			return((short)0);
		}
		
		
		public static short FV_searchRecord(byte[] AID_AccessDomain, byte[] fileContext, byte mode, short recordNum, short searchIndication, byte[] patt, short pattOffset, short pattLength, short[] response, short respOffset, short respLength){
			
			return((short)0);
		}
		

		public static short FV_increase(byte[] AID_AccessDomain, byte[] fileContext, byte[] incr, short incrOffset, short incrLength, byte[] resp, short respOffset){
			
			return((short)0);
		}
		
		
		public static short FV_deactivateFile(byte[] AID_AccessDomain, byte[] fileContext){
			
			return((short)0);
		}
		
		
		public static short FV_activateFile(byte[] AID_AccessDomain, byte[] fileContext){
			
			return((short)0);
		}


		public static short FS_select1(byte[] accessDomain, byte[] fileContext, short fid, byte[] fci, short fciOffset, short fciLength){
		
			return((short)0);
		}
		
		
		public static short FS_select2(byte[] accessDomain, byte[] fileContext, short fid){
		
			return((short)0);
		}
		
		
		public static short FS_status(byte[] accessDomain, byte[] fileContext, byte[] fci, short fciOffset, short fciLength){
		
			return((short)0);
		}
		
		
		public static short FS_readBinary(byte[] accessDomain, byte[] fileContext, short fileOffset, byte[] resp, short respOffset, short respLength){
		
			return((short)0);
		}
		
		
		public static short FS_updateBinary(byte[] accessDomain, byte[] fileContext, short fileOffset, byte[] data, short dataOffset, short dataLength){
		
			return((short)0);
		}
		
		
		public static short FS_readRecord(byte[] accessDomain, byte[] fileContext, short recNumber, byte mode, short recOffset, byte[] resp, short respOffset, short respLength){
		
			return((short)0);
		}
		
		
		public static short FS_updateRecord(byte[] accessDomain, byte[] fileContext, short recNumber, byte mode, short recOffset, byte[] data, short dataOffset, short dataLength){
		
			return((short)0);
		}
		
		
		public static short FS_seek(byte[] accessDomain, byte[] fileContext, byte mode, byte[] patt, short pattOffset, short pattLength){
		
			return((short)0);
		}
		
		
		public static short FS_increase(byte[] accessDomain, byte[] fileContext, byte[] incr, short incrOffset, byte[] resp, short respOffset){
		
		   	return((short)0);
		}
		
		
		public static short FS_invalidate(byte[] accessDomain, byte[] fileContext){
		
		   	return((short)0);
		}
		
		
		public static short FS_rehabilitate(byte[] accessDomain, byte[] fileContext){
		
		   	return((short)0);
		}
		
		
		public static short[] cambiaTipo(byte[] list){
			
			return(null);
		}
		
		
		public static Object obtenerEntradaRegistro(short idJCRE, byte offset){
			
			return((Object)null);
		}
		
		
		public static void almacenaEntradaRegistro(Object auxFile, short idJCRE, byte offset){
			
			return;
		}
		
		
		public static short check1(byte index){
			
			return((short)0);
		}
		
		
		public static short check2(byte[] mask, short offset, short length){
			
			return((short)0);
		}
		
		
		public static short check3(short index){
			
			return((short)0);
		}
		
		
		public static short getValue(short indexMSB, short indexLSB){
			
			return((short)0);
		}
		
		
		public static short meCopy(short startOffset, byte[] dstBuffer, short dstOffset, short dstLength){
			
			return((short)0);
		}
		

		public static short postAsBERTLV(byte statusType, byte tag){
		
			return((short)0);
		}
		
		
		public static short generateRP(byte statusType, byte bufferType){
		
			return((short)0);
		}
		
		
		public static short appendArray(short idHandler, byte[] buffer, short offset, short length){
		
			return((short)0);
		}
		
		
		public static short appendTLV1(short idHandler, byte tag, byte value1, byte value2, byte value3){
		
			return((short)0);
		}
		
		
		public static short appendTLV2(short idHandler, byte tag, byte value1, byte[] value2, short OffsetValue2, short LengthValue2){
		
			return((short)0);
		}
		
		
		public static short appendTLV3(short idHandler, byte tag, byte value){
		
			return((short)0);
		}
		
		
		public static short appendTLV4(short idHandler, byte tag, byte value1, byte value2){
		
			return((short)0);
		}
		
		
		public static short appendTLV5(short idHandler, byte tag, byte[] value, short Offset, short Length){
		
			return((short)0);
		}
		
				
		public static short appendTLV6(short idHandler, byte tag, short value){
			
			return((short)0);
		}
		
		
		public static short appendTLV7(short idHandler, byte tag, byte value1, short value2){
			
			return((short)0);
		}
		
		
		public static short appendTLV8(short idHandler, byte tag, short value1, short value2) /*throws ToolkitException*/{
		
			return((short)0);
		}
		
		
		public static short appendTLV9(short idHandler, byte tag, byte[] value1, short value1Offset, short value1Length, byte[] value2,  short value2Offset, short value2Length){
			
			return((short)0);
		}
		
		
		public static short clear(short idHandler){
			
			return((short)0);
		}
		
		
		public static short copy(short idHandler, byte[] dstBuffer, short dstOffset, short dstLength){
		
			return((short)0);
		}
		
		
		public static short copyValue(short idHandler, short valueOffset, byte[] dstBuffer, short dstOffset, short dstLength){
		
			return((short)0);
		}
		
		
		public static short compareValue(short idHandler,short  valueOffset,byte[] compareBuffer,short compareOffset, short compareLength){
		
			return((short)0);
		}
		
		
		public static short findAndCompareValue1(short idHandler, byte tag, byte[] compareBuffer, short compareOffset){
		
			return((short)0);
		}
		
		
		public static short findAndCompareValue2(short idHandler, byte tag, byte occurence, short valueOffset, byte[] compareBuffer, short compareOffset, short compareLength){
		
			return((short)0);
		}
		
		
		public static short findAndCopyValue2(short idHandler, byte tag, byte occurence, short valueOffset, byte[] dstBuffer, short dstOffset, short dstLength){
		
			return((short)0);
		}
		
		
		public static short findAndCopyValue1(short idHandler, byte tag, byte[] dstBuffer, short dstOffset){
		
			return((short)0);
		}
		
		
		public static short findTLV(short idHandler, byte tag, byte occurence){
		
			return((short)0);
		}
		
		
		public static short getLength(short idHandler){
		
			return((short)0);
		}
		
		
		public static short getValueByte(short idHandler, short valueOffset){
		
			return((short)0);
		}
		
		
		public static short getValueShort(short idHandler, short valueOffset, byte checkExceptions){
		
			return((short)0);
		}
		
		
		public static short getValueLength(short idHandler){
		
			return((short)0);
		}
		
		
		public static short registerOK(){
		
			return((short)0);
		}
		
		
		public static short getItemIdentifier(short idHandler){
		
			return((short)0);
		}


		public static short init(byte type, byte qualifier, byte dstDevice){
		
			return((short)0);
		}
		
		
		public static short initDisplayText(byte qualifier, byte dcs, byte[] buffer, short offset, short length){
		
			return((short)0);
		}
		
		
		public static short initGetInKey(byte qualifier, byte dcs, byte[] buffer, short offset, short length){
		
			return((short)0);
		}
		
		
		public static short initGetInput(byte qualifier, byte dcs, byte[] buffer, short offset, short length,
		      	                        short minRespLength, short maxRespLength){
		
			return((short)0);
		}
		
		
		public static short copyAdditionalInformation(byte[] dstBuffer, short dstOffset, short dstLength){
		
			return((short)0);
		}
		
		
		public static short copyTextString(byte[] dstBuffer, short dstOffset){
		
			return((short)0);
		}
		
		
		public static short getAdditionalInformationLength(){
		
			return((short)0);
		}
		
		
		public static short getGeneralResult(){
		
			return((short)0);
		}
		
		
		public static short getTextStringCodingScheme(){
		
			return((short)0);
		}
		
		
		public static short getChannelStatus(short idHandler, byte channelIdentifier, byte checkExceptions){
			
			return((short)0);
		}
		

		public static short getTextStringLength(){
		
			return((short)0);
		}


		public static short sendX(short idHandler, byte dataLength, byte objectType){
		
			return((short)0);
		}


		public static short initCloseChannel(byte bChannelIdentifier){
			
			return((short)0);
		}
		
		
		public static short initMoreTime(){
			
			return((short)0);
		}
		
		
		public static short getChannelIdentifier(short idHandler){
		
			return ((byte)0);
		}
		
		
		public static short copyChannelData(byte[] dstBuffer, short dstOffset, short dstLength){
		
			return ((short)0);
		}
		
				
		public static short getCapacity(short idHandler){
		
			return ((short)0);
		}
		
		
		public static void setTag(short idHandler, byte bBERTag){
			
			return;
		}
		
		
		public static short getTag(short idHandler){
			
	   		return((short)0);
		}
		
		
		public static short getSize(short idHandler){
			
			return ((short)0);
		}
		
		
		public static short handleT_a_short(byte[] buffer){
			
			return ((short)0);
		}
		
				
		public static short getTPUDLOffset(){
			
			return((short)0);
		}
		
		
		public static short getSecuredDataOffsetLength(byte dato){
			
			return((short)0);	
		}
		
		
		public static short getUserDataLength(){
			
			return((short)0);
		}
			
				
		public static short getShortMessageOffset(){
			
			return((short)0);
		}
		

		public static short getShortMessageLength(){
			
			return((short)0);
		}


		public static short setEvent(short evento, byte tipo2g3g){
		
			return((short)0);
		}
		
		
		public static short setEventList(short[] lista, short offset, short longitud, byte tipo2g3g){
		
			return((short)0);
		}
		
		
		public static short clearEvent(short evento, byte tipo2g3g){
		
			return((short)0);
		}
		
		
		public static short isEventSet(short evento, byte tipo2g3g){
		
			return((short)0);
		}
		
		
		public static short disableMenuEntry(byte id){
		
			return((short)0);
		}
		
		
		public static short enableMenuEntry(byte id){
		
			return((short)0);
		}
		
		
		public static short initMenuEntry(byte[] menuEntry, short offset, short length,
							          byte nextAction, boolean helpSupported, byte iconQualifier,
							          short iconIdentifier){
		
			return((short)0);
		}
		
		
		public static short changeMenuEntry(byte id, byte[] menuEntry, short offset,
			                            short length, byte nextAction, boolean helpSupported,
							            byte iconQualifier, short iconIdentifier){
		
			return((short)0);
		}
		
		
		public static short allocateTimer(){
		
			return((short)0);
		}
		
		
		public static short releaseTimer(byte timerIdentifier){
		
			return((short)0);
		}
		
		
		public static short requestPollInterval(short duration){
		
			return((short)0);
		}
		
		
		public static short getPollInterval(){
		
			return((short)0);
		}
		
		
		public static short registerFileEvent(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2){
			
			return((short)0);
		}
		
		
		public static short deregisterFileEvent(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2){
			
			return((short)0);
		}
		
		
		public static short registerFileEventFileView(short event, /*FileView*/ Object aFileView){
			
			return((short)0);
		}
	
	
		public static short deregisterFileEventFileView(short event, /*FileView*/ Object aFileView){
			
			return((short)0);
		}
		
		
		public static short setMenuEntryTextAttribute(byte id, byte[] textAttribute, short offset, short length){
			
			return((short)0);
		}
		
		
		public static short allocateServiceIdentifier() throws /*ToolkitException,*/ TransactionException{
		
			return((short)0);
		}
		
		
		public static short releaseServiceIdentifier(byte serviceIdentifier) throws /*ToolkitException,*/ TransactionException{
		
			return((short)0);
		}
		
		
		public static Applet getToolkitInterface(){
		
			return((Applet)null);
		}
		
		
		public static void respondeBusy(byte restauraContador){
			
			return;
		}
		
		public static void setAsPlugInWib(byte[] bufferName, short offset, short length){
			
			return;
		}
				
		public static Applet getPlugInInterface(){
			
			return null;			
		}
		
		
		public static byte[] getPlugInBuffer(){
			
			return null;
		}
		
		
		public static Applet getSecurityInterface(){
			
			return null;
		}
		
		
		public static byte[] getSecurityBuffer(){
			
			return null;
		}
		
		
		public static short getSecurityOffset(){
			
			return 0;
		}
		
		
		public static short getSecurityLength(){
			
			return 0;
		}
		
		
		public static void inicializaAplicacionRemota(byte app){
			
			return;
		}
		
		
		public static /*Application*/ Object getAppInterface(){
			
			return (null);
		}
		
		
		public static byte[] getAppBuffer(){
			
			return (null);
		}
		
		
		public static short getAppOffset(){
			
			return ((short)0);
		}
		
		
		public static short getAppLength(){
			
			return ((short)0);
		}
		
		public static byte setResultRemoteInterface(byte result){
			
			return((byte)0);
		}
		
		
		public static void setAsRemoteSecurityDomain(){
			
			return;
		}
		
	
		public static void setKeysFile(short idDF, short idEF, short idEFV0){
			
			return;
		}
		
		
		
		
		public static void catTp_SetTimerAppIndex (){
		    return;
		}
		
		
		
		public static byte[] getTheReferenceArrayGlobal() {
		
				return(null);
		}
		
		public static short findAndCopyKeywordValue(byte[] headerKeywordName, short nameOffs, short nameLength, byte[] buffer, 
																										short bufferOffs, short maxLength){																										
			return ((short)0);		
		} 

	  	public static short findAndCopyKeywordValue(short keywordId, byte[] buffer, short bufferOffs, short maxLength){
	  		
	  		return ((short)0);
	  	}

		public static int getContentLength(){
			
			return ((int)0);
		}

		public static short getRequestHttpVersion(){
			
			return ((short)0);
		}

		public static short getContentType(){
	
			return ((short)0);
		}

		public static short readContentType(byte[] data, short offs, short len){
			
			return ((short)0);
		}

		public static short readContent(int requestOffset, byte[] data, short offset, short len){
			
			return ((short)0);
		}
                
		public static short finalizeHeader(){
			
			return ((short)0);
		}

		public static short appendHeaderVariable(byte[] name, short nameOffset, short nameLength, 
																					byte[] value, short valueOffset, short valueLength){
		
			return ((short)0);																				
		}

		public static short appendHeaderVariable(short headerKeywordNameId, byte[] value, short valueOffset, short valueLength){
			
			return ((short)0);
		}

		public static short appendHeaderVariable(byte[] data, short offset, short length){
			
			return ((short)0);
		}

 		public static short appendContent(byte[] data, short offset, short length){
 			
 			return ((short)0);
 		}

		public static short writeStatusCode(short code){
			
			return ((short)0);
		}

		public static short flush(){
		
			return ((short)0);
		}

		public static short sendError(short errorCode, byte mode){
			
			return ((short)0);
		}

		public static int getRemainingResponseBufferSize(){
			
			return ((int)0);
		}

		public static short enableChunkMode(){
			
			return ((short)0);
		}

		public static short setContentType(short type){
			
			return ((short)0);
		}

	    public static short registerSCWS(Object scwsExtension, byte[] appId, short offset, short length){
	    	
	    	return ((short)0);
	    }
	
	  	public static short deregisterSCWS(Object scwsExtension){
	  		
	  		return ((short)0);
	  	}
	
	    public static Object SCWSExtensionObject(){
	    	
	    	return (null);
	    }
	
	  	public static byte httpCommand(){
	  		
	  		return ((byte)0);
	  	}
	
	    public static Object getHttpRequest(){
	    	
	    	return (null);
	    }
	
	  	public static Object getHttpResponse(){
	  		
	  		return (null);
	  	}
	
		public static void setHTTPObjectAsJCREEntryPoint(Object o, byte option){
			
			return;
		}
	
		public static short reset(){
			
			return ((short)0);
		}
	
		public static byte mappedKeySetonMemory(byte versiones, byte algorit_kic, byte long_kic, byte[] kic,
		                                      byte algorit_kid, byte long_kid, byte[] kid){
	 	   return ((byte)0);
		}
	
	    public static byte getKeySetVersionfromCP(){
	        return ((byte)0);
	    }
		
	    public static int catTpAPI_getReceivedDataLength(){
	        return ((int)0);
	    }
		
	    public static short catTpAPI_copyReceivedData(int srcOffset, byte[] dstBuffer, short dstOffset, short dstLength){
	        return ((short)0);
	    }
		
	    public static Object getCatTpObject(byte option){
	        return (null);
	    }
		
	    public static void setCatTpObjectAsJCREEntryPoint(Object obj, byte option){
	        return;
	    }
		
	    public static Object catTpAPI_getConnection(){
	        return (null);
	    }
		
	    public static Object catTpAPI_getConnection(byte[] baConnectionParameters, short sOffset, short sLength, 
	    											boolean multiplexingAllowed){
	        return (null);
	    }
		
	    public static Object catTpAPI_createUICCTransportLink() {
	        return (null);
	    }
		
	    public static Object catTpAPI_createBIPLink() {
	        return (null);
	    }
		
	    public static Object CatTpObserverObject() {
	        return (null);
	    }
		
	    public static Object CatTpEventObject() {
	        return (null);
	    }
		
	    public static short catTpAPI_updateConnectionParameters(byte[] connectionParameters, short sOffset, short sLength) {
	        return ((short)0);
	    }
		
	    public static byte catTpAPI_isConnected(){
	        return ((byte)0);
	    }
		
	    public static short bipLink_send(byte[] baData, short sOffset, short sLength){
	        return ((short)0);
	    }
		
	    public static short bipLink_close(){
	        return ((short)0);
	    }
		
	    public static short bipLink_open(){
	        return ((short)0);
	    }
		
	    public static short catTpAPI_closeConnection(){
	        return ((short)0);
	    }
		
	    public static short catTpAPI_disconnect(){
	        return ((short)0);
	    }
		
	    public static short catTpAPI_connect (int iMaxRequestedInSDUSize, int iMaxRequestedOutSDUSize,
                    						  short sDestPort, byte[] baLinkData, short sOffset, short sLength){
	        return ((short)0);
	    }
		
	    public static short catTpAPI_sendSDU(byte[]baSDUData, short sOffset, short sLength){
	        return ((short)0);
	    }
		
	    public static int catTpAPI_getInSDUSize(){
	        return ((int)0);
	    }
		
	    public static int catTpAPI_getOutSDUSize(){
	        return ((int)0);
	    }
		
	    public static short catTpAPI_isAlive(){
	        return ((short)0);
	    }
		
	    public static short catTpAPI_getReason(){
	        return ((short)0);
	    }
	    
	  public static short HCI_API_register(byte hciType, Object listener) {
        return ((short) 0);
    }

    public static short HCI_API_deregister(byte hciType, Object listener) {
        return ((short) 0);
    }

    public static short HCI_API_requestCallbackNotification(byte hciType, byte event) {
        return ((short) 0);
    }

    public static short HCI_API_activateEvent(byte hciType, byte event) {
        return ((short) 0);
    }

    public static short HCI_API_deactivateEvent(byte hciType, byte event) {
        return ((short) 0);
    }

    public static short HCI_API_getEventNotificationStatus(byte hciType, byte event) {
        return ((short) 0);
    }

    public static byte HCI_API_isHeading() {
        return ((byte) 0);
    }

    public static byte HCI_API_isComplete() {
        return ((byte) 0);
    }

    public static byte HCI_API_getType() {
        return ((byte) 0);
    }

    public static byte HCI_API_getInstruction() {
        return ((byte) 0);
    }

    public static byte[] HCI_API_getReceiveBuffer() {
        return (null);
    }

    public static short HCI_API_getReceiveOffset() {
        return ((short) 0);
    }

    public static short HCI_API_getReceiveLength() {
        return ((short) 0);
    }

    public static short HCI_API_checkHCIService(short serviceID) {
        return ((short) 0);
    }

    public static Object HCI_API_get_HCIService(byte type) {
        return (null);
    }

    public static byte HCI_API_getPowerMode() {
        return ((byte) 0);
    }

    public static byte HCI_API_isHCIServiceAvailable(short serviceID) {
        return ((byte) 0);
    }

    public static short HCI_API_prepareAndSendGetParameterCommand(byte paramID, byte mode) {
        return ((short) 0);
    }

    public static short HCI_API_prepareAndSendSendDataEvent(byte[] data, short offset, short len) {
        return ((short) 0);
    }

    public static byte HCI_API_selectingMessage() {
        return ((byte) 0);
    }

    public static byte HCI_API_getCardRFType() {
        return ((byte) 0);
    }

    public static short HCI_API_prepareAndSendConnectivityEvent() {
        return ((short) 0);
    }

    public static short HCI_API_prepareAndSendTransactionEvent1(byte[] aid, short aidOffset, short aidLen, byte[] parameters, short parametersOffset, short parametersLen) {
        return ((short) 0);
    }

    public static short HCI_API_prepareAndSendTransactionEvent2(byte[] parameters, short parametersOffset, short parametersLen) {
        return ((short) 0);
    }

    public static short HCI_API_prepareAndSendWriteXchgDataCommand(byte timeout, byte[] data, short offset, short len) {
        return ((short) 0);
    }

    public static short HCI_API_restartReaderModeProcedure() {
        return ((short) 0);
    }

    public static byte HCI_API_getReaderRFType() {
        return ((byte) 0);
    }
    
    public static int FV_retrieveData(byte[] AID_AccessDomain, byte[] fileContext, int tag, int dataObjectOffset, byte[] responseBuffer, short responseOffset, short responseLength) {
        return ((int) 0);
    }
    
    public static int FV_getTAGList(byte[] AID_AccessDomain, byte[] fileContext, byte mode, int[] responseBuffer, short responseOffset, short responseLength) {
        return ((int) 0);
    }
    
    public static int FV_setData(byte[] AID_AccessDomain, byte[] fileContext, int tag, byte mode, int dataLength, byte[] data, short offset, short length) {
        return ((int) 0);
    }
    
    public static short FV_deleteData(byte[] AID_AccessDomain, byte[] fileContext, int tag) {
        return ((short) 0);
    }
    
    public static Object GEO_API_get_set_GeoLocationObject(byte mode, Object geol){
        return ((Object) null);
    }
    
// #if $ant:GEOLOCATION_REL8 == true
    public static short GEO_API_performGeoLocationRequest(byte HorizontalAccuracy
                                            , byte VerticalCoordinate
                                            , byte Velocity
                                            , byte AcceptedGADShapes)
    {
        return ((short) 0);
    }
// #endif

// #if $ant:GEOLOCATION_REL13 == true
    public static short GEO_API_performGeoLocationRequest(byte HorizontalAccuracy
                                            , byte VerticalCoordinate
                                            , byte Velocity
                                            , byte AcceptedGADShapes
                                            , byte preferredNMEASentences
                                            , byte[] alphaIdentifier
                                            , short iconIdentifier
                                            , byte preferredMaximuResponseTime)
    {
        return ((short) 0);
    }
// #endif
    
    public static int GEO_API_getLatitude(){
        return ((int) 0);
    }
    
    public static int GEO_API_getLongitude(){
        return ((int) 0);
    }
    
    public static int GEO_API_getAltitude(){
        return ((int) 0);
    }
    
// #if $ant:GEOLOCATION_REL8 == true
    public static int GEO_API_getVelocity(){
        return ((int) 0);
    }
// #endif
    
// #if $ant:GEOLOCATION_REL13 == true
    public static int GEO_API_getVelocity(byte bGetVelocityField){
        return ((int) 0);
    }
// #endif
    
    public static short GEO_API_getResponseBuffer(byte[] buffer, short bOffset, short length){
        return ((short) 0);
    }
    
    public static short SystemAlgorithmChange (byte a2G, byte a3G, byte cRES){
        return ((short) 0);
    }
    
    public static short OTASMSResposenByFile (byte register){
        return ((short) 0); 
    }
    
	public static short isPrioritizedProactiveHandlerAvailableEventSet(){
	
		return((short)0);
	}
	
	public static void setFlagToBlockAllCmds(short status){
	
		return;
	}
	
	public static byte sendSetUpMenu(){
	
		return((short)0);
	}
	
	public static byte sendSetUpEventList(){
	
		return((short)0);
	}
	
	public static byte sendPollInterval(){
	
		return((short)0);
	}
	
	public static void sendEUICCNotification(byte mode, byte[] IMEIvalue, byte IMEIlength, byte incSeqnumber, short interval){
		return;
	}
	
	public static byte getSetProtocolPriority(byte mode, byte protocol){
		return((short)0);
	}
	
	public static byte getSetConfirmationFirstNotif(byte mode, byte value){
		return((short)0);
	}
	
	public static byte getSetConfigParam(byte mode, byte config_param_byte, byte value, byte field){
		return((short)0);
	}
        
        public static byte NAA_API_commit(){    
                return((short)0);
        }
        
        public static byte NAA_API_readAuthCounter(byte[] authCounter, short offset){
                return((short)0);
        } 
        
        public static byte NAA_API_readSqn(byte[] sqn, short offset){
                return((short)0);
        }
        
        public static byte NAA_API_setAlgoParameters(byte[] algoData, short algoOptionsOff, short kiOff, short opcOff, short rotationConstOff, short xoringConstOff){
                return((short)0);           
        }
        
	public static byte NAA_API_setAuthCounter(byte[] maxCntr, short maxCntrOffset, byte[] curCntr, short curCntrOffset){
                return((short)0);
        } 
        
        public static byte NAA_API_setSqnParameters(byte[] sqnData, short optionsOff, short deltaOff, short ageLimitOff, short sqnOff){
                return((short)0);
        }
        
        public static Object NAA_API_IAkaParametersObject(byte mode, Object ref, javacard.framework.AID aid){
                return ((Object) null);
    }
    
    public static short SUCI_API_getSUCI(byte[] buffer, short bOffset, short length){
        return ((short)0);
    }
    
    public static short SUCI_API_registerSUCICalculator(javacard.framework.AID aid, Object calc){
        return ((short)0);
    }
    
    public static short SUCI_API_registerSUCICalculator_2(Object calc){
        return ((short)0);
    }
    
    public static short SUCI_API_deregisterSUCICalculator(javacard.framework.AID aid, Object calc){
        return ((short)0);
    }
        
    public static short SUCI_API_deregisterSUCICalculator_2(Object calc){
        return ((short)0);
    }    
                
    public static /*Application*/ Object getSUCIAppInterface(){
        return (null);
    }
    
    public static short enableProfile_API(byte profile){
        return ((short)0);
    }
    
    public static byte getProfileByMode_API(byte mode, javacard.framework.AID aid){
        return ((short)0);
    }
	
    public static short registerTestEventFileRead(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) {
        return ((short) 0);
    }

    public static short deregisterTestEventFileRead(short event, byte[] baFileList, short sOffset1, short sLength1, byte[] baADFAid, short sOffset2, byte bLength2) {
        return ((short) 0);
    }

    public static short registerTestEventRxApdu(short event, byte[] baInsCode, short sOffset1, short sLength1) {
        return ((short) 0);
    }

    public static short deregisterTestEventRxApdu(short event, byte[] baInsCode, short sOffset1, short sLength1) {
        return ((short) 0);
    }
        
    //0xF9
    public static short secondsToTime(byte[] bArray, short bOff, short bLen) {
        return ((short) 0);
    }
    //0xFA

    public static short timeCompare(byte TimeUnit1, short TimeValue1, short CompareOperation, byte TimeUnit2, short TimeValue2) {
        return ((byte) 0);
    }
    //0xFB

    public static short timeToSeconds(byte unit, short time, byte[] bArray, short bOff) {
        return ((short) 0);
    }
    //0xFC

    public static Applet getSuspendMechanismInterface() {
        return ((Applet) null);
    }
    //0xFD

    public static short IPAe(byte type, byte[] inArray, short inOffset, short inLength) {
        return((short)0);
    }    
}
