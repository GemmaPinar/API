
package javacard.security;

/**
  * Esta clase es la base para los algoritmos de firma. Las implementaciones de los algoritmos
  * Signature deben extender esta clase e implementar todos sus metodos abstractos.
  */
public interface SignatureMessageRecovery{

    
    
    	public short beginVerify(byte[] sigAndRecDataBuff, short buffOffset, short sigLength)
																							throws CryptoException;
    

    /**
      * Inicializa el objeto Signature con la clave indicada en el parametro. Este metodo debera
      * ser utilizado por los algoritmos que no necesiten parametros de inicializacion o utilicen
      * los valores por defecto.<br>
      * NOTA: para las claves DES y AES tipo CBC, el valor de la semilla sera 0 por defecto.
      *
      * @param theKey  objeto Key para firmar o verificar.
      * @param theMode modo de la firma:<ul> <li> MODE_SIGN. <li> MODE_VERIFY.
      *
      * @exception CryptoException con el siguiente codigo de razon:<ul>
      *           <li> CryptoException.ILLEGAL_VALUE si: <ul>
      *               <li> El modo no esta soportado
      *               <li> La clave es inconsistente con el modo o con la implementacion <code>Signature</code> </ul>
      *           <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no esta inicializada
      * </ul>
      */
    	public void init(Key theKey, byte theMode) throws CryptoException;


    
    /**
      * Obtiene el algoritmo Signature.
      *
      * @return codigo del algoritmo.
      */
    	public byte getAlgorithm();


    /**
      * Devuelve la longitud de los datos firmados.
      *
      * @return longitud en bytes de los datos firmados.
      *
      * @exception CryptoException con el siguiente codigo de razon:<ul>
      *           <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no esta inicializado.
      *           <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no esta inicializada
      * </ul>
      */
    	public short getLength() throws CryptoException;


    /**
      * Acumula la firma de los datos de entrada.
      *
      * Este metodo necesita almacenamiento temporal para resultado intermedios. Ademas, si la longitud
      * de los datos de entrada no estan alineados al tamno de bloque entonces sera necesario un espacio
      * adicional para almecenar las entradas parciales. Esto puede provocar un consumo de recursos, por
      * lo que bajara el rendimiento.<br>
      * Este metodo solo se deberia usar si no estan disponibles todos los datos en un array, ya que si
      * estuvieran es mas eficiente utilizar <code>sign()</code> o <code>sign()</code>
      *
      * <br>NOTA: si <code>inLength</code> es 0, el metodo no hace nada.
      *
      * @param inBuff   buffer de entrada para los datos a firmar.
      * @param inOffset offset dentro de inBuffer a partir del cual estan los datos.
      * @param inLength bytes a firmar.
      *
      * @exception CryptoException con el siguiente codigo de razon:<ul>
      *           <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no esta inicializado.
      *           <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no esta inicializada
      * </ul>
      */
    	public void update(byte[] inBuff, short inOffset, short inLength) throws CryptoException;


    /**
      * Genera la firma de todos o los ultimos datos de entrada.
      *
      * <br>NOTA: al realizar la operacion resetea el vector de semilla.
      *
      * @param inBuff    buffer de entrada para los datos a firmar.
      * @param inOffset  offset dentro de inBuffer a partir del cual estan los datos a firmar.
      * @param inLength  bytes a firmar.
      * @param sigBuff   buffer de salida para guardar los datos firmados.
      * @param sigOffset offset dentro de sigBuffer a partir del cual estan los datos firmados.
      *
      * @return Numero de bytes de salida cifrada en <code>sigBuff</code>.
      *
      * @exception CryptoException con el siguiente codigo de razon:<ul>
      *           <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no esta inicializado.
      *           <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no esta inicializada
      *           <li> CryptoException.ILLEGAL_USE   si ocurre: <ul>
      *                <li> Si el algoritmo de <code>Signature</code> no hace padding y la cadena a firmar no esta alineada.
      *                <li> Si el algoritmo de <code>Signature</code> no hace padding y no hay entrada en <code>inBuff</code>
      *                     o via <code>update()</code>.
      *                </ul>
      * </ul>                    
      */
    	public short sign(byte[] inBuff, short inOffset, short inLength, byte[] sigBuff, short
													sigOffset, short[] recMsgLen, short recMsgLenOffset) throws CryptoException;


    /**
      * Verifica la firma de todos o los ultimos datos de entrada contra la firma pasada en el
      * buffer <code>sigBuff</code>.
      *
      * <br>NOTA: al realizar la operacion resetea el vector de semilla.
      *      
      * @param inBuff    buffer de entrada para los datos a firmar.
      * @param inOffset  offset dentro de inBuffer a partir del cual estan los datos a firmar.
      * @param inLength  bytes a firmar.
      * @param sigBuff   buffer de salida para guardar los datos firmados.
      * @param sigOffset offset dentro de sigBuffer a partir del cual estan los datos firmados.
      * @param sigLength numero de bytes de la firma.
      *
      * @return TRUE si la firma se verifica, FALSE de otra forma.
      *
      * @exception CryptoException con el siguiente codigo de razon:<ul>
      *           <li> CryptoException.INVALID_INIT si el objeto <code>Signature</code> no esta inicializado.
      *           <li> CryptoException.UNINITIALIZED si la instancia de <code>Key</code> no esta inicializada
      *           <li> CryptoException.ILLEGAL_USE   si ocurre: <ul>
      *                <li> Si el algoritmo de <code>Signature</code> no hace padding y la cadena a firmar no esta alineada.
      *                <li> Si el algoritmo de <code>Signature</code> no hace padding y no hay entrada en <code>inBuff</code>
      *                     o via <code>update()</code>.
      *                </ul>
      * </ul>                          
      */
    	public boolean verify(byte[] inBuff, short inOffset, short inLength) throws CryptoException;

}

