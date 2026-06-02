/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package javacard.security;

import javacard.framework.JCSystem;
import javacardx.crypto.*;
import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa la clase interna del sistema para la creacion de claves que implementen el    */
/*               interface HMACKey.                                                                                    */
/*********************************************************************************************************************/
class HMAC implements HMACKey, KeyEncryption{

    private byte[] type = new byte[1];
    private byte bufferHMAC[];
    private short size;
    private short longclave;
    private boolean[] initialized;
    private Cipher refCipher = null;
    private byte[] aux;
    
    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /* keyType       : Tipo de clave HMAC a generar.                                                                  */
    /* keyLength     : Longitud de la clave HMAC a generar.                                                           */
    /*****************************************************************************************************************/
    HMAC(byte keyType, short keyLength){

		//Eliminamos la restriccion de tamanios y sera el sistema quien maneje los hash y padding...
		//...aun asi, el bloque debemos seguir creandolo de un tamanio fijo
		short tam;
		if ((short)keyLength <= KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64) {
			tam = (short) KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64;
		} else if (((short)keyLength > KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64) && ((short)keyLength <= KeyBuilder.LENGTH_HMAC_SHA_384_BLOCK_128)) {
			tam = (short) KeyBuilder.LENGTH_HMAC_SHA_384_BLOCK_128;	
		} else {
			if (keyLength % ((short)8) != 0) {
				tam = (short)(8 - (keyLength % 8) + keyLength);
			} else {
				tam = (short) keyLength;
			}
		}

        switch(keyType){
            case KeyBuilder.TYPE_HMAC:                
                initialized = new boolean[(short)1];
                bufferHMAC = new byte[tam];
            break;

            case KeyBuilder.TYPE_HMAC_TRANSIENT_DESELECT:                
                initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_DESELECT);
                bufferHMAC = JCSystem.makeTransientByteArray(tam,JCSystem.CLEAR_ON_DESELECT);
            break;

            case KeyBuilder.TYPE_HMAC_TRANSIENT_RESET:                
                initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_RESET);
                bufferHMAC = JCSystem.makeTransientByteArray(tam,JCSystem.CLEAR_ON_RESET);
            break;
		}
        aux=JCSystem.makeTransientByteArray(tam,JCSystem.CLEAR_ON_RESET);
        type[0] = keyType;
        size = keyLength;
		initialized[0] = false;
    }

    /*****************************************************************************************************************/
    /* Metodo        : setKey.                                                                                       */
    /* Descripcion   : Establece los datos de clave a partir del buffer y del offset indicado.                       */
    /* Parametros    :                                                                                               */
    /* keyData       : Referencia al buffer sobre el que obtener los datos de la clave.                              */
    /* kOff          : Offset dentro del buffer a partir del cual obtener los datos en el buffer.                    */
    /* kLen          : Longitud en bytes de los datos de la clave inicializados.                                     */
    /*****************************************************************************************************************/
    public void setKey(byte[] keyData, short kOff, short kLen) throws CryptoException, NullPointerException, ArrayIndexOutOfBoundsException {

		short tam;
		short kEncLen = size;
		if (kEncLen % ((short)8) != 0)
		{
			kEncLen = (short)(8 - (kEncLen % 8) + kEncLen);
		}
		if ((short)size <= KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64) {
			tam = (short) KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64;
		} else if (((short)size > KeyBuilder.LENGTH_HMAC_SHA_1_BLOCK_64) && ((short)size <= KeyBuilder.LENGTH_HMAC_SHA_384_BLOCK_128)) {
			tam = (short) KeyBuilder.LENGTH_HMAC_SHA_384_BLOCK_128;	
		} else {
			tam = (short) size;
		}

        //Verifico el tamano de kLen
        if((kLen > size) || (kLen == 0)) {
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(keyData);
         
        short tamannoCertificado=InternalNativoJavaCard.analizaCompruebaClave(this,refCipher);
	
		if ((tamannoCertificado==(short)0xC000) ||(tamannoCertificado > keyData.length)){
			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}

        //Si el objeto no es Cipher asociado no es nulo se deben descrifrar los datos pasados
		if(refCipher != null){
		
            try{
				InternalNativoJavaCard.arrayFill(aux, (short)0, tam, (byte)0x00, false);
         	
                if (refCipher.doFinal(keyData,kOff,(short)tamannoCertificado,aux,(short)0) != (short)(kLen)){
                    CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}

                //Securizamos el array
                InternalNativoJavaCard.securingArray(aux, (short)0, size, Cipher.MODE_ENCRYPT);
                InternalNativoJavaCard.arrayCopy(aux,(short)0, bufferHMAC, (short)0, size,(byte)0x01);
            }
            catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }
		}
        else{
            //Securizamos el array
			InternalNativoJavaCard.arrayFill(aux, (short)0, tam, (byte)0x00, false);
            InternalNativoJavaCard.arrayCopy(keyData, kOff, aux, (short)0, (short)(kLen),(byte)0x01);
            InternalNativoJavaCard.securingArray(aux, (short)0, size, Cipher.MODE_ENCRYPT);
			InternalNativoJavaCard.arrayCopy(aux,(short)0, bufferHMAC, (short)0, kEncLen,(byte)0x01);
            //InternalNativoJavaCard.arrayCopy(aux,(short)0, bufferHMAC, (short)0, size,(byte)0x01);
        }
    	
        longclave = kLen;
        initialized[0] = true;

    }

    /*****************************************************************************************************************/
    /* Metodo        : getKey.                                                                                       */
    /* Descripcion   : Copia los bytes de la clave en el buffer pasado como parametro a partir del offset indicado.  */
    /* Parametros    :                                                                                               */
    /* keyData       : Referencia al buffer sobre el que copiar los datos.                                           */
    /* kOff          : Offset dentro del buffer a partir del cual copiar los datos en el buffer.                     */
    /* Retorna       : Numero de bytes que componen la clave.                                                        */
    /*****************************************************************************************************************/
    public byte getKey(byte[] keyData, short kOff) throws CryptoException {
        
		short kEncLen = size;
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(keyData);
		
		if (kEncLen % ((short)8) != 0)
		{
			kEncLen = (short)(8 - (kEncLen % 8) + kEncLen);
		}
        
        if(initialized[0] == false){
            CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

        //Securizamos el array
		InternalNativoJavaCard.arrayFill(aux, (short)0, size, (byte)0x00, false);
        //InternalNativoJavaCard.arrayCopy(bufferHMAC, (short)0, aux, (short)0, size,(byte)0x01);
		InternalNativoJavaCard.arrayCopy(bufferHMAC, (short)0, aux, (short)0, kEncLen,(byte)0x01);
        InternalNativoJavaCard.securingArray(aux, (short)0, size, Cipher.MODE_DECRYPT);
        InternalNativoJavaCard.arrayCopy(aux, (short)0, keyData, kOff, (short)longclave,(byte)0x01);
		if(longclave > 127){
            return((byte)-1);
        }else{
            return((byte)(longclave));
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : isInitialized.                                                                                */
    /* Descripcion   : Devuelve el estado de inicializacion de la clave.                                             */
    /* Retorna       :                                                                                               */
    /* TRUE          : Si la clave ha sido inicializada.                                                             */
    /* FALSE         : Si la clave no ha sido inicializada.                                                          */
    /*****************************************************************************************************************/
    public boolean isInitialized() {
        return(initialized[0]);
    }

    /*****************************************************************************************************************/
    /* Metodo        : clearKey.                                                                                     */
    /* Descripcion   : Limpia la clave y establece el estado de inicializacion a false.                              */
    /*****************************************************************************************************************/
    public void clearKey() {
        //BRs: V.LOG.HMACInitializedWith0s
        initialized[0] = false;
        InternalNativoJavaCard.arrayFill(bufferHMAC, (short) 0, size, (byte) 0, false);
        InternalNativoJavaCard.securingArray(bufferHMAC, (short)0, size, Cipher.MODE_ENCRYPT);
        //initialized[0] = false;
    }

    /*****************************************************************************************************************/
    /* Metodo                        : getType.                                                                      */
    /* Descripcion                   : Devuelve el tipo de la clave.                                                 */
    /* Retorna                       : Tipo de array que encapsula el objeto.                                        */
    /* TYPE_HMAC_TRANSIENT_RESET     : Array de bytes transitorio tipo CLEAR_ON_RESET.                               */
    /* TYPE_HMAC_TRANSIENT_DESELECT  : Array de bytes transitorio tipo CLEAR_ON_DESELECT.                            */
    /* TYPE_HMAC                     : Array de bytes permanentes.                                                   */
    /*****************************************************************************************************************/
    public byte getType() {
        return(type[0]);
    }

    /*****************************************************************************************************************/
    /* Metodo           : getSize.                                                                                   */
    /* Descripcion      : Devuelve el tamano de la clave en numero de bits.                                          */
    /* Retorna          :  Tamaño de la clave en numero de bits                                                      */
    /*****************************************************************************************************************/
    public short getSize() {
        return((short)(size*8));
    }


     /*****************************************************************************************************************/
    /* Metodo           : setKeyCipher.                                                                              */
    /* Descripcion      : Asocia un objeto Cipher a la clase.                                                        */
    /* Parametros       : Objeto Cipher que se quiere asociar                                                        */
    /* Retorna          :                                                                                            */
    /*****************************************************************************************************************/
    public void setKeyCipher(Cipher keyCipher){
        refCipher = keyCipher;
    }



    /*****************************************************************************************************************/
    /* Metodo           : getKeyCipher.                                                                              */
    /* Descripcion      : Devuelve el objeto Cipher asociado a la clase.                                             */
    /* Parametros       :                                                                                            */
    /* Retorna          : Objeto Cipher asociado. Puede ser Null                                                     */
    /*****************************************************************************************************************/
    public Cipher getKeyCipher(){
        return(refCipher);
    }
}

