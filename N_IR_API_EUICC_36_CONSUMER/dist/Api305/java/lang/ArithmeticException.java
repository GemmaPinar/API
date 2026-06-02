
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto ArithmeticException perteneciente al JCRE es lanzado por la VM cuando una condicion       */
/*               aritmetica excepcional ocurre.                                                                      */
/*               Por ejemplo, division por cero, es una condicion aritmetica excepcional.                            */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class ArithmeticException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public ArithmeticException() {

    }

}
