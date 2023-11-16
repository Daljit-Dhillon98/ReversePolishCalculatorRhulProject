package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;
import java.util.Scanner;
import application.InvalidExpression;

public class StandardCalc {
  // Group of protected variables to allow use between uk.ac.rhul.cs2800 package.
  // Used specifically for testing.
  protected StrStack revStandard = null;
  protected StrStack correctOrder = null;
  protected String token = null;
  protected StringBuilder revPolExpr = null;
  protected OpStack values = null;
  private RevPolishCalc rp = null;


  public float evaluate(String expr) throws InvalidExpression {
    this.revStandard = new StrStack();
    // The stack which will hold expr in reverse; needed for Djikstra's shunting algorithm.
    this.values = new OpStack();
    this.rp = new RevPolishCalc();
    this.correctOrder = new StrStack();
    // Needed to 'fix' the order in which items appear on the stack. Easier to work with.
    Scanner in = new Scanner(expr);
    in.useDelimiter("(?<=\\D)(?=\\d)|(?=\\D)|(?<=\\d)(?=\\D)");
    // Prevents tokens such as "2)" being seen as 1 item to be pushed on the StrStack.

    while (in.hasNext()) {
      this.revStandard.push(in.next());
    }
    in.close();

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
        switch (check) {
          case INVALID:
            break;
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
            break;
          default:
            values.push(check);
            break;
        }
        isNumber = true;
      }
    }

    while (values.size() > 0) {
      Symbol nextOperator;
      try {
        nextOperator = values.pop();
      } catch (EmptyStackException e) {
        throw new InvalidExpression("Mismatched parentheses");
      }
      if (nextOperator == Symbol.LEFT_BRACKET || nextOperator == Symbol.RIGHT_BRACKET) {
        throw new InvalidExpression("Mismatched parentheses");
      }
      revPolExpr.append(nextOperator.toString() + " ");
    }
    return rp.evaluate(revPolExpr.toString());

  }
}
