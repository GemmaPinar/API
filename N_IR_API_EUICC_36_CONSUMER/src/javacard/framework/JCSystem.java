
package javacard.framework;

import  mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase incluye un conjunto de metodos para controlar la ejecucion del applet, el manejo de      */
/*               recursos, el manejo de transacciones atomicas, el mecanismo de eliminacion de objetos y comparticion*/
/*               de objetos entre aplicaciones Java Card. Todos los metodos en JCSystem son metodos estaticos.       */
/*               Esta clase tambien incluye metodos para controlar la persistencia y transitoriedad de objetos.      */
/*********************************************************************************************************************/
public final class JCSystem{

// Constantes version 3.0
//#if $ant:JC_30 == true
    //Version del API Java Card 3.0
    private static final short API_VERSION = (short)0x0300;
//#endif

// Constantes version 2.2
//#if $ant:JC_22 == true
    //Version del API Java Card 2.2
    private static final short API_VERSION = (short)0x0202;
//#endif

// Constantes version 2.1
//#if $ant:JC_21 == true
    //Version del API Java Card 2.1
    private static final short API_VERSION = (short)0x0201;
//#endif

    //Este codigo de evento indica que el objeto no es transitorio.
    public  static final byte  NOT_A_TRANSIENT_OBJECT = (byte) 0x00;

    //Este codigo de evento indica que el contenido de un objeto transitorio
    //es limpiado a sus valores por defecto en el evento card reset.
    public  static final byte  CLEAR_ON_RESET         = (byte) 0x01;

    //Este codigo de evento indica que el contenido de un objeto transitorio
    //es limpiado a sus valores por defecto en el evento deseleccion de applet
    //o en casos de CLEAR_ON_RESET.
    //Los objetos transitorios CLEAR_ON_DESELECT pueden ser accedidos solo
    //cuando el applet que crea el objeto es el applet seleccionada actualmente.
    //El JCRE lanzara una SecurityException si un objeto transitorio CLEAR_ON_DESELECT
    //es accedido cuando el applet seleccionada actualmente no es el applet que creo
    //el objeto.
    public  static final byte  CLEAR_ON_DESELECT      = (byte) 0x02;

    //Constantes para los diferentes tipos posibles de arrays transitorios.
// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte ARRAY_TYPE_BOOLEAN = (byte) 0x01;
	public static final byte ARRAY_TYPE_BYTE = (byte) 0x02;
	public static final byte ARRAY_TYPE_OBJECT = (byte) 0x05;
	public static final byte ARRAY_TYPE_SHORT = (byte) 0x03;
	public static final byte ARRAY_TYPE_INT = (byte) 0x04;
	private static final short JCRE_ENTRY_POINT_TEMPORAL = (short)0x0381;
//#else
	private static final byte ARRAY_TYPE_BYTE = (byte) 0x02;
	private static final byte ARRAY_TYPE_SHORT = (byte) 0x03;
	private static final byte ARRAY_TYPE_OBJECT = (byte) 0x05;
	private static final byte ARRAY_TYPE_BOOLEAN = (byte) 0x01;
//#endif

    //Constante que indica la entrada en la tabla de applets reservada para el instalador
    private static final byte  NUM_ENT_INST = (byte)0x01;

    //Constante para saber si la entrada de la tabla de applets en nula
    private static final short APP_NULL = (short)0x0000;

    //Constantes para los diferentes tipos de memorias

    //Constante para indicar memoria de tipo persistente
    public  static final byte  MEMORY_TYPE_PERSISTENT = (byte)0x00;

    //Constante para indicar memoria de tipo transitoria CLEAR_ON_DESELECT
    public  static final byte  MEMORY_TYPE_TRANSIENT_DESELECT = (byte)0x02;

    //Constante para indicar memoria de tipo transitoria CLEAR_ON_RESET
    public  static final byte  MEMORY_TYPE_TRANSIENT_RESET = (byte)0x01;
    
    // Constante que indica el indice dentro de la tabla de excepciones
    private static final byte  	NEGATIVE_ARRAY_SIZE	= (byte)0x04;
    
    // Constante que indica el indice dentro de la tabla de excepciones
    private static final byte  	SECURITY_EXCEPTION	= (byte)0x06;		

// Version 3.0.5
//#if $ant:JC_305 == true	
	// Constante que indica si se pasa buffer en getAvailableMemory
    private static final byte  	BUFFER_GET_AVAILABLE = (byte)0x10;	
//#endif	

    /*****************************************************************************************************************/
    /* Metodo       : Constructor                                                                                    */
    /*****************************************************************************************************************/
    private JCSystem(){

    }


    /*****************************************************************************************************************/
    /* Metodo                  : isTransient.                                                                        */
    /* Descripcion             : Metodo para chequear si el objeto array indicado es transitorio o no.               */
    /* Parametros              :                                                                                     */
    /*  theObj                 : Referencia a un objeto.                                                             */
    /* Retorna                 :                                                                                     */
    /*  CLEAR_ON_RESET         : si el objeto es transitorio tipo CLEAR_ON_RESET.                                    */
    /*  CLEAR_ON_DESELECT      : si el objeto es transitorio tipo CLEAR_ON_DESELECT.                                 */
    /*  NOT_A_TRANSIENT_OBJECT : si el objeto no es array o no es un array transitorio.                              */
    /*****************************************************************************************************************/
    public static byte isTransient(Object theObj){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(theObj);

        return((byte) InternalNativoJavaCard.isTransient(theObj));

    }


    /*****************************************************************************************************************/
    /* Metodo            : makeTransientArray.                                                                       */
    /* Descripcion       : Crea un array transitorio tipo event con la longitud y tipo de array especificada.        */
    /* Parametros        :                                                                                           */
    /*  length           : Longitud del array.                                                                       */
    /*  event            : Tipo de evento ante el cual responde, CLEAR_ON_RESET, CLEAR_ON_DESELECT.                  */
    /*  type             : Tipo del array.                                                                           */
    /* Retorna           : Referencia a un array transitorio creado si no hay error, o NULL si hay que lanzar una    */
    /*                     SystemException con codigo de error NO_TRANSIENT_SPACE.                                   */
    /*****************************************************************************************************************/
    private static Object makeTransientArray(short length, byte event, byte type) throws SystemException{

        Object tArray = null;
        
        if(length < (short)0){
        
        		throw (NegativeArraySizeException)InternalNativoJavaCard.getSystemException(NEGATIVE_ARRAY_SIZE);
      	}

        if ((event!=CLEAR_ON_RESET) && (event!=CLEAR_ON_DESELECT)){

            SystemException.throwIt(SystemException.ILLEGAL_VALUE);
        }

        if ((event==CLEAR_ON_DESELECT)){

            //No es necesario cambiar al contexto del JCRE porque la tabla de applets es nativa,
            //tampoco necesito la variable currentAppletContext, ni restaurar el contexto

            //byte currentAppletContext = InternalNativo.getCurrentFrameContext();

            //Cambio al contexto del JCRE
            //InternalNativo.switchContext(AppletTable.JCRE_CONTEXT);

            //if ((JCRE.currentAppIndex[0] != NUM_ENT_INST) &&
            //    (currentAppletContext != AppletTable.applets[JCRE.currentAppIndex[0]].context))
            if (InternalNativoJavaCard.getCurrentFrameContext() != InternalNativoJavaCard.getContextoAppletSelected()){

                SystemException.throwIt(SystemException.ILLEGAL_TRANSIENT);
            }

            //Restauro el contexto del applet invocador
            //InternalNativo.switchContext(currentAppletContext);
        }

        tArray = InternalNativoJavaCard.makeTransientArray(length, event, type);

        if (tArray == null){

            SystemException.throwIt(SystemException.NO_TRANSIENT_SPACE);
        }

        return(tArray);

    }


    /*****************************************************************************************************************/
    /* Metodo            : makeTransientBooleanArray.                                                                */
    /* Descripcion       : Crea un array booleano transitorio tipo event con la longitud de array especificada.      */
    /* Parametros        :                                                                                           */
    /*  length           : Longitud del array.                                                                       */
    /*  event            : Tipo de evento ante el cual responde, CLEAR_ON_RESET, CLEAR_ON_DESELECT.                  */
    /* Retorna           : Referencia a un array transitorio creado si no hay error, o NULL si hay que lanzar una    */
    /*                     SystemException con codigo de error NO_TRANSIENT_SPACE.                                   */
    /*****************************************************************************************************************/
    public static boolean[] makeTransientBooleanArray(short length,byte event) throws SystemException,
                                                                                      NegativeArraySizeException{

		return ((boolean[]) makeTransientArray(length, event, ARRAY_TYPE_BOOLEAN));

    }


    /*****************************************************************************************************************/
    /* Metodo            : makeTransientByteArray.                                                                   */
    /* Descripcion       : Crea un array de bytes transitorio tipo event con la longitud de array especificada.      */
    /* Parametros        :                                                                                           */
    /*  length           : Longitud del array.                                                                       */
    /*  event            : Tipo de evento ante el cual responde, CLEAR_ON_RESET, CLEAR_ON_DESELECT.                  */
    /* Retorna           : Referencia a un array transitorio creado si no hay error, o NULL si hay que lanzar una    */
    /*                     SystemException con codigo de error NO_TRANSIENT_SPACE.                                   */
    /*****************************************************************************************************************/
    public static byte[] makeTransientByteArray(short length,byte event) throws SystemException,
                                                                                NegativeArraySizeException{

		return ((byte[]) makeTransientArray(length, event, ARRAY_TYPE_BYTE));

    }


    /*****************************************************************************************************************/
    /* Metodo            : makeTransientShortArray.                                                                  */
    /* Descripcion       : Crea un array short transitorio tipo event con la longitud de array especificada.         */
    /* Parametros        :                                                                                           */
    /*  length           : Longitud del array.                                                                       */
    /*  event            : Tipo de evento ante el cual responde, CLEAR_ON_RESET, CLEAR_ON_DESELECT.                  */
    /* Retorna           : Referencia a un array transitorio creado si no hay error, o NULL si hay que lanzar una    */
    /*                     SystemException con codigo de error NO_TRANSIENT_SPACE.                                   */
    /*****************************************************************************************************************/
    public static short[] makeTransientShortArray(short length,byte event) throws SystemException{

		return ((short[]) makeTransientArray(length, event, ARRAY_TYPE_SHORT));

    }


    /*****************************************************************************************************************/
    /* Metodo            : makeTransientObjectArray.                                                                 */
    /* Descripcion       : Crea un array de objetos transitorio tipo event con la longitud de array especificada.    */
    /* Parametros        :                                                                                           */
    /*  length           : Longitud del array.                                                                       */
    /*  event            : Tipo de evento ante el cual responde, CLEAR_ON_RESET, CLEAR_ON_DESELECT.                  */
    /* Retorna           : Referencia a un array transitorio creado si no hay error, o NULL si hay que lanzar una    */
    /*                     SystemException con codigo de error NO_TRANSIENT_SPACE.                                   */
    /*****************************************************************************************************************/
    public static Object[] makeTransientObjectArray(short length,byte event) throws SystemException{

		return ((Object[]) makeTransientArray(length, event, ARRAY_TYPE_OBJECT));

    }


    /*****************************************************************************************************************/
    /* Metodo            : getVersion.                                                                               */
    /* Descripcion       : Devuelve el numero de version del API Java Card 2.2.                                      */
    /* Retorna           : Numero de version.                                                                        */
    /*****************************************************************************************************************/
    public static short getVersion(){

        return(API_VERSION);

    }


    /*****************************************************************************************************************/
    /* Metodo            : getAID.                                                                                   */
    /* Descripcion       : Devuelve la instancia perteneciente al JCRE del objeto AID asociado con el applet         */
    /*                     seleccionada actualmente. Devuelve null si el Applet.register() no ha sido todavia        */
    /*                     invocado.                                                                                 */
    /* Retorna           : Objeto AID del applet seleccionado actualmente.                                           */
    /*****************************************************************************************************************/
    public static AID getAID(){

        return(InternalNativoJavaCard.getAID());

    }


    /*****************************************************************************************************************/
    /* Metodo            : lookupAID.                                                                                */
    /* Descripcion       : Devuelve la instancia perteneciente al JCRE del objeto AID cuyos AID bytes coinciden los  */
    /*                     indicados en el buffer desde offset con la length indicada.                               */
    /* Retorna           : Objeto AID que encapsula los AID bytes indicados en el array pasado como parametro.       */
    /*****************************************************************************************************************/
    public static AID lookupAID(byte[] buffer, short offset, byte length){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);

        //Pedazo de napa para controlar las excepciones
        //Util.arrayCompare(buffer, offset, buffer, offset, (short)length);
        // Con este nativo verificamos que el array es correcto
        InternalNativoJavaCard.verificaArray(buffer,offset,length);
				
        return(InternalNativoJavaCard.lookupAID( buffer,offset,length));

    }


    /*****************************************************************************************************************/
    /* Metodo               : beginTransaction.                                                                      */
    /* Descripcion          : Comienza una transaccion atomica.                                                      */
    /*****************************************************************************************************************/
    public static void beginTransaction() throws TransactionException{

        //Comprobamos si hay una transaccion en progreso
    	if (InternalNativoJavaCard.beginTransaction() == 0){

       	    TransactionException.throwIt(TransactionException.IN_PROGRESS);
       	}

    }


    /*****************************************************************************************************************/
    /* Metodo               : abortTransaction.                                                                      */
    /* Descripcion          : Aborta una transaccion atomica. El contenido del buffer commit es deshechado           */
    /*****************************************************************************************************************/
    public static void abortTransaction() throws TransactionException{

        //Comprobamos si hay una transaccion en progreso
    	if (InternalNativoJavaCard.abortTransaction() == 0){

       	    TransactionException.throwIt(TransactionException.NOT_IN_PROGRESS);
    	}

    }


    /*****************************************************************************************************************/
    /* Metodo               : commitTransaction.                                                                     */
    /* Descripcion          : Finaliza una transaccion.                                                              */
    /*****************************************************************************************************************/
    public static void commitTransaction() throws TransactionException{

        //Comprobamos si hay una transaccion en progreso
    	if (InternalNativoJavaCard.commitTransaction() == 0){

       	    TransactionException.throwIt(TransactionException.NOT_IN_PROGRESS);
    	}

    }


    /*****************************************************************************************************************/
    /* Metodo       : getTransactionDepth.                                                                           */
    /* Descripcion  : Devuelve el nivel de transaccion.                                                              */
    /* Retorna      :                                                                                                */
    /* 1            : Transaccion en progreso.                                                                       */
    /* 0            : No hay ninguna transaccion en progreso.                                                        */
    /*****************************************************************************************************************/
    public static byte getTransactionDepth(){

        return(InternalNativoJavaCard.getTransactionDepth());

    }


    /*****************************************************************************************************************/
    /* Metodo       : getUnusedCommitCapacity.                                                                       */
    /* Descripcion  : Devuelve el numero de bytes que restan en el commit buffer.                                    */
    /* Retorna      : Numero de bytes que restan en el commit buffer. Si este numero es mayor de 32767, entonces se  */
    /*                devuelve 32767.                                                                                */
    /*****************************************************************************************************************/
    public static short getUnusedCommitCapacity(){

        return(InternalNativoJavaCard.getUnusedCommitCapacity());

    }


    /*****************************************************************************************************************/
    /* Metodo       : getMaxCommitCapacity.                                                                          */
    /* Descripcion  : Devuelve el numero de bytes total del commit buffer.                                           */
    /* Retorna      : Numero de bytes total del commit buffer.Si este numero es mayor de 32767, entonces se          */
    /*                devuelve 32767.                                                                                */
    /*****************************************************************************************************************/
    public static short getMaxCommitCapacity(){

        return(InternalNativoJavaCard.getMaxCommitCapacity());

    }


    /*****************************************************************************************************************/
    /* Metodo       : getPreviousContextAID.                                                                         */
    /* Descripcion  : Este metodo se llama para obtener un objeto AID perteneciente al JCRE asociado con el contexto */
    /*                de applet activo anteriormente, es decir, en el ultimo cambio de contexto.                     */
    /* Retorna      : Referencia a objeto AID, o NULL si es JCRE.                                                    */
    /*****************************************************************************************************************/
    public static AID getPreviousContextAID(){

        return(InternalNativoJavaCard.getPreviousContextAID());

    }

    /*****************************************************************************************************************/
    /* Metodo       : getAvailableMemory.                                                                            */
    /* Descripcion  : Obtiene la cantidad de memoria del tipo especificado que esta disponiblr para el applet        */
    /* Parametros   :                                                                                                */
    /*  memoryType  : Tipo de memoria
    /* Retorna      : Numero de bytes disponibles de dicha memoria.                                                  */
    /*****************************************************************************************************************/
    public static short getAvailableMemory(byte memoryType)throws SystemException{

        if((memoryType < (short)MEMORY_TYPE_PERSISTENT) || (memoryType > (short)MEMORY_TYPE_TRANSIENT_DESELECT)){

            SystemException.throwIt(SystemException.ILLEGAL_VALUE);
        }

        return((short)InternalNativoJavaCard.getAvailableMemory(null, (short)0, memoryType));

    }

// Version 3.0.5
//#if $ant:JC_305 == true
	/********************************************************************************************************************/
    /* Method		:	getAvailableMemory.																				*/
    /* Description	:	Obtains the amount of memory of the specified type that is available to the applet. Note that	*/
	/*					implementation-dependent memory overhead structures may also use the same memory pool. The		*/
	/*					requested memory information is returned as a 32 bit number stored in the specified short		*/
	/*					array - buffer. The 32 bit number number is the concatenation of buffer[offset] and				*/
	/*					buffer[offset+1].																				*/
    /* Parameters	:	memoryType - the type of memory being queried. One of the MEMORY_TYPE_* constants defined above,*/
	/*								for example MEMORY_TYPE_PERSISTENT.													*/
	/*					buffer - the output buffer for storing memory size information									*/
	/*					offset - the offset within the buffer where memory size information begins						*/
	/* Throws	:	ArrayIndexOutOfBoundsException - if buffer[offset] or buffer[offset+1] outside array bounds			*/
	/*				NullPointerException - if buffer is null															*/
	/*				SystemException - with the following reason codes:													*/
	/*					SystemException.ILLEGAL_VALUE if memoryType is not a valid memory type.							*/
    /********************************************************************************************************************/
	public static void getAvailableMemory(short[] buffer, short offset, byte memoryType) throws SystemException {

		if ((memoryType < (short) MEMORY_TYPE_PERSISTENT) || (memoryType > (short) MEMORY_TYPE_TRANSIENT_DESELECT)) {

			SystemException.throwIt(SystemException.ILLEGAL_VALUE);
		}
		InternalNativoJavaCard.getAvailableMemory(buffer, offset, (byte) (memoryType | BUFFER_GET_AVAILABLE));

		return;
	}
//#endif

    /*****************************************************************************************************************/
    /* Metodo       : getAppletShareableInterfaceObject.                                                             */
    /* Descripcion  : Este metodo es llamado por un applet cliente para obtener un objeto de interface shareable de  */
    /*                un applet server.                                                                              */
    /* Parametros   :                                                                                                */
    /*  serverAID   : AID del applet que actua como servidor.                                                        */
    /*  parameter   : Parametro de datos opcional.                                                                   */
    /* Retorna      : Referencia a un objeto SIO, o NULL si no se ofrece el SIO                                                                    */
    /*****************************************************************************************************************/
    public static Shareable getAppletShareableInterfaceObject(AID serverAID, byte parameter){

        AID cliente = JCSystem.getAID();

        // Verifico que el applet invocador esta registrado
        if (cliente == null){

            return(null);
        }

        short index = InternalNativoJavaCard.findApplet(serverAID);

        if (index == APP_NULL){

            return(null);
        }
        
        // Comprobamos si el applet cliente y el servidor son distintos
        if (!cliente.equals(serverAID)){
        	        
		        // Si el applet server no es multiselectable y esta actualmente activo en otro canal logico
		        // lanzamos una SecurityException
		        if (!InternalNativoJavaCard.esMultiselectable(index) && isAppletActive(serverAID)){
		        
		        		throw((SecurityException)InternalNativoJavaCard.getSystemException(SECURITY_EXCEPTION));
		        
		        }
	      }

        // Guardamos la referencia al applet a ejecutar
        Applet servidor = InternalNativoJavaCard.getObjetoApplet(index);


        // Pongo el contexto del applet a ejecutar
        InternalNativoJavaCard.switchContext(InternalNativoJavaCard.getContextoApplet(index));
		try {
        Shareable objeto=servidor.getShareableInterfaceObject(cliente,parameter);

        if(objeto!=null){

            index=InternalNativoJavaCard.findApplet(cliente);
            byte aux=InternalNativoJavaCard.rellenarTablaShareable(InternalNativoJavaCard.getContextoApplet(index),objeto);
            if(index==0){
                return (null);
            }
        }

        return (objeto);

		} catch (Exception ie) {
			return (null);
		}
    }


    /*****************************************************************************************************************/
    /* Metodo       : isObjectDeletionSupported.                                                                            */
    /* Descripcion  : Este metodo se usa para determinar si la implementacion para la plataforma Java Card soporta el*/
    /*                mecanismo de eliminacion de objetos.                                                           */
    /* Retorna      : TRUE si el mecanismo de eliminacion de objetos esta soportado, FALSE en otro caso.             */
    /*****************************************************************************************************************/
    public static boolean isObjectDeletionSupported(){

        return(InternalNativoJavaCard.isObjectDeletionNative());

    }


    /*****************************************************************************************************************/
    /* Metodo       : requestObjectDeletion.                                                                         */
    /* Descripcion  : Este metodo se invoca por el applet para ejecutar el servicio de eliminacion de objetos del    */
    /*                JCRE. Si el JCRE implementa el mecanismo de eliminaciond de objetos, la peticion es            */
    /*                simplemente pasada al instante. El JCRE debe programar el servicio de eliminacion de objetos   */
    /*                antes de la proxima invocacion del metodo Applet.process().                                    */
    /* Parametros   : Ninguno.                                                                                       */
    /*****************************************************************************************************************/
    public static void requestObjectDeletion()throws SystemException{

        if(InternalNativoJavaCard.isObjectDeletionNative() ==(boolean)false){

            SystemException.throwIt(SystemException.ILLEGAL_VALUE);
        }
        
        InternalNativoJavaCard.requestObjDelete();

    }


    /*****************************************************************************************************************/
    /* Metodo       : getAssignedChannel.                                                                            */
    /* Descripcion  : Este metodo se invoca para obtener el numero de canal logico asignado a la actual instancia de */
    /*                applet seleccionada.                                                                           */
    /* Parametros   : Ninguno.                                                                                       */
    /* Retorna      : Numero de canal logico dentro del rango 0 a 3 asignado a la actual instancia de applet         */
    /*                seleccionada.                                                                                  */
    /*****************************************************************************************************************/
    public static byte getAssignedChannel(){

        return((byte)InternalNativoJavaCard.getAssignedChannel());
    }


    /*****************************************************************************************************************/
    /* Metodo       : isAppletActive.                                                                                */
    /* Descripcion  : Este metodo se invoca para determinar si el applet especificado esta activo en la tarjeta.     */
    /*                applet seleccionada.                                                                           */
    /* Parametros   :                                                                                                */
    /*  theApplet   : AID del applet requerido.                                                                      */
    /* Retorna      : TRUE si y solo si el applet especificado por el parametro AID esta ahora activo en este o en   */
    /*                otro canal logico.                                                                             */
    /*****************************************************************************************************************/
    public static boolean isAppletActive(AID theApplet){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(theApplet);

        return((boolean)InternalNativoJavaCard.isAppletActive(theApplet));
    }
	
// Version 3.0.5
//#if $ant:JC_305 == true
	/********************************************************************************************************************/
    /* Method		:	makeGlobalArray.																				*/
    /* Description	:	Creates a global CLEAR_ON_RESET transient array of the type specified, with the specified array */
	/*					length. A global array can be accessed from any applet context. References to global arrays		*/
	/*					cannot be stored in class variables or instance variables or array components.					*/
	/* Parameters	:	type - the array type - must be one of : ARRAY_TYPE_BOOLEAN, ARRAY_TYPE_BYTE, ARRAY_TYPE_SHORT, */
	/*							ARRAY_TYPE_INT, or ARRAY_TYPE_OBJECT													*/
	/*					length - the length of the global transient array												*/
    /* Returns		:	the new transient Object array																	*/
	/* Throws		:	NegativeArraySizeException - if the length parameter is negative								*/
	/*					SystemException - with the following reason codes:												*/
	/*						SystemException.ILLEGAL_VALUE if type is not a valid type code. An implementation which		*/
	/*						does not support the "int" type may throw this exception if type is ARRAY_TYPE_INT			*/
	/*						SystemException.NO_TRANSIENT_SPACE if sufficient transient space is not available.			*/
    /********************************************************************************************************************/	
	public static Object makeGlobalArray(byte type, short length) {

		Object arrayGlobal = null;		

		switch (type) {
			case ARRAY_TYPE_BOOLEAN:
				arrayGlobal = ((boolean[]) makeTransientBooleanArray(length, CLEAR_ON_RESET));
				break;
			case ARRAY_TYPE_BYTE:
				arrayGlobal = ((byte[]) makeTransientByteArray(length, CLEAR_ON_RESET));
				break;
			case ARRAY_TYPE_SHORT:
				arrayGlobal = ((short[]) makeTransientShortArray(length, CLEAR_ON_RESET));
				break;
				
//INTX
//#.if $ant:INTX == true
			case ARRAY_TYPE_INT:
				arrayGlobal = (makeTransientArray(length, CLEAR_ON_RESET, ARRAY_TYPE_INT));
				break;
//#.endif
				
			case ARRAY_TYPE_OBJECT:
				arrayGlobal = ((Object[]) makeTransientObjectArray(length, CLEAR_ON_RESET));
				break;
			default:
				SystemException.throwIt(SystemException.ILLEGAL_VALUE);
		}
		
		if (arrayGlobal != null) {
			//We put the context of JCRE as entry point temporary
			InternalNativoJavaCard.setContext(arrayGlobal, JCRE_ENTRY_POINT_TEMPORAL);
		}
		return arrayGlobal;
	}
//#endif

}
