package uk.ac.rhul.cs2800;

import java.util.Scanner;
import application.InvalidExpression;

public class StandardCalc {
  // Group of protected variables to allow use between uk.ac.rhul.cs2800 package.
  // Used specifically for testing.
  protected StrStack revStandard = null;
  protected String token = null;
  protected StringBuilder revPolExpr = null;
  protected Symbol check = Symbol.INVALID;


  public float evaluate(String expr) throws InvalidExpression {
    this.revStandard = new StrStack();
    // The stack which will hold expr in reverse; needed for Djikstra's shunting algorithm.
    @SuppressWarnings("resource")
    Scanner in = new Scanner(expr);

    while (in.hasNext()) {
      this.revStandard.push(in.next());
    }

    boolean isNumber = true;
    // Help determine which methods should be run on the current token.
    revPolExpr = new StringBuilder();
    // The string that will be passed to the RevPolishCalc class to be operated on.

    while (this.revStandard.size() >= 1) {
      token = this.revStandard.pop();

      if (Character.isDigit(token.charAt(0)) && isNumber) {
        revPolExpr.append(token + " ");
        isNumber = false;
        // The rules of standard infix dictate that 2 numbers cannot be directly after
        // one another when only separated by a space.
      }
      for (Symbol cycle : Symbol.values()) {
          if(cycle.toString().equals(token)){
              check = cycle;
              break;
          }
      }
    }
    return 0;

  }
}
