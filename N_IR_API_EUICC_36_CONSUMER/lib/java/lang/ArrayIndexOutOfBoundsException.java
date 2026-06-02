
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto ArrayIndexOutOfBoundsException perteneciente al JCRE es lanzado cuando la VM detecta que  */
/*               un array ha sido accedido con un indice ilegal, ya sea porque el indice es negativo o mayor o igual */
/*               que el tamaño del array.                                                                            */
/*               Los objetos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que     */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class ArrayIndexOutOfBoundsException extends IndexOutOfBoundsException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public ArrayIndexOutOfBoundsException() {

    }

}
