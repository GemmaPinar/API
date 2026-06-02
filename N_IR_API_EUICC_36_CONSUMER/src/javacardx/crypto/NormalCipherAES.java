package javacardx.crypto;

import javacard.security.*;
import mmar.nativojc.*;
import javacard.framework.*;

/*********************************************************************************************************************/
/* Descripcion : La clase NormalCipherAES implementa la clase abstracta Cipher cuando no se requiere que este objeto    */
/*               sea compartido.                                                                                     */
/*                                                                                                                   */
/* @Ver Cipher                                                                                                       */
/*********************************************************************************************************************/
class NormalCipherAES extends Cipher {

    //Constante para devolver las excepciones
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    private static final byte SECURITY_EXCEPTION = (byte)0x06;

    /** Para almacenar que algoritmo se requiere */
    protected byte algoritmo;

    //para almacenar la longitud en bytes de la firma
    protected short longitudFirma;
	
// Version 3.0.5
//#if $ant:JC_305 == true	
	/** Para almacenar que algoritmo tipo cipher se requiere */
    protected byte cipherAlgorithm;

	/** Para almacenar que padding se requiere */
    protected byte paddingAlgorithm;
//#endif
    /** Almacenara update + longParcial + semilla + resParcial (1+1+16+32) **/
    protected byte[] bufferDatos;

    /** Para saber si el objeto cipher esta inicializado + clave + modo + tipoCifrado*/
    protected byte[] datosInit;   

    /*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Parametros    :                                                                                               */
    /*  algorithm    : tipo de algoritmo que se usara.                                                               */
    /*****************************************************************************************************************/
// Version 3.0.5
//#if $ant:JC_305 == true	
    NormalCipherAES(byte algorithm, byte ciphAlg, byte padAlg){
//#else
    NormalCipherAES(byte algorithm){
//#endif
  
        bufferDatos = JCSystem.makeTransientByteArray((short)(1+1+16+32),JCSystem.CLEAR_ON_RESET);
//EMV_RAM
//#if $ant:EMV_RAM == true
        if(InternalNativoJavaCard.instalandoVMPA() == true){
            datosInit = JCSystem.makeTransientByteArray((short)5,JCSystem.CLEAR_ON_RESET);
        }
        else{
//#endif
            datosInit = new byte[5];
//EMV_RAM
//#if $ant:EMV_RAM == true
        }
//#endif
        
        algoritmo = algorithm;
        longitudFirma = 16;
// Version 3.0.5
//#if $ant:JC_305 == true
    cipherAlgorithm = ciphAlg;	
    paddingAlgorithm = padAlg;
//#endif
    }


    /*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto <code>Cipher</code> con la clave <code>Key</code>. Este mnetodo       */
    /*                    debe ser usado para los algoritmos que no necesitan parametros de inicializacion           */
    /*                    o usan valores por defecto.                                                                */
    /*                    Nota:<ul>                                                                                  */
    /*                       <li>DES y triple DES usaran como semilla inicial 0 si este metodo es usado</ul>         */
    /* Parametros       :                                                                                            */
    /*  theKey          : clave a usar para cifrar o descifrar.                                                      */
    /*  theMode         : modo <code>DECRYPT</code o <code>ENCRYPT</code>>.                                          */
    /*****************************************************************************************************************/
    public void init(Key theKey, byte theMode) throws CryptoException{

		short resul = InternalNativoJavaCard.initCipherAES((byte)2);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();
		
        //Comprobamos si nos devuelve alguna excepcion
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
		
    }


    /*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto Cipher con la clave indicada en el parametro y los parametros         */
    /*                    especificados.                                                                             */
    /*                    Nota:<ul>                                                                                  */
    /*                      <li>DES y triple DES esperan un array de bytes de longitud 8 como semilla                */
    /*                      inicial en <code>bArray</code>.                                                          */
    /*                     <li>RSA y DSA lanzaran <code>CryptoException.ILLEGALVALUE.</ul>.                          */
    /* Parametros       :                                                                                            */
    /*  theKey          : objeto Key para firmar o verificar.                                                        */
    /*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
    /*  bArray          : byte array que contiene la informacion de inicializacion del algoritmo especificado.       */
    /*  bOff            : offset dentro de bArray donde comienza la informacion.                                     */
    /*  bLen            : longitud en bytes de los datos del algorimo especificado.                                  */
    /*****************************************************************************************************************/
    public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException{

        short resul = InternalNativoJavaCard.initCipherAES((byte)5);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

        //Comprobamos si nos devuelve alguna excepcion
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
    }


    /*****************************************************************************************************************/
    /* Metodo           : getAlgorithm.                                                                              */
    /* Descripcion      : Obtiene el algoritmo Cipher.                                                               */
    /* Parametros       : Ninguno.                                                                                   */
    /* Retorna          : codigo del algoritmo.                                                                      */
    /*****************************************************************************************************************/
    public byte getAlgorithm(){

        return(algoritmo);
    }


    /*****************************************************************************************************************/
    /* Metodo           : doFinal.                                                                                   */
    /* Descripcion      : Genera el cifrado o el descifrado de todos o los ultimos datos de entrada.                 */
    /* Parametros       :                                                                                            */
    /*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
    /*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
    /*  inLength        : bytes a firmar.                                                                            */
    /*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
    /*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
    /* Retorna          : numero de bytes de salida en outBuff.                                                      */
    /*****************************************************************************************************************/
    public short doFinal(byte[] inBuff,  short inOffset, short inLength,
                         byte[] outBuff, short outOffset) throws CryptoException {

        short res = InternalNativoJavaCard.gestionCipherDES_AES(true);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();
		
//        if(res<(short)0x0000){
//            chequeaResultado(res);
//        }
		chequeaResultado(res, invRes);
        
        //Devolvemos resultado
        return(res);
    }


    /*****************************************************************************************************************/
    /* Metodo           : update.                                                                                    */
    /* Descripcion      : Acumula el cifrado o el descifrado de los datos de entrada.                                */
    /* Parametros       :                                                                                            */
    /*  inBuff          : buffer de entrada para los datos a firmar.                                                 */
    /*  inOffset        : offset dentro de inBuff a partir del cual estan los datos.                                 */
    /*  inLength        : bytes a firmar.                                                                            */
    /*  outBuff         : buffer de salida, puede ser el mismo que el de entrada.                                    */
    /*  outOffset       : offset dentro de outBuff a partir del cual estan los datos.                                */
    /* Retorna          : numero de bytes de salida en outBuff.                                                      */
    /*****************************************************************************************************************/
    public short update(byte[] inBuff,  short inOffset, short inLength, byte[] outBuff, short outOffset) throws CryptoException{

        short res = InternalNativoJavaCard.gestionCipherDES_AES(false);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invRes = InternalNativoJavaCard.getInvResult();
		
//        if(res<(short)0x0000){
//            chequeaResultado(res);
//        }
		chequeaResultado(res, invRes);

        //Devolvemos resultado
       	return (res);
    }

// Version 3.0.5
//#if $ant:JC_305 == true
    public byte getCipherAlgorithm() {
        return cipherAlgorithm;
    }

    public byte getPaddingAlgorithm() {
        return paddingAlgorithm;
    }
//#endif		
	
    ////////////////////
    //Metodos internos//
    ////////////////////

    /**********************************************************************************************/
	/* Metodo      : chequeaResultado															  */
    /* Descripcion : Chequea el resultado de entrada											  */
    /* Parametros:                                                                                */
    /*      res -  Valor de entrada a chequear                                                    */
    /* Salida: Lanza excepcion si la hay, si no devuelve el valor de entrada                      */
    /**********************************************************************************************/
	//BRs: V.PERT.ResultErrorSkip
	//BRs: V.PERT.ResultCheckSingleMSBFlip
    //private void chequeaResultado (short res){
	private void chequeaResultado (short res, short invRes){

        switch(res){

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
                if(((res & invRes) != 0) || ((res | invRes) != (short)0xFFFF))
                {
                    throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
                }
        }

    }
	
}
