
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz suministra un interfaz de enlace para el JCRE para informar al applet sobre el ciclo  */
/*               de vida de los eventos. Una instancia de applet( subclase de Applet) deberia implementar este       */
/*               interfaz si necesitara ser informado sobre el ciclo de vida de los eventos soportados.              */
/*********************************************************************************************************************/
public interface AppletEvent {

    /*****************************************************************************************************************/
    /* Metodo        : uninstall.                                                                                    */
    /* Descripcion   : Metodo llamado por el JCRE para informar a esta instancia de applet de que el gestor de       */
    /*                 de eliminacion de Applet ha sido solicitado para eliminarlo. Este metodo es invocado por el   */
    /*                 gestor de eliminacion de applet antes de realizar cualquier comprobacion de dependencia.      */
    /*                 El gestor de eliminacion de applet realizara las comprobaciones de dependencia a la vuelta de */
    /*                 este metodo. Si las reglas de dependencia no lo permiten, la instancia de applet no sera      */
    /*                 eliminada.                                                                                    */
    /* Parametros    : Ninguno.                                                                                      */
    /*****************************************************************************************************************/
     public void uninstall();

}

