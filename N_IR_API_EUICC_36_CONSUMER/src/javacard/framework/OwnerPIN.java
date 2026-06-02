
package javacard.framework;

import  mmar.nativojc.*;


/*********************************************************************************************************************/
/* Descripcion : Esta clase representa un PIN propietario. Su comportamiento esta definido por el interface PIN.     */
/*               Proporciona la capacidad de actualizar el valor del PIN.                                            */
/*               La implementacion de esta clase debe de estar protegida contra ataques basados en prediccion de     */
/*               flujo de programas. Incluso si una transaccion esta en progreso, estados internos como el contador  */
/*               de intentos, el flag de validacion y el estado de bloqueo no deben ser condicionalmente             */
/*               actualizados durante la presentacion de un PIN.                                                     */
/*               Si la implementacion de esta clase crea arrays transitorios, se debe asegurar que son de tipo       */
/*               CLEAR_ON_RESET.                                                                                     */
/*********************************************************************************************************************/
public class OwnerPIN implements PIN{

    //Numero maximo de veces que un PIN incorrecto puede ser presentado antes de que el PIN sea bloqueado.
	//Cuando el PIN es bloqueado, no puede ser validado incluso con una presentacion de PIN correcta.
	private byte maxTries;

	//Valor del PIN.
	private byte[] pinValue;

	//Flag de validacion, 0x5A si un PIN valido ha sido presentado.
	//Este flag se resetea cada vez que la tarjeta se resetea.
	//Posicion 0 de pinSecure
	//pinSecure posicion 1 en adelante array auxiliar en RAM para el PIN
	private byte[] pinSecure;

	//El tamano actual del array pinValue.
	private short pinSize;

	//Maximo tamano del PIN
	private byte maxPin;

	//El numero de veces que restan para presentar de forma incorrecta el PIN.
	//Se declara como un array para que con arrayCopyNonAtomic pueda ser decrementado.
	private byte[] triesLeft;

	// Modo para usar en la securizacion
	private static final byte ENCRYPT = (byte) 0x02;

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Descripcion   : Inicializa una instancia de OwnerPIN.                                                         */
    /* Parametros    :                                                                                               */
    /*  tryLimit     : Numero maximo de intentos para presentar el PIN incorrectamente.                              */
    /*  maxPINSize   : maximo tamano del PIN permitido.                                                              */
    /*****************************************************************************************************************/
    public OwnerPIN(byte tryLimit, byte maxPINSize) throws PINException {

		short resto = 0;

		if ((maxPINSize < 1) || (tryLimit < 1)) {
			PINException.throwIt(PINException.ILLEGAL_VALUE);
		}

//EMV
//#if $ant:EMV == true
		// Si vamos a securizar necesitamos que sea multiplo de 8
		if ((maxPINSize % 8) != 0) {
			//maxPIN = (short)(maxPINSize + 8 - (maxPINSize%8));
			resto = (short) (8 - (maxPINSize % 8));
		}
//#endif

		pinValue = new byte[(short) (maxPINSize + resto)];

		// Estructura pinSecure -> Flag + array auxiliar pinSecure
		pinSecure = JCSystem.makeTransientByteArray((short) (1 + maxPINSize + resto), JCSystem.CLEAR_ON_RESET);
		InternalNativoJavaCard.arrayCopy(pinValue, (short) 0, pinSecure, (short) 1, (short) maxPINSize, (byte) 0x01);
		InternalNativoJavaCard.securingArray(pinSecure, (short) 1, (short) maxPINSize, ENCRYPT);
		InternalNativoJavaCard.arrayCopy(pinSecure, (short) 1, pinValue, (short) 0, (short) (maxPINSize + resto), (byte) 0x01);

		pinSize = (short) maxPINSize;
		maxPin = maxPINSize;
		maxTries = tryLimit;
		//numero de intentos -> 2 bytes -> [negado,numero]
		triesLeft = new byte[2];
		triesLeft[0] = (byte) ~tryLimit;
		triesLeft[1] = tryLimit;
	}

    /*****************************************************************************************************************/
    /* Metodo        : getValidatedFlag.                                                                             */
    /* Descripcion   : Este metodo retorna el flag de validacion. Este metodo esta pensado para subclases de esta    */
    /*                 clase para acceder o sobreescribir el estado interno del PIN del objeto OwnerPIN.             */
    /* Retorna       :                                                                                               */
    /*  TRUE         : PIN validado.                                                                                 */
    /*  FALSE        : PIN no validado.                                                                              */
    /*****************************************************************************************************************/
    protected boolean getValidatedFlag() {

        if(pinSecure[0] == 0x5A){
            return true;
        }else{
            return false;
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : setValidatedFlag.                                                                             */
    /* Descripcion   : Este metodo establece el flag de validacion.                                                  */
    /* Parametros    :                                                                                               */
    /*  value        : TRUE (PIN validado), FALSE (PIN no validado).                                                 */
    /*****************************************************************************************************************/
    protected void setValidatedFlag(boolean value) {

        //BRs: V.PERT.setValidatedFlag v2.0
        boolean safeValue = value;
        if (value && safeValue && (value == safeValue)) {
            pinSecure[0] = (byte) 0x5A;
        } else {
            pinSecure[0] = (byte) 0;
        }
}

    /*****************************************************************************************************************/
    /* Metodo        : getTriesRemaining.                                                                            */
    /* Descripcion   : Este metodo retorna el numero de veces que un PIN incorrecto puede ser presentado antes de    */
    /*                 que el PIN se quede bloqueado.                                                                */
    /* Retorna       : Numero de intentos que restan.                                                                */
    /*****************************************************************************************************************/
    public byte getTriesRemaining(){
//EMV
//#if $ant:EMV == true
        if (~triesLeft[0] != triesLeft[1])
        {
            InternalNativoJavaCard.securityAlarm();
        }
//#endif

        return triesLeft[1];
    }

    /*****************************************************************************************************************/
    /* Metodo        : check.                                                                                        */
    /* Descripcion   : Compara el pin con el valor de PIN encapsulado en esta instancia. Si son iguales el PIN no    */
    /*                 es bloqueado, y pone el flag de validacion a TRUE y resetea el contador de intentos a su      */
    /*                 maximo. En caso contrario, decrementa el contador, y si el contador alcanza el valor 0,       */
    /*                 bloquea el PIN. Incluso si una transaccion esta en progreso, el estado interno de variables   */
    /*                 como el contador de intentos, el flag de validacion y el estado de bloqueo no deben ser       */
    /*                 actualizadas.                                                                                 */
    /* Parametros    :                                                                                               */
    /*  pin          : array que contiene los bytes a comparar con el pin value.                                     */
    /*  offset       : offset dentro del array.                                                                      */
    /*  length       : longitud de bytes a comparar.                                                                 */
    /* Retorna       :                                                                                               */
    /*  TRUE         : PIN correcto.                                                                                 */
    /*  FALSE        : Cualquier otro caso.                                                                          */
    /*****************************************************************************************************************/
    public boolean check(byte[] pin, short offset, byte length) throws ArrayIndexOutOfBoundsException,
                                                                       NullPointerException{
        short resto = 0;
        //BRs: V.PERT.ChangeOwnerPINTriesRemaining
        short checkSec = 0;

        //Se inicializa el flag de validacion a FALSE
        pinSecure[0] = 0;
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(pin);

//EMV
//#if $ant:EMV == true
        if (~triesLeft[0] != triesLeft[1])
        {
            InternalNativoJavaCard.securityAlarm();
        }
//#endif

        //Comprobamos los intentos restantes 
        if (( triesLeft[1] == 0 ) && ( triesLeft[0] == (byte)0xFF)){

          return (false);
        }
        

        if (( triesLeft[1] > 0 ) && (triesLeft[1] <= maxTries)){
            //BRs: V.PERT.ChangeOwnerPINTriesRemaining
            checkSec = (short)((short)1 ^ (short)(triesLeft[1] - 1));
            //Actualizamos el numero de intentos
            if(InternalNativoJavaCard.updateTriesRemaining(triesLeft, (short)1, (byte)(triesLeft[1] - 1), checkSec)== (short)0xA55A){
				//EMV
//#if $ant:EMV == true          
                //Check if the PIN length is upper than maximum - Ticket 1524
                if(length > this.maxPin){
                    return (false);
                }
				//Calculo resto
				if(length%8!=0){
					resto=(short)(8-length%8);
				}
//#endif

				// Securizamos el PIN
				InternalNativoJavaCard.arrayCopy(pin, (short)offset, pinSecure, (short)1, length, (byte)0x01 );
				if (length > (byte) 0) {
					InternalNativoJavaCard.securingArray(pinSecure, (short) 1, length, ENCRYPT);
				}
				if (length == pinSize) {

					if ( InternalNativoJavaCard.compare( pinValue, (short)0, pinSecure, (short)1, (short)(length+resto) ) == (short)0xA5C3) {

						pinSecure[0] = (byte)0x5A;

                        //BRs: V.PERT.ChangeOwnerPINTriesRemaining
                        checkSec = (short)((short)1 ^ (short)(maxTries));
            
						//Actualizamos el numero de intentos
						if(InternalNativoJavaCard.updateTriesRemaining(triesLeft, (short)1, (byte)(maxTries), checkSec)==(short)0xA55A){
							return (true);
						}
						else{
							InternalNativoJavaCard.securityAlarm();
							return (false);
						}
					}
				}
				//Error, this call only checks exceptions, nothing more
				else {
					// Comprobamos los parametros y devolvemos la excepciones
					InternalNativoJavaCard.arrayCompare(pinValue, (short)0, pinSecure, (short)1, (short)(length+resto));
				}
				return (false);
			}
			else{
				InternalNativoJavaCard.securityAlarm();
				return (false);
			}
        }else{
            return (false);
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : isValidatedFlag.                                                                              */
    /* Descripcion   : Devuelve TRUE si se ha presentado un PIN valido desde el ultimo reseteo de la tarjeta o la    */
    /*                 ultima llamada al metodo reset().                                                             */
    /* Retorna       :                                                                                               */
    /*  TRUE         : PIN validado.                                                                                 */
    /*  FALSE        : PIN no validado.                                                                              */
    /*****************************************************************************************************************/
    public boolean isValidated(){

        if((pinSecure[0] == (byte)0x5A) && (~pinSecure[0] == (byte)0xA5))
            return true;
        else
            return false;
    }

    /*****************************************************************************************************************/
    /* Metodo        : reset.                                                                                        */
    /* Descripcion   : Si el flag de validacion esta activo, se resetea el flag y el contador de intentos se resetea */
    /*                 tambien al valor del limite de intentos. En caso contrario no hace nada.                      */
    /*****************************************************************************************************************/
    public void reset(){
        //BRs: V.PERT.ChangeOwnerPINTriesRemaining
        short checkSec = 0;
//EMV
//#if $ant:EMV == true
        if (~triesLeft[0] != triesLeft[1])
        {
            InternalNativoJavaCard.securityAlarm();
        }
//#endif

        // Si reseteamos el objeto debemos hacer la escritura de los intentos
        // en modo Protected y no Normal. Para ello utilizaremos el metodo nativo updateTriesRemaining. Y a
        // parte si el campo flags esta a false este metodo no deberia hacer nada y ahora no se comprueba.
        if(pinSecure[0] == (byte)0x5A){

            //BRs: V.PERT.ChangeOwnerPINTriesRemaining
            checkSec = (short)((short)1 ^ (short)(maxTries));
                                                
            //Actualizamos el numero de intentos
            InternalNativoJavaCard.updateTriesRemaining(triesLeft, (short)1, (byte)(maxTries), checkSec);
            pinSecure[0] = 0;
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : update.                                                                                       */
    /* Descripcion   : Este metodo establece un nuevo valor para el PIN y resetea el contador de intentos a su valor */
    /*                 maximo. Tambien resetea el flag de validacion. Aunque una transaccion este en progreso el     */
    /*                 nuevo valor de pin y el contador de intentos deben ser copiados usando la facilidad de        */
    /*                 transaccion.                                                                                  */
    /* Parametros    :                                                                                               */
    /*  pin          : Objeto array de bytes que contiene los nuevos bytes de PIN.                                   */
    /*  offset       : Offset de comienzo dentro del array.                                                          */
    /*  length       : Longitud del nuevo PIN a copiar dentro del byte array.                                        */
    /*****************************************************************************************************************/
    public void update(byte[] pin, short offset, byte length) throws PINException {

		short resto = 0;
		
		// Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(pin);
//EMV
//#if $ant:EMV == true
		//Calculo resto
		if (length % 8 != 0) {
			resto = (short) (8 - length % 8);
		}
//#endif

		if (length > maxPin) {
			PINException.throwIt(PINException.ILLEGAL_VALUE);
		}

		// Securizamos el PIN
		InternalNativoJavaCard.arrayCopy(pin, offset, pinSecure, (short) 1, length, (byte) 0x01);
		InternalNativoJavaCard.securingArray(pinSecure, (short) 1, length, ENCRYPT);
		InternalNativoJavaCard.arrayCopy(pinSecure, (short) 1, pinValue, (short) 0, (short) (length + resto), (byte) 0x01);

		pinSize = (short) length;
		triesLeft[0] = (byte) ~maxTries;
		triesLeft[1] = maxTries;
		pinSecure[0] = 0;
	}

    /*****************************************************************************************************************/
    /* Metodo        : resetAndUnblock.                                                                              */
    /* Descripcion   : Este metodo resetea el flag de validacion y resetea el contador de intentos a el valor del    */
    /*                 maximo numero de intentos.                                                                    */
    /*                 Este metodo es usado por el propietario para rehabilitar el PIN bloqueado.                    */
    /*****************************************************************************************************************/
    public void resetAndUnblock(){

        short checkSec = 0;
        
        pinSecure[0] = 0;

        //BRs: V.PERT.ChangeOwnerPINTriesRemaining
        checkSec = (short)((short)1 ^ (short)(maxTries));
        
        // La escritura de los intentos deberia ser Protected y no
        // Normal. Por tanto utilizamos el metodo nativo updateTriesRemaining
        //Actualizamos el numero de intentos
      	InternalNativoJavaCard.updateTriesRemaining(triesLeft, (short)1, (byte)(maxTries), checkSec);

    }

}

