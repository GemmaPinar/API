package org.globalplatform;


import javacard.framework.*;
import mmar.nativojc.*;


class IssuerSecurityDomain implements org.globalplatform.SecureChannel {


 	static final byte ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION = (byte) 0x01;
	static final byte NULL_POINTER_EXCEPTION = (byte)0x05;

	private static boolean ok = false;
	
	
	public IssuerSecurityDomain(){
	}



	public short processSecurity(javacard.framework.APDU apdu)
	{
		
		short	result = 0;
		byte	bufferIO[];

        if  (apdu==null){

            throw (NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
        }
        
        bufferIO = apdu.getBuffer();
        
        if (bufferIO[ISO7816.OFFSET_INS]==(byte)0x50){ // INITIALIZE UPDATE

        	// Se abre un canal seguro... apdu es el buffer de comunicaciones...
        	result = InternalNativoJavaCard.openSecureChannel();
        	
        	// Si el resultado es 28  --> Ejecutado correctamente --> sino lanzo la excepcion...
        	if (result < (short)0){

				ISOException.throwIt((short)-result);	// Lanzo la ISOException que me retorne el openSecureChannel
			}
        	
			// Activo el flag de que el initialize update se ha ejecutado correctamente...
			ok = true;
        	 
        	// return(result);	// Se retorna el numero de bytes de salida /* 28 */
    	}
    	else
    	{
    		if (bufferIO[ISO7816.OFFSET_INS]==(byte)0x82){ // EXTERNAL AUTHENTICATE
    			
    			// Se comprueba que ha llegado el Initizalize Update
    			if (ok == true){
    				
    				// Des-activo el flag que indica que el es necesario un nuevo initialize update
    				ok = false;
    				
    				// Se invoca para que se verifique el external aunthenticate
    				result=InternalNativoJavaCard.verifyExternalAuthenticate();
    				
    				// Si el resultado es 0  --> Ejecutado correctamente --> sino lanzo la excepcion... 0x6300 por ejemplo...
        			if (result < (short)0){

						ISOException.throwIt((short)-result);	// Lanzo la ISOException que me retorne el decryptVerifyKey
        			}
        			
        			// return(result); // Se retorna el numero de bytes de salida /* 0 */
        			
    			}
    			else{
					
					// Se lanza una exception de condiciones no satisfechas pq no se habia hecho un external autheticate antes
					ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
    			}		
    		}
    		else {
    			
    			// Sino es ni un INITIALIZE UPDATE, ni un EXTERNAL AUTHENTICATE --> pierdo el flag de que ha llegado 
    			// un INITIALIZE_UPDATE y lanzo la excepcion de Instruccion no soportada
    			
    			// Des-activo el flag que indica que el es necesario un nuevo initialize update --> ??? DUDAS ???
    			ok = false;

    			// Se lanza una exception de instruccion no soportada...
    			ISOException.throwIt(ISO7816.SW_INS_NOT_SUPPORTED);
    		}	
    	}
    	
    	return(result);	
	}
	
	
	public short wrap(	byte[] baBuffer,
						short sOffset,
						short sLength)
						throws 	java.lang.ArrayIndexOutOfBoundsException,
								javacard.framework.ISOException
	{
		
            short	result;

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(baBuffer);
		
            // Procesa la seguridad de los comandos salientes
            result = InternalNativoJavaCard.wrap(baBuffer, sOffset, sLength);
    	
            // Si el resultado es negativo ==> Se ha producido una excepcion --> ArrayIndexOutOfBoundsException
            // ISOException que debe ser disparada...
            if (result < (short)0){

                            lanza(result);
            }
        
            return(result);
	}	
								
	public short unwrap(byte[] baBuffer,
						short sOffset,
						short sLength)
						throws javacard.framework.ISOException
	{
		
            short	result;

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(baBuffer);
		
            // Procesa la seguridad de los comandos salientes
            result = InternalNativoJavaCard.unwrap(baBuffer, sOffset, sLength);
    	
            // Si el resultado es negativo ==> Se ha producido una excepcion --> ArrayIndexOutOfBoundsException �
            // ISOException que debe ser disparada...
            if (result < (short)0){

                            lanza(result);
            }

            return(result);
		
		
//		// If NO_SECURITY_LEVEL or AUTHENTICATED only is indicated, this method will not attempt any
//		// secure messaging processing on the incoming command and the incoming command will remain as is
//		// within the incoming APDU object. The returned length of the �unwrapped� data is set to the value of
//		// the sLength parameter.
//		if ((getSecurityLevel()==SecureChannel.NO_SECURITY_LEVEL) || (getSecurityLevel()==SecureChannel.AUTHENTICATED)){
//		
//			return(sLength);
//		}
//		
//		// If the class byte does not indicate secure messaging (according to ISO/IEC 7816-4), this method will
//		// not attempt any secure messaging processing on the incoming command and the incoming command
//		// will remain as is within the incoming APDU object. When complying with the security policies of the
//		// Secure Channel Protocol, the returned length of the �unwrapped� data is set to the value of the
//		// sLength parameter otherwise a security error is returned.
//		
//		switch (baBuffer[ISO7816.OFFSET_CLA])
//		{
//			case (byte)0x84:
//			case (byte)0x85:
//			case (byte)0x86:
//			case (byte)0x87:
//			
//				result = InternalNativo.unwrap(baBuffer, sOffset, sLength);
//			
//				// Si el resultado menor que 0  --> Se lanza la excepcion... 0x6300 por ejemplo...
//        		if (result!=(short)-1){
//			
//					ISOException.throwIt(result);	// Lanzo la ISOException que me retorne el decryptVerifyKey
//        		}
//			
//				return(0);
//			
//						
//			default:	// Si la clase no es soportada --> No se hace nada
//			
//				return(sLength);
//		}
	}
	
	public short decryptData(	byte[] baBuffer,
								short sOffset,
								short sLength)
								throws javacard.framework.ISOException
	{
            short	result;

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(baBuffer);
		
            // Procesa la seguridad de los comandos salientes
            result = InternalNativoJavaCard.decryptData(baBuffer, sOffset, sLength);
    	
            // Si el resultado es negativo ==> Se ha producido una excepcion --> ArrayIndexOutOfBoundsException �
            // ISOException que debe ser disparada...
            if (result < (short)0){

                            lanza(result);
            }

            return(result);
	}
								
	public short encryptData(	byte[] baBuffer,
								short sOffset,
								short sLength)
								throws java.lang.ArrayIndexOutOfBoundsException,
								javacard.framework.ISOException
	{
            short	result;

            // Firewall Java Card
            InternalNativoJavaCard.accesoGrupo2Native(baBuffer);
		
            // Procesa la seguridad de los comandos salientes
            result = InternalNativoJavaCard.encryptData(baBuffer, sOffset, sLength);
    	
            // Si el resultado es negativo ==> Se ha producido una excepcion --> ArrayIndexOutOfBoundsException �
            // ISOException que debe ser disparada...
            if (result < (short)0){

                lanza(result);
            }

            return(result);
	}
	
	
	public void resetSecurity(){
		
		InternalNativoJavaCard.resetSecurity();
	}	
	
	public byte getSecurityLevel(){
		
		return (InternalNativoJavaCard.getSecurityLevel());
	}
	
	
	public static void lanza(short res){

       switch (res) {

			case (short)0xC000:throw((NullPointerException)InternalNativoJavaCard.getSystemException((byte)NULL_POINTER_EXCEPTION));

			case (short)0x9000:throw((ArrayIndexOutOfBoundsException)InternalNativoJavaCard.getSystemException((byte)ARRAY_INDEX_OUT_OF_BOUNDS_EXCEPTION));

			default:
				
				ISOException.throwIt((short)-res);
		}
	}
}