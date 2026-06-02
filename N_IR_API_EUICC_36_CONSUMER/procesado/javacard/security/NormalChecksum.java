package javacard.security;


import mmar.nativojc.*;
import javacard.framework.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase es la base para los algoritmos CRC. Las implementaciones de los algoritmos Checksum      */
/*               deben extender esta clase e implementar todos los metodos abstractos.                               */
/*               Un fallo de alimentacion o un reset de la tarjeta provoca el reseteo del objeto Checksum a su       */
/*               estado inicial.                                                                                     */
/*********************************************************************************************************************/
class NormalChecksum extends Checksum {
	
    // Array donde vamos a almacenar los CRC parciales y el inicial
    private byte[]  arrayChecksum;
    // Campo que almacena el algoritmo del objeto
    private byte    algoritmo;
   

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*****************************************************************************************************************/
    NormalChecksum(byte algorithm) {
        // Creamos un array para almacenar los CRC parciales y el inicial
        arrayChecksum = JCSystem.makeTransientByteArray((short)5,JCSystem.CLEAR_ON_RESET);

        // Almacenamos el algoritmo del objeto
        algoritmo = algorithm;
    }

    
    /*****************************************************************************************************************/
    /* Metodo        : init.                                                                                         */
    /* Descripcion   : Resetea e inicializa el objeto Checksum con el algoritmo especificado en los parametros.      */
    /* Parametros    :                                                                                               */
    /*  bArray       : byte array que contiene elalgoritmo para la inicializacion.                                   */
    /*  bOff         : offset dentro del array donde comienzan los datos del algoritmo especificado.                 */
    /*  bLen         : Longitud de los datos.                                                                        */
    /*****************************************************************************************************************/
    public void init(byte[] bArray, short bOff, short bLen)throws CryptoException{

        if (InternalNativoJavaCard.initChecksum() < 0){
            // Lanzamos excepcion
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }

    }

    /*****************************************************************************************************************/
    /* Metodo        : getAlgoritm.                                                                                  */
    /* Descripcion   : Obtiene el algoritmo Checksum.                                                                */
    /* Parametros    : Ninguno                                                                                       */
    /* Retorna       : El codigo del algoritmo                                                                       */
    /*****************************************************************************************************************/
    public byte getAlgorithm(){
    	
        return(algoritmo);
    }

    /*****************************************************************************************************************/
    /* Metodo        : doFinal.                                                                                      */
    /* Descripcion   : Genera un CRC checksum de todos/los detos de entrada. El generador de CRC procesa los datos de*/
    /*                 entrada (inBuff)comenzando con el byte en el offset especificado y continuando hasta cubrir la*/
    /*                 longitud especificada.Dentro de cada byte se procede del bit menos significativo al mas       */
    /*                 significativo                                                                                 */
    /* Parametros    :                                                                                               */
    /*  inBuff       : Buffer de entrada para los datos a ser comprobados                                            */
    /*  inOffset     : El offset de inBuffer a partir del cual comenzar                                              */
    /*  inLength     : Bytes a comprobar                                                                             */
    /*  outBuff      : Buffer de salida, puede ser el mismo que el de entrada                                        */
    /*  outOffset    : El offset de outBuffer a partir del cual comenzar                                             */
    /* Retorna       : Numero de bytes de checksum de salida en outBuffer                                            */
    /*****************************************************************************************************************/
    public short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset){

        // LLamamos al nativo que calcula el CRC de los datos de entrada
        InternalNativoJavaCard.generaCRC((byte)5);
        // Devolovemos los datos guardados en el buffer de salida
        return((short)(algoritmo * 2));

    }

    /*****************************************************************************************************************/
    /* Metodo        : update.                                                                                       */
    /* Descripcion   : Acumula el checksum parcial de los datos de entrada. El generador de CRC procesa los datos de */
    /*                 entrada (inBuff)comenzando con el byte en el offset especificado y continuando hasta cubrir la*/
    /*                 longitud especificada.Dentro de cada byte se procede del bit menos significativo al mas       */
    /*                 significativo.                                                                                */
    /*                 Este metodo necesita el almacenamiento temporal de los resultados intermedios. Esta situacion */
    /*                 podria provocar mayor consumo de recursos y un rendimiento ralentizado. Por tanto, este metodo*/
    /*                 solo deberia usarse si todos los datos de entrada solicitados para el checksum no estan       */
    /*                 disponibles en un byte array.Se recomienda el metodo doFinal siempre que sea posible          */
    /* Parametros    :                                                                                               */
    /*  inBuff       : Buffer de entrada para los datos a ser comprobados                                            */
    /*  inOffset     : El offset de inBuffer a partir del cual comenzar                                              */
    /*  inLength     : Bytes a comprobar                                                                             */
    /*****************************************************************************************************************/
    public void update(byte[] inBuff, short inOffset, short inLength){

        // LLamamos al nativo que calcula el CRC de los datos de entrada
        InternalNativoJavaCard.generaCRC((byte)3);

    }


}

