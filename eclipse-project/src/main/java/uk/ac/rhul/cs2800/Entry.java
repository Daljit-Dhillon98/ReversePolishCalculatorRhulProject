package uk.ac.rhul.cs2800;

import java.util.Objects;

/**
 * A class creating an object that holds a value of many possible types (String, float, or a symbol
 * enumerator) and a type value describing what is held.
 * 
 * <p>An 'Entry' can only be assigned it's value through it's constructors. There are constructors
 * regarding s String, float, and a Symbol enumerator which also assigns a type enumerator depending
 * on the constructor.
 * 
 * <p>There are getters for each kind of value as well as an equals and a hashCode method.
 *
 * @author Daljit Singh Dhillon
 */
public class Entry {
  // Global variables.
  private String stringEntry;
  private float floatEntry;
  private Symbol symbol;
  private Type type;
  
  /**
   * Used for re-factoring the BadType exception message. Needs to be used with a one word String 
   * message describing which getter it was used with e.g. 'notValidMsg + "String"'.
   */
  public static final String notValidMsg = "Entry does not contain a ";
  


  Entry(String s) {
    this.stringEntry = s;
    this.type = Type.STRING;
  }

  Entry(float f) {
    this.floatEntry = f;
    this.type = Type.NUMBER;
  }

  Entry(Symbol sym) {
    this.symbol = sym;
    if (this.symbol == Symbol.INVALID) {
      this.type = Type.INVALID;
    } else {
      this.type = Type.SYMBOL;
    }
  }

  /**
   * Attempts to retrieve the String value associated with the current Entry.
   *
   * @return returns the String value held by the Entry
   * @throws BadType the Exception thrown when called on an Entry that does not contain a String
   */
  public String getString() throws BadType {
    if (this.type != Type.STRING) {
      throw new BadType(notValidMsg + "String");
    }
    return this.stringEntry;
  }

  /**
   * Attempts to retrieve the float value associated with the current Entry.
   *
   * @return returns the float value held by the Entry
   * @throws BadType the Exception thrown when called on an Entry that does not contain a float
   */
  public float getValue() throws BadType {
    if (this.type != Type.NUMBER) {
      throw new BadType(notValidMsg + "Float");
    }
    return this.floatEntry;
  }

  /**
   * Attempts to retrieve the Symbol value associated with the current Entry.
   *
   * @return returns the Symbol enumerator held by the Entry
   * @throws BadType the Exception thrown when called on an Entry that does not contain a Symbol
   */
  public Symbol getSymbol() throws BadType {
    if (this.type != Type.SYMBOL) {
      throw new BadType(notValidMsg + "symbol");
    }
    return this.symbol;
  }

  /**
   * Retrieves the type enumerator value held by the current Entry.
   *
   * @return returns the Type value held by the Entry
   */
  public Type getType() {
    return this.type;
  }

  /**
   * Determines whether the Entry calling the method is identical to the object passed as an 
   * argument.
   * 
   * <p>The method first clarifies that the argument is both not an empty object and is an 
   * Entry object. An Entry object used for the comparison is made from the argument which 
   * checks that the Entry calling the method has the same type value as the comparison Entry. 
   * If this is not true the method ends by returning false.
   * 
   * <p>If the previous checks pass then multiple checks are done to determine the comparison 
   * Entry's type. This is done to call the correct comparison for the entry type; if this
   * check passes, then the result of the method is true.
   *
   * @param en the object used for comparison with the calling Entry
   * @return returns a boolean value correlating to whether two Entry objects are identical
   */
  @Override
  public boolean equals(Object en) {
    if (en != null && (en instanceof Entry)) {
      Entry compare = (Entry) en;
      if (this.type == compare.type) {
        if (compare.type == Type.STRING) {
          if (this.stringEntry == compare.stringEntry) {
            return true;
          }
        }
        if (compare.type == Type.NUMBER) {
          if (this.floatEntry == compare.floatEntry) {
            return true;
          }
        }
        if (compare.type == Type.SYMBOL) {
          if (this.symbol == compare.symbol) {
            return true;
          }
        }
        if (compare.type == Type.INVALID) {
          return true; // No need to compare values as the invalid type can only have one value.
        }
      }
    }
    return false;
  }

  /**
   * Overrides the hashCode method to generate an integer. This integer is determined by the values
   * of the Global variables of the current Entry.
   *
   * @return returns the hashCode value of the Entry object
   */
  @Override
  public int hashCode() {
    return Objects.hash(stringEntry, floatEntry, symbol, type);
  }

}
