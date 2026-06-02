
package javacard.framework.service;

import java.rmi.*;
import java.io.*;
import javacard.framework.*;
import mmar.nativojc.*;
import javacard.security.*;



/*********************************************************************************************************************/
/* Descripcion : Esta clase representa la implementacion de un servicio que se usa para procesar las peticiones RMI  */
/*               de la plataforma Java Card para el acceso remoto                                                    */
/*********************************************************************************************************************/
public class RMIService extends BasicService implements RemoteService {
	
    private static final byte NULL_POINTER_EXCEPTION = (byte)0x05;	

    //El valor por defecto usado por el comando de invocacion de metodos remotos en el protocolo RMI de la plataforma
    //Java Card del byte INS es 0x38
    public static final byte DEFAULT_RMI_INVOKE_INSTRUCTION = (byte)0x38;
    
    // Campo que almacena el codigo de instruccion para invocacion remota
    private byte codigo_INS;
    
    // Campo que almacena el codigo de instruccion modificado para invocacion remota
    private byte nuevo_codigo_INS;

		// Campo que almacena el objeto remoto
		private Remote objetoExport;
		
    /*****************************************************************************************************************/
    /* Descripcion    : Constructor. Crea un objeto RMIService y envia el objeto remoto pasado como parametro como   */
    /*                  referencia inicial para el applet. La referencia inicial sera conocida por el cliente en     */
    /*                  respuesta al comando SELECT APDU procesado por este objeto.                                  */
    /* Parametros     :                                                                                              */
    /*  initialObject : objeto inicial accesible remotamente.                                                        */
    /*****************************************************************************************************************/
    public RMIService(Remote initialObject)throws NullPointerException{
    
    		if (initialObject == null){
    			
    			throw (NullPointerException)InternalNativoJavaCard.getSystemException(NULL_POINTER_EXCEPTION);
    		}
    
    		// Inicializamos el codigo de instruccion al valor por defecto
    		codigo_INS = RMIService.DEFAULT_RMI_INVOKE_INSTRUCTION;
    		
    		// Inicializamos el codigo de instruccion al valor por defecto
    		nuevo_codigo_INS = RMIService.DEFAULT_RMI_INVOKE_INSTRUCTION;

				// Almacenamos el objeto remoto a ser exportado
				objetoExport = initialObject;

    }

    /*****************************************************************************************************************/
    /* Metodo        : setInvokeInstructionByte.                                                                     */
    /* Descripcion   : Define el byte de instruccion que reemplaza al que se utiliza por defecto para los comandos   */
    /*                 INVOKE en el protocolo RMI de la plataforma Java Card, que se usan para acceder a la clase    */
    /*                 RMIService para la invocacion de metodos remotos.                                             */
    /* parametros    :                                                                                               */
    /*  ins          : byte de instruccion                                                                           */
    /*****************************************************************************************************************/
    public void setInvokeInstructionByte(byte ins){

   			// Cambiamos el codigo de instruccion para la invocacion renota
   			nuevo_codigo_INS = ins;
   			
   	}

    /*****************************************************************************************************************/
    /* Metodo        : processCommand.                                                                               */
    /* Descripcion   : Procesa el comado del objeto APDU pasado. Cuando se invoca este metodo, el objeto APDU        */
    /*                 deberia estar en STATE_INITIAL con el buffer APDU en el formato Init o en STATE_FULL_INCOMING */
    /*                 con el buffer APDU en el formato Input Ready definidos en BasicService.                       */
    /* parametros    :                                                                                               */
    /*  apdu         : objeto APDU que contiene el comando que sera sera procesado.                                  */
    /* Retorna       : TRUE si el comando ha sido procesado, FALSE de otra forma.                                    */
    /*****************************************************************************************************************/
    public boolean processCommand(APDU apdu){

    
    	short reason = 0;
    	byte	tag = (byte)0x80;
    	boolean resul;
    
    	// Obtenemos el tipo de comando que se esta ejecutando. Si es un 0 no es un comando RMI, si es un 1
    	// el comando es un SELECT RMI y si es un 2 el comando es un INVOKE RMI
    	byte tipoComando = InternalNativoJavaCard.esComandoRMI(codigo_INS);
    
    	// Comprobamos si el comando es RMI. Utilizamos un metodo nativo
    	if(tipoComando == (byte)0){
    		
    			// Si no es un comando RMI devolvemos false
    			return false;    				
    	}
    		
    	// Obtenemos el estado del objeto APDU
        short estado = (short)apdu.getCurrentState();
        
        // Si el estado no se corresponde con el inicial o full_incoming se lanzara excepcion
        if((estado != APDU.STATE_INITIAL) && (estado != APDU.STATE_FULL_INCOMING)){

            ServiceException.throwIt(ServiceException.CANNOT_ACCESS_IN_COMMAND);
        }
        
        
        
                
        // Analizamos si el comando es un SELECT o un INVOKE
        if(tipoComando == (byte)0x01){
        			        
		        // Actualizamos el codigo de instruccion
		        codigo_INS = nuevo_codigo_INS;
        		
        		// El comando es un SELECT. LLamamos a un metodo nativo para ejecutar dicho comando
        		InternalNativoJavaCard.selectRMI(objetoExport, codigo_INS);
        		        		
        		apdu.setOutgoing();
        	
        }
        else{
        
        		try{
        		
		        		// El comando es un INVOKE. LLamamos a un metodo nativo para ejecutar dicho comando        		
		        		InternalNativoJavaCard.invokeRMI();		        		
        				
        		}
        		catch(APDUException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x20;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(CryptoException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x30;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(ISOException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x23;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(PINException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x24;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(ServiceException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x40;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(SystemException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x25;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(TransactionException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x26;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(ArrayIndexOutOfBoundsException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x02;
        		}
        		catch(UserException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x27;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(RemoteException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x0C;	
        		}
        		catch(ArithmeticException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x01;	
        		}
        		catch(ArrayStoreException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x03;
        		}
        		catch(CardRuntimeException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x22;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(ClassCastException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x04;
        		}
        		catch(IndexOutOfBoundsException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x06;
        		}
        		catch(NegativeArraySizeException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x07;
        		}
        		catch(NullPointerException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x08;
        		}
        		catch(SecurityException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x0A;
        		}
        		catch(CardException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x21;
        				
        				// Obtenemos la razon de la excepcion
        				reason = e.getReason();	
        		}
        		catch(IOException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x0B;
        		}
        		catch(RuntimeException e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x09;
        		}
        		catch(Exception e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x05;
        		}
        		catch(Throwable e){
        			
        				// Guardamos el tag definido por el JCRE
        				tag = (byte)0x00;
        		}
        		finally{
        		
        				// Analizamos la respuesta del metodo remoto y preparamos el buffer de comunicaciones  
        				resul = InternalNativoJavaCard.analizaRespuestaRemota(tag, reason);
        				
        				apdu.setOutgoing();
        				
        				return(resul);
        		}
      	}
      	
      	// Si hemos llegado aqui significa que el comando select ha sido procesado
      	return true;    

    }


}