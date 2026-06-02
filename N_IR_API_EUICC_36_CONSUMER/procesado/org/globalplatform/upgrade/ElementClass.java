/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.globalplatform.upgrade;

import javacard.framework.ISO7816;
import javacard.framework.ISOException;
import mmar.nativojc.InternalNativoJavaCard;



//import static org.globalplatform.upgrade.Element.SIZE_BOOLEAN;
//import static org.globalplatform.upgrade.Element.SIZE_BYTE;
//import static org.globalplatform.upgrade.Element.SIZE_SHORT;

/**
 *
 * @author carlos.breton
 */

 class ElementClass implements org.globalplatform.upgrade.Element {
    
    private Object[] elementArrayObj;
    private byte[] elementArray;
   // private byte READ = (byte)0x6A;
    private static final byte READ = (byte)0x6A;
    //private byte WRITE = (byte)0xA6;
    private static final byte WRITEConstructor = (byte)0xAB;
    private static final byte WRITE = (byte)0xA6;
    short elementArrayIndex;
    short elementArrayObjIndex;
     
    ElementClass(short primitiveDataSize, short objectCount){  
        elementArray =new byte[primitiveDataSize];
        elementArrayObj = new Object[objectCount];
        elementArrayIndex = 0;
        elementArrayObjIndex = 0;  
        InternalNativoJavaCard.markObjectELF (elementArray, WRITEConstructor);
        InternalNativoJavaCard.markObjectELF (elementArrayObj,WRITEConstructor); 
    }

    @Override
    public Element write(boolean z) {
        if(canWriteBoolean()<=0) 
        {
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        //elementArray[elementArrayIndex] = (byte)z;
        elementArray[elementArrayIndex] = (byte)(z?1:0);
        elementArrayIndex+=SIZE_BOOLEAN;
		return this;
    }

    @Override
    public Element write(byte b) {
        if(canWriteByte()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
        }
        elementArray[elementArrayIndex] = (byte)b;
        elementArrayIndex+=SIZE_BYTE;
		return this;
    }

    @Override
    public Element write(short s) {
        if(canWriteShort()<=0) 
		{
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);
		}
		elementArray[elementArrayIndex] = (byte)(s >> 8);
		elementArray[(byte)(elementArrayIndex + 1)] = (byte)(s);
		elementArrayIndex+=SIZE_SHORT;
		return this;
    }

    @Override
    public Element write(Object o) {
        if(canWriteObject()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);          
        }
        if(InternalNativoJavaCard.isObjectCustom(o)== 0xA5){
            //Custom Object
            ISOException.throwIt((short) 0x6410); 
        }
        InternalNativoJavaCard.markObjectELF (o, WRITE); 
        elementArrayObj[elementArrayObjIndex]=o;
        elementArrayObjIndex++;
        return this;              
    }

    @Override
    public short canWriteBoolean() {
        if(InternalNativoJavaCard.getELFState() != 0){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)(elementArray.length - elementArrayIndex);
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canWriteByte() {
        if(InternalNativoJavaCard.getELFState() != 0){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)(elementArray.length - elementArrayIndex);
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canWriteShort() {
        if(InternalNativoJavaCard.getELFState() != 0){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)((short)(elementArray.length - elementArrayIndex)/(2));
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canWriteObject() {
        if(InternalNativoJavaCard.getELFState() != 0){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result =(short)((elementArrayObj.length - elementArrayObjIndex));
        if(result<0)
        {
            return 0;
        }
        return result;
    }

    @Override
    public void initRead() {
        elementArrayIndex = 0;
        elementArrayObjIndex = 0;  
    }

    @Override
    public boolean readBoolean() {
        if(canReadBoolean()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);  
        }
        boolean boread = ((elementArray[elementArrayIndex] == 1)?true:false);
        elementArrayIndex+=SIZE_BOOLEAN  ;
        return boread;
    }

    @Override
    public byte readByte() {  
       
        if(canReadByte()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);  
        }
        byte bread = elementArray[elementArrayIndex];
        elementArrayIndex+=SIZE_BYTE;
        return bread;
    }

    @Override
    public short readShort() {    
        if(canReadShort()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);  
        }
        short sread = (short)(((elementArray[elementArrayIndex] & 0xff) << 8) + (elementArray[(byte)(elementArrayIndex + 1)] & 0xff));
        elementArrayIndex+=SIZE_SHORT;
        return sread;
    }

    @Override
    public Object readObject() {
        if(canReadObject()<=0) 
        {
             //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED);  
        }
        Object objread = elementArrayObj[elementArrayObjIndex];
        elementArrayObjIndex++;
        InternalNativoJavaCard.markObjectELF (objread, READ); 
        return objread;
    }

    @Override
    public short canReadBoolean() {
        if(InternalNativoJavaCard.getELFState() != 1){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)(elementArray.length - elementArrayIndex);
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canReadByte() {
        if(InternalNativoJavaCard.getELFState() != 1){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)(elementArray.length - elementArrayIndex);
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canReadShort() {
        if(InternalNativoJavaCard.getELFState() != 1){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)((short)(elementArray.length - elementArrayIndex)/2); 
        if(result<0)
            return 0;
        return result;
    }

    @Override
    public short canReadObject() {
        if(InternalNativoJavaCard.getELFState() != 1){
            //ISOException with reason code '6985'
            ISOException.throwIt(ISO7816.SW_CONDITIONS_NOT_SATISFIED); 
        }
        short result = (short)((elementArrayObj.length - elementArrayObjIndex)); 
        if(result<0)
            return 0;
        return result;
    }
}

