
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto NegativeArraySizeException perteneciente al JCRE es lanzado por la VM por intentar crear  */
/*               un array con tamaño negativo.                                                                       */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class NegativeArraySizeException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public NegativeArraySizeException() {

    }

}
