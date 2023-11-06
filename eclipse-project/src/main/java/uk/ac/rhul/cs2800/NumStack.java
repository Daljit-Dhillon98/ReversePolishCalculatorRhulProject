package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A class making use of the self defined Stack class to work exclusively
 * with float values.
 * 
 * <p>The base stack is implemented in the final variable numStack which
 * allows the NumStack class to make use of it's methods.
 *
 * @author Daljit Singh Dhillon
 */

public class NumStack {
  private final Stack numStack = new Stack();
  // The stack for storing float values. "final" prevents reference
  // to stack from being reassigned after initialisation.

  /**
   * Adds a float value as an Entry to the top of the stack.
   * 
   * <p>Makes use of the push method from the base Stack class
   * to make the implementation easier.
   * 
   * @param f the float to be pushed as an Entry to the top of the stack
   */
  public void push(float f) {
    this.numStack.push(new Entry(f));
  }

  /**
   * Uses the size method of the original Stack class to return the size of the NumStack.
   */
  public int size() {
    return this.numStack.size();
  }

  /**
   * Removes and displays the element at the head of the NumStack.
   * 
   * <p>Makes use of the pop and getValue methods from the Stack and Entry classes
   * respectively to return/remove the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getValue be called without error.
   * The catch returns an error float value in the case of the BadType exception
   * being caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack whilst removing it
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public float pop() throws EmptyStackException {
    try {
      return this.numStack.pop().getValue();
    } catch (BadType e) {
      // Unreachable exception; signature of push(float) forces this.
      // Needs to return an error float to let class compile.
      return Float.POSITIVE_INFINITY;
    }
  }

  /**
   * Displays the element at the head of the NumStack.
   * 
   * <p>Makes use of the top and getValue methods from the Stack and Entry classes
   * respectively to return the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getValue be called without error.
   * The catch returns an error float value in the case of the BadType exception being
   * caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public float top() throws EmptyStackException {
    try {
      return this.numStack.top().getValue();
    } catch (BadType e) {
      // Unreachable exception; signature of push(float) forces this.
      // Needs to return an error float to let class compile.
      return Float.POSITIVE_INFINITY;
    }
  }
}
