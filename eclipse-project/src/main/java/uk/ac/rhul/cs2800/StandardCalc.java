package uk.ac.rhul.cs2800;

import application.InvalidExpression;
import java.util.EmptyStackException;
import java.util.Scanner;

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
