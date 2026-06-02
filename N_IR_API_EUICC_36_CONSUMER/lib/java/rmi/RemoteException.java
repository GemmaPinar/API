
package java.rmi;

import  java.io.*;

/*********************************************************************************************************************/
/* Descripcion : Una instancia de RemoteException perteneciente al JCRE se lanza para indicar que se ha producido    */
/*               una excepcion de comunicacion durante la ejecucion de una llamada a un metodo remoto. Cada          */
/*               metodo de un interfaz remoto, un interfaz que implementa java.rmi.Remote, debe listar               */
/*               RemoteException o una superclase en su sentencia trhows.                                            */
/*********************************************************************************************************************/
public class RemoteException extends IOException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public RemoteException() {

    }

}
