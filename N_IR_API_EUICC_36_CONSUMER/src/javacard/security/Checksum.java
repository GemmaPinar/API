package javacard.security;

/*********************************************************************************************************************/
/* Descripcion : Esta clase es la base para los algoritmos CRC. Las implementaciones de los algoritmos Checksum      */
/*               deben extender esta clase e implementar todos los metodos abstractos.                               */
/*               Un fallo de alimentacion o un reset de la tarjeta provoca el reseteo del objeto Checksum a su       */
/*               estado inicial.                                                                                     */
/*********************************************************************************************************************/
public abstract class Checksum {

    /*****************************************************************************************************************/
    /* Codigos de los algoritmos                                                                                     */
    /*****************************************************************************************************************/

    //Algoritmo ISO/IEC 3309  16 BIT CRC
    public static final byte ALG_ISO3309_CRC16 = 1;

    //Algorritmo ISO/IEC 3309  32 BIT CRC
    public static final byte ALG_ISO3309_CRC32 = 2;

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    :                                                                                               */
    /*****************************************************************************************************************/
    protected Checksum() {

    }

    /*****************************************************************************************************************/
    /* Metodo          : getInstance.                                                                                */
    /* Descripcion     : Crea una instancia del objeto Checksum del algoritmo seleccionado                           */
    /* Parametros      :                                                                                             */
    /*  algoritm       : El algoritmo deseado                                                                        */
    /*  externalAccess : true indica que la instancia sera compartida entre multiples instancias de applet y que la  */
    /*                 instancia de Checksum tambien sera accedida cuando el propietario de la instancia de Checksum */
    /*                 no sea el applet seleccionado actualmente. Si es true, la imple,mentacion no debera reservar  */
    /*                 espacio transitorio para datos internos del tipo CLEAR_ON_DESELECT.                           */
    /* Retorna         : La instancia del objeto Checksum del algoritmo solicitado.                                  */
    /*****************************************************************************************************************/
    public static final Checksum getInstance(byte algorithm, boolean externalAccess)throws CryptoException{
    
    		Checksum instancia = null;

		    switch (algorithm){
//CRC16_CRC32
//#if $ant:CRC16_CRC32 == true
		        case ALG_ISO3309_CRC16:
		        case ALG_ISO3309_CRC32:       	
		                instancia = (Checksum)new NormalChecksum(algorithm);                                		            
		        break;

//#endif
		        default :
	
		            CryptoException.throwIt( CryptoException.NO_SUCH_ALGORITHM );
		    }

                    return (instancia);

    }

    /*****************************************************************************************************************/
    /* Metodo        : init.                                                                                         */
    /* Descripcion   : Resetea e inicializa el objeto Checksum con el algoritmo especificado en los parametros.      */
    /* Parametros    :                                                                                               */
    /*  bArray       : byte array que contiene elalgoritmo para la inicializacion.                                   */
    /*  bOff         : offset dentro del array donde comienzan los datos del algoritmo especificado.                 */
    /*  bLen         : Longitud de los datos.                                                                        */
    /*****************************************************************************************************************/
    public abstract void init(byte[] bArray, short bOff, short bLen)throws CryptoException;

    /*****************************************************************************************************************/
    /* Metodo        : getAlgoritm.                                                                                  */
    /* Descripcion   : Obtiene el algoritmo Checksum.                                                                */
    /* Parametros    : Ninguno                                                                                       */
    /* Retorna       : El codigo del algoritmo                                                                       */
    /*****************************************************************************************************************/
    public abstract byte getAlgorithm();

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
    public abstract short doFinal(byte[] inBuff, short inOffset, short inLength, byte[] outBuff, short outOffset);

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
    public abstract void update(byte[] inBuff, short inOffset, short inLength);


}
