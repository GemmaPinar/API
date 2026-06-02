package javacard.framework;

import mmar.nativojc.*;

/*********************************************************************************************************************/
/* Descripcion : Esta clase soporta mensajes conforme a la estructura de comando-respuesta definido en ISO7816-4.    */
/*               Esta clase no soporta campos de longitud extendida.                                                 */
/*               El objeto APDU es propiedad del JCRE.                                                               */
/*               La clase APDU encapsula un array de bytes (buffer) que se usa para transferir cabeceras de APDUs y  */
/*               datos entrantes asi como para transferir datos salientes.                                           */
/*               Dicho buffer debe de tener al menos un longitud de 133 bytes (5 bytes de cabeceras y 128 bytes de   */
/*               datos), aunque la plataforma sobre la que se va a implementar este clase dispone de un buffer de    */
/*               260 bytes (5 bytes de cabecera y 255 bytes de datos).                                               */
/*               El JCRE debe de encargarse de inicializar a 0 el buffer antes de recibir un nuevo comando desde el  */
/*               CAD.                                                                                                */
/*               El JCRE designa al objeto APDU como un JCRE Entry Point Object temporal, lo cual implica que podria */
/*               ser accedido desde cualquier contexto de applet, pero la referencia a dicho array no podria ser     */
/*               almacenada en variables de clase, variables de instancia o componentes de array.                    */
/*               De igual forma el JCRE marcara el buffer que encapsula la clase APDU como un array global, lo cual  */
/*               implica que la referencia a dicho array se comporta como un JCRE Entry Point Object temporal.       */
/*               Un applet recibe la referencia al objeto de la clase APDU, desde el JCRE mediante la invocacion del */
/*               metodo process que dicho applet obligatoriamente debe de implementar. De esta forma el applet podra */
/*               acceder al buffer del objeto APDU y podra procesar los primeros 5 bytes de cabecera que esten       */
/*               disponibles en el APDU buffer.                                                                      */
/*               La clase APDU esta disenada para independizar el protocolo de transporte. Es decir, el applet puede */
/*               utilizar los mismo metodos independientemente que de el protocolo de transporte sea T=0 o T=1.      */
/*               La longitud de los datos entrantes puede ser mayor que el tamano del buffer por lo que el applet    */
/*               podra leer los datos en porciones.                                                                  */
/*               Del mismo modo la longitud de los datos de salida puede exceder el buffer en caso caso el applet    */
/*               podra enviar los datos en porciones.                                                                */
/*               Para enviar arrays de bytes largos como datos de respuesta, la clase APDU proporciona un metodo     */
/*               especial llamado sendBytesLong.                                                                     */
/*********************************************************************************************************************/
public final class APDU extends Object {

    private byte[] buffer;
    //Mascaras internas para indentificar el codigo de razon de las posibles APDUException a lanzar.
    private static final byte ILLEGAL_USE = (byte) 0x01;
    private static final byte BUFFER_BOUNDS = (byte) 0x02;
    private static final byte BAD_LENGTH = (byte) 0x04;
    private static final byte IO_ERROR = (byte) 0x08;
    private static final byte NO_T0_GETRESPONSE = (byte) 0x10;
    private static final byte NO_T0_REISSUE = (byte) 0x20;
    //Mascara para identificar valores de retorno de bajo nivel.
    private static final short ERROR = (short) 0x8000;
    //Constantes referentes al protocolo de transporte
    public static final byte PROTOCOL_T0 = (byte) 0x00;
    public static final byte PROTOCOL_T1 = (byte) 0x01;
    public static final byte PROTOCOL_MEDIA_CONTACTLESS_TYPE_A = (byte) 0x80;
    public static final byte PROTOCOL_MEDIA_CONTACTLESS_TYPE_B = (byte) 0x90;
    public static final byte PROTOCOL_MEDIA_DEFAULT = (byte) 0x00;
    public static final byte PROTOCOL_MEDIA_MASK = (byte) 0xF0;
    public static final byte PROTOCOL_MEDIA_USB = (byte) 0xA0;
    public static final byte PROTOCOL_TYPE_MASK = (byte) 0x0F;
// Version 3.0.5
//#if $ant:JC_305 == true
	public static final byte PROTOCOL_MEDIA_CONTACTLESS_TYPE_F = (byte) 0xB0;
	public static final byte PROTOCOL_MEDIA_HCI_APDU_GATE = (byte) 0xB0;
//#endif
    //Constantes referentes al estado de proceso del objeto APDU
    public static final byte STATE_ERROR_IO = (byte) -3;
    public static final byte STATE_ERROR_NO_T0_GETRESPONSE = (byte) -1;
    public static final byte STATE_ERROR_NO_T0_REISSUE = (byte) -4;
    public static final byte STATE_ERROR_T1_IFD_ABORT = (byte) -2;
    public static final byte STATE_INITIAL = 0;
    public static final byte STATE_PARTIAL_INCOMING = 1;
    public static final byte STATE_FULL_INCOMING = 2;
    public static final byte STATE_OUTGOING = 3;
    public static final byte STATE_OUTGOING_LENGTH_KNOWN = 4;
    public static final byte STATE_PARTIAL_OUTGOING = 5;
    public static final byte STATE_FULL_OUTGOING = 6;

    /*****************************************************************************************************************/
    /* Metodo              :  checkExceptions.                                                                       */
    /* Descripcion         :  Verifica si se ha producido alguna exception (bit15 a 1) en la ejecucion de algun      */
    /*                        metodo nativo de la clase APDU.                                                        */
    /*                                                                                                               */
    /*                        El tipo de APDUException a lanzar depende de los a bits activos en el byte alto del    */
    /*                        valor short pasado como parametro:                                                     */
    /*                        Si bit9  = 1 se lanza una APDUException con codigo de error ILLEGAL_USE.               */
    /*                        Si bit10 = 1 se lanza una APDUException con codigo de error BUFFER_BOUNDS.             */
    /*                        Si bit11 = 1 se lanza una APDUException con codigo de error BAD_LENGTH.                */
    /*                        Si bit12 = 1 se lanza una APDUException con codigo de error IO_ERROR.                  */
    /*                        Si bit13 = 1 se lanza una APDUException con codigo de error NO_T0_GETRESPONSE.         */
    /*                        Si bit14 = 1 se lanza una APDUException con codigo de error T1_IFD_ABORT.              */
    /*                                                                                                               */
    /*                        Si el bit15 != 1 no se lanza ninguna APDUException, lo cual significara que no se ha   */
    /*                        se ha producido ningun error en la ejecucion de ningun metodo nativo de la clase APDU. */
    /* Parametros          :                                                                                         */
    /*  result             :  Valor de retorno de cualquier metodo de la capa nativa relacionada con la clase APDU.  */
    /*****************************************************************************************************************/
    private static void checkExceptions(short result) throws APDUException {

        if ((result & ERROR) == ERROR) {

            byte maskException = (byte) (result >> 9);

            if ((maskException & ILLEGAL_USE) == ILLEGAL_USE) {

                APDUException.throwIt(APDUException.ILLEGAL_USE);
            }

            if ((maskException & BUFFER_BOUNDS) == BUFFER_BOUNDS) {

                APDUException.throwIt(APDUException.BUFFER_BOUNDS);
            }

            if ((maskException & BAD_LENGTH) == BAD_LENGTH) {

                APDUException.throwIt(APDUException.BAD_LENGTH);
            }

            if ((maskException & IO_ERROR) == IO_ERROR) {

                APDUException.throwIt(APDUException.IO_ERROR);
            }

            if ((maskException & NO_T0_GETRESPONSE) == NO_T0_GETRESPONSE) {

                APDUException.throwIt(APDUException.NO_T0_GETRESPONSE);
            }

            if ((maskException & NO_T0_REISSUE) == NO_T0_REISSUE) {

                APDUException.throwIt(APDUException.NO_T0_REISSUE);
            }
        }
    }

    /*****************************************************************************************************************/
    /* Metodo        : Constructor.                                                                                  */
    /* Parametros    : Ninguno.                                                                                      */
    /*****************************************************************************************************************/
    APDU() {

        buffer = null;
    }

    /*****************************************************************************************************************/
    /* Metodo        : getBuffer.                                                                                    */
    /* Descripcion   : Devuelve el APDU buffer que encapsula la clase APDU.                                          */
    /* Retorna       : Referencia al APDU buffer.                                                                    */
    /*****************************************************************************************************************/
    public byte[] getBuffer() {

        return (buffer);
    }

    /*****************************************************************************************************************/
    /* Metodo        : getCLAChannel.                                                                                */
    /* Descripcion   : Devuelve el numero de canal logico asociado con el actual comando APDU.                       */
    /* Retorna       : numero de canal logico, si existe, dentro del byte CLA; 0 de otra forma.                      */
    /*****************************************************************************************************************/
    public static byte getCLAChannel() {
        //CODIFICAR InternalNativo
        return ((byte) InternalNativoJavaCard.getCLAChannel());
    }

    /*****************************************************************************************************************/
    /* Metodo        : getCurrentAPDU.                                                                               */
    /* Descripcion   : Obtiene una referencia al actual objeto APDU. Este metodo solo se puede llamar dentro del     */
    /*                 contexto del applet actual.                                                                   */
    /* Retorna       : Referencia al objeto APDU.                                                                    */
    /*****************************************************************************************************************/
    public static APDU getCurrentAPDU() throws SecurityException {
        //CODIFICAR InternalNativo
        return ((APDU) InternalNativoJavaCard.getCurrentAPDU());

    }

    /*****************************************************************************************************************/
    /* Metodo        : getCurrentAPDUBuffer.                                                                         */
    /* Descripcion   : Obtiene una referencia al actual buffer APDU. Este metodo solo se puede llamar dentro del     */
    /*                 contexto del applet actual.                                                                   */
    /* Retorna       : Referencia al APDU buffer.                                                                    */
    /*****************************************************************************************************************/
    public static byte[] getCurrentAPDUBuffer() throws SecurityException {
        //CODIFICAR InternalNativo
        return (InternalNativoJavaCard.getCurrentAPDUBuffer());

    }

    /*****************************************************************************************************************/
    /* Metodo        : getCurrentState.                                                                              */
    /* Descripcion   : Devuelve el estado de proceso actual del objeto APDU.                                         */
    /* Retorna       : Estado de proceso actual del objeto APDU.                                                     */
    /*****************************************************************************************************************/
    public byte getCurrentState() {
        //CODIFICAR InternalNativo
        return ((byte) InternalNativoJavaCard.getCurrentState());
    }

    /*****************************************************************************************************************/
    /* Metodo     : getInBlockSize.                                                                                  */
    /* Descripcion: Devuelve el tamano del bloque entrante configurado.                                              */
    /* Retorna    : En el protocolo T=0 1.                                                                           */
    /*              En el protocolo T=1 el tamano del bloque entrante configurado que corresponde con el IFSC.       */
    /*****************************************************************************************************************/
    public static short getInBlockSize() {

        return ((short) InternalNativoJavaCard.getInBlockSize());
    }

    /*****************************************************************************************************************/
    /* Metodo     : getOutBlockSize.                                                                                 */
    /* Descripcion: Devuelve el tamano del bloque saliente configurado.                                              */
    /* Retorna    : En el protocolo T=0 258.                                                                         */
    /*              En el protocolo T=1 el tamano del bloque saliente configurado que se corresponde con el IFSC.    */
    /*****************************************************************************************************************/
    public static short getOutBlockSize() {
        //analizar el internalnativo

        return ((short) InternalNativoJavaCard.getOutBlockSize());
    }

    /*****************************************************************************************************************/
    /* Metodo     : getProtocol.                                                                                     */
    /* Descripcion: Devuelve el tipo de protocolo de transporte ISO7816.                                             */
    /* Retorna    : Codigo del protocolo de transporte                                                               */
    /*****************************************************************************************************************/
    public static byte getProtocol() {
        //analizar el internalnativo
        return ((byte) InternalNativoJavaCard.getProtocol());
    }

    /*****************************************************************************************************************/
    /* Metodo     : getNAD.                                                                                          */
    /* Devuelve   : Devuelve el Node Address.                                                                        */
    /* Retorna    : 0 si el protocolo es T=0                                                                         */
    /*              En el protocolo T=1 devuelve el NAD.                                                             */
    /*****************************************************************************************************************/
    public byte getNAD() {

        return ((byte) InternalNativoJavaCard.getNAD());
    }

    /*****************************************************************************************************************/
    /* Metodo        : setOutgoing.                                                                                  */
    /* Descripcion   : Este metodo se usa para establecer la direccion de transferencia de datos como saliente y     */
    /*                 obtener la longitud esperada de respuesta (Le).                                               */
    /* Retorna       : Longitud de datos salientes (Le).                                                             */
    /*****************************************************************************************************************/
    public short setOutgoing() throws APDUException {
        //Hay que introducir la constante de estado
        short result = (short) InternalNativoJavaCard.setOutgoing();
        checkExceptions((short) result);
        return (result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : setOutgoingNoChaining.                                                                        */
    /* Descripcion   : Este metodo se usa para establecer la direccion de transferencia de datos como saliente sin   */
    /*                 usar el BLOCK CHAINING y obtener la longitud esperada de respuesta (Le). Este metodo deberia  */
    /*                 de ser usado en lugar de setOutgoing() por las applets que necesitan ser compatibles con      */
    /*                 terminales/CAD que no soportan la ISO 7816-3/4.                                               */
    /* Retorna       : Longitud de datos salientes (Le).                                                             */
    /*****************************************************************************************************************/
    public short setOutgoingNoChaining() throws APDUException {
        //Hay que introducir la constante de estado

        short result = (short) InternalNativoJavaCard.setOutgoingNoChaining();
        checkExceptions((short) result);
        return (result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : setOutgoingLength.                                                                            */
    /* Descripcion   : Establece la longitud actual de respuesta de datos. Por defecto 0.                            */
    /* Parametros    :                                                                                               */
    /*  len          : Longitud de respuesta de datos.                                                               */
    /*****************************************************************************************************************/
    public void setOutgoingLength(short len) throws APDUException {
        //revisar excepciones
        short result = (short) InternalNativoJavaCard.setOutgoingLength((short) len);
        checkExceptions((short) result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : receiveBytes.                                                                                 */
    /* Descripcion   : Recibe tantos bytes de datos como sean posibles sin desbordar el APDU buffer.                 */
    /* Parametros    :                                                                                               */
    /*  bOff         : Offset dentro del APDU buffer.                                                                */
    /* Retorna       : Numero de bytes leidos o 0 si no hay ningun byte disponible.                                  */
    /*****************************************************************************************************************/
    public short receiveBytes(short bOff) throws APDUException {
        //Hay que introducir la constante de estado

        short result = (short) InternalNativoJavaCard.receiveBytes((short) bOff);
        checkExceptions((short) result);
        return (result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : setIncomingAndReceive.                                                                        */
    /* Descripcion   : Metodo de recepcion primario.                                                                 */
    /*                 Llamando a este metodo se indica que esta APDU tiene datos entrantes.                         */
    /*                 Este metodo obtiene tantos bytes como sean proporcionados sin desbordar el APDU Buffer despues*/
    /*                 de la cabecera del comando.                                                                   */
    /* Retorna       : Numero de bytes leidos o 0 si no hay ningun byte disponible.                                  */
    /*****************************************************************************************************************/
    public short setIncomingAndReceive() throws APDUException {
        //Hay que introducir la constante de estado

        short result = (short) InternalNativoJavaCard.setIncomingAndReceive();
        checkExceptions((short) result);
        return (result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : sendBytes.                                                                                    */
    /* Descripcion   : Envia len bytes mas desde el APDU buffer en el offset especificado.                           */
    /* Parametros    :                                                                                               */
    /*  bOff         : Offset dentro del buffer APDU.                                                                */
    /*  len          : Longitud de datos en bytes a enviar.                                                          */
    /*****************************************************************************************************************/
    public void sendBytes(short bOff, short len) throws APDUException {
        //Hay que introducir la constante de estado
        //revisar excepciones

        short result = (short) InternalNativoJavaCard.sendBytes((short) bOff, (short) len);
        checkExceptions((short) result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : sendBytesLong.                                                                                */
    /* Descripcion   : Envia len bytes mas desde el byte array en el offset especificado.                            */
    /* Parametros    :                                                                                               */
    /*  outData      : Byte array de origen.                                                                         */
    /*  bOff         : Offset dentro del array outData.                                                              */
    /*  len          : Longitud de bytes de datos a enviar.                                                          */
    /*****************************************************************************************************************/
    public void sendBytesLong(byte[] outData, short bOff, short len) throws APDUException, SecurityException {
        //Hay que introducir la constante de estado
        //revisar excepciones

        // Ojo, tengo que cambiar al contexto del applet que me invoco
        InternalNativoJavaCard.switchContext(InternalNativoJavaCard.getPreviousContext());

        //   Util.arrayCopy(outData, bOff, buffer, (short)0, len);
        InternalNativoJavaCard.arrayCopy(outData, bOff, this.getBuffer(), (short) 0, len, (byte) 0x01);
        sendBytes((short) 0, len);

        /*        short sendLength = (short)buffer.length;

        while (len > 0) {

        if (len < sendLength){

        sendLength = len;
        }

        Util.arrayCopy(outData, bOff, buffer, (short)0, sendLength);
        sendBytes((short)0, sendLength);
        len-=sendLength;
        bOff+=sendLength;
        }*/
    }

    /*****************************************************************************************************************/
    /* Metodo        : setOutgoingAndSend.                                                                           */
    /* Descripcion   : Este es el metodo conveniente de envio.                                                       */
    /*                 Este metodo es una combinacion de setOutgoing(), setOutgoingLength(len), seguido por          */
    /*                 sendBytes(bOff,len).                                                                          */
    /*                 Ademas, una vez que este metodo se invoca, sendBytes() o sendBytesLong() no puede ser invocado*/
    /*                 y el APDU buffer no debe ser alterado.                                                        */
    /*                 Envia len bytes de respuesta del APDU buffer a partir del offset bOff.                        */
    /* Parametros    :                                                                                               */
    /*  bOff         : Offset dentro del APDU buffer.                                                                */
    /*  len          : Longitud de bytes a enviar.                                                                   */
    /*****************************************************************************************************************/
    public void setOutgoingAndSend(short bOff, short len) throws APDUException {
        //Hay que introducir la constante de estado

        short result = InternalNativoJavaCard.setOutgoingAndSend((short) bOff, (short) len);
        checkExceptions((short) result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : waitExtension.                                                                                */
    /* Descripcion   : Solicitud de tiempo de procesamiento adicional desde el CAD.                                  */
    /*****************************************************************************************************************/
    public static void waitExtension() throws APDUException {

        short result = InternalNativoJavaCard.waitExtension();
        checkExceptions((short) result);
    }

    /*****************************************************************************************************************/
    /* Metodo        : isISOInterindustryCLA.(version 2.2.2)                                                         	*/
    /* Descripcion   : Devuelve true si el CLA del comando es de interindustry                                    	*/
    /******************************************************************************************************************/
    public boolean isISOInterindustryCLA() {

        // Comprobamos si el bit alto del CLA es 0
        if ((byte) (buffer[ISO7816.OFFSET_CLA] & 0x80) == (byte) 0x00) {

            // El comando es de interindustry
            return (true);
        }

        return (false);
    }

    /*****************************************************************************************************************/
    /* Metodo        : isSecureMessagingCLA.(version 2.2.2)                                                         	*/
    /* Descripcion   : Devuelve true si bit de mensaje seguro no es 0                                             	*/
    /******************************************************************************************************************/
    public boolean isSecureMessagingCLA() {

        byte CLA = (byte) (buffer[ISO7816.OFFSET_CLA]);

        // Comprobamos el bit 7 del CLA: 0 normal logical channels, 1 extended logical channels
        if ((byte) (CLA & 0x40) == (byte) 0x00) {

            // Comprobamos si los bits 3 y 4 del CLA son diferentes de 0
            if ((byte) (CLA & 0x0C) != (byte) 0x00) {

                // El comando es un comando seguro
                return (true);
            }
        } else {
            // Comprobamos si el bit 6 del CLA son diferentes de 0
            if ((byte) (CLA & 0x20) != (byte) 0x00) {

                // El comando es un comando seguro
                return (true);
            }
        }
        return (false);

    }

    /*****************************************************************************************************************/
    /* Metodo        : isCommandChainingCLA.(version 2.2.2)                                                         	*/
    /* Descripcion   : Devuelve true si el APDU no es el ultimo de la cadena                                      	*/
    /******************************************************************************************************************/
    public boolean isCommandChainingCLA() {

        // Comprobamos si el bit 5 del CLA es 1
        if ((byte) (buffer[ISO7816.OFFSET_CLA] & 0x10) == (byte) 0x10) {

            // El comando no es el ultimo de la cadena
            return (true);
        }

        return (false);
    }

    /******************************************************************************************************************/
    /* Metodo        : isValidCLA.(version 3.0)                                                         						  */
    /* Descripcion   : Devuelve true si el byte CLA del APDU es valido                                      				  */
    /******************************************************************************************************************/
    public boolean isValidCLA() {

        // Comprobamos si los bits (b8,b7,b6) del CLA es %b001
		if (((buffer[ISO7816.OFFSET_CLA] < (byte) 0x20) || (buffer[ISO7816.OFFSET_CLA] > (byte) 0x3F)) && (buffer[ISO7816.OFFSET_CLA] != (byte) 0xFF)) {

            // El byte CLA es valido
            return (true);
        }

        return (false);

    }

    /*****************************************************************************************************************/
    /* Metodo        : getIncomingLength.(version 2.2.2)                                                         	*/
    /* Descripcion   : Devuelve el tamano de los datos entrantes del APDU                                    	*/
    /******************************************************************************************************************/
    public short getIncomingLength() {

        // Si el estado del APDU es diferente de full incoming lanzamos excepcion
        if (this.getCurrentState() == STATE_FULL_INCOMING) {

            // Devolvemos el tamano de los datos entrantes
            return ((short) (buffer[ISO7816.OFFSET_LC] & 0x00FF));
        } else {

            // Lanzamos excepcion
            APDUException.throwIt(APDUException.ILLEGAL_USE);
        }

        return ((short) 0);

    }

    /************************************************************************************************************/
    /* Metodo        : getOffsetCdata.(version 2.2.2)                                                         	*/
    /* Descripcion   : Devuelve el offset a los datos entrantes del APDU                                    	*/
    /* Returns       : The offset within the APDU buffer for incoming command data from the previous call to    */
    /*                 setIncomingAndReceive() method.                                                          */
    /*                 The value returned is either 5 (Lc is 1 byte), or 7 (when Lc is 3 bytes)                 */
    /************************************************************************************************************/
    public short getOffsetCdata() {

        // Si el estado del APDU es diferente de full incoming lanzamos excepcion
        if (this.getCurrentState() == STATE_FULL_INCOMING) {

            // Devolvemos el offset a los datos entrantes en su version normal o extendida...
            //...actualmente no se soporta la version extendida, asi que devolvemos directamente 5...
            //...para saber si se soporta eso, se mira el bit 7, del tercer byte del tag 73 del ATR
            return ((short) ISO7816.OFFSET_CDATA);
            //return ((short) ISO7816.OFFSET_EXT_CDATA);
        } else {

            // Lanzamos excepcion
            APDUException.throwIt(APDUException.ILLEGAL_USE);
        }

        return ((short) 0);
    }
}
