package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

/**
 * A class making use of the self defined Stack class to work exclusively
 * with symbol values.
 * 
 * <p>The base stack is implemented in the final variable opStack which
 * allows the OpStack class to make use of it's methods.
 *
 * @author Daljit Singh Dhillon
 */

public class OpStack {
  private final Stack opStack = new Stack();
  // The stack for storing symbol values. "final" prevents reference
  // to stack from being reassigned after initialisation.

  /**
   * Adds a symbol value as an Entry to the top of the stack.
   * 
   * <p>Makes use of the push method from the base Stack class
   * to make the implementation easier.
   * 
   * @param s the symbol to be pushed as an Entry to the top of the stack
   */
  public void push(Symbol s) {
    this.opStack.push(new Entry(s));
  }

  /**
   * Uses the size method of the original Stack class to return the size of the OpStack.
   */
  public int size() {
    return this.opStack.size();
  }

  /**
   * Removes and displays the element at the head of the OpStack.
   * 
   * <p>Makes use of the pop and getSymbol methods from the Stack and Entry classes
   * respectively to return/remove the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getSymbol be called without error.
   * The catch returns the invalid symbol value in the case of the BadType exception
   * being caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack whilst removing it
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public Symbol pop() throws EmptyStackException {
    try {
      return this.opStack.pop().getSymbol();
    } catch (BadType e) {
      // Unreachable exception; signature of push(symbol) forces this.
      // Needs to return an invalid symbol value to let class compile.
      return Symbol.INVALID;
    }
  }

  /**
   * Displays the element at the head of the OpStack.
   * 
   * <p>Makes use of the top and getSymbol methods from the Stack and Entry classes
   * respectively to return the value at the head of the stack.
   * 
   * <p>The try/catch block is there to let getSymbol be called without error.
   * The catch returns the invalid symbol value in the case of the BadType exception being
   * caught; this is an unreachable exception however, and will never be caught.
   * 
   * @return returns the element at the top of the stack
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public Symbol top() throws EmptyStackException {
    try {
      return this.opStack.top().getSymbol();
    } catch (BadType e) {
      // Unreachable exception; signature of push(symbol) forces this.
      // Needs to return an invalid symbol value to let class compile.
      return Symbol.INVALID;
    }
  }

}
