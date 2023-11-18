package uk.ac.rhul.cs2800;

import application.InvalidExpression;
import java.util.EmptyStackException;
import java.util.Scanner;

/**
 * A class converting a standard infix expression to reverse polish and returning
 * its calculation.
 * 
 * @author Daljit Singh Dhillon
 */
public class StandardCalc {
  private StrStack revStandard = null;
  private StrStack correctOrder = null;
  private String token = null;
  private OpStack values = null;
  private RevPolishCalc rp = null;
  // Above variables declared private to prevent unintended alterations.
  protected StringBuilder revPolExpr = null;
  // Declared protected to allow use between uk.ac.rhul.cs2800 package.
  // Used specifically for testing.

  /**
   * A method that takes an infix expression and calculates it's reverse polish value.
   * 
   * <p>The method creates two StrStacks, the first pushing the expression as is to the stack,
   * with the second holding the pops from the first stack. This is done to 'correct' the
   * order of the items to match the order of the expression given.
   * 
   * <p>A StringBuilder is used to hold the string to be passed to the instance of the
   * reverse polish class; this holds the converted infix to reverse polish String.
   * 
   * <p>The second stack has it's values popped one by one in a while loop which determines
   * what the current item is. When it is a digit and the flag for expecting a number is true,
   * it is appended to the StringBuilder string. For the cases where the method is not 
   * expecting a number or if it is not a digit, it's Symbol value is determined in the for
   * loop. 
   * 
   * <p>Once the symbol value has been extrapolated, a switch block is run that determines
   * how the item should be handled. The default case pushes the item to the OpStack whilst
   * an invalid case simply causes the block to be ended. The right bracket case will
   * repeatedly pop the OpStack and append it's value to the StringBuilder string until
   * a left bracket is encountered, indicating the end of this pair of brackets.
   * 
   * <p>Once the previous while loop has concluded, there will be items left on the OpStack
   * which holds any operators not found within brackets in the given expression. The OpStack
   * is popped and it's values are appended to the StringBuilder string except if the pop
   * method throws an EmptyStackException or if the value of the item popped is any bracket.
   * For either of the aforementioned exceptions, they indicate that the given expression was
   * not a proper standard infix expression.
   * 
   * <p>Finally, the method returns the value given by the reverse polish class instance when
   * handed the StringBuilder String.
   * 
   * @param expr the infix expression given by the user
   * @return returns the value of the postfix calculation after converting infix to postfix
   * @throws InvalidExpression the exception thrown when the given expression is identified as
   *         invalid
   */
  public float evaluate(String expr) throws InvalidExpression {
    this.revStandard = new StrStack();
    // The stack that holds the values of the expression given.
    this.correctOrder = new StrStack();
    // The stack who's items are arranged in the order of the expression.
    this.values = new OpStack();
    this.rp = new RevPolishCalc();
    Scanner in = new Scanner(expr);
    in.useDelimiter("(?<=\\D)(?=\\d)|(?=\\D)|(?<=\\d)(?=\\D)");
    // Prevents tokens such as "2)" being seen as 1 item to be pushed on the StrStack.

    while (in.hasNext()) {
      this.revStandard.push(in.next());
    }
    in.close();
    // Prevents memory leakage.

    while (this.revStandard.size() > 0) {
      this.correctOrder.push(this.revStandard.pop());
    }

    boolean isNumber = true;
    // Help determine which methods should be run on the current token.
    revPolExpr = new StringBuilder();
    // The string that will be passed to the RevPolishCalc class to be operated on.

    while (this.correctOrder.size() >= 1) {
      token = this.correctOrder.pop();

      if (Character.isDigit(token.charAt(0)) && isNumber) {
        revPolExpr.append(token + " ");
        isNumber = false;
        // The rules of standard infix dictate that 2 numbers cannot be directly after
        // one another when only separated by a space.
      } else {
        Symbol check = Symbol.INVALID;
        for (Symbol cycle : Symbol.values()) {
          if (cycle.toString().equals(token)) {
            check = cycle;
            break;
          }
        }
        // Looks at the current token and determines it's corresponding Symbol value.
        switch (check) {
          case INVALID:
            break;
          // No need to do anything in this situation.
          case RIGHT_BRACKET:
            try {
              Symbol nextOperator = values.pop();
              while (nextOperator != Symbol.LEFT_BRACKET) {
                revPolExpr.append(nextOperator.toString() + " ");
                nextOperator = values.pop();
              }
            } catch (EmptyStackException e) {
              throw new InvalidExpression("Mismatched parentheses");
            }
            // Gets the head value of the values stack and appends it to revPolExpr
            // until a left bracket is encountered.
            break;
          default:
            values.push(check);
            break;
            // Deals with all other symbols encountered.
        }
      }
      isNumber = true;
    }

    while (values.size() > 0) {
      Symbol nextOperator;
      try {
        nextOperator = values.pop();
      } catch (EmptyStackException e) {
        throw new InvalidExpression("Mismatched parentheses");
        // Indicates that given expression was mis-typed.
      }
      if (nextOperator == Symbol.LEFT_BRACKET || nextOperator == Symbol.RIGHT_BRACKET) {
        throw new InvalidExpression("Mismatched parentheses");
        // Indicates that given expression was mis-typed.
      }
      revPolExpr.append(nextOperator.toString() + " ");
    }

    return rp.evaluate(revPolExpr.toString());
  }

}
