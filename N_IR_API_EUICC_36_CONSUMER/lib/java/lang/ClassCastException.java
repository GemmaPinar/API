
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto ClassCastException perteneciente al JCRE es lanzado cuando la VM detecta un intento de    */
/*               castear un objeto a una subclase no definida en su jerarquia de clases.                             */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class ClassCastException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public ClassCastException() {

    }

}

