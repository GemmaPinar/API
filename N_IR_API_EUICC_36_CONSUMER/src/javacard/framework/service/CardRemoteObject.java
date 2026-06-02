
package javacard.framework.service;

import java.rmi.*;
import javacard.framework.*;
import mmar.nativojc.*;


/*********************************************************************************************************************/
/* Descripcion : Clase base apropiada para los objetos remotos de la plataforma Java Card. Una instancia de una      */
/*               subclase de CardRemoteObject sera exportada automaticamente despues de su construccion.             */
/*********************************************************************************************************************/
public class CardRemoteObject implements Remote {

    /*****************************************************************************************************************/
    /* Descripcion   : Constructor. Automaticamente exporta el objeto. Cuando se exporta el objeto esta habilitado   */
    /*                 para el acceso remoto desde fuera de la tarjeta hasta que se deshabilita la exportacion. Solo */
    /*                 cuando el objeto se habilita para el acceso remoto puede ser devuelto como referencia inicial */
    /*                 durante la seleccion o la devolucion por un metodo remoto. Ademas, los metodos remotos pueden */
    /*                 invocarse solo en objetos de acceso remoto.                                                   */
    /*****************************************************************************************************************/
     public CardRemoteObject(){

     }

    /*****************************************************************************************************************/
    /* Metodo        : export.                                                                                       */
    /* Descripcion   : Exporta el objeto especificado. El objeto podra ser accedido por acceso remote hasta su       */
    /*                 deshabilitacion, para ello debera bien enviarse como referencia inicial o ser devuelto por un */
    /*                 metodo remoto.                                                                                */
    /* parametros    :                                                                                               */
    /*  obj          : el objeto accesible remotamente.                                                              */
    /*****************************************************************************************************************/
    public static void export(Remote obj)throws SecurityException, SystemException {

        //Hay que comprobar si se lanza SystemException.NO_RESOURCE debido a un exceso de objetos remotos exportados
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(obj);

        InternalNativoJavaCard.export(obj);
    }

    /*****************************************************************************************************************/
    /* Metodo        : unexport.                                                                                     */
    /* Descripcion   : Deshabilita la exportacion del objeto remoto especificado. Despues de aplicar este metodo, el */
    /*                 objeto no podra ser accedido remotamente desde fuera de la tarjeta hasta que alguien lo       */
    /*                 exporte de nuevo.                                                                             */
    /* parametros    :                                                                                               */
    /*  obj          : el objeto accesible remotamente.                                                              */
    /*****************************************************************************************************************/
    public static void unexport(Remote obj)throws SecurityException {

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(obj);

        InternalNativoJavaCard.unexport(obj);
    }

}