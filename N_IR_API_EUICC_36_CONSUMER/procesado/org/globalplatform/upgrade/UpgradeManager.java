package org.globalplatform.upgrade;

import javacard.framework.ISOException;
import javacard.framework.SystemException;
import mmar.nativojc.InternalNativoJavaCard;

/**
 * Provides a number of static services relating to the package upgrade process.<p>
 */
public final class UpgradeManager 
{
   //private static Element Elemento = null;
  /** 
   * Private constructor. No instance of this class may be created.
   */
  private UpgradeManager() {
  
  }

  /**
   * Checks whether a package upgrade session is currently ongoing.
   * @return true if a package upgrade session is currently ongoing and the
   * caller Application is involved in the upgrade session, false otherwise.
   */
  public static boolean isUpgrading() {
      
        short installContext = InternalNativoJavaCard.getCurrentFrameContext();
        //Applet related to Strongbox
      
        if(0xA5!= InternalNativoJavaCard.isPkgToUpgrade(installContext)){
            return false;
        }
        return true;
  }

  /**
   * Retrieves the version number of the previous package version (the one
   * being upgraded) during a package upgrade session.<p>
   * @return package version number (major.minor) as specified by the Java Card
   * Specifications.
   *
   * @exception ISOException with reason code '6985' if no package upgrade
   * session is currently ongoing or the caller Application is not involved in
   * the package upgrade session.
   */
  public static short getPreviousPackageVersion() {
      
      if(!isUpgrading()){
        //ISOException with reason code '6985'
        ISOException.throwIt((short) 0x6985);
      }
     short version = InternalNativoJavaCard.getPreviuosELFVersion();
     if(version != 0){
         return version;
     }
    return (short)0;
  }

  /**
   * Compares the specified AID with the AID of the previous package version
   * (the one being upgraded) during a package upgrade session.<p>
   *
   * @param aid byte array where AID bytes can be read.
   * @param offset offset of AID bytes.
   * @param length length of AID bytes.
   * @return true if comparison succeeds, false otherwise.
   *
   * @exception ISOException with reason code '6985' if no package upgrade
   * session is currently ongoing or the caller Application is not involved in
   * the package upgrade session.
   */
  public static boolean checkPreviousPackageAID(byte[] aid, short offset, byte length) {
      if(!isUpgrading()){
        //ISOException with reason code '6985'
        ISOException.throwIt((short) 0x6985);
      }
      
      if (aid != null) {

	// Comprobamos los parametros del array
        if(0xA5==InternalNativoJavaCard.checkPreviousPackageAIDNative(aid, offset,length))

              return(true);
        }

        return(false);
  }

  /**
   * Creates an Element instance of the specified type, able to store the
   * specified maximum size of primitive data and specified maximum number of
   * object references.<p>
   *
   * @param type {@link Element#TYPE_SIMPLE} or {@link Element#TYPE_MAPPED}.
   * @param primitiveDataSize maximum size (in bytes) of primitive data that may
   * be saved.
   * @param objectCount maximum number of object references that may be
   * saved. The value of this parameter shall also account for {@code null}
   * references that need to be saved in order to log empty fields (of reference
   * type).
   * @exception ISOException with reason code '6985' if no package upgrade
   * session is currently ongoing or the caller Application is not involved in
   * the package upgrade session or this method is not invoked during the Saving Phase.
   *
   * @see Element
   * @see Element#TYPE_SIMPLE
   * @see Element#TYPE_MAPPED
   * @see Element#SIZE_BOOLEAN
   * @see Element#SIZE_BYTE
   * @see Element#SIZE_SHORT
   */
  public static Element createElement(byte type, short primitiveDataSize, short objectCount) { 
      //ElementClass Elemento;
      if(!isUpgrading()){
        //ISOException with reason code '6985'
        ISOException.throwIt((short) 0x6985);
      }
      if(type==Element.TYPE_SIMPLE){
            ElementClass Elemento = new ElementClass(primitiveDataSize,objectCount);
            return (Element)Elemento;
      }else if(type ==Element.TYPE_MAPPED){         
         MappedElementClass  Elemento = new MappedElementClass(primitiveDataSize,objectCount);
          return (MappedElement)Elemento;        
      }else      
            return null;
    }

  /**
   * Looks up for a {@link MappedElement} instance mapped to the specified
   * custom object.<p>
   *
   * NOTE: This method is intended for use during the Saving Phase and may be
   * used to check whether an Element instance was already created and mapped to
   * the specified custom object.<p>
   *
   * @param o a custom object.
   * @return {@link MappedElement} instance mapped to the specified custom object, or
   * <code>null</code> if no matching Element instance could be found.
   * @exception ISOException with reason code '6985' if no package upgrade
   * session is currently ongoing or the caller Application is not involved in
   * the package upgrade session or this method is not invoked during the Saving Phase.
   */
  public static MappedElement matchMappedElement(Object o) { 
      if(!isUpgrading()){
        //ISOException with reason code '6985'
        ISOException.throwIt((short) 0x6985);
      }
      
      return null; 
  }

  /**
   * Gets an object representing a Non-Null Reference. This method should always
   * return the same object. To be used with the "Single Element" coding
   * pattern. <p>
   */
  public static Object nonNullReference() { return null; }

}

