package application;

/**
 * An expression was passed to a method that could not be evaluated.
 */

public class InvalidExpression extends Exception {
  private static final long serialVersionUID = 1L;

  /**
   * Allows for customisation of the error message.
   *
   * @param msg the error message to be returned to the user
   */
  public InvalidExpression(String msg) {
    super(msg);
  }

}
