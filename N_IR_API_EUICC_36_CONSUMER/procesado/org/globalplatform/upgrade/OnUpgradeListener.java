package org.globalplatform.upgrade;

/**
 * This interface shall be implemented by an Applet class in order for its
 * Applet instances to migrate their instance data towards new Applet
 * instances.<p>
 *
 * This paragraph recalls some terminology to help understand the description of
 * this interface. During the package upgrade process, the package being
 * upgraded is known as the "old" package version, which will be replaced by a
 * "new" package version. Applet instances created by from the old package are
 * known as the "old" Applet instances, which will migrate their instance data
 * towards "new" Applet instances created from the new package version.<p>
 *
 * The implementation of this interface shall not rely on the Java Card
 * transaction facility to secure modifications (if any) against power
 * loss. Indeed, the system will abort any open transaction upon return of any
 * of the methods of this interface. Instead, the implementation shall ensure
 * that each method of this interface can be run again safely (i.e. with no
 * exception) to achieve the same expected result. The system will then make
 * sure that this interface is correctly invoked for each Applet instance
 * involved in the package upgrade process.<p>
 */
public interface OnUpgradeListener
{
  /**
   * This method will be invoked by the system to allow the old Applet
   * instance saving its instance data.<p>
   *
   * This method shall create and return a root {@link Element} instance giving
   * access to all the instance data that need to be migrated to the new Applet
   * instance.<p>
   *
   * This method should not modify the migrated instance data in any manner and
   * in general, shall avoid performing unnecessary side effects. In case of
   * abortion of the saving sequence, all Applet instances should be in their
   * initial state.<p>
   *
   * Upon return from this method, any thrown exception will be caught and any
   * unfinished transaction will be aborted by the system. Such cases will be
   * considered as fatal errors leading to the abortion of the Saving Phase and
   * entire package upgrade process.<p>
   *
   * @return a root Element instance
   */
  public Element onSave();

  /**
   * This method will be invoked by the system to allow the Applet instance
   * performing cleanup operations to facilitate its own deletion.<p>
   * 
   * This method shall restrict to performing the only modifications required to
   * allow deleting the Applet instance. In particular, this method shall not
   * modify the migrated instance data.<p>
   *
   * Upon return from this method, any thrown exception will be caught and any
   * unfinished transaction will be aborted by the system. Such cases will be
   * silently ignored.<p>
   */
  public void onCleanup();

  /**
   * This method will be invoked by the system to allow the new Applet instance
   * restoring the instance data migrated by the old Applet instance.<p>
   * 
   * This method is given a root {@link Element} instance giving access to the
   * instance data of the old Applet instance.<p>
   *
   * Upon return from this method, any thrown exception will be caught and any
   * unfinished transaction will be aborted by the system. Such cases will be
   * considered as fatal errors leading to the abortion of the Restore Phase.<p>
   *
   * @param root a root Element instance
   */
  public void onRestore(Element root);

  /**
   * This method will be invoked by the system to allow the new Applet instance
   * finalizing some initializations that potentially required all Applet
   * instances to be restored first. For example, it may request a reference to
   * a service provided by another Applet instance.<p>
   * 
   * Upon return from this method, any thrown exception will be caught and any
   * unfinished transaction will be aborted by the system. Such cases will be
   * silently ignored.<p>
   */
  public void onConsolidate();
}

