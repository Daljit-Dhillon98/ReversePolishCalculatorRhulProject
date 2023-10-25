package uk.ac.rhul.cs2800;

/**
 * Class for an Exception thrown when an invalid input is given.
 */
public class BadType extends Exception {
  private static final long serialVersionUID = 1L;

  /**
   * Allows for customisation of the error message.
   *
   * @param msg the error message to be returned to the user
   */
  public BadType(String msg) {
    super(msg);
  }
}
