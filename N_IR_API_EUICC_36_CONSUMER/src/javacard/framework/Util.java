
package javacard.framework;

import  mmar.nativojc.*;


/*********************************************************************************************************************/
/* Descripcion : Esta clase contiene funciones de utilidad comun.                                                    */
/*               Algunos de estos metodos se implementan de manera nativa para mejorar el funcionamiento del sistema.*/
/*               Todos los metodos de esta clase son metodos estaticos.                                              */
/*               Algunos metodos de Util como arrayCopy, arrayCopyNonAtomic, arraFillNonAtomic y setShort, se        */
/*               refieren a la persistencia de los objetos array.                                                    */
/*********************************************************************************************************************/
public class Util{

    //Mascaras internas para indentificar el codigo de razon de las posibles TransactionException a lanzar.
    /* Las quitamos px ya no hacen falta
    private static final short  ERROR             = (short)0x8000;
    private static final short  BUFFER_FULL       = (short)0xA000;
    private static final short  NULL_POINTER_EXC  = (short)0xC000;
    private static final short  ARRAY_IND_OUT_EXC = (short)0x9000;
    */
    //Constantes para indicar si se desea hacer un arrayCopy atomicamente o  no.

    //Copia no atomica.
    private static final byte  NO_ATOMICO        = (byte)0x00;

    //Copia atomica.
    private static final byte  ATOMICO           = (byte)0x01;

    //Constantes para los tipos de excepcion
    /* Las quitamos px ya no hacen falta
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;
    private static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte)0x01;
    private static final byte SECURITY_EXCEPTION = (byte)0x06;
		*/



    /*****************************************************************************************************************/
    /* Metodo       : Constructor                                                                                    */
    /*****************************************************************************************************************/
    private Util(){
    }

    /*****************************************************************************************************************/
    /* Metodo              :  checkExceptions.                                                                       */
    /* Descripcion         :  Verifica si se ha producido alguna exception (bit15 a 1) en la ejecucion de algun      */
    /*                        metodo nativo de la clase Util.                                                        */
    /*                                                                                                               */
    /*                        El tipo de TransactionException a lanzar depende de los a bits activos en el byte alto */
    /*                        del valor short pasado como parametro:                                                 */
    /*                        Si bit13 = 1 se lanza una TransactionException con codigo de error BUFFER_FULL.        */
    /*                                                                                                               */
    /*                        Si el bit15 = 1 y el bit13 != 1 se lanza una SecurityException                         */
    /*                                                                                                               */
    /*                        Si el bit15 != 1 no se lanza ninguna excepcion, lo cual significara que no             */
    /*                        se ha producido ningun error en la ejecucion de ningun metodo nativo de la clase Util. */
    /* Parametros          :                                                                                         */
    /*  result             :  Valor de retorno de cualquier metodo de la capa nativa relacionada con la clase Util.  */
    /*****************************************************************************************************************/
/*    private static void checkExceptions(short result) throws TransactionException{

	    if (result == (short)-1){
	        return;
	    }

	    if ((result & ERROR) == ERROR){

        	if ((result & BUFFER_FULL) == BUFFER_FULL){

        	    TransactionException.throwIt(TransactionException.BUFFER_FULL);
        	}
        	if ((result & NULL_POINTER_EXC) == NULL_POINTER_EXC){

                throw (NullPointerException)InternalNativo.getSystemException(NULL_POINTER_EXCEPTION);
        	}
        	if ((result & ARRAY_IND_OUT_EXC) == ARRAY_IND_OUT_EXC){

                throw (ArrayIndexOutOfBoundsException)InternalNativo.getSystemException(ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION);
        	}
        	else{

                throw (SecurityException)InternalNativo.getSystemException(SECURITY_EXCEPTION);
        	}
	    }
    }
*/

    /*****************************************************************************************************************/
    /* Metodo                         : arrayCopy.                                                                   */
    /* Descripcion                    : Copia desde un array origen a partir de un determinado offset, en un array   */
    /*                                  destino tambien a partir de un determinado offset,los length bytes indicados */
    /*                                  de forma atomica.                                                            */
    /* Parametros                     :                                                                              */
    /*  src                           : Objeto array de bytes de origen.                                             */
    /*  srcOff                        : Offset dentro del array de bytes de origen.                                  */
    /*  dest                          : Objeto array de bytes de destino.                                            */
    /*  destOff                       : Offset dentro del array de bytes de destino.                                 */
    /*  length                        : Longitud de datos a copiar.                                                  */
    /* Retorna                        :                                                                              */
    /*  destOff+length                : Si no se ha producido ningun error.                                          */
    /*****************************************************************************************************************/
    public static final short arrayCopy(byte[] src,  short srcOff,
                    					byte[] dest, short destOff,
					                    short length) throws ArrayIndexOutOfBoundsException,
                            							     NullPointerException,
							                                 TransactionException{

      /*
    	short result = (short)InternalNativo.arrayCopy(src, srcOff, dest, destOff, length, ATOMICO);

	    checkExceptions((short)result);

    	return((short)result);
    	*/
    	// optimizacion: evitamos comprobar las excepciones en java, las comprobamos en C
    	return((short)InternalNativoJavaCard.arrayCopy(src, srcOff, dest, destOff, length, ATOMICO));
    }

    /*****************************************************************************************************************/
    /* Metodo                         : arrayCopyNonAtomic.                                                          */
    /* Descripcion                    : Copia desde un array origen a partir de un determinado offset, en un array   */
    /*                                  destino tambien a partir de un determinado offset,los length bytes indicados */
    /*                                  de forma no atomica.                                                         */
    /* Parametros                     :                                                                              */
    /*  src                           : Objeto array de bytes de origen.                                             */
    /*  srcOff                        : Offset dentro del array de bytes de origen.                                  */
    /*  dest                          : Objeto array de bytes de destino.                                            */
    /*  destOff                       : Offset dentro del array de bytes de destino.                                 */
    /*  length                        : Longitud de datos a copiar.                                                  */
    /* Retorna                        :                                                                              */
    /*  destOff+length                : Si no se ha producido ningun error.                                          */
    /*****************************************************************************************************************/
    public static final short arrayCopyNonAtomic(byte[] src,  short srcOff,
                        						 byte[] dest, short destOff,
						                         short length) throws ArrayIndexOutOfBoundsException,
                                								      NullPointerException{


      /*
    	short result = (short)InternalNativo.arrayCopy(src, srcOff, dest, destOff, length, NO_ATOMICO);

	    checkExceptions((short)result);

    	return((short)result);
    	*/
    	return((short)InternalNativoJavaCard.arrayCopy(src, srcOff, dest, destOff, length, NO_ATOMICO));

    }

// Version 3.0.5
//#if $ant:JC_305 == true	
    /**
     * Fills the byte array beginning at the specified
     * position, for the specified length with the specified byte value.
     * <p>
     * Note:
     * <ul>
     * <li><em>If </em><code>bOff</code><em> or </em><code>bLen</code><em> parameter
     * is negative an </em><code>ArrayIndexOutOfBoundsException</code><em> exception is thrown.</em>
     * <li><em>If </em><code>bOff+bLen</code><em> is greater than </em><code>bArray.length</code><em>, the length
     * of the </em><code>bArray</code><em> array an </em><code>ArrayIndexOutOfBoundsException</code><em> exception is thrown.</em>
     * <li><em>If </em><code>bArray</code><em> parameter is </em><code>null</code><em>
     * a </em><code>NullPointerException</code><em> exception is thrown.</em>
     * <li><em>The </em><code>bLen</code><em> parameter is not constrained by the atomic commit capacity limitations.</em>
     * <li><em>The fill operation is subject to atomic commit capacity limitations.
     *     If the commit capacity is exceeded, no filling is performed and a </em><code>TransactionException</code><em>
     *     exception is thrown.</em></li>
     * </ul>
     * <p />
     * In addition to returning a {@code short} result, this method sets the
     * result in an internal state which can be rechecked using assertion methods
     * of the {@link javacardx.security.SensitiveResult SensitiveResult} class,
     * if supported by the platform.
     * 
     * @param bArray
     *            the byte array
     * @param bOff
     *            offset within byte array to start filling bValue into
     * @param bLen
     *            byte length to be filled
     * @param bValue
     *            the value to fill the byte array with
     * @return <code>bOff+bLen</code>
     * @exception java.lang.ArrayIndexOutOfBoundsException
     *                if the fill operation would cause access of data outside
     *                array bounds
     * @exception java.lang.NullPointerException
     *                if bArray is <code>null</code>
     * @exception javacard.framework.TransactionException
     *                if filling would cause the commit capacity to be exceeded
     * @see javacard.framework.JCSystem#getUnusedCommitCapacity()
     *      JCSystem.getUnusedCommitCapacity()
     * @since 3.0.5
     */
	public static final short arrayFill(byte[] bArray, short bOff, short bLen, byte bValue) throws ArrayIndexOutOfBoundsException,
			NullPointerException {
		return ((short) InternalNativoJavaCard.arrayFill(bArray, bOff, bLen, bValue, true));
	}	
//#endif	

    /*****************************************************************************************************************/
    /* Metodo                         : arrayFillNonAtomic.                                                          */
    /* Descripcion                    : Rellena todo el array de bytes (no-atomicamente) comenzando en la posicion   */
    /*                                  especificada (bOff), por la longitud especificada (bLen) y con el valor      */
    /*                                  especificado.                                                                */
    /* Parametros                     :                                                                              */
    /*  bArray                        : Objeto array de bytes de origen.                                             */
    /*  bOff                          : Offset dentro del array de bytes de origen.                                  */
    /*  bLen                          : Longitud de datos a rellenar                                                 */
    /*  bValue                        : Valor de inicializacion.                                                     */
    /* Retorna                        :                                                                              */
    /*  bOff+length                   : Si no se ha producido ningun error.                                          */
    /*****************************************************************************************************************/
    public static final short arrayFillNonAtomic(byte[] bArray, short bOff,
                        						 short bLen, byte bValue) throws ArrayIndexOutOfBoundsException,
						                                        				 NullPointerException{

      /*
    	short result = (short)(InternalNativo.arrayFillNonAtomic(bArray, bOff, bLen, bValue));

	    checkExceptions((short)result);

    	return((short)result);
    	*/
    	return((short)(InternalNativoJavaCard.arrayFill(bArray, bOff, bLen, bValue, false)));
    }

    /*****************************************************************************************************************/
    /* Metodo                         : arrayCompare.                                                                */
    /* Descripcion                    : Compara un array desde el array origen especificado, comenzando en el offset */
    /*                                  especificado a partir del offset indicado del array de destino.              */
    /* Parametros                     :                                                                              */
    /*  src                           : Objeto array de bytes de origen.                                             */
    /*  srcOff                        : Offset dentro del array de bytes de origen.                                  */
    /*  dest                          : Objeto array de bytes de destino.                                            */
    /*  destOff                       : Offset dentro del array de bytes de destino.                                 */
    /*  length                        : Longitud de datos a copiar.                                                  */
    /* Retorna                        :                                                                              */
    /*  -1                            : Menor.                                                                       */
    /*   0                            : Igual.                                                                       */
    /*   1                            : Mayor.                                                                       */
    /*****************************************************************************************************************/
    public static final byte arrayCompare(byte[] src,  short srcOff,
		                    			  byte[] dest, short destOff,
                    					  short length) throws ArrayIndexOutOfBoundsException,
					                            		       NullPointerException{


			/* Se ha quitado para optimizar en velocidad
    	short result = (short)InternalNativo.arrayCompare(src, srcOff, dest, destOff, length);

	    checkExceptions((short)result);
			
    	return((byte)result);
    	*/
    	// optimizacion: evitamos comprobar las excepciones en java, las comprobamos en C
    	return((byte)InternalNativoJavaCard.arrayCompare(src, srcOff, dest, destOff, length));

    }

    /*****************************************************************************************************************/
    /* Metodo                    : makeShort.                                                                        */
    /* Descripcion               : Concatena dos bytes en un short, siendo b1 la parte alta del short y b2 la parte  */
    /*                             baja del short.                                                                   */
    /* Parametros                :                                                                                   */
    /*  b1                       : Parte alta del short a construir.                                                 */
    /*  b2                       : Parte baja del short a construir.                                                 */
    /* Retorna                   : Valor short concatenado.                                                          */
    /*****************************************************************************************************************/
    public static final short makeShort(byte b1, byte b2){

	    return (short)(((short)b1 << 8) + ((short)b2 & 0xFF));
    }

    /*****************************************************************************************************************/
    /* Metodo                    : getShort.                                                                         */
    /* Descripcion               : Concatena dos bytes de un array a partir de un offset en un short.                */
    /* Parametros                :                                                                                   */
    /*  bArray                   : Objeto array con los bytes de datos a concatenar.                                 */
    /*  bOff                     : Offset dentro del array a partir del cual obtener los siguientes 2 bytes para     */
    /*                             obtener el valor short concatenado.                                               */
    /* Retorna                   : Valor short concatenado.                                                          */
    /*****************************************************************************************************************/
    public static final short getShort(byte[] bArray, short bOff)throws NullPointerException,
                                                                        ArrayIndexOutOfBoundsException{

    	return (short)(( (short)(bArray[bOff]) << 8 ) + ( (short)(bArray[(short)(bOff+1)]) & 0xFF));
    }

    /*****************************************************************************************************************/
    /* Metodo                    : setShort.                                                                         */
    /* Descripcion               : Deposita un valor short (sValue) como dos bytes consecutivos a partir del offset  */
    /*                             especificado (bOff) dentro del array indicado (bArray).                           */
    /* Parametros                :                                                                                   */
    /*  bArray                   : Objeto array con los bytes de datos a concatenar.                                 */
    /*  bOff                     : Offset dentro del array a partir del cual guardar los siguientes 2 bytes.         */
    /*  sValue                   : Short value a guardar en el array.                                                */
    /* Retorna                   :                                                                                   */
    /*  bOff+2                   : Si no se ha producido ningun error.                                               */
    /*****************************************************************************************************************/
    public static final short setShort(byte[] bArray, short bOff, short sValue) throws TransactionException,
                                                                                       NullPointerException,
                                                                                       ArrayIndexOutOfBoundsException{

      /*
	    short result = (short)InternalNativo.setShort(bArray, bOff, sValue);

    	checkExceptions((short)result);

	    return((short)result);
	    */
	    return((short)InternalNativoJavaCard.setShort(bArray, bOff, sValue));
	    
    }

}
