
package javacard.security;

import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase representa la clase interna del sistema para la generacion de numeros aleatorios.        */
/*********************************************************************************************************************/
class Random extends RandomData {

	//Constante para devolver las excepciones
	private static final byte NULL_POINTER_EXCEPTION = (byte) 0x05;
	private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	// Para almacenar que algoritmo se requiere
	protected byte algoritmo;


	Random(byte algorithm) {
		algoritmo = algorithm;
	}


	/*****************************************************************************************************************/
	/* Metodo        : generateData                                                                                  */
	/* Descripcion   : Genera un numero aleatorio copiandose en el buffer pasado como parametro desde el offset y    */
	/*                 y longitud indicadas.                                                                         */
	/* Parametros    :                                                                                               */
	/*  buffer       : Referencia al buffer sobre el que copiar el numero aleatorio.                                 */
	/*  offset       : Offset dentro del buffer a partir de donde se debe copiar el numero de aleatorio.             */
	/*  length       : Longitud del numero aleatorio a generar.                                                      */
	/*****************************************************************************************************************/
        //BRs: V.PERT.SkipRandomNextBytes
	public void generateData(byte[] buffer, short offset, short length) {

		short res = (short) 0xC33C;
        short checkSec = (short)0;

        // Si las comprobaciones del offset y la longitud no se cumplen lanzamos excepcion (new)
        if((offset < (short)0) || ((short)(offset + length) > (short)buffer.length))
        {
            //CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
        }

		// Si la longitud es 0, lanzamos excepcion. Modificacion Release 6
		if (length == (short) 0)
        {
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
		}

		// Firewall Java Card
		InternalNativoJavaCard.accesoGrupo2Native(buffer);

        //BRs: V.PERT.SkipRandomNextBytes
        checkSec = (short)(offset ^ length);
                
		//res = InternalNativoJavaCard.generateData(buffer, offset, length, algoritmo);
        res = InternalNativoJavaCard.generateData(buffer, offset, length, checkSec);

		if (res == (short) 0xA55A || res == (short) 0xC000 || res == (short) 0x9900) {
			switch (res) {

				case ((short) 0xC000):

					throw (NullPointerException) InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);

				case ((short) 0x9900):

					throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);

				case ((short) 0xA55A):
					return;

				default:
					InternalNativoJavaCard.securityAlarm();
			}
		} else {
			InternalNativoJavaCard.securityAlarm();
		}
	}


	/*****************************************************************************************************************/
	/* Metodo        : setSeed                                                                                       */
	/* Descripcion   : Establece la semilla para generar los numeros aleatorios.                                     */
	/* Parametros    :                                                                                               */
	/*  buffer       : Referencia al buffer donde se encuentra la semilla del numero aleatorio.                      */
	/*  offset       : Offset dentro del buffer a partir de donde se debe obtener la semilla.                        */
	/*  length       : Longitud de la semilla.                                                                       */
	/*****************************************************************************************************************/
	public void setSeed(byte[] buffer, short offset, short length) {

		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
		
		if (buffer == null) {

			throw (NullPointerException) InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
		}

		if (offset < (short) 0 || length < (short) 0 || (short) (offset + length) < (short) 0 || (short) (offset + length) > buffer.length) {

			throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
		}
	}
		
// Version 3.0.5
//#if $ant:JC_305 == true	
	public byte getAlgorithm() {
        return(algoritmo);
    }
	
    public short nextBytes(byte[] buffer, short offset, short length) {
//        NativeMethods.sensitiveResultSetTagValUnassigned();
//        
        //BRs: V.PERT.SkipRandomNextBytes
        short checkSec = 0;
        checkSec = (short)(offset ^ length);
        
        if ((offset < (short)0) || (offset >= (short)buffer.length) || (length < (short)0) || ((short)(offset + length) > (short)buffer.length)) {
            //CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
            throw (ArrayIndexOutOfBoundsException) InternalNativoJavaCard.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
        }
        
        generateData(buffer, offset, length);
        
        if( (checkSec != (short)(offset ^ length)) || ((short)(checkSec ^ offset ^ length) != (short)0))
        {
            CryptoException.throwIt(CryptoException.ILLEGAL_VALUE);
        }
//        
//        NativeMethods.sensitiveResultSet((short)(offset+length));
        return (short)(offset+length);
    }	
//#endif	

}
