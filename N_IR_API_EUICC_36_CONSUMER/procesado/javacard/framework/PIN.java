
package javacard.framework;

/*********************************************************************************************************************/
/* Descripcion : Este interfaz representa un PIN. Una implementacion debe mantener estos valores internos:           */
/*               1: Pin Value.                                                                                      */
/*               2: Try Limit.                                                                                      */
/*               3: Max Pin Size.                                                                                   */
/*               4: Try_Counter.                                                                                    */
/*               5: Validated Flag.                                                                                 */
/*               Este interface no hace ninguna indicacion de donde se deben almancenar los datos del PIN para poder */
/*               realizar la comparacion.                                                                            */
/*               Una implementacion propietaria de este interface debe proporcionar la manera de                     */
/*               inicializar/actualizar el valor del PIN. Tambien, debe de proteger contra ataques basados en        */
/*               prediccion de flujo de programa.                                                                    */
/*               Incluso si una transaccion esta en progreso, estados internos tales como try counter, el flag de    */
/*               validacion y el estado de bloqueo debe no estar condicionalmente actualizados durante la            */
/*               presentacion de PIN.                                                                                */
/*********************************************************************************************************************/
public interface PIN {

    /*****************************************************************************************************************/
    /* Metodo        : getTriesRemaining.                                                                            */
    /* Descripcion   : Devuelve el numero de intentos que quedan para presentar incorrectamente un PIN antes de que  */
    /*                 quede bloqueado.                                                                              */
    /* Retorna       : Numero de intentos restantes.                                                                 */
    /*****************************************************************************************************************/
     public byte getTriesRemaining();

    /*****************************************************************************************************************/
    /* Metodo        : check.                                                                                        */
    /* Descripcion   : Compara el pin recibido como parametro a partir de offset y con la longitud dada contra el    */
    /*                 PIN value del objecto de la clase que implementa este interface.                              */
    /* Retorna       :                                                                                               */
    /*  TRUE         : PIN correcto.                                                                                 */
    /*  FALSE        : PIN incorrecto.                                                                               */
    /*****************************************************************************************************************/
     public boolean check(byte[] pin, short offset, byte length) throws ArrayIndexOutOfBoundsException,
                                                                        NullPointerException;

    /*****************************************************************************************************************/
    /* Metodo        : isValidated.                                                                                  */
    /* Descripcion   : Retorna true si un valor correcto de PIN ha sido presentado correctamente desde el ultimo     */
    /*                 card reset o desde la ultima llamada el metodo reset().                                       */
    /* Retorna       :                                                                                               */
    /*  TRUE         : PIN validado.                                                                                 */
    /*  FALSE        : PIN no validado.                                                                              */
    /*****************************************************************************************************************/
     public boolean isValidated();

    /*****************************************************************************************************************/
    /* Metodo        : reset.                                                                                        */
    /* Descripcion   : Si el flag de validacion esta activo, se reseta el flag y tambien se resetea el contador de   */
    /*                 intentos al valor del limite de intentos. En caso contrario no hace nada.                     */
    /*****************************************************************************************************************/
     public void reset();

}

