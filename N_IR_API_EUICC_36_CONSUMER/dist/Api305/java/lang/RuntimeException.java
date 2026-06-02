
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : RuntimeException es la superclase de todas las excepciones que pueden ser lanzadas durante el normal*/
/*               funcionamiento de la VM.                                                                            */
/*               Un metodo no es preciso que declare en su clausula throws ninguna subclase de RuntimeException, que */
/*               pueda ser lanzada durante su ejecucion, pero no podra  capturarla y por lo tanto tratarla.          */
/*********************************************************************************************************************/
public class RuntimeException extends Exception {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public RuntimeException() {

    }

}
