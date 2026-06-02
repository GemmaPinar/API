package javacard.security;

import javacard.framework.*;
import mmar.nativojc.*;

class NormalMessageDigest extends InitializedMessageDigest{
	
// Version 3.0.5
//#if $ant:JC_305 == true	
	//Constante para devolver las excepciones
    protected static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    protected static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
//#endif
	//BRs: V.PERT.ResultErrorSkip
    //BRs: V.PERT.ResultCheckSingleMSBFlip
    // Constante que indica el indice dentro de la tabla de excepciones
    protected static final byte SECURITY_EXCEPTION = (byte)0x06;

    // Variable donde se guarda el bloque para hacer el hash
    protected byte[] origenResultadoHash;
    //Variable para inidcar si esta inicalizado la funcion hash
    protected byte[] inicializado;
    //Variable que guarda el valor del algoritmo
    protected byte algoritmo;
    // Variable para almacenar la longitud del Hash
    protected byte longitud;

    // Constructor.
    NormalMessageDigest ( byte algorithm){

        inicializado = JCSystem.makeTransientByteArray((short)1,JCSystem.CLEAR_ON_RESET);
        // Ponemos a uno este campo, para indicar que el objeto ha sido inicializado
        inicializado[0] = (byte)1;
        algoritmo=algorithm;
    }


    /*Devuelve el algoritmo MessageDigest.*/
    public byte getAlgorithm(){

        return(algoritmo);
    }


    /*Devuelve la longitud de bytes del hash.*/
    public byte getLength(){

        return(longitud);
    }


    /*Genera un hash de todos/ultimos datos de entrada.*/
    public short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset){

        return(InternalNativoJavaCard.hashNative((byte)5));
    }


    /*update*/
    public void update(byte[] inBuff, short inOffset, short inLength){

        InternalNativoJavaCard.hashNative((byte)3);
        return;
    }


    /*Resetea el objeto MessageDigest a su estado inicial para un uso posterior*/
    public void reset(){

        // Rellenamos a ceros el array auxiliar que contiene los datos de entrada parciales
        // y los resultados parciales
        InternalNativoJavaCard.arrayFill(origenResultadoHash, (short)0, (short)origenResultadoHash.length, (byte)0, false);
    }
	
// Version 3.0.5
//#if $ant:JC_305 == true	
	public void setInitialDigest(byte[] initialDigestBuf, short initialDigestOffset, 
			short initialDigestLength, byte[] digestedMsgLenBuf, 
			short digestedMsgLenOffset, short digestedMsgLenLength) throws CryptoException 
	{
		short res;
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip
        short invRes;
		
		//7 = 6(numero de parametros) + 1(handle del objeto)
		res = InternalNativoJavaCard.hashNative((byte)7);
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
		invRes = InternalNativoJavaCard.getInvResult();
		
//		if (res<(short)0x0000){
//                chequeaResultado(res);
//        }
		chequeaResultado(res, invRes);

		return;
	}
	
	
	/*****************************************************************************************************************/
    /* Metodos privados de la clase                                                                                  */
    /*****************************************************************************************************************/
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
