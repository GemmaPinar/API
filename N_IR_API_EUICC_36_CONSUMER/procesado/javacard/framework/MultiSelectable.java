
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz identifica a la implementacion de la subclase Applet como capaz de                    */
/*               selecciones concurrentes. Un applet multiseleccionable es una subclase de javacard.framework.Applet */
/*               el cual directa o indirectamente implementa este interfaz. Todos los applets dentro de un paquete   */
/*               de applet deben ser multiseleccionables. Si no lo son, entonces ninguno de los applets pueden ser   */
/*               multiseleccionables.                                                                                */
/*               Una instancia de un applet multiseleccionable puede ser seleccionada en un canal logico mientras la */
/*               misma instancia del applet u otra instancia de applet dentro del mismo paquete esta activa en otro  */
/*               canal logico.                                                                                       */
/*               Los metodos de este interfaz son invocados por el JCRE solo cuando:                                 */
/*               - la misma instancia de applet esta todavia activa en otro canal logico, u                          */
/*               - otra instancia de applet desde el mismo paquete esta todavia activa en otro canal logico          */
/*********************************************************************************************************************/
public interface MultiSelectable {

    /*****************************************************************************************************************/
    /* Metodo        : deselect.                                                                                     */
    /* Descripcion   : Metodo llamado por el JCRE para informar que la instancia de applet actualmente seleccionada  */
    /*                 esta siendo deseleccionada en este canal logico mientras la misma instancia de applet u otra  */
    /*                 dentro del mismo paquete permanece todavia activa en otro canal logico. Despues de            */
    /*                 deseleccionarlo, este canal logico sera cerrado  u otra instancia se seleccionara en este     */
    /*                 canal logico. Este metodo se llama cuando el JCRE recibe el comando SELECT APDU o             */
    /*                 MANAGE CHANNEL(cerrar). Ademas, este metodo se llama antes de invocar otra instancia de applet*/
    /*                 o al metodo select() de esta instancia de applet.                                             */
    /* Parametros    :                                                                                               */
    /*  appInstStillActive: flag boolean;TRUE cuando la misma instancia de applet esta todavia activa en otro canal  */
    /*                        logico y FALSE de otro modo.                                                           */
    /*****************************************************************************************************************/
     public void deselect(boolean appInstStillActive);

    /*****************************************************************************************************************/
    /* Metodo        : select.                                                                                       */
    /* Descripcion   : Metodo llamado por el JCRE para informar que esta instancia de applet ha sido seleccionada    */
    /*                 mientras la misma instancia de applet u otra dentro del mismo paquete permanece todavia activa*/
    /*                 en otro canal logico.                                                                         */
    /*                 Este metodo se llama cuando se recibe un comando MANAGE CHANNEL APDU(abrir) o SELECT APDU y   */
    /*                 y antes de que la instancia de applet sea seleccionada. Los comandos SELECT APDU usan los     */
    /*                 bytes de AID de la instancia para la seleccion del applet.                                    */
    /* Parametros    :                                                                                               */
    /*  appInstAlreadyActive: flag boolean;TRUE cuando la misma instancia de applet esta todavia activa en otro canal*/
    /*                        logico y FALSE de otro modo.                                                           */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si la instancia de applet acepta la seleccion.                                                */
    /*  FALSE        : Si la instancia de applet deniega la seleccion.                                               */
    /*****************************************************************************************************************/
     public boolean select(boolean appInstAlreadyActive);

}

