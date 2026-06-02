package org.globalplatform.upgrade;

/**
 * A utility interface used to transfer (save then restore) instance data of
 * custom objects during a package upgrade session.<p>
 *
 * A custom object is an instance of a custom class, i.e. a class belonging to
 * the package currently being upgraded. References to custom objects cannot be
 * saved directly during the Saving Phase because the class hierarchy of the new
 * package version may be quite different and custom objects might not make
 * sense anymore in the new package version (i.e. it would not be possible to
 * restore objects created from classes that do not exist anymore). Hence, it is
 * necessary to save their instance data differently.<p>
 *
 * The Element interface is introduced for that purpose and represents a generic
 * object (with primitive fields and object fields) that shall be used to save
 * the fields of a custom object. In other words, a custom object that you would
 * like to save but cannot, shall be mapped to an Element instance that can be
 * saved.<p>
 *
 * A typical example of custom object is the Applet instance itself (which is
 * requested to save its instance data) that shall be mapped to an Element
 * instance which will be the root of the saved instance data hierarchy (for
 * that Applet instance). In the best case, you may only have to create that
 * single Element instance corresponding to your Applet instance.<p>
 *
 * An Element instance is created using the {@link
 * UpgradeManager#createElement(byte, short, short)} method. To do this, you
 * must compute the "dimensions" of the custom object whose contents you want to
 * save, i.e. the size required to save its primitive data (of type boolean,
 * byte, short) and the number of object references that need to be saved. The
 * different <code>Element.write(...)</code> method then allows filling your
 * Element instance with the instance data of your custom object:<ul>
 *
 * <li>Using the {@link #write(Object)} method, it is possible to save any
 * object reference in general, except references to custom objects. It is
 * possible to save the <code>null</code> reference also. For example, it is
 * possible to save references to arrays of primitive data, arrays of objects
 * (but not arrays of custom objects) or objects created from classes of the
 * standard Java Card API. Attempts to save custom objects during the Saving
 * Phase shall be detected at the latest at the end of the Cleanup Sequence and
 * shall result in the automatic abortion of the ELF Upgrade Process.<p>
 *
 * <li>For security reasons, the implementation shall separate primitive data and
 * object references when saved/restored so that an object reference
 * may not be forged from primitive data or, on the contrary, may not be
 * disclosed as primitive data when later reading the contents of the Element
 * instance during the Restore Phase. In particular, the {@link #readObject()}
 * method shall only read from stored object references and other
 * <code>readXXX()</code> methods shall only read from stored primitive data and
 * objects may be read independently, as shown in the example below:
 * <pre>
    ...
    e.write(short1);
    e.write(object1);
    e.write(short 2);
    e.write(object2);
    ...
    e.readObject(); // read object1
    e.readShort();  // read short1
    e.readObject(); // read object2
    e.readShort();  // read short2
 * </pre>
 * 
 * <li>There is no such storage separation defined for data of different
 * primitive types. Therefore, a particular implementation of this interface may
 * allow to write some primitive data and later read them assuming a different
 * primitive type (e.g. write a {@code byte} value and later read it as a {@code
 * boolean} value, or write a {@code short} value and later read it as two
 * distinct {@code byte} values). However, supporting such a behavior and the
 * results of such conversions remain out of the scope of this specification and
 * it is recommended to read primitive data without attempting such type
 * conversions.<p>
 *
 * <li>As this interface does not define any {@code write(int)} method, an
 * Application supporting and wishing to save a value of the {@code int} type
 * shall instead save two {@code short} values coding respectively the two
 * highest order bytes and two lowest order bytes of the {@code int} value, as
 * shown in the following example:
 * <pre>
   ...
   short hi = (short)(int1>>16);
   short lo = (short)(int1&0xFFFF);
   e.write(hi);
   e.write(lo);
 * </pre>
 *
 * </ul>
 *
 * During the Restore Phase, the {@link #initRead()} method shall be invoked
 * once on each Element instance to reset read pointers before any call to a
 * <code>readXXX()</code> method is performed. Indeed, if the Restore Phase is
 * resumed after a power loss, an Applet instance may fall upon an Element
 * instance from which data have already been read, so read pointers shall be
 * reset in order to read again its data correctly. The following is an example
 * of how to use this method:
 * <pre>
    ...
    e.initRead();
    e.readObject();
    e.readShort();
 * </pre>
 *
 * Notice that there is no such problem to deal with during the Saving Phase as,
 * in case of power loss, previously created Element instances will be lost (and
 * garbage collected) and, when the process is resumed, new Element instances
 * will be created.<p>
 *
 * Example of usage during the Saving Phase:<p>
 * <pre>
    static Element save(A a) {
      if (a == null)
        return null;
      return 
        //<b> create Element instance</b>
        UpgradeManager.createElement(Element.TYPE_SIMPLE, .., ..)
        //<b> save the fields of object 'a'</b>
        .write(a.x)
        //<b> use a recursive coding pattern to save an object field of class B</b>
        .write(B.save(a.y))
        ... ;
    }
 * </pre>
 *
 * Example of usage during the Restore Phase:<p>
 * <pre>
    static C restore(Element e) {
      if (e == null)
        return null;
      C c = new C();
      e.initRead(); // in case of power loss
      //<b> use the contents of 'e' to set the fields of object 'c'</b>
      c.xx = e.read...();
      //<b> use a recursive coding pattern to restore an object field of class D</b>
      c.yy = D.restore(e.read...());
      ...
      return c;
    }
 * </pre>
 *
 * In the above examples, you can see that a recursive coding pattern may be
 * used to save/restore hierarchies of objects.<p>
 *
 * @see UpgradeManager#createElement(byte,short,short)
 */

public interface Element 
{
  /** Type of elements implementing the {@link Element} interface. */
  public static final byte TYPE_SIMPLE = 1;

  /** Type of elements implementing the {@link MappedElement} interface. */
  public static final byte TYPE_MAPPED = 2;

  /** Size (in bytes) of a boolean value. */
  public static final short SIZE_BOOLEAN = 1;
  /** Size (in bytes) of a byte value. */
  public static final short SIZE_BYTE = 1;
  /** Size (in bytes) of a short value. */
  public static final short SIZE_SHORT = 2;
   
  
  //public byte[] elementArray =null;
 
  

 
  /**
   * Writes a boolean value in this Element instance.<p>
   *
   * The specified value is appended to the primitive data already written to
   * this Element instance. This method adds {@link #SIZE_BOOLEAN} bytes to the
   * size of primitive data already written to this Element instance.<p>
   *
   * @return <code>this</code>
   * @exception ISOException with reason code '6985' if writing the primitive
   * value would write beyond the maximum size of primitive data specified for
   * this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public Element write(boolean z);

  /**
   * Writes a byte value in this Element instance.<p>
   *
   * The specified value is appended to the primitive data already written to
   * this Element instance. This method adds {@link #SIZE_BYTE} bytes to the size
   * of primitive data already written to this Element instance.<p>
   *
   * @return <code>this</code>
   * @exception ISOException with reason code '6985' if writing the primitive
   * value would write beyond the maximum size of primitive data specified for
   * this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public Element write(byte b);

  /**
   * Writes a short value in this Element instance.<p>
   *
   * The specified value is appended to the primitive data already written to
   * this Element instance. This method adds {@link #SIZE_SHORT} bytes to the size
   * of primitive data already written to this Element instance.<p>
   *
   * @return <code>this</code>
   * @exception ISOException with reason code '6985' if writing the primitive
   * value would write beyond the maximum size of primitive data specified for
   * this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public Element write(short s);
  
  /**
   * Writes an object reference in this Element instance.<p>
   *
   * The specified object reference is added at the end of the list of object
   * references already written to this Element instance. This method adds one
   * object reference to the total number of object references already written
   * to this Element instance.<p>
   *
   * @return <code>this</code>
   * @exception ISOException with reason code '6985' if writing the object would
   * write beyond the maximum number of objects specified for this Element
   * object.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   * @exception SecurityException if the specified object is a temporary JCRE entry point or a global array.
   */
  public Element write(Object o);

  /**
   * Checks whether a boolean value can be written to this Element instance.<p>
   * @return number of boolean values (possibly 0) that may be written to this
   * Element instance without writing beyond the maximum size of primitive data
   * specified at its creation.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public short canWriteBoolean();

  /**
   * Checks whether a byte value can be written to this Element instance.<p>
   * @return number of byte values (possibly 0) that may be written to this
   * Element instance without writing beyond the maximum size of primitive data
   * specified at its creation.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public short canWriteByte();

  /**
   * Checks whether a short value can be written to this Element instance.<p>
   * @return number of short values (possibly 0) that may be written to this
   * Element instance without writing beyond the maximum size of primitive data
   * specified at its creation.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public short canWriteShort();

  /**
   * Checks whether an object can be written to this Element instance.<p>
   * @return number of object references (possibly 0) that may be written to
   * this Element instance without writing beyond the maximum number of object
   * references specified at its creation.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Saving Phase.
   */
  public short canWriteObject();

  /**
   * Initializes read pointers for this Element instance.<p> 
   * 
   * Following the call to this method, <code>readXXX()</code> methods will
   * (re)start reading from the beginning of primitive data (resp. the list of
   * stored objects).<p>
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public void initRead();

  /**
   * Reads a boolean value from this Element instance.<p>
   * Increments by {@link #SIZE_BOOLEAN} the read pointer of this Element instance.<p>
   * @return boolean value
   * @exception ISOException with reason code '6985' if no boolean value can be
   * read from the remaining unread primitive data of this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public boolean readBoolean();

  /**
   * Reads a byte value from this Element instance.<p>
   * Increments by {@link #SIZE_BYTE} the read pointer of this Element instance.<p>
   * @return byte value
   * @exception ISOException with reason code '6985' if no byte value can be
   * read from the remaining unread primitive data of this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public byte readByte();

  /**
   * Reads a short value from this Element instance.<p>
   * Increments by {@link #SIZE_SHORT} the read pointer of this Element instance.<p>
   * @return short value
   * @exception ISOException with reason code '6985' if no short value can be
   * read from the remaining unread primitive data of this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public short readShort();

  /**
   * Reads an object reference from this Element instance.<p>
   * Increments by 1 the object reference read pointer of this Element instance.<p>
   * @return Object
   * @exception ISOException with reason code '6985' if no object reference can
   * be read from the remaining unread object references of this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public Object readObject();

  /**
   * Checks whether a boolean value can be read from the remaining unread
   * primitive data of this Element instance.<p>
   * @return number of boolean values (possibly 0) that may be read from this
   * Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public short canReadBoolean();

  /**
   * Checks whether a byte value can be read from the remaining unread
   * primitive data of this Element instance.<p>
   * @return number of byte values (possibly 0) that may be read from this
   * Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public short canReadByte();

  /**
   * Checks whether a short value can be read from the remaining unread
   * primitive data of this Element instance.<p>
   * @return number of short values (possibly 0) that may be read from this
   * Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public short canReadShort();
  
  /**
   * Checks whether an object reference can be read from the remaining unread
   * object references of this Element instance.<p>
   * @return number of object references (possibly 0) that may be read from this
   * Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public short canReadObject();
  
}

