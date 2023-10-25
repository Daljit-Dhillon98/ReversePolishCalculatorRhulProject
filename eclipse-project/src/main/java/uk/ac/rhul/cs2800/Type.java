package uk.ac.rhul.cs2800;

/**
 * This enum represents common value types in a calculator.
 * 
 * <p>The enum values are used in the Entry class for labelling what kind of
 * value the Entry object is holding. The class consists of a constructor and
 * a toString method.
 *
 * @author Daljit Singh Dhillon 
 */
public enum Type {

  /**
   *  Tells us if the Entry object is holding a String.
   */
  STRING("String"), 
  /**
   *  Tells us if the Entry object is holding a number.
   */
  NUMBER("Number"), 
  /**
   *  Tells us if the Entry object is holding a symbol.
   */
  SYMBOL("Symbol"), 
  /**
   *  Tells us if the Entry object is holding an invalid item.
   */
  INVALID("Invalid");

  private final String type;

  Type(String givenType) {
    this.type = givenType;
  }

  /**
   * Overrides the toString method to get the type as a readable String.
   */
  @Override
  public String toString() {
    return this.type;
  }
}
