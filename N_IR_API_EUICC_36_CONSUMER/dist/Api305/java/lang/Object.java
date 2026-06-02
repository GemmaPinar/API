
package java.lang;

/*********************************************************************************************************************/
/* Descripcion : La clase Object es la raiz de la jerarquia de clases Java Card. Todas las clases tienen al codigo   */
/*               Object como superclase.                                                                             */
/*               Todos los objetos, incluyendo arrays, implementan los metodos de esta clase.                        */
/*********************************************************************************************************************/
public class Object {

    /*****************************************************************************************************************/
    /* Descripción   : Constructor.                                                                                  */
    /*****************************************************************************************************************/
    public Object() {

    }


    /*****************************************************************************************************************/
    /* Descripcion : Comparacion de objetos.                                                                         */
    /* Retorna     :                                                                                                 */
    /*  TRUE       : si el objeto pasado como parametro es exactamente igual que el objeto sobre el que se invoca    */
    /*               este metodo.                                                                                    */
    /*  FALSE      : si el objeto pasado como parametro no es exactamente igual que el objeto sobre el que se invoca */
    /*               este metodo.                                                                                    */
    /*****************************************************************************************************************/
    public boolean equals(Object obj) {

    	return ((this == obj));

    }

}
