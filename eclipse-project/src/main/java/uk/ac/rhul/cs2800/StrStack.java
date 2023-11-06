package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A class making use of the self defined Stack class to work exclusively
 * with string values.
 * 
 * <p>The base stack is implemented in the final variable strStack which
 * allows the StrStack class to make use of it's methods.
 *
 * @author Daljit Singh Dhillon
 */
public class StrStack {
  private final Stack strStack = new Stack();
  // The stack for storing string values. "final" prevents reference
  // to stack from being reassigned after initialisation.

  /**
   * Adds a string value as an Entry to the top of the stack.
   * 
   * <p>Makes use of the push method from the base Stack class
   * to make the implementation easier.
   * 
   * @param s the string to be pushed as an Entry to the top of the stack
   */
  public void push(String s) {
    this.strStack.push(new Entry(s));
  }

  /**
   * Uses the size method of the original Stack class to return the size of the StrStack.
   */

  public int size() {
    return this.strStack.size();
  }

  /**
   * Removes and displays the element at the head of the StrStack.
   * 
   * <p>Makes use of the pop and getString methods from the Stack and Entry classes
   * respectively to return/remove the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getString be called without error.
   * The catch returns a null value in the case of the BadType exception
   * being caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack whilst removing it
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public String pop() throws EmptyStackException {
    try {
      return this.strStack.pop().getString();
    } catch (BadType e) {
      // Unreachable exception; signature of push(string) forces this.
      // Needs to return a null value to let class compile.
      return null;
    }
  }

  /**
   * Displays the element at the head of the StrStack.
   * 
   * <p>Makes use of the top and getString methods from the Stack and Entry classes
   * respectively to return the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getString be called without error.
   * The catch returns a null value in the case of the BadType exception being
   * caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public String top() throws EmptyStackException {
    try {
      return this.strStack.top().getString();
    } catch (BadType e) {
      // Unreachable exception; signature of push(string) forces this.
      // Needs to return a null value to let class compile.
      return null;
    }
  }

}
