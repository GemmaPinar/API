package uicc.cat_re;

import uicc.scws.*;
import mmar.nativo.*;
import mmar.nativojc.InternalNativoJavaCard;

public class ClassHttpResponse implements HttpResponse {
    
    public void finalizeHeader(){
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.finalizeHeader());
    }
    
    public void appendHeaderVariable(
            byte[] name,
            short nameOffset,
            short nameLength,
            byte[] value,
            short valueOffset,
            short valueLength){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(name);
        InternalNativoJavaCard.accesoGrupo2Native(value);
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.appendHeaderVariable(name, nameOffset, nameLength, value, valueOffset, valueLength));
    }
    
    public void appendHeaderVariable(
            short headerKeywordNameId,
            byte[] value,
            short valueOffset,
            short valueLength){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(value);

        Dispatcher.lanzaExcepcionSWCS(InternalNativo.appendHeaderVariable(headerKeywordNameId, value, valueOffset, valueLength));
    }
    
    
    public void appendHeaderVariable(
            byte[] data, 
            short offset, 
            short length){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        Dispatcher.lanzaExcepcionSWCS(InternalNativo.appendHeaderVariable(data, offset, length));
    }
    
    
    public void appendContent(
            byte[] data, 
            short offset, 
            short length){

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.appendContent(data, offset, length));
        
    }
    
    
    public void writeStatusCode(short code){
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.writeStatusCode(code));
    }
    
    public void flush(){
                
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.flush());
    }
    
    
    public void sendError(short errorCode){
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.sendError(errorCode, (byte)0x02));
    }
    
    public int getRemainingResponseBufferSize(){
        
        int r = 0;
        
        r = InternalNativo.getRemainingResponseBufferSize();
        
        if ((r < 0) && (r != (int)-30))
        {
        		return Dispatcher.lanzaExcepcionSWCS((short)r);
      	}
      	
        return r;
    }
    
    public void enableChunkMode(){
    
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.enableChunkMode());
    }
    
    public void setContentType(short type){
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.setContentType(type));
    }
    
    public void reset(){
        
        Dispatcher.lanzaExcepcionSWCS(InternalNativo.reset());
    }
}