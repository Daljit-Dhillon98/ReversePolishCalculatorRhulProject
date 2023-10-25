package uk.ac.rhul.cs2800;

/**
 * This enum represents common mathematical symbols.
 * 
 * <P>The enum values are used in the Entry class for identifying which symbol it is holding. 
 * The class consists of a constructor and a toString method.
 *
 * @author Daljit Singh Dhillon
 */
public enum Symbol {
  /**
   * Represents the left bracket.
   */
  LEFT_BRACKET("("),
  /**
   * Represents the right bracket.
   */
  RIGHT_BRACKET(")"),
  /**
   * Represents the multiplication sign.
   */
  TIME("*"),
  /**
   * Represents the division sign.
   */
  DIVIDE("/"),
  /**
   * Represents the addition sign.
   */
  PLUS("+"),
  /**
   * Represents the subtraction sign.
   */
  MINUS("-"),
  /**
   * Represents an unrecognised sign.
   */
  INVALID("???");

  private final String symbolValue;

  Symbol(String value) {
    this.symbolValue = value;
  }

  /**
   * Overrides the toString method to get the symbolValue as a readable String.
   */
  @Override
  public String toString() {
    return this.symbolValue;
  }
}
