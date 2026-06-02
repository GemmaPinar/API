package javacard.security;

import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase implementa la clase abstracta Signature cuando no se requiere que este objeto sea        */
/*               compartido.                                                                                         */
/*********************************************************************************************************************/
class NormalSignatureRSA_PSS extends NormalSignatureRSA {

    //Constantes para bufferDatos
    protected static final short  offsetSalt = 2;
    protected static final short  sizeSalt = 2;

    //variable con el tamano del Salt
    protected byte saltSize;		

    /*****************************************************************************************************************/
    /* Metodo        : Constructor                                                                                   */
    /* Parametros    :                                                                                               */
    /*  algorithm    : Tipo de algoritmo que se usara.                                                               */
    /*****************************************************************************************************************/
// Version 3.0.5
//#if $ant:JC_305 == true	
    NormalSignatureRSA_PSS(byte algorithm, byte messAlg, byte padAlg){		
        super(algorithm, messAlg, padAlg);
        
        switch(messAlg){
            case MessageDigest.ALG_MD5:
                saltSize = (byte)16;
                break;           
            case MessageDigest.ALG_SHA:
                saltSize = (byte)20;
                break;
            case MessageDigest.ALG_SHA_224:
                saltSize = (byte)28;
                    break;
            case MessageDigest.ALG_SHA_256:
                saltSize = (byte)32;
                    break;
            case MessageDigest.ALG_SHA_384:
                saltSize = (byte)48;
                    break;
            case MessageDigest.ALG_SHA_512:
                saltSize = (byte)37;
                break;     
            default:
                CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }
	}
//#else
    NormalSignatureRSA_PSS(byte algorithm){
        super(algorithm);
        
        switch(algorithm){
            case Signature.ALG_RSA_MD5_PKCS1_PSS:
                saltSize = (byte)16;
                break;           
            case Signature.ALG_RSA_SHA_PKCS1_PSS:
                saltSize = (byte)20;
                break;
            case Signature.ALG_RSA_SHA_224_PKCS1_PSS:
                saltSize = (byte)28;
                    break;
            case Signature.ALG_RSA_SHA_256_PKCS1_PSS:
                saltSize = (byte)32;
                    break;
            case Signature.ALG_RSA_SHA_384_PKCS1_PSS:
                saltSize = (byte)48;
                    break;
            case Signature.ALG_RSA_SHA_512_PKCS1_PSS:
                saltSize = (byte)37;
                break;       
            default:
                 CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            }
    }
//#endif		
    
    /*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto <code>Signature</code> con la clave <code>Key</code>. Este metodo     */
    /*                    debe ser usado para los algoritmos que no necesitan parametros de inicializacion           */
    /*                    o usan valores por defecto.                                                                */
    /*                    Nota:<ul>                                                                                  */
    /*                         <li>DES y triple DES usaran como semilla inicial 0 si este metodo es usado</ul>       */
    /* Parametros       :                                                                                            */
    /*  theKey          : objeto Key para firmar o verificar.                                                        */
    /*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
    /*****************************************************************************************************************/
    public void init(Key theKey, byte theMode) throws CryptoException{

        initInterno(theKey, theMode);

        //Rellenamos la semilla con el tamano del salt
        InternalNativoJavaCard.setShort(bufferDatos, (short)offsetSalt, (short)saltSize);
        
    }

    /*****************************************************************************************************************/
    /* Metodo           : init.                                                                                      */
    /* Descripcion      : Inicializa el objeto <code>Signature</code> con la clave <code>Key</code> y los            */
    /*                    parametros especificos.                                                                    */
    /*                    Nota:<ul>                                                                                  */
    /*                         <li>DES y triple DES esperan un array de bytes de longitud 8 como semilla             */
    /*                         inicial en <code>bArray</code>.                                                       */
    /*                         <li>RSA y DSA lanzaran <code>CryptoException.ILLEGALVALUE.</ul>                       */
    /* Parametros       :                                                                                            */
    /*  theKey          : objeto Key para firmar o verificar.                                                        */
    /*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
    /*  bArray          : byte array que contiene la informacion de inicializacion del algoritmo especificado.       */
    /*  bOff            : offset dentro de bArray donde comienza la informacion.                                     */
    /*  bLen            : longitud en bytes de los datos del algorimo especificado.                                  */
    /*****************************************************************************************************************/
    public void init(Key theKey, byte theMode, byte[] bArray, short bOff, short bLen) throws CryptoException{

        // Pasamos el salt. Para PSS el valor de bLen solo puede ser 2
        if(bLen != 2){
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }

        initInterno(theKey, theMode);

        // Copia atomica
        InternalNativoJavaCard.arrayCopy(bArray, bOff, bufferDatos,(short)offsetSalt,(short)sizeSalt,(byte)0x01);
        
    }

    /*****************************************************************************************************************/
    /* Metodo           : initInterno.                                                                               */
    /* Descripcion      :                                                                                            */
    /* Parametros       :                                                                                            */
    /*  theKey          : objeto Key para firmar o verificar.                                                        */
    /*  theMode         : modo, MODE_SIGN o MODE_VERIFY.                                                             */
    /*****************************************************************************************************************/
    private void initInterno(Key theKey, byte theMode){

        short resul;

        resul = InternalNativoJavaCard.initRSA();
		//BRs: V.PERT.ResultErrorSkip
        //BRs: V.PERT.ResultCheckSingleMSBFlip v2.0
        short invResul = InternalNativoJavaCard.getInvResult();

        //Comprobamos si nos devuelve alguna excepcion
//        if (resul<(short)0x0000){
//            chequeaResultado(resul);
//        }
		chequeaResultado(resul, invResul);
    }
    
}