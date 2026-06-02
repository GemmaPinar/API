
package javacard.framework;

import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase encapsula el AID asociado con un applet. Un AID se define en ISO7816 como una secuencia  */
/*               de bytes de entre 5 y 16 bytes de longitud. El JCRE crea instancias de la clase AID para identificar*/
/*               y manejar cada applet en la tarjeta. Las applets no necesitan crear instancias de esta clase.       */
/*               Un applet puede solicitar y usar instancias pertenecientes al JCRE para identificarse a si mismo o a*/
/*               otras applets. Las instancias de la clase AID pertenecientes al JCRE son JCRE Entry Point Objects y */
/*               pueden ser accedidas desde cualquier contexto de applet.                                            */
/*               Las referencias a estos objetos permanentes pueden ser almacenadas y reusadas.                      */
/*               Una instancia de applet puede obtener una referencia la instancia de su AID perteneciente al JCRE   */
/*               usando el metodo JCSystem.getAID() o de otro applet usando el metodo JCSystem.lookupAID().          */
/*               Un applet usa las instancias de AID para solicitar compartir otro objeto de otro applet o para      */
/*               controlar el acceso a los objetos shareables de otro applet.                                        */
/*********************************************************************************************************************/
public class AID{

    byte[] elAID;

    /*****************************************************************************************************************/
    /* Metodo           : Constructor.                                                                               */
    /* Descripcion      : El JCRE usa este constructor para crear una nueva instancia AID encapsulando los bytes de  */
    /*                    AID especificados en el array pasado como parametro.                                       */
    /* Parametros       :                                                                                            */
    /*  bArray          : array de bytes conteniendo los bytes de AID.                                               */
    /*  offset          : comienzo de los bytes de AID dentro del array.                                             */
    /*  length          : longitud de los bytes de AID dentro del array.                                             */
    /*****************************************************************************************************************/
    public AID(byte[] bArray, short offset, byte length) throws SystemException,NullPointerException,
                                                                ArrayIndexOutOfBoundsException,
                                                                SecurityException {
        //En esta version este metodo puede lanzar SecurityException, SystemException, NullPointerException
        // y ArrayIndexOutofBoundsException

        // Verificamos que el array sea correcto
        InternalNativoJavaCard.verificaArray(bArray, offset, length);

        if ((length < (byte)5) || (length > (byte)16)) {

                SystemException.throwIt(SystemException.ILLEGAL_VALUE);
        }

        elAID = new byte[length];
        // Copia atomica
        InternalNativoJavaCard.arrayCopy( bArray, offset, elAID, (short)0, (short)length, (byte)0x01);
    }


    /*****************************************************************************************************************/
    /* Metodo       : getBytes.                                                                                      */
    /* Descripcion  : Este metodo es llamado para obtener los bytes encapsulados dentro del objeto AID sobre el que  */
    /*                se ejecuta copiandolos en el array pasado como parametro.                                      */
    /* Parametros   :                                                                                                */
    /*  dest        : array de bytes donde copiar los bytes de AID del objeto AID.                                   */
    /*  offset      : offset dentro del array de bytes de destino a partir del cual copiar los bytes de AID del      */
    /*                objeto sobre el que se ejecuta este metodo.                                                    */
    /*****************************************************************************************************************/
    public final byte getBytes (byte[] dest, short offset)throws NullPointerException,
                                                           ArrayIndexOutOfBoundsException,
                                                           SecurityException{
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(dest);
		
        //En esta version este metodo puede lanzar SecurityException, NullPointerException
        // y ArrayIndexOutofBoundsException
				// Copia atomica
        InternalNativoJavaCard.arrayCopy( elAID, (short)0, dest, offset, (short)elAID.length, (byte)0x01);
        return((byte)elAID.length);
    }


    /*****************************************************************************************************************/
    /* Metodo       : getPartialBytes.                                                                               */
    /* Descripcion  : Obtiene parte de los bytes de AID encapsulados dentro del objeto AID comenzando en el offset   */
    /*                especificado y para la longitud especificada.                                                  */
    /* Parametros   :                                                                                                */
    /*  aidoffset   : offset dentro del array AID para comenzar a copiar bytes                                       */
    /*  dest        : byte array destino donde se copian los bytes parciales de AID                                  */
    /*  oOffset     : offset dentro del byte array de destino a partir del cual copiar los bytes parcialesd e AID    */
    /*  oLength     : numero de bytes a copiar en el destino. Un 0 implica que se copien los bytes restantes de AID  */
    /* Retorna      : Longitud real de los bytes devueltos en destino.                                               */
    /*****************************************************************************************************************/
    public final byte getPartialBytes (short aidOffset, byte[] dest, short oOffset, byte oLength)throws NullPointerException,
                                                                                                  ArrayIndexOutOfBoundsException,
                                                                                                  SecurityException{

        byte	tam;
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(dest);
        
        if(oLength == 0)
        
            tam = (byte)(elAID.length-aidOffset);
        else
        
            tam =(byte)oLength;
        // Copia atomica
        InternalNativoJavaCard.arrayCopy( elAID, (short)aidOffset, dest, oOffset, (short)tam, (byte)0x01);

        return(tam);
    }


    /*****************************************************************************************************************/
    /* Metodo       : equals.                                                                                        */
    /* Descripcion  : Compara los bytes de AID del objeto AID sobre el que se ejecuta este metodo con los bytes de   */
    /*                AID del objeto pasado como parametro.                                                          */
    /*                El resultado es true si y solo si el objeto pasado como parametro no es null y si el objeto    */
    /*                pasado como parametro es un objeto AID que encapsula los mismos bytes de AID que el objeto AID */
    /*                sobre el que se ejecuta este metodo.                                                           */
    /*                Este metodo no lanza una NullPointerException.                                                 */
    /* Parametros   :                                                                                                */
    /*  anObject    : Objeto sobre el que comparar los bytes de AID encapsulados.                                    */
    /* Retorna      :                                                                                                */
    /*  TRUE        : si los bytes de AID del objeto pasado como parametro y los bytes de AID del objeto sobre el que*/
    /*                se invoca este metodo son iguales.                                                             */
    /*  FALSE       : si los bytes de AID del objeto pasado como parametro y los bytes de AID del objeto sobre el que*/
    /*                se invoca este metodo no son iguales, si la referencia al objeto pasado como parametro es null,*/
    /*                o si el la referencia al objeto pasado como parametro no es instancia de la clase AID.         */
    /*****************************************************************************************************************/
    public final boolean equals (Object anObject)throws SecurityException{
        //En esta version este metodo puede lanzar SecurityException

        if (anObject instanceof AID) {

            if (((AID)anObject).elAID.length == elAID.length){

                if ( InternalNativoJavaCard.arrayCompare(((AID)anObject).elAID, (short)0, elAID, (short)0, (short)elAID.length) == 0 ) {

                    return(true);
                }
            }
        }

        return (false);

    }


    /*****************************************************************************************************************/
    /* Metodo       : equals.                                                                                        */
    /* Descripcion  : Compara los bytes de AID del objeto AID sobre el que se ejecuta este metodo con los bytes de   */
    /*                AID encapsulados en el array pasado como parametro.                                            */
    /*                El resultado es true si y solo si el array pasado como argumento no es null y si los bytes de  */
    /*                AID que encapsula son los mismos bytes de AID que el objeto AID sobre el que se ejecuta este   */
    /*                metodo.                                                                                        */
    /*                Este metodo no lanza una NullPointerException.                                                 */
    /* Parametros   :                                                                                                */
    /*  bArray      : array que encapsula los bytes de AID a comparar.                                               */
    /*  offset      : offset dentro del array a partir del cual comparar los bytes de AID que encapsula.             */
    /*  length      : longitud total de los bytes de AID dentro del array.                                           */
    /* Retorna      :                                                                                                */
    /*  TRUE        : si los bytes de AID del array pasado como parametro y los bytes de AID del objeto sobre el que */
    /*                se invoca este metodo son iguales.                                                             */
    /*  FALSE       : si los bytes AID del array pasado como parametro y los bytes de AID del objeto sobre el que se */
    /*                invoca este metodo no son iguales o si la referencia al array es null.                         */
    /*****************************************************************************************************************/
    public final boolean equals (byte[] bArray, short offset, byte length)throws SecurityException,
                                                                           ArrayIndexOutOfBoundsException{
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(bArray);
		
        //En esta version este metodo puede lanzar SecurityException y ArrayIndexOutOfBoundsException
        //Este metodo no lanza NullPointerException
        if (bArray != null) {

						// Comprobamos los parametros del array
        		InternalNativoJavaCard.verificaArray(bArray, offset, (short)length);

            if (length == elAID.length) {

                if (InternalNativoJavaCard.arrayCompare(bArray, offset, elAID, (short)0, (short)length) == 0) {

                    return(true);
                }
            }
	    }

        return(false);
    }


    /*****************************************************************************************************************/
    /* Metodo       : partialequals.                                                                                 */
    /* Descripcion  : Comprueba si la secuencia parcial especificada de bytes de AID es igual a los primeros length  */
    /*                bytes de los bytes de AID de este objeto AID.                                                  */
    /*                El resultado es true si y solo si el array pasado como argumento no es null o si los primeros  */
    /*                length bytes de AID que encapsula a partir del offset indicado son los mismos que los primeros */
    /*                length bytes de AID del objeto AID sobre el que se ejecuta este metodo.                        */
    /*                Este metodo no lanza una NullPointerException.                                                 */
    /* Parametros   :                                                                                                */
    /*  bArray      : array que encapsula los bytes de AID a comparar.                                               */
    /*  offset      : offset dentro del array a partir del cual comparar los primeros length bytes de AID que        */
    /*                encapsula.                                                                                     */
    /*  length      : longitud de los primeros bytes de AID a comparar.                                              */
    /* Retorna      :                                                                                                */
    /*  TRUE        : si los length primeros bytes de AID del array pasado como parametro a partir del offset        */
    /*                indicado y los primeros length bytes de AID del objeto sobre el que se invoca este metodo son  */
    /*                iguales.                                                                                       */
    /*  FALSE       : si los primeros length bytes de AID del array pasado como parametro a partir del offset        */
    /*                y primeros length bytes de AID del objeto sobre el que se invoca este metodo no son iguales o  */
    /*                si la referencia al array es null.                                                             */
    /*****************************************************************************************************************/
    public final boolean partialEquals (byte[] bArray, short offset, byte length)throws SecurityException,
                                                                                  ArrayIndexOutOfBoundsException{
        //En esta version este metodo puede lanzar SecurityException y ArrayIndexOutOfBoundsException
        //Este metodo no lanza NullPointerException
        if (bArray != null){

        		// Comprobamos los parametros del array
        		InternalNativoJavaCard.verificaArray(bArray, offset, (short)length);

            if ( length <= elAID.length) {

                if ( InternalNativoJavaCard.arrayCompare(bArray, offset, elAID, (short)0, (short)length) == 0) {

                    return(true);
                }
            }
        }

        return(false);
    }


    /*****************************************************************************************************************/
    /* Metodo       : RIDEquals.                                                                                     */
    /* Descripcion  : Compara los RID bytes de AID del objeto AID sobre el que se ejecuta este metodo con los RID    */
    /*                bytes de AID encapsulados en el objeto AID pasado como parametro.                              */
    /*                El resultado es true si y solo si el objeto pasado como argumento no es null y si los RID bytes*/
    /*                de AID que encapsula son los mismos que los RID bytes de AID que el objeto AID sobre el que se */
    /*                ejecuta este metodo.                                                                           */
    /*                Indicar que los RID bytes de un AID son sus primeros 5 bytes. Ver ISO 7816-5.                  */
    /*                Este metodo no lanza una NullPointerException.                                                 */
    /* Parametros   :                                                                                                */
    /*  otherAID    : objeto AID sobre el que comparar los RID bytes de AID que encapsula.                           */
    /* Retorna      :                                                                                                */
    /*  TRUE        : si los RID bytes AID del objeto pasado como parametro y los RID bytes AID del objeto sobre el  */
    /*                que se invoca este metodo son iguales.                                                         */
    /*  FALSE       : si los RID bytes AID del objeto pasado como parametro y los RID bytes AID del objeto sobre el  */
    /*                que se invoca este metodo no son iguales o si la referencia al objeto pasado como parametro es */
    /*                null.                                                                                          */
    /*****************************************************************************************************************/
    public final boolean RIDEquals (AID otherAID)throws SecurityException{

        //En esta version este metodo puede lanzar SecurityException y ArrayIndexOutOfBoundsException
        //Este metodo no lanza NullPointerException
        if ( otherAID != null ){

            if ( InternalNativoJavaCard.arrayCompare(elAID, (short)0, otherAID.elAID, (short)0, (short)5) == 0) {

                return(true);
            }
        }

        return(false);
    }

}

