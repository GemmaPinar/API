
package javacard.security;

import javacard.framework.JCSystem;
import javacardx.crypto.*;
import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa la clase interna del sistema para la creacion de claves que implementen el    */
/*               interfac DESKey.                                                                                    */
/*********************************************************************************************************************/
class DES implements DESKey, KeyEncryption{

    private byte[] type = new byte[1];
    private byte[] bufferDES;
    private short size;
    private boolean[] initialized;
    private Cipher refCipher = null;
    private byte[] aux;
    
	/*****************************************************************************************************************/
   	/* Metodo        : Constructor.                                                                                  */
   	/* Parametros    :                                                                                               */
   	/* keyType       : Tipo de clave DES a generar.                                                                  */
   	/* keyLength     : Longitud de la clave DES a generar.                                                           */
   	/* keyEncription : Si es true se solicita una clave DES que implemente ademas del interface DESKey el interface  */
   	/*                 javacardx.crypto.KeyEncription.                                                               */
   	/*****************************************************************************************************************/
   	DES(byte keyType, short keyLength){

		switch(keyType){
		
			case KeyBuilder.TYPE_DES:
		    	bufferDES = new byte[(short)(keyLength/8)];
		       	initialized = new boolean[(short)1];
		       	break;
		
		   	case KeyBuilder.TYPE_DES_TRANSIENT_RESET:
		       	bufferDES = JCSystem.makeTransientByteArray((short)(keyLength/8),JCSystem.CLEAR_ON_RESET);
		       	initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_RESET);
		       	break;
		
		   	case KeyBuilder.TYPE_DES_TRANSIENT_DESELECT :
		       	bufferDES = JCSystem.makeTransientByteArray((short)(keyLength/8),JCSystem.CLEAR_ON_DESELECT);
		       	initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_DESELECT);
		       	break;
		}
		
		aux=JCSystem.makeTransientByteArray((short)(keyLength/8),JCSystem.CLEAR_ON_RESET);
		type[0] = keyType;
		size = keyLength;
		initialized[0] = false;
    }
    
    

    /*****************************************************************************************************************/
    /* Metodo        : getKey.                                                                                       */
    /* Descripcion   : Copia los bytes de la clave en el buffer pasado como parametro a partir del offset indicado.  */
    /* Parametros    :                                                                                               */
    /* keyData       : Referencia al buffer sobre el que copiar los datos.                                           */
    /* kOff          : Offset dentro del buffer a partir del cual copiar los datos en el buffer.                     */
    /* Retorna       : Numero de bytes que componen la clave.                                                        */
    /*****************************************************************************************************************/
    public byte getKey(byte[] keyData, short kOff){
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(keyData);
    	
    	if(initialized[0] == false){				

                CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
	}

        byte len = (byte)(size/8);

        //Securizamos el array
        InternalNativoJavaCard.arrayCopy(bufferDES, (short)0, aux, (short)0, (short)len,(byte)0x01);
        InternalNativoJavaCard.securingArray(aux, (short)0, (short)len, Cipher.MODE_DECRYPT);
        InternalNativoJavaCard.arrayCopy(aux, (short)0, keyData, kOff, (short)len,(byte)0x01);

        return(len);
    }
    
    
    
    /*****************************************************************************************************************/
    /* Metodo        : isInitialized.                                                                                */
    /* Descripcion   : Devuelve el estado de inicializacion de la clave.                                             */
    /* Retorna       :                                                                                               */
    /* TRUE          : Si la clave ha sido inicializada.                                                             */
    /* FALSE         : Si la clave no ha sido inicializada.                                                          */
    /*****************************************************************************************************************/
    public boolean isInitialized(){

        return(initialized[0]);
    }
    

    
    /*****************************************************************************************************************/
    /* Metodo        : clearKey.                                                                                     */
    /* Descripcion   : Limpia la clave y establece el estado de inicializacion a false.                              */
    /*****************************************************************************************************************/
    public void clearKey(){

        InternalNativoJavaCard.arrayFill(bufferDES, (short) 0, (short)(size/8), (byte) 0, false);
        InternalNativoJavaCard.securingArray(bufferDES, (short)0, (short)(size/8), Cipher.MODE_ENCRYPT);

        initialized[0] = false;
    }
    
    

    /*****************************************************************************************************************/
    /* Metodo                       : getType.                                                                       */
    /* Descripcion                  : Devuelve el tipo de la clave.                                                  */
    /* Retorna                      : Tipo de array que encapsula el objeto.                                         */
    /* TYPE_DES_TRANSIENT_RESET     : Array de bytes transitorio tipo CLEAR_ON_RESET.                                */
    /* TYPE_DES_TRANSIENT_DESELECT  : Array de bytes transitorio tipo CLEAR_ON_DESELECT.                             */
    /* TYPE_DES                     : Array de bytes permanentes.                                                    */
    /*****************************************************************************************************************/
    public byte getType(){

        return(type[0]);
    }
    
    

    /*****************************************************************************************************************/
    /* Metodo           : getSize.                                                                                   */
    /* Descripcion      : Devuelve el tamano de la clave en numero de bits.                                          */
    /* Retorna          :                                                                                            */
    /* LENGTH_DES       :  8 bytes.                                                                                  */
    /* LENGTH_DES3_2KEY : 16 bytes                                                                                   */
    /* LENGTH_DES3_3KEY : 24 bytes.                                                                                  */
    /*****************************************************************************************************************/
    public short getSize(){

        return(size);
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
    
    

    /*****************************************************************************************************************/
    /* Metodo        : setKey.                                                                                       */
    /* Descripcion   : Establece los datos de clave a partir del buffer y del offset indicado.                       */
    /* Parametros    :                                                                                               */
    /* keyData       : Referencia al buffer sobre el que obtener los datos de la clave.                              */
    /* kOff          : Offset dentro del buffer a partir del cual obtener los datos en el buffer.                    */
    /*****************************************************************************************************************/
    public void setKey(byte[] keyData, short kOff) throws CryptoException{

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(keyData);

        short tamannoCertificado=InternalNativoJavaCard.analizaCompruebaClave(this,refCipher);

        if ((tamannoCertificado==(short)0xC000) ||(tamannoCertificado > keyData.length)){

                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }

        //Si el objeto no es Cipher asociado no es nulo se deben descrifrar los datos
        //pasados
        if(refCipher != null){
            try{

                if (refCipher.doFinal(keyData,kOff,(short)tamannoCertificado,aux,(short)0) != (short)(size/8)){
                    CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
                }

                //Securizamos el array
                InternalNativoJavaCard.securingArray(aux, (short)0, (short)(size/8), Cipher.MODE_ENCRYPT);
                InternalNativoJavaCard.arrayCopy(aux,(short)0, bufferDES, (short)0, (short)(size/8),(byte)0x01);
                InternalNativoJavaCard.arrayFill(aux, (short) 0, (short)(size/8), (byte) 0, false);
            }
            catch(CryptoException e){

                    CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }
        }
    else{

            //Securizamos el array
            InternalNativoJavaCard.arrayCopy(keyData, kOff, aux, (short)0, (short)(size/8),(byte)0x01);
            InternalNativoJavaCard.securingArray(aux, (short)0, (short)(size/8), Cipher.MODE_ENCRYPT);
            InternalNativoJavaCard.arrayCopy(aux,(short)0, bufferDES, (short)0, (short)(size/8),(byte)0x01);
    }

    initialized[0] = true;
    }
}

