//-----------------------------------------------------------------------------
// PACKAGE DEFINITION
//-----------------------------------------------------------------------------
package uicc.cat_re;

//-----------------------------------------------------------------------------
// IMPORTS
//-----------------------------------------------------------------------------
import mmar.nativo.*;
import mmar.nativojc.*;
import sim.access.*;
import javacard.framework.*;
//-----------------------------------------------------------------------------
//                                class FileSystem
//-----------------------------------------------------------------------------

public class FileSystem implements SIMView{

	byte[]	AID_AccessDomain;	// Condiciones de acceso del Objeto FileView (4 bytes)
	static 	byte[]	fileContext;	// Path del Objeto FileView 
	
	public FileSystem () {
	}
	
    public FileSystem(byte tipoAplicacion, byte[] AD) {
    	   	
    	
    	AID_AccessDomain = new byte[5];
    	
//			if (fileContext == null){
//					fileContext = JCSystem.makeTransientByteArray ((short)16, JCSystem.CLEAR_ON_RESET);
//					InternalNativoJavaCard.setContext((Object)fileContext, (short)0x0081);
//			}
			Util.arrayFillNonAtomic(fileContext, (short)0, (short)fileContext.length, (byte)0x00);
    	
    	// Asigno Condiciones de acceso del Objeto FileView y tipo aplicacion
			InternalNativoJavaCard.arrayCopy(AD, (short)0, AID_AccessDomain, (short)1, (short)4, (byte)0x01); 	
    	AID_AccessDomain[0]=(byte)tipoAplicacion;
	}

    // ------------------------------- API methods ----------------------------
    /**
     * SELECT command as defined in GSM 11.11 standard.<br>
     * By default, the MF is selected at the beginning of each applet activation
     * (current file = MF). This method selects a file of the GSM file system.
     * The file search starts at the current DF of the applet according to
     * the file search method described in GSM 11.11 specification. The current
     * DF or current EF and the current record pointer of the calling applet will
     * be changed after successful execution.
     *
     * @param fid is the File Identifier of the file to be selected.
     * @param fci is the reference to the target byte array for FCI (File Control
     *        Information) of current file, coding is according to GSM 11.11.
     *        If <code>fci</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     * @param fciOffset is the offset in the <code>fci</code> buffer for the response data.
     * @param fciLength is the length of the required data in the <code>fci</code> byte array.
	 *		  If the <code>fciLength</code> is greater than the length of the response, the whole
	 *		  response is copied into the <code>fci</code> buffer and the length of the response
	 *        is returned by the method. If the <code>fcilength</code> is smaller than the length
	 *		  of the response, the first part of the response is copied into the <code>fci</code>
	 *        buffer and the <code>fciLength</code> is returned by the method.
	 *
     * @return length of the data which have been written in the <code>fci</code> buffer
     *         (cannot be greater than <code>fciLength</code> parameter)
     *
     * @exception NullPointerException if <code>fci</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if operation would cause access of data outside
	 *         array bounds.
	 * @exception SIMViewException in case of error<ul>
     *          <li><code>FILE_NOT_FOUND</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *          <li><code>INTERNAL_ERROR</code></ul>
     */
    public short select(short fid,
                        byte  fci[],
                        short fciOffset,
                        short fciLength) throws NullPointerException,
                                                ArrayIndexOutOfBoundsException,
                                                SIMViewException {


        short result;

        result=InternalNativo.FS_select1(AID_AccessDomain, fileContext, fid, fci, fciOffset, fciLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }

        return(result);
    }

    /**
     * SELECT command as defined in GSM 11.11 standard.<br>
     * This SELECT method allows to update the current file without handling the
     * Select Response.
     * By default, the MF is selected at the beginning of each applet activation
     * (current file = MF). This method selects a file of the common GSM file
     * system. The file search starts at the current DF of the applet according
     * to the file search method described in GSM 11.11 specification. The current
     * DF or current EF and the current record pointer of the calling applet will
     * be changed after successful execution.
     *
     * @param fid is the File Identifier of the file to be selected.
     *
     * @exception SIMViewException in case of error <ul>
     *     		<li><code>FILE_NOT_FOUND</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *     		<li><code>INTERNAL_ERROR</code></ul>
     */
    public void select(short fid) throws SIMViewException {


        short result;

        result=InternalNativo.FS_select2(AID_AccessDomain, fileContext, fid);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
    }

    /**
     * STATUS command as defined in GSM 11.11 standard.<br>
     * This method returns the FCI (File Control Information) of the current DF
     * (or MF) of the calling applet.
     *
     * @param fci is the reference to the target byte array for FCI (File Control
     *        Information) of current DF (or MF), coding is according to GSM 11.11.
     *        If <code>fci</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     * @param fciOffset is the offset in the <code>fci</code> buffer for the response data.
     * @param fciLength is the length of the required data in the <code>fci</code> byte array.
	 *		  If the <code>fciLength</code> is greater than the length of the response, the whole
	 *		  response is copied into the <code>fci</code> buffer and the length of the response
	 *        is returned by the method. If the <code>fcilength</code> is smaller than the length
	 *		  of the response, the first part of the response is copied into the <code>fci</code>
	 *        buffer and the <code>fciLength</code> is returned by the method.
     *
     * @return length of the data which have been written in the <code>fci</code> buffer
     *         (cannot be greater than <code>fciLength</code> parameter)
     *
     * @exception NullPointerException if <code>fci</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if operation would cause access of data outside
	 *         array bounds.
     * @exception SIMViewException in case of error <ul>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public short status(byte  fci[],
                        short fciOffset,
                        short fciLength)throws NullPointerException,
                                               SIMViewException {

        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(fci);

        result=InternalNativo.FS_status(AID_AccessDomain, fileContext, fci,fciOffset, fciLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
        return(result);


        //return(lanza(InternalNativo.FS_status(fci,fciOffset, fciLength)));
    }

    /**
     * READ BINARY command as defined in GSM 11.11 standard.<br>
     * This method reads the data bytes of the current transparent EF of the
     * calling applet.
     *
     * @param fileOffset is the offset in the source transparent file.
     * @param resp is the reference to the response byte array for read data.
     *        If <code>resp</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>respOffset</code> or <code>respLength</code> or <code>respOffset+respLength</code> is in contradiction
     *        with the <code>resp</code> byte array the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     * @param respOffset is the offset in the response byte array.
     * @param respLength is the number of bytes to read.
     *
     * @return <code>respOffset+respLength</code>
     *
     * @exception NullPointerException if <code>resp</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if reading would cause access of data outside array bounds
     * @exception SIMViewException in case of error <ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>OUT_OF_FILE_BOUNDARIES</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public short readBinary(short fileOffset,
                            byte  resp[],
                            short respOffset,
                            short respLength)throws NullPointerException,
                                                    ArrayIndexOutOfBoundsException,
                                                    SIMViewException {


        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(resp);

        result=InternalNativo.FS_readBinary(AID_AccessDomain, fileContext, fileOffset,  resp, respOffset, respLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
        return(result);


     
       }

    /**
     * UPDATE BINARY command as defined in GSM 11.11 standard.<br>
     * This method updates the data bytes of the current transparent EF of
     * the calling applet.
     *
     * @param fileOffset is the offset in the destination transparent file.
     * @param data is the reference to the source byte array for data to update.
     *        If <code>data</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>dataOffset</code> or <code>dataLength</code> or <code>dataOffset+dataLength</code> is in contradiction
     *        with the <code>data</code> byte array the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     * @param dataOffset is the offset in the source byte array.
     * @param dataLength is the number of bytes to update.
     *
     * @exception NullPointerException if <code>data</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if updating would cause access of data outside array bounds
     * @exception SIMViewException in case of error<ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>OUT_OF_FILE_BOUNDARIES</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public void updateBinary(short fileOffset,
                             byte  data[],
                             short dataOffset,
                             short dataLength)throws   NullPointerException,
                                                       ArrayIndexOutOfBoundsException,
                                                       SIMViewException {

        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        result=InternalNativo.FS_updateBinary(AID_AccessDomain, fileContext, fileOffset, data, dataOffset, dataLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }

	}

    /**
     * READ RECORD command as defined in GSM 11.11 standard.<br>
     * This method reads the data bytes of the current linear fixed/cyclic EF
     * of the calling applet. The current record pointer can be changed due to
     * the choosen mode.
     *
     * @param recNumber is the record number.
     * @param mode is the mode for reading record, according to GSM 11.11.
     * @param recOffset is the offset in the record for the data to read.
     * @param resp is the reference to the response byte array for read data.
     *        If <code>resp</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>respOffset</code> or <code>respLength</code> or <code>respOffset+respLength</code> is in contradiction
     *        with the <code>resp</code> byte array the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     * @param respOffset is the offset in the response byte array.
     * @param respLength is the number of bytes to read.
     *
     * @return <code>respOffset+respLength</code>
     *
     * @exception NullPointerException if <code>resp</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if reading would cause access of data outside array bounds
     * @exception SIMViewException in case of error <ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>OUT_OF_RECORD_BOUNDARIES</code>
     *      	<li><code>RECORD_NUMBER_NOT_AVAILABLE</code>
     *      	<li><code>INVALID_MODE</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public short readRecord(short recNumber,
                            byte  mode,
                            short recOffset,
                            byte  resp[],
                            short respOffset,
                            short respLength)throws   NullPointerException,
                                                      ArrayIndexOutOfBoundsException,
                                                      SIMViewException {

        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(resp);

        result=InternalNativo.FS_readRecord(AID_AccessDomain, fileContext, recNumber,  mode, recOffset,  resp, respOffset, respLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
        return(result);

        //return(lanza(InternalNativo.FS_readRecord( recNumber,  mode, recOffset,  resp, respOffset, respLength)));
    }

    /**
     * UPDATE RECORD command as defined in GSM 11.11 standard.<br>
     * This method updates the data bytes of the current linear fixed/cyclic EF
     * of the calling applet. The current record pointer can be changed due to
     * the choosen mode.
     *
     * @param recNumber is the record number.
     * @param mode is the mode for updating record, according to GSM 11.11.
     * @param recOffset is the offset in the record for the data to update.
     * @param data is the reference to the source byte array for data to update.
     *        If <code>data</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>dataOffset</code> or <code>dataLength</code> or <code>dataOffset+dataLength</code> is in contradiction
     *        with the <code>data</code> byte array the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     * @param dataOffset is the offset in the source byte array.
     * @param dataLength is the number of bytes to update.
     *
     * @exception NullPointerException if <code>data</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if updating would cause access of data outside array bounds
     * @exception SIMViewException in case of error<ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>OUT_OF_RECORD_BOUNDARIES</code>
     *      	<li><code>RECORD_NUMBER_NOT_AVAILABLE</code>
     *      	<li><code>INVALID_MODE</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public void updateRecord(short recNumber,
                             byte  mode,
                             short recOffset,
                             byte  data[],
                             short dataOffset,
                             short dataLength)throws NullPointerException,
                                                     ArrayIndexOutOfBoundsException,
                                                     SIMViewException {

        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        result=InternalNativo.FS_updateRecord(AID_AccessDomain, fileContext, recNumber,  mode, recOffset,  data, dataOffset, dataLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }


        //lanza(InternalNativo.FS_updateRecord( recNumber,  mode, recOffset,  data, dataOffset, dataLength));
    }

    /**
     * SEEK command as defined in GSM 11.11 standard.<br>
     * This method seeks a pattern in the current linear fixed EF of the calling
     * applet.
     *
     * @param mode is the seek mode, according to GSM 11.11 (no type information).
     * @param patt is the reference to the byte array containing the seek pattern.
     *        If <code>patt</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>pattOffset</code> or <code>pattLength</code> or <code>pattOffset+pattLength</code> is in contradiction
     *        to the <code>patt</code> byte array the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     * @param pattOffset is the offset of the seek pattern in the byte array.
     * @param pattLength is the length of the seek pattern.
     *
     * @return record number if pattern found
     *
     * @exception NullPointerException if <code>patt</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if seeking would cause access of data outside array bounds
     * @exception SIMViewException in case of error<ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>PATTERN_NOT_FOUND</code>
	 *			<li><code>PATTERN_SIZE_INCONSISTENT</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>INVALID_MODE</code>
     *      	<li><code>OUT_OF_RECORD_BOUNDARIES</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public short seek(byte mode,
                      byte[] patt,
                      short  pattOffset,
                      short  pattLength)throws  NullPointerException,
                                                ArrayIndexOutOfBoundsException,
                                                SIMViewException {

        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(patt);

        result=InternalNativo.FS_seek(AID_AccessDomain, fileContext, mode, patt, pattOffset, pattLength);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
        return(result);
    }

    /**
     * INCREASE command as defined in GSM 11.11 standard.<br>
     * This method increases the current cyclic EF record of the calling applet.
     * The response buffer will only contain the value of the increased record.
     *
     * @param incr is the reference to the source byte array, containing the
     *        value to add, on 3 bytes.
     * @param incrOffset is the offset in the source byte array.
     * @param resp is the reference to the response byte array for new record value.
     *        If <code>incr</code> or <code>resp</code> is <code>null</code> the <code>NullPointerException</code> is thrown.
     *        If <code>resp</code> buffer is smaller than the record size, the <code>ArrayIndexOutOfBoundsException</code> is thrown.
     *        If <code>resp</code> buffer is bigger than the record size, the <code>resp</code> buffer is filled
     *        with the record value and left justified
     * @param respOffset is the offset in the response byte array.
     *
     * @return length of the valid data in the <code>resp</code> buffer
     *      (cannot be greater than the record size)
     *
     * @exception NullPointerException if <code>incr</code> or <code>resp</code> is <code>null</code>
     * @exception ArrayIndexOutOfBoundsException if increasing would cause access of data outside array bounds
     * @exception SIMViewException in case of error<ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>FILE_INCONSISTENT</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *      	<li><code>MAX_VALUE_REACHED</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public short increase(byte[] incr,
                          short  incrOffset,
                          byte[] resp,
                          short  respOffset)throws  NullPointerException,
                                                    ArrayIndexOutOfBoundsException,
                                                    SIMViewException {


        short result;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(incr);
        InternalNativoJavaCard.accesoGrupo2Native(resp);

        result=InternalNativo.FS_increase(AID_AccessDomain, fileContext, incr, incrOffset, resp, respOffset);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
        return(result);
    }

    /**
     * INVALIDATE command as defined in GSM 11.11 standard.<br>
     * This method invalidates the currently selected EF of the calling applet.
     *
     * @exception SIMViewException in case of error<ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public void invalidate() throws SIMViewException {


        short result;

        result=InternalNativo.FS_invalidate(AID_AccessDomain, fileContext);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
    }


    /**
     * REHABILITATE command as defined in GSM 11.11 standard.<br>
     * This method rehabilitates the currently selected EF of the calling applet.
     *
     * @exception SIMViewException in case of error <ul>
     *      	<li><code>NO_EF_SELECTED</code>
     *      	<li><code>AC_NOT_FULFILLED</code>
     *      	<li><code>INVALIDATION_STATUS_CONTRADICTION</code>
     *          <li><code>MEMORY_PROBLEM</code>
     *      	<li><code>INTERNAL_ERROR</code></ul>
     */
    public void rehabilitate() throws SIMViewException {

        short result;

        result=InternalNativo.FS_rehabilitate(AID_AccessDomain, fileContext);

        if(result<0){
        	
            lanzaExcepcion(result);
        }
    }

    /*****************************************************************************************/


    public static void lanzaExcepcion(short res){

        switch (res){

            case (short)0xC000:
            case (short)0x8004:
            					throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)5));


            case (short)0x9900:
            case (short)0x8002:
            					throw((ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException((byte)1));


            default:
                    SIMViewException .throwIt((short)-res);
        }
    }
}

