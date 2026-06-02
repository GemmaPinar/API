
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto ArrayStoreException perteneciente al JCRE es lanzado cuando la VM detecta un intento de   */
/*               almacenamiento incorrecto de un objeto de tipo no compatible con el array de objetos definido en el */
/*               cual se quiere almacenar.                                                                           */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class ArrayStoreException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public ArrayStoreException() {

    }

}

