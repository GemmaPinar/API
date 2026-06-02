package org.globalplatform.upgrade;

/**
 * An extension of the {@link Element} interface allowing to temporarily
 * record/retrieve a custom object associated with an Element instance.<p>
 *
 * Instances of this interface are used to save/restore instance data in
 * complex architectures where duplicate references or cycled references may
 * appear.<p>
 *
 * Example of usage during the Saving Phase:<p>
 * <pre>
    static Element save(A a) {
      if (a == null)
        return null;
      <b>// check whether 'a' was already previously mapped to a MappedElement instance</b>
      Element e = UpgradeManager.matchMappedObject(a);
      if (e != null)
        //<b> return the MappedElement instance previously bound to 'a'</b>
        return e;
      return 
        //<b> create MappedElement instance</b>
        ((MappedElement)UpgradeManager.createElement(Element.TYPE_MAPPED, .., ..))
        //<b> bind it to object 'a'</b>
        .setMappedObject(a)
        //<b> save the fields of object 'a'</b>
        .write(a.x)
        .write(a.y)
        ... ;
    }
 * </pre>
 *
 * Example of usage during the Restore Phase:<p>
 * <pre>
    static C restore(Element e) {
      if (e == null)
        return null;
      //<b> check whether an object was already created based on the contents of 'e'</b>
      if (e.getMappedObject() != null)
        //<b> return the object previously bound to 'e'</b>
        return e.getMappedObject();
      //<b> create new object</b>
      C c = new C();
      //<b> bind 'c' to element 'e'</b>
      e.setMappedObject(c);
      e.initRead();
      //<b> use the contents of 'e' to set the fields of object 'c'</b>
      c.xx = e.read...();
      c.yy = e.read...();
      ...
      return c;
    }
 * </pre>
 *
 * @see UpgradeManager#createElement(byte,short,short)
 */
public interface MappedElement extends Element
{
  /**
   * Gets the custom object reference (if any) mapped to this Element instance.<p>
   *
   * NOTE: This method is intended for use during the Restore Phase and may be
   * used to check whether a custom object was already created and mapped to
   * this Element instance.<p>
   *
   * @return custom object mapped to this Element instance, or <code>null</code>
   * if no custom object is mapped to this Element instance.
   * @exception ISOException with reason code '6985' if this method is not invoked during the Restore Phase.
   */
  public Object getMappedObject();

  /**
   * Sets the custom object reference mapped to this Element instance.<p>
   *
   * NOTE: All associations between custom objects and Element instances will be
   * automatically reset between the Saving Phase and the Restore Phase.<p>
   *
   * NOTE: This method is intended for use during the Saving Phase and Restore
   * Phase. During the Saving Phase, it may be used to associate an existing
   * custom object to this Element instance. During the Restore Phase, it may be
   * used to associated a newly created custom object to this Element
   * instance.<p>
   *
   * @param o a custom object.
   * @return <code>this</code>
   */
  public Element setMappedObject(Object o);

}

