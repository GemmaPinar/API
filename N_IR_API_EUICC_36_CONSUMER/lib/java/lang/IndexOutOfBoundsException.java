
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto IndexOutOfBoundsException perteneciente al JCRE es lanzado cuando la VM detecta un indice */
/*               de algun tipo que esta fuera de rango.                                                              */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class IndexOutOfBoundsException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public IndexOutOfBoundsException() {

    }

}
