
package javacard.framework;

import  mmar.nativojc.*;
// #if $ant:GP22 == true
import org.globalplatform.GPRegistryEntry;
//#endif
// #if $ant:GPcontactless == true
import org.globalplatform.contactless.*;
//#endif
/*********************************************************************************************************************/
/* Descripcion : Esta clase abstracta define un applet Java Card.                                                    */
/*               Esta clase debe de ser extendida por cualquier applet que pretenda ser cargada, instalada y         */
/*               ejecutada en una tarjeta sistema J+.                                                                */
/*********************************************************************************************************************/
public abstract class Applet{


    private static final short APP_NULL = (byte)0x0000;
    private static final byte LOADED = (byte)0x01;

    //Estado intermedio durante la instanciacion de un applet
    private static final byte REGISTERED = (byte)0x04;

    private static final short JCRE_ENTRY_POINT_PERMANENTE = (short)0x0382;

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    protected Applet (){

    }

    /*****************************************************************************************************************/
    /* Metodo          : install.                                                                                    */
    /* Descripcion     : Metodo de instalacion para crear una instancia de la subclase Applet.                       */
    /*                   El JCRE llamara a este metodo estatico primero.                                             */
    /*                   El applet deberia realizar todas las inicializaciones necesarias y llamar a uno de los      */
    /*                   metodos register. La instalacion se considera exitosa cuando la llamada al metodo register  */
    /*                   se completa sin ninguna excepcion. Por contra, se considera fracasada si el metodo install  */
    /*                   no llama al metodo register o si una excepcion es lanzada desde dentro del codigo del metodo*/
    /*                   install antes de la llamada al metodo register, o si el metodo register lanza una excepcion.*/
    /*                   Si la instalacion es incorrecta, el JCRE debe de realizar todas las limpiezas necesarias al */
    /*                   recibir el control.                                                                         */
    /*                   La instalacion exitosa hace que la instancia applet sea capaz de ser seleccionada via       */
    /*                   comando SELECT.                                                                             */
    /*                   Los datos de instalacion son suministrados en el parametro bArray, en el formato definido   */
    /*                   por el applet.                                                                              */
    /*                   Dicho array debe de ser un array global.                                                    */
    /*                   Si el applet desea preservar algun dato suministrado en este array deberia copiarlos en     */
    /*                   algun objeto propio.                                                                        */
    /*                   Dicho array sera inicializado por el JCRE despues del retorno del metodo install.           */
    /*                   Por supuesto, las referencias al array global no pueden ser almacenadas en variables de     */
    /*                   clase, variables de instancia, o componentes de arrays.                                     */
    /* Parametros      :                                                                                             */
    /*  bArray         : Objeto array de bytes.                                                                      */
    /*  offset         : Offset dentro del array de bytes.                                                           */
    /*  bLength        : Longitud de datos a partir del offset.                                                      */
    /*****************************************************************************************************************/
    public static void install (byte[] bArray, short offset, byte bLength) throws ISOException{

        ISOException.throwIt(ISO7816.SW_FUNC_NOT_SUPPORTED);
    }

    /*****************************************************************************************************************/
    /* Metodo          : process.                                                                                    */
    /* Descripcion     : Metodo llamado por el JCRE para procesar un comando APDU entrante.                          */
    /*                   El applet esta esperando para realizar la accion solicitada y devolver los datos de         */
    /*                   respuesta si los hay al CAD.                                                                */
    /*                   Si se sale de este metodo sin problemas el JCRE envia el status 0x9000 en una APDU de       */
    /*                   respuesta.                                                                                  */
    /*                   Si este metodo lanza una ISOException el JCRE envia en una APDU de respuesta el codigo de   */
    /*                   razon asociado.                                                                             */
    /* Parametros      :                                                                                             */
    /*  apdu           : Referencia a objeto APDU perteneciente al JCRE.                                             */
    /*****************************************************************************************************************/
    public abstract void process(APDU apdu) throws ISOException;

    /*****************************************************************************************************************/
    /* Metodo        : select.                                                                                       */
    /* Descripcion   : Metodo llamado por el JCRE para informar a este applet que ha sido seleccionado cuando ningun */
    /*                 otro applet del mismo paquete esta activo en otro canal logico.                               */
    /* Retorna       : TRUE si el applet se ha seleccionado correctamente o FALSE en caso contrario.                 */
    /*****************************************************************************************************************/
    public boolean select(){

        return(true);
    }

    /*****************************************************************************************************************/
    /* Metodo        : deselect.                                                                                     */
    /* Descripcion   : Metodo llamado por el JCRE para informar a este applet seleccionado actualmente esta siendo   */
    /*                 des-seleccionado en este canal logico y que ningun applet del mismo paquete esta activo       */
    /*                 en otro canal logico.                                                                         */
    /* Parametros    : Ninguno                                                                                       */
    /*****************************************************************************************************************/
    public void deselect(){

    }

    /*****************************************************************************************************************/
    /* Metodo        : getShareableInterfaceObject.                                                                  */
    /* Descripcion   : Metodo llamado por el JCRE para obtener un objeto de interface Shareable de este server applet*/
    /*                 como respuesta a la peticion de un applet cliente.                                            */
    /* Parametros    :                                                                                               */
    /*  clientAID    : Referencia al objeto AID del applet cliente que solicita a este applet un SIO.                */
    /*  parameter    : Parametro opcional.                                                                           */
    /* Retorna       : Referencia a SIO, o null en caso de que el applet decida no devolver ninguna referencia.      */
    /*****************************************************************************************************************/
    public Shareable getShareableInterfaceObject(AID clientAID, byte parameter){

        return(null);
    }

    /*****************************************************************************************************************/
    /* Metodo          : register.                                                                                   */
    /* Descripcion     : Metodo llamado por este applet para registrarse con el JCRE asignando su AID por defecto.   */
    /*****************************************************************************************************************/
    protected final void register() throws SystemException{

        short installContext = InternalNativoJavaCard.getCurrentFrameContext();

        //No es necesario cambiar al contexto del JCRE porque la tabla de applets es nativa
        //Cambio al contexto del JCRE 
        //InternalNativo.switchContext(AppletTable.JCRE_CONTEXT);

        //Buscamos la entrada de la tabla de applet esta relacionada con este proceso de instalacion.
        short index = InternalNativoJavaCard.findAppletByContext(installContext);

        if ((index == APP_NULL) || (InternalNativoJavaCard.getEstadoApplet(index) != LOADED)){

            SystemException.throwIt( SystemException.ILLEGAL_AID );
        }

        //AID appletAID = InternalNativoJavaCard.getAIDClaseApplet(index);
        AID appletAID = InternalNativoJavaCard.getAIDInstancia();

        if ( InternalNativoJavaCard.findApplet(appletAID) != APP_NULL){

            SystemException.throwIt( SystemException.ILLEGAL_AID );
        }

        //Registramos en la tabla de applet.
        if (InternalNativoJavaCard.setObjetoApplet(index, this) != 0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }

        if (InternalNativoJavaCard.setAIDApplet(index, appletAID) != 0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
     
        // #if $ant:GPcontactless == true
        // Nos creamos el objeto GPRegistryEntry
        GPCLRegistryEntry registro = new NormalGPCLRegistryEntry(index);
        // Almacenamos el registro en la tabla de Applets
        if(InternalNativoJavaCard.setRegistryEntry(registro, index) != 0){

                        TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
        //#else #if $ant:GP22 == true
        GPRegistryEntry registro = new NormalGPRegistryEntry(index);
        // Almacenamos el registro en la tabla de Applets
        if(InternalNativoJavaCard.setRegistryEntry(registro, index) != 0){

                        TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
        //#else
        //En GlobalPlatform 2.1.1 no nos creamos el GPRegistry
        //#endif
        //#endif

       
        //En este momento es cuando el estado de la instancia pasa a INSTALLED o a SELECTABLE
        //if (InternalNativo.setEstadoApplet(index, REGISTERED) != 0){
        if (InternalNativoJavaCard.setEstadoApplet(index) == (short)0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
    }

    /*****************************************************************************************************************/
    /* Metodo          : register.                                                                                   */
    /* Descripcion     : Metodo llamado por este applet para registrarse con el JCRE con los datos de AID existentes */
    /*                   en el array pasado como parametro.                                                          */
    /* Parametros      :                                                                                             */
    /*  bArray         : Objeto array de bytes.                                                                      */
    /*  offset         : Offset dentro del array de bytes.                                                           */
    /*  bLength        : Longitud de datos a partir del offset.                                                      */
    /*****************************************************************************************************************/
    protected final void register(byte[] bArray, short bOffset, byte bLength) throws SystemException{

        //Comprobamos si la longitud pasada es la correcta
        if ( (bLength < (byte)5)||(bLength > (byte)16)){

            SystemException.throwIt( SystemException.ILLEGAL_VALUE );
        }

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(bArray);

        short installContext = InternalNativoJavaCard.getCurrentFrameContext();

        //No es necesario cambiar al contexto del JCRE porque la tabla de applets es nativa
        //Cambio al contexto del JCRE 
        //InternalNativo.switchContext(AppletTable.JCRE_CONTEXT);

        //Buscamos la entrada de la tabla de applet esta relacionada con este proceso de instalacion.
        short index = InternalNativoJavaCard.findAppletByContext(installContext);

        if ((index == APP_NULL) || (InternalNativoJavaCard.getEstadoApplet(index) != LOADED)){

            SystemException.throwIt( SystemException.ILLEGAL_AID );
        }

        if (InternalNativoJavaCard.findAppletArrayNative(bArray, bOffset, bLength) != APP_NULL){

            SystemException.throwIt( SystemException.ILLEGAL_AID );
        }
				
        // Analizamos el AID pasado como parametro
//        if(InternalNativoJavaCard.analizaAID(bArray, (short)bOffset, (byte)bLength)){
//
//                        SystemException.throwIt( SystemException.ILLEGAL_AID );
//        }
				
         //No existe ninguna instancia de applet registrada con este AID.
        AID appletAID = new AID(bArray, (short)bOffset, (byte)bLength);

        //Los objetos AID creados por el JCRE son JCRE Entry Point permanentes.
        InternalNativoJavaCard.setContext((Object)appletAID, JCRE_ENTRY_POINT_PERMANENTE);

        //Registramos en la tabla de applet.
        if (InternalNativoJavaCard.setObjetoApplet(index, this) != 0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }

        if (InternalNativoJavaCard.setAIDApplet(index, appletAID) != 0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }


        // Comprobamos si el RID encaja con el AID de clase
        //if (!AppletTable.applets[index].classAID.RIDEquals(appletAID)) {
//        if (InternalNativoJavaCard.getAIDClaseApplet(index).RIDEquals(appletAID) == false){
//
//            SystemException.throwIt(SystemException.ILLEGAL_AID);
//        }

        // #if $ant:GPcontactless == true
        // Nos creamos el objeto GPRegistryEntry
        GPCLRegistryEntry registro = new NormalGPCLRegistryEntry(index);
        // Almacenamos el registro en la tabla de Applets
        if(InternalNativoJavaCard.setRegistryEntry(registro, index) != 0){

                        TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
        //#else #if $ant:GP22 == true
        GPRegistryEntry registro = new NormalGPRegistryEntry(index);
        // Almacenamos el registro en la tabla de Applets
        if(InternalNativoJavaCard.setRegistryEntry(registro, index) != 0){

                        TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
        //#else
        //En GlobalPlatform 2.1.1 no nos creamos el GPRegistry
        //#endif
        //#endif
        
        //En este momento es cuando el estado de la instancia pasa a INSTALLED o a SELECTABLE
        //if (InternalNativo.setEstadoApplet(index, REGISTERED) != (byte)0){
        if (InternalNativoJavaCard.setEstadoApplet(index) == (short)0){

            TransactionException.throwIt(TransactionException.BUFFER_FULL);
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : selectingApplet.                                                                              */
    /* Descripcion   : Este metodo es usado por el applet dentro del metodo process para distinguir el comando SELECT*/
    /*                 que ha sido utilizado para seleccionar este applet.                                           */
    /* Retorna       : TRUE si el applet estan siendo seleccionado o FALSE en caso contrario.                        */
    /*****************************************************************************************************************/
    protected final boolean selectingApplet(){

        return(InternalNativoJavaCard.getSelecting());
    }
	
// Version 3.0.5
//#if $ant:JC_305 == true
	/********************************************************************************************************************/
    /* Method		:	reSelectingApplet.																				*/
    /* Description	:	This method is used by the applet's process() method or the select() method or applet's			*/
	/*					deselect() method to determine if it itself is being re-selected on this logical channel. This	*/
	/*					method returns true if and only if the currently selected applet was deselected on this logical */
	/*					channel just prior to the current selection.													*/
    /* Returns		:	true if this applet is being re-selected														*/
    /********************************************************************************************************************/	
	protected static boolean reSelectingApplet() {
		return (InternalNativoJavaCard.getReSelecting());
	}
//#endif

}
