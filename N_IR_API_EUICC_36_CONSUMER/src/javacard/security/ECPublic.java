/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javacard.security;

import javacard.framework.JCSystem;
import javacardx.crypto.Cipher;
import javacardx.crypto.KeyEncryption;
import mmar.nativojc.InternalNativoJavaCard;

/**
 *
 * @author javier.hernandez.sec
 */
class ECPublic implements ECPublicKey, KeyEncryption {
	
//#if $ant:JC_305 == true
	// Constante para devolver las excepciones
    protected static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
    protected static final byte LENGTH_BYTES_FOR_521 = (byte) 0x42;
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    protected static final byte SECURITY_EXCEPTION = (byte)0x06;
//#endif
	
	protected static final byte PARAM_VALUE = (byte)0x02;
	
	// Buffer auxiliar
	private byte[] paramAux;
	
	// Definimos una constante para saber el tipo y otra para la longitud de la clave introducida
	private byte type;
	private short lengthKey;
	
	// Definimos una constante para saber que parte de la clave esta inicializada
	private boolean[] initialized;
	private boolean[] initK;
	
	// Definimos una constante con el tamano de la clave por cada una de las partes de la clave
	private byte[] paramA;
	private byte[] paramB;
	private byte[] paramField;
	private byte[] paramG;
	private byte[] paramR;
	private byte[] paramW;
	private short paramK;
		
	// Definimos una constante para saber que parámetro de la clave esta inicializada
	private boolean initField;
	private boolean initA;
	private boolean initB;
	private boolean initG;
	private boolean initR;
	private boolean initW;

	private Cipher cipherObject = null;

	// Constructor de la clase
//#if $ant:JC_305 == true
	ECPublic(byte keyType, short length, short keyMemoryType) {

		type = keyType;
		lengthKey = (short)(length / 8);

		if ((length % 8) != 0x00){
			lengthKey++;
		}
		
		switch(keyMemoryType) {
			case JCSystem.MEMORY_TYPE_PERSISTENT:
				
				
				paramA = new byte[(short) (lengthKey + 2)];
				paramB = new byte[(short) (lengthKey + 2)];
				paramField = new byte[(short) lengthKey];
				paramG = new byte[(short) ((lengthKey * 2) + 1 + 2)];
				paramR = new byte[(short) (lengthKey + 1 + 2)];
				paramW = new byte[(short) ((lengthKey * 2) + 1 + 2)];
				paramK = 0x0000;
				paramAux = new byte[(short) ((lengthKey * 2) + 1)];
				initialized = new boolean[1];
				initK = new boolean[1];
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_DESELECT:
				
				paramA = JCSystem.makeTransientByteArray((short) (lengthKey + 2), JCSystem.CLEAR_ON_DESELECT);
				paramB = JCSystem.makeTransientByteArray((short) (lengthKey + 2), JCSystem.CLEAR_ON_DESELECT);
				paramField = JCSystem.makeTransientByteArray((short) lengthKey, JCSystem.CLEAR_ON_DESELECT);
				paramG = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1 + 2), JCSystem.CLEAR_ON_DESELECT);
				paramR = JCSystem.makeTransientByteArray((short) (lengthKey + 1 + 2), JCSystem.CLEAR_ON_DESELECT);
				paramW = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1 + 2), JCSystem.CLEAR_ON_DESELECT);
				paramK = 0x0000;
				paramAux = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1),JCSystem.CLEAR_ON_DESELECT);
				initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_DESELECT);
				initK = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_DESELECT);
				break;
				
			case JCSystem.MEMORY_TYPE_TRANSIENT_RESET:
				
				paramA = JCSystem.makeTransientByteArray((short) (lengthKey + 2), JCSystem.CLEAR_ON_RESET);
				paramB = JCSystem.makeTransientByteArray((short) (lengthKey + 2), JCSystem.CLEAR_ON_RESET);
				paramField = JCSystem.makeTransientByteArray((short) lengthKey, JCSystem.CLEAR_ON_RESET);
				paramG = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1 + 2), JCSystem.CLEAR_ON_RESET);
				paramR = JCSystem.makeTransientByteArray((short) (lengthKey + 1 + 2), JCSystem.CLEAR_ON_RESET);
				paramW = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1 + 2), JCSystem.CLEAR_ON_RESET);
				paramK = 0x0000;
				paramAux = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1),JCSystem.CLEAR_ON_RESET);
				initialized = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_RESET);
				initK = JCSystem.makeTransientBooleanArray((short)1,JCSystem.CLEAR_ON_RESET);
				break;
				
			default:
				break;
		}
		
		initField = false;
		initA = false;
		initB = false;
		initG = false;
		initR = false;
		initW = false;
	}
//#endif
		
	ECPublic(byte keyType, short length) {

		type = keyType;
		lengthKey = (short)(length / 8);

//#if $ant:JC_305 == true
		if ((length % 8) != 0x00){
			lengthKey++;
		}
//#endif
		
		// paramX = Length (2 bytes) + paramX (lengthKey bytes or (lengthKey + 1) bytes or (lengthKey * 2) + 1 bytes of length)
		paramA = new byte[(short) (lengthKey + 2)];
		paramB = new byte[(short) (lengthKey + 2)];
		paramField = new byte[(short) lengthKey];
		paramG = new byte[(short) ((lengthKey * 2) + 1 + 2)];
		paramR = new byte[(short) (lengthKey + 1 + 2)];
		paramW = new byte[(short) ((lengthKey * 2) + 1 + 2)];
		paramK = 0x0000;
		
		//Buffer auxiliar que antes estaba en RAM por performance, pero que pasamos a flash para no tener tanta perdida de trans
		//paramAux = JCSystem.makeTransientByteArray((short) ((lengthKey * 2) + 1),JCSystem.CLEAR_ON_RESET);
		paramAux = new byte[(short) ((lengthKey * 2) + 1)];
		
		initialized = new boolean[1];
		initK = new boolean[1];
		initField = false;
		initA = false;
		initB = false;
		initG = false;
		initR = false;
		initW = false;
	}

	/**
	 * **************************************************************************************************************
	 * Metodo : isInitialized Descripcion : Devuelve el estado de inicializacion de los parametros de la curva.
	 *			Se utiliza unicamente en KeyPair para la generacion de las claves de la curva.
	 *
	 * @return	: true , si los parametros de la curva estan inicializados : false , si no están inicializados 
	 **************************************************************************************************************
	 */
	protected boolean isInitializedParameter() {
		return ((initA & initB & initG & initR & initField));
	}
	
	/**
	 * **************************************************************************************************************
	 * Metodo : isInitialized Descripcion : Devuelve el estado de inicializacion
	 * de la clave.
	 *
	 * @return	: true , si la clave esta inicializada : false , si la clave no
	 * esta inicializada 
	 **************************************************************************************************************
	 */
	@Override
	public boolean isInitialized() {
		initialized[0] = (initW & initA & initB & initG & initR & initField);
		return (initialized[0]);
	}

	/**
	 * **************************************************************************************************************
	 */
	/* Metodo        : clearKey                                                                                      */
	/* Descripcion   : Limpia la clave y establece el estado de inicializacion a false.                              */
	/* Parametros    : Ninguno                                                                                       */
	/**
	 * **************************************************************************************************************
	 */
	@Override
	public void clearKey() {

		InternalNativoJavaCard.arrayFill(paramW, (short) 0,(short) paramW.length, (byte)0, false);
		InternalNativoJavaCard.arrayFill(paramA, (short) 0,(short) paramA.length, (byte)0, false);
		InternalNativoJavaCard.arrayFill(paramB, (short) 0,(short) paramB.length, (byte)0, false);
		InternalNativoJavaCard.arrayFill(paramG, (short) 0,(short) paramG.length, (byte)0, false);
		InternalNativoJavaCard.arrayFill(paramR, (short) 0,(short) paramR.length, (byte)0, false);
		InternalNativoJavaCard.arrayFill(paramField, (short) 0,(short) paramField.length, (byte)0, false);
		paramK = 0x0000;

		initialized[0] = false;
		initField = false;
		initW = false;
		initA = false;
		initB = false;
		initG = false;
		initR = false;
		initK[0] = false;
	}

	/**
	 * **************************************************************************************************************
	 * Metodo : getType Descripcion : Devuelve el tipo de clave
	 *
	 * @return	: Tipo de la clave
	 **************************************************************************************************************
	 */
	@Override
	public byte getType() {

		return (type);
	}

	/**
	 * *************************************************************************************************************
	 * Metodo : getSize Descripcion : Devuelve el tamano de la clave en numero
	 * de bits
	 *
	 * @return	: Tamano de la clave 
	 **************************************************************************************************************
	 */
	@Override
	public short getSize() {

//#if $ant:JC_305 == true
		if (lengthKey == (short) LENGTH_BYTES_FOR_521)
		{
			return KeyBuilder.LENGTH_EC_FP_521;
		}
		else
//#endif
		{
			return (short) (lengthKey * 8);
		}
	}

	/**
	 * ************************************************************************************************************
	 * Metodo : setKeyCipher. Descripcion : Pone el objeto Cipher que va a ser
	 * usado para descifrar los datos de la clave de entrada y los parametros de
	 * la clave en los metodos set.
	 *
	 * @param keyCipher : objeto Cipher de desencriptacion para desencriptar los
	 * datos clave de entrada.El parametro null indica que no se necesita
	 * desencriptar.
	 **************************************************************************************************************
	 */
	@Override
	public void setKeyCipher(Cipher keyCipher) {
		cipherObject = keyCipher;
	}

	/**
	 * **************************************************************************************************************
	 * Metodo : getKeyCipher. Descripcion : Devuelve el objeto Cipher que va a
	 * ser usado para descifrar los datos de la clave de entrada y los
	 * parametros de la clave en los metodos set.
	 *
	 * @return	: KeyCipher, el objeto Cipher que va a ser usado para descifrar
	 * los datos de la clave de entrada y los parametros de la clave en los
	 * metodos set.
	 **************************************************************************************************************
	 */
	@Override
	public Cipher getKeyCipher() {
		return (cipherObject);
	}

	/**
	 * **********************************************************************************************************************************
	 * Metodo : setW. Descripcion : Envia el valor de la clave publica.
	 *
	 * @param buffer : buffer de entrada
	 * @param offset : offset dentro del buffer de entrada
	 * @param length : longitud en bytes del valor de la clave
	 * @throws CryptoException**************************************************************************************************************
	 */
	@Override
	public void setW(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		// Si la longitud es 0
		if (length <= (short) 0x0000) {
			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {
			
		// Si no tiene el formato correspondiente (formato = 2 o 3 es compressed y formato = 4 es uncompressed)
			switch(buffer[offset]) {
				// Si la longitud es invalida (2 componentes mas el byte de compresion) o inconsistente con el tamanio del buffer
				case 0x02:
				case 0x03:
					if (length != (short) (lengthKey + 1)) {
						CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
					}
					/*//Se deberia dar ArrayIndexOutOfBoundsException, como por norma esta funcion solo puede dar CryptoException...
					//... se devolvera en el arrayCopy
					else if (length > (short)(buffer.length - offset)) {}*/
					break;
					
				// Si la longitud es invalida (1 componente mas el byte de compresion) o inconsistente con el tamanio del buffer
				case 0x04:
					if (length != (short) ((lengthKey * 2) + 1)) {
						CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
					}
					/*//Se deberia dar ArrayIndexOutOfBoundsException, como por norma esta funcion solo puede dar CryptoException...
					//... se devolvera en el arrayCopy
					else if (length > (short)(buffer.length - offset)) {}*/
					break;
		
				default:
					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
					break;
			}
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramW, (short) PARAM_VALUE, (short) length, (byte) 0x01);
			
		} else {

			try {
				// Se descifran los datos
				length = cipherObject.doFinal(buffer, offset, length, paramAux, (short)0);
				// Si no tiene el formato correspondiente (formato = 2 o 3 es compressed y formato = 4 es uncompressed)
				switch(paramAux[0]) {
					// Si la longitud es invalida (2 componentes mas el byte de compresion) o inconsistente con el tamanio del buffer
					case 0x02:
					case 0x03:
						if (length != (short) (lengthKey + 1)) {
							CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
						}
						/*//Se deberia dar ArrayIndexOutOfBoundsException, como por norma esta funcion solo puede dar CryptoException...
						//... se devolvera en el arrayCopy
						else if (length > (short)paramAux.length) {}*/
						break;

					// Si la longitud es invalida (1 componente mas el byte de compresion) o inconsistente con el tamanio del buffer
					case 0x04:
						if (length != (short) ((lengthKey * 2) + 1)) {
							CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
						}
						/*//Se deberia dar ArrayIndexOutOfBoundsException, como por norma esta funcion solo puede dar CryptoException...
						//... se devolvera en el arrayCopy
						else if (length > (short)paramAux.length) {}*/
						break;
			
					default:
						CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
						break;
				}
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramW, (short) PARAM_VALUE, (short) length, (byte) 0x01);

			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}
		
		paramW[0] = (byte)(length >> 8);
		paramW[1] = (byte) length;
		initW = true;
		
		isInitialized();
	}

	/**
	 * *************************************************************************************************************************************
	 * Metodo : getW. Descripcion : Devuelve el valor de la clave publica.
	 *
	 * @param buffer : buffer de salida
	 * @param offset : offset dentro del buffer de salida
	 * @return	: La longitud en bytes del valor publico
	 * @throws CryptoException**************************************************************************************************************
	 */
	@Override
	public short getW(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initW == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		// Obtenemos el offset al campo
        short lengthW = (short)(((short)paramW[0] << 8) | ((short)paramW[1] & 0x00FF));
		
		InternalNativoJavaCard.arrayCopy(paramW, (short) (short) 2, buffer, offset, (short) lengthW, (byte) 0x01);

		return (short) lengthW;
	}

	@Override
	public void setFieldFP(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if ((type != KeyBuilder.TYPE_EC_FP_PUBLIC) && (type != KeyBuilder.TYPE_EC_FP_PRIVATE) && 
			(type != KeyBuilder.TYPE_EC_FP_PRIVATE_TRANSIENT_RESET) && (type != KeyBuilder.TYPE_EC_FP_PRIVATE_TRANSIENT_DESELECT)) {

			CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
		}

		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {

			if (length != (short) lengthKey) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
			
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramField, (short) 0, (short) paramField.length, (byte) 0x01);

		} else {

			try {

				if ((length <= (short) 0x0000) || ((length = cipherObject.doFinal(buffer, offset, length, paramAux, (short)0)) > lengthKey)) {

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				
				//si no nos han metido todos los bytes rellenamos con ceros por la izquierda
				 if (length != lengthKey){
                    InternalNativoJavaCard.arrayFill(paramField, (short) 0, (short) paramField.length, (byte)0, false);
				}
			
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramField, (short) 0, (short) paramField.length, (byte) 0x01);

			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}
		
		initField = true;
		
		isInitialized();
	}

	@Override
	public void setFieldF2M(short e1, short e2, short e3) throws CryptoException {
		CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
	}

	@Override
	public void setFieldF2M(short e) throws CryptoException {
		CryptoException.throwIt(CryptoException.NO_SUCH_ALGORITHM);
	}
	@Override
	public void setA(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {

			if ((length <= (short) 0x0000) || (length > (short) lengthKey)) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//si no nos han metido todos los bytes rellenamos con ceros por la izquierda
            if (length != lengthKey){
                    InternalNativoJavaCard.arrayFill(paramA, (short) 0, (short) paramA.length, (byte)0, false);
            }
			
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramA, (short) (paramA.length - length), (short) length, (byte) 0x01);
			
		} else {

			try {

				if ((length <= (short) 0x0000) || ((length = cipherObject.doFinal(buffer, offset, length, paramAux, (short)0)) > lengthKey)) {

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				
				//si no nos han metido todos los bytes rellenamos con ceros por la izquierda
				 if (length != lengthKey){
                    InternalNativoJavaCard.arrayFill(paramA, (short) 0, (short) paramA.length, (byte)0, false);
				}
			
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramA, (short) (paramA.length - length), (short) length, (byte) 0x01);

			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		paramA[0] = (byte)(length >> 8);
		paramA[1] = (byte) length;
		
		initA = true;
		
		isInitialized();
	}

	@Override
	public void setB(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {

			if ((length <= (short) 0x0000) || (length > (short) lengthKey)) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}

			//si no nos han metido todos los bytes rellenamos con ceros por la izquierda
            if (length != lengthKey){
                    InternalNativoJavaCard.arrayFill(paramB, (short)0, (short)paramB.length, (byte)0, false);
            }
			
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramB, (short) (paramB.length - length), (short) length, (byte) 0x01);
			
		} else {

			try {

				if ((length <= (short) 0x0000) || ((length = cipherObject.doFinal(buffer, offset, length, paramAux, (short)0)) > lengthKey)) {

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				
				//si no nos han metido todos los bytes rellenamos con ceros por la izquierda
				 if (length != lengthKey){
                    InternalNativoJavaCard.arrayFill(paramB, (short) 0, (short)paramB.length, (byte)0, false);
				}
			
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramB, (short) (paramB.length - length), (short) length, (byte) 0x01);

			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		paramB[0] = (byte)(length >> 8);
		paramB[1] = (byte) length;
		
		initB = true;
		
		isInitialized();
	}

	@Override
	public void setG(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {
			
		// Si no tiene el formato correspondiente (formato = 2 o 3 es compressed y formato = 4 es uncompressed)
		if ((buffer[offset] < 0x02) || (buffer[offset] > 0x04)){

			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}
			
			if ((length <= (short) 0x0000) || (length > (short) ((lengthKey * 2) + 1))) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
						
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramG, (short) PARAM_VALUE, (short) length, (byte) 0x01);
		} else {

			try {

				if ((length <= (short) 0x0000) || ((cipherObject.doFinal(buffer, offset, length, paramAux, (short) 0)) > (short) ((lengthKey * 2) + 1))) {

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				
				// Si no tiene el formato correspondiente (formato = 2 o 3 es compressed y formato = 4 es uncompressed)
				if ((paramAux[0] < 0x02) || (paramAux[0] > 0x04)){

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
				
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramG, (short) PARAM_VALUE, (short) length, (byte) 0x01);
				
			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		paramG[0] = (byte)(length >> 8);
		paramG[1] = (byte) length;
		
		initG = true;
		
		isInitialized();
	}
	
	@Override
	public void setR(byte[] buffer, short offset, short length) throws CryptoException {
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		//Si el objeto Cipher asociado no es nulo se deben descrifrar los datos pasados
		if (cipherObject == null) {

			if ((length <= (short) 0x0000) || (length > (short) (lengthKey + 1))) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
			
			InternalNativoJavaCard.arrayCopy(buffer, (short) offset, paramR, (short) 2, (short) length, (byte) 0x01);
			
		} else {

			try {

				if ((length <= (short) 0x0000) || ((length = cipherObject.doFinal(buffer, offset, length, paramAux, (short)0)) > (short)(lengthKey + 1))) {

					CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
				}
							
				InternalNativoJavaCard.arrayCopy(paramAux, (short) 0, paramR, (short) 2, (short) length, (byte) 0x01);


			} catch (CryptoException e) {

				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}

		paramR[0] = (byte)(length >> 8);
		paramR[1] = (byte) length;
		
		initR = true;
		
		isInitialized();
	}

	@Override
	public void setK(short K) {
			
		paramK = K;

		initK[0] = true;
	}

	@Override
	public short getField(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initField == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}
		
		InternalNativoJavaCard.arrayCopy(paramField, (short) 0, buffer, offset, (short) paramField.length, (byte) 0x01);

		return ((short)  paramField.length);
	}

	@Override
	public short getA(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initA == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		// Obtenemos el offset al campo
        short lengthA = (short)(((short)paramA[0] << 8) | ((short)paramA[1] & 0x00FF));
		
		
		InternalNativoJavaCard.arrayCopy(paramA, (short) (paramA.length - lengthA), buffer, offset, (short) lengthA, (byte) 0x01);

		return ((short) lengthA);
	}

	@Override
	public short getB(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initB == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		// Obtenemos el offset al campo
        short lengthB = (short)(((short)paramB[0] << 8) | ((short)paramB[1] & 0x00FF));
		
		InternalNativoJavaCard.arrayCopy(paramB, (short) (paramB.length - lengthB), buffer, offset, (short) lengthB, (byte) 0x01);

		return ((short) lengthB);
	}

	@Override
	public short getG(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initG == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		// Obtenemos el offset al campo
        short lengthG = (short)(((short)paramG[0] << 8) | ((short)paramG[1] & 0x00FF));
		
		InternalNativoJavaCard.arrayCopy(paramG, (short) PARAM_VALUE, buffer, offset, (short) lengthG, (byte) 0x01);

		return (short) lengthG;
	}

	@Override
	public short getR(byte[] buffer, short offset) throws CryptoException {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (initR == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		// Obtenemos el offset al campo
        short lengthR = (short)(((short)paramR[0] << 8) | ((short)paramR[1] & 0x00FF));
		
		InternalNativoJavaCard.arrayCopy(paramR, (short) 2, buffer, offset, (short) lengthR, (byte) 0x01);

		return lengthR;
	}

	@Override
	public short getK() throws CryptoException {

		if (initK[0] == false) {

			CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);
		}

		return (short) paramK;
	}
//#if $ant:JC_305 == true
	@Override
	public void copyDomainParametersFrom(ECKey ecKey) throws CryptoException{
		
		short length;
		//BRs: V.PERT.ResultErrorSkip
		//BRs: V.PERT.ResultCheckSingleMSBFlip
		short invLength;
		
		if (ecKey == null){
			CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			
		}else{
			
			length = InternalNativoJavaCard.checkDomainParametersFrom();
			//BRs: V.PERT.ResultErrorSkip
			//BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
			invLength = InternalNativoJavaCard.getInvResult();
			
//			if (length < (short)0x0000){
//				chequeaResultado(length);
//			}
			chequeaResultado(length, invLength);
			
			if (this.lengthKey != length){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
			
			try{

				length = ecKey.getField(paramAux, (short) 0);
				this.setFieldFP(paramAux, (short) 0, length);

				length = ecKey.getA(paramAux, (short) 0);
				this.setA(paramAux, (short) 0, length);

				length = ecKey.getB(paramAux, (short) 0);
				this.setB(paramAux, (short) 0, length);

				length = ecKey.getG(paramAux, (short) 0);
				this.setG(paramAux, (short) 0, length);

				length = ecKey.getR(paramAux, (short) 0);
				this.setR(paramAux, (short) 0, length);

			}catch(CryptoException e){
				CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
			}
		}
		
		 
	 }
	
	/*****************************************************************************************************************/
    /* Metodos privados de la clase                                                                                  */
    /*****************************************************************************************************************/

	/**
	 *
	 * @param resul
	 */
	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
	//protected void chequeaResultado(short resul){
	protected void chequeaResultado(short resul, short invResul){

        switch(resul){
            case ((short)0xC000):
                throw(NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

            case ((short)0x9900):
                throw(ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

            case ((short)0x8800):
                CryptoException.throwIt(CryptoException.ILLEGAL_USE);

            case ((short)0xA000):
                CryptoException.throwIt(CryptoException.INVALID_INIT);

            case ((short)0xB000):
                CryptoException.throwIt(CryptoException.UNINITIALIZED_KEY);

            case ((short)0xD000):
                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);

			//BRs: V.PERT.ResultErrorSkip
            //BRs: V.PERT.ResultCheckSingleMSBFlip
            default:
                if(((resul & invResul) != 0) || ((resul | invResul) != (short)0xFFFF))
                {
                    throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
                }
        }
    }
//#endif	
}
