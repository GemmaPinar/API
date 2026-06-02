package uicc.cat_re;

import uicc.scws.*;
import mmar.nativo.*;
import mmar.nativojc.InternalNativoJavaCard;

public class ClassHttpRequest implements HttpRequest {
    
    
    public short findAndCopyKeywordValue(
            byte[] headerKeywordName,
            short nameOffs,
            short nameLength,
            byte[] buffer,
            short bufferOffs,
            short maxLength){
        
        short r = 0;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(headerKeywordName);
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
        
        r = InternalNativo.findAndCopyKeywordValue(headerKeywordName, nameOffs, nameLength, buffer, bufferOffs, maxLength);
        
        if (r == (short)ScwsConstants.KEYWORD_NOT_FOUND) {
            return r;
        }
        else {
            return Dispatcher.lanzaExcepcionSWCS(r);
        }
    }
    
    public short findAndCopyKeywordValue(
            short keywordId,
            byte[] buffer,
            short bufferOffs,
            short maxLength){
        
        short r = 0;

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(buffer);
        
        r = InternalNativo.findAndCopyKeywordValue(keywordId, buffer, bufferOffs, maxLength);
        
        if (r == (short)ScwsConstants.KEYWORD_NOT_FOUND) {
            return r;
        }
        else {
            return Dispatcher.lanzaExcepcionSWCS(r);
        }
    }
    
    public int getContentLength(){
        
        return InternalNativo.getContentLength();
    }
    
    public short getRequestHttpVersion(){
        
        return InternalNativo.getRequestHttpVersion();
    }
    
    public short getContentType(){
        
        return InternalNativo.getContentType();
    }
    
    public short readContentType(
            byte[] data, 
            short offs, 
            short len){
        
        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        return Dispatcher.lanzaExcepcionSWCS(InternalNativo.readContentType(data, offs, len));
    }
    
    public short readContent(
            int requestOffset,
            byte[] data,
            short offset,
            short len){
        

        // Firewall Java Card
        InternalNativoJavaCard.accesoGrupo2Native(data);

        return Dispatcher.lanzaExcepcionSWCS(InternalNativo.readContent(requestOffset, data, offset, len));
        
    }
}