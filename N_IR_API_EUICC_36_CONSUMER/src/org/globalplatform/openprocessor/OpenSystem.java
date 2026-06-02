/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package org.globalplatform.openprocessor;

//BRs: V.LOG.GPMissingFirewallCheck
import java.nio.ByteBuffer;
import javacard.framework.Shareable;
import javacard.framework.AID;
import mmar.nativo.InternalNativo;
import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author roberto.castillo.le
 */
public final class OpenSystem {

	public Object getObjetoApplet(short entrada) {
		return (InternalNativoJavaCard.getObjetoApplet(entrada));
	}

	public void switchContext(short contexto) {
		InternalNativoJavaCard.switchContext(contexto);
	}

	public short processSecurityGP22(byte[] buffer) {
		return (InternalNativoJavaCard.processSecurityGP22(buffer));
	}
	
	public short processSecurityX2GP(byte []baBuffer,short sInOffset, short sInLength,short sOutOffset) {
		//BRs: V.LOG.GPMissingFirewallCheck
		short hBuffer = InternalNativo.handleT_a_short(baBuffer);
		short checkSecValue = (short)((short)hBuffer ^ (short)sInOffset ^ (short)sInLength ^ (short)sOutOffset);
		
		return (InternalNativoJavaCard.processSecurityX2GP(baBuffer, sInOffset,sInLength,sOutOffset,checkSecValue));
	}
	
	public byte getSecurityLevel() {
		return InternalNativoJavaCard.getSecurityLevel();
	}

	public short unwrap(byte[] baBuffer, short sOffset, short sLength) {

		return (InternalNativoJavaCard.unwrap(baBuffer, sOffset, sLength));
	}

	public short wrap(byte[] baBuffer, short sOffset, short sLength) {

		return (InternalNativoJavaCard.wrap(baBuffer, sOffset, sLength));
	}

	public short decryptData(byte[] baBuffer, short sOffset, short sLength) {

		return (InternalNativoJavaCard.decryptData(baBuffer, sOffset, sLength));
	}

	public void resetSecurity() {
		InternalNativoJavaCard.resetSecurity();
	}

	public short appletProcessaStoreData(byte[] comando) {
		return (InternalNativoJavaCard.appletProcessaStoreData(comando));
	}

	public void reseteaLoad_StoreData(byte instruccion) {
		InternalNativoJavaCard.reseteaLoad_StoreData(instruccion);
	}

	public short procesaInstall(byte[] comando) {
		return (InternalNativoJavaCard.procesaInstall(comando));
	}

	public boolean CompruebaParametrosToolkit() {
		return (InternalNativoJavaCard.CompruebaParametrosToolkit());
	}

	public short procesaStoreData(byte[] comando, Object SSD) {
		return (InternalNativoJavaCard.procesaStoreData(comando, SSD));
	}

	public short procesaCabeceraComando(byte[] bufferDatos) {
		return (InternalNativoJavaCard.procesaCabeceraComando(bufferDatos));
	}

	public short procesaSelectISD(byte[] bufferDatos) {
		return InternalNativoJavaCard.procesaSelectISD(bufferDatos);
	}

	public short procesaComando(byte[] bufferDatos, short respuesta) {
		return InternalNativoJavaCard.procesaComando(bufferDatos, respuesta);
	}

	public boolean hayClave() {
		return InternalNativoJavaCard.hayClave();
	}

	public short setSecurityLevel(byte bSecurityLevel) {

		return InternalNativoJavaCard.setSecurityLevel(bSecurityLevel);

	}

	public short procesaProtocolo80_81() {
		return InternalNativoJavaCard.procesaProtocolo80_81();
	}

	public void inicializaAplicacionRemota(byte app) {
		InternalNativo.inicializaAplicacionRemota((byte) 1);
	}

// #if $ant:GPcontactless == true
	public static Object GPCLRegistryEntry_1(Object entry, short aux, short modo) {

		return InternalNativoJavaCard.GPCLRegistryEntry_1(entry, aux, modo);
	}

	public static short GPCLRegistryEntry_2(byte[] buffer, short sOffset, short sLength, short sInfo, short modo) {

		return InternalNativoJavaCard.GPCLRegistryEntry_2(buffer, sOffset, sLength, sInfo, modo);
	}

	public static byte[] getJCREObjects(byte object) {

		return InternalNativoJavaCard.getJCREObjects(object);
	}
// #endif
	
	public void switchContextSD(short contexto) {
		InternalNativoJavaCard.switchContextSD(contexto);
	}

	public static short signRecoveryAuthority(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short sigOffset, byte esUltimo, Object SSD) {

		return InternalNativoJavaCard.signRecoveryAuthority(inBuff, inOffset, inLength, sigBuff, sigOffset, esUltimo, SSD);
	}

	public static short getCurrentFrameContext() {

		return InternalNativoJavaCard.getCurrentFrameContext();
	}

	public static short findAppletByContext(short contexto) {

		return InternalNativoJavaCard.findAppletByContext(contexto);
	}

	public static void verificaArray(byte[] buffer, short offset, short len) {

		InternalNativoJavaCard.verificaArray(buffer, offset, len);
	}

	public static short getPreviousContext() {

		return InternalNativoJavaCard.getPreviousContext();
	}

//#if $ant:SCP_81 == true
	public static short requestHTTPsConnection(byte[] triggeringParam, short offset, short length, short indexTargeted, short mode) {

		return (InternalNativoJavaCard.requestHTTPsConnection(triggeringParam, offset, length, indexTargeted, mode));

	}

	public static void estableceHTTPReportListener(Object obj) {
		InternalNativoJavaCard.estableceHTTPReportListener(obj);
	}

//#endif  
}
