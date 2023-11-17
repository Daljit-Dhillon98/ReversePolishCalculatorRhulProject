package uk.ac.rhul.cs2800;

import application.InvalidExpression;
import java.util.Scanner;

public class StandardCalc {
  protected StrStack revStandard = null;
  protected StrStack correctOrder = null;
  protected StringBuilder revPolExpr = null;
  protected String token = null;
  // Group of protected variables to allow use between uk.ac.rhul.cs2800 package.
  // Used specifically for testing.

  public float evaluate(String expr) throws InvalidExpression {
    this.revStandard = new StrStack();
    // The stack that holds the values of the expression given.
    this.correctOrder = new StrStack();
    // The stack who's items are arranged in the order of the expression.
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
        // The rules of standard infix dictate that 2 numbers cannot be directly after
        // one another when only separated by a space.
      }
    }

    return 0;
  }

}
