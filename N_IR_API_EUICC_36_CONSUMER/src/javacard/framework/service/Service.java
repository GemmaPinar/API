
package javacard.framework.service;

import javacard.framework.*;

/*********************************************************************************************************************/
/* Descripcion : Este es el interfaz base para la estructura de servicios en la plataforma Java Card. Un objeto      */
/*               Service es un objeto que es capaz de realizar de forma parcial o completa el procesado de           */
/*               un conjunto de comandos entrantes encapsulados en un objeto APDU.                                   */
/*               Los servicios colaboran en pre-procesado, procesado de comando y pos-procesado de comandos entrantes*/
/*               en objetos APDU. Comparten el mismo objeto APDU usando la estructura de comunicacion y el formato   */
/*               CSF definido en la clase BasicService. Una aplicacion se construye combinando pre-construccion y    */
/*               servicios recien definidos entro del objeto Dispatcher.                                             */
/*********************************************************************************************************************/
public interface Service {

    /*****************************************************************************************************************/
    /* Metodo        : processCommand.                                                                               */
    /* Descripcion   : Procesa el comando dentro del objeto APDU. Cuando se invoca, el objeto APDU bormalmente       */
    /*                 deberia estar en STATE_INITIAL con el buffer APDU en el formato Init o en STATE_FULL_INCOMING */
    /*                 con el buffer APDU en el formato Input Ready definido en la clase BasicService.               */
    /* Parametros    :                                                                                               */
    /*  apdu         : El objeto APDU que contiene el comando que sera procesado                                     */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si el comando ha sido procesado                                                               */
    /*  FALSE        : Si el comando no ha sido procesado                                                            */
    /*****************************************************************************************************************/
     public boolean processCommand(APDU apdu);

    /*****************************************************************************************************************/
    /* Metodo        : processDataIn.                                                                                */
    /* Descripcion   : Pre-procesa los datos de entrada del comando dentro del objeto APDU. Cuando se invoca, el     */
    /*                 objeto APDU bormalmente deberia estar en STATE_INITIAL con el buffer APDU en el formato Init  */
    /*                 o en STATE_FULL_INCOMING con el buffer APDU en el formato Input Ready definido                */
    /*                 en la clase BasicService.                                                                     */
    /* Parametros    :                                                                                               */
    /*  apdu         : El objeto APDU que contiene el comando que sera procesado                                     */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si el prodesado de los datos de entrada ha terminado                                          */
    /*  FALSE        : Si el prodesado de los datos de entrada no ha terminado                                       */
    /*****************************************************************************************************************/
     public boolean processDataIn(APDU apdu);

    /*****************************************************************************************************************/
    /* Metodo        : processDataOut.                                                                               */
    /* Descripcion   : Pos-procesa los datos de salida del comando dentro del objeto APDU. Cuando se invoca, el      */
    /*                 objeto APDU bormalmente deberia estar en STATE_OUTGOING con el buffer APDU en el formato      */
    /*                 Output Ready definido en la clase BasicService.                                               */
    /* Parametros    :                                                                                               */
    /*  apdu         : El objeto APDU que contiene el comando que sera procesado                                     */
    /* Retorna       :                                                                                               */
    /*  TRUE         : Si el prodesado de los datos de salida ha terminado.                                          */
    /*  FALSE        : Si el prodesado de los datos de salida no ha terminado.                                       */
    /*****************************************************************************************************************/
     public boolean processDataOut(APDU apdu);

}
