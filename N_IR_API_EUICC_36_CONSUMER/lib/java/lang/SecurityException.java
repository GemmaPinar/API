
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : Un objeto SecurityException perteneciente al JCRE es lanzado por la VM para indicar una violacion de*/
/*               seguridad, por ejemplo, ante un intento de acceder ilegalmente a un objeto que pertenece a otro     */
/*               applet. Tambien puede ser opcionalmente lanzada por la VM para indicar restricciones en el lenguaje,*/
/*               tales como intentos de invocar metodos privados de otras clases, etc.                               */
/*               Los objectos del JCRE de clases de excepcion son JCRE Entry Point Objects temporales, por lo que    */
/*               pueden ser accedidos desde cualquier contexto de applet. Las referencias a estos objetos temporales */
/*               no pueden ser almacenadas en variables de clase, variables de instancia o componentes de arrays.    */
/*********************************************************************************************************************/
public class SecurityException extends RuntimeException {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public SecurityException() {

    }

}
