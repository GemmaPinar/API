/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.globalplatform.upgrade;

/**
 *
 * @author carlos.breton
 */
class MappedElementClass /*extends ElementClass*/ implements org.globalplatform.upgrade.MappedElement  {
//public abstract class MappedElementClass implements org.globalplatform.upgrade.MappedElement  {
    
    private Object[] elementArrayObj;
    private byte[] elementArray;
     
    	
	MappedElementClass(short primitiveDataSize, short objectCount){
     
        elementArray =new byte[primitiveDataSize];
        elementArrayObj = new Object[objectCount];
    }
	
    @Override
    public Object getMappedObject(){
        //throw new UnsupportedOperationException("Not supported yet.");
		return null;
    }

  
   @Override
    public Element setMappedObject(Object o){
      //throw new UnsupportedOperationException("Not supported yet.");
	  return null;
    }

     @Override
    public Element write(boolean z) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return null;
    }

    @Override
    public Element write(byte b) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return null;
    }

    @Override
    public Element write(short s) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return null;
    }

    @Override
    public Element write(Object o) {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return null;
    }

    @Override
    public short canWriteBoolean() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canWriteByte() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canWriteShort() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canWriteObject() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public void initRead() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return;
    }

    @Override
    public boolean readBoolean() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return true;
    }

    @Override
    public byte readByte() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short readShort() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public Object readObject() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return null;
    }

    @Override
    public short canReadBoolean() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canReadByte() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canReadShort() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

    @Override
    public short canReadObject() {
        //throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
		return 0;
    }

}


