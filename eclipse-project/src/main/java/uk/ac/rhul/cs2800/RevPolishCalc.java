package uk.ac.rhul.cs2800;

import java.util.Scanner;
import application.InvalidExpression;

public class RevPolishCalc {

  protected NumStack numST = null;
  // Declared protected to allow NumStack methods to be called on RevPolishCalc
  // instances.
  protected Symbol check;

  public float evaluate(String expr) throws InvalidExpression {
    if (expr.equals(null) || expr.equals("")) {
      throw new InvalidExpression("Operation cannot be performed on empty/null String");
    }

    numST = new NumStack();
    Scanner in = new Scanner(expr);

    while (in.hasNext()) {
      if (in.hasNextFloat()) {
        this.numST.push(in.nextFloat());
        continue;
        // Needed to skip iteration of loop when a float is pushed.
      }

      String operator = in.next();
      check = Symbol.INVALID;

      for (Symbol cycle : Symbol.values()) {
        if (cycle.toString().equals(operator)) {
          check = cycle;
        }
      }
      switch (check) {
        case PLUS: {
          this.numST.push(numST.pop() + numST.pop());
          break;
        }
        case MINUS: {
          float secondNumber = numST.pop();
          // Need to store the first pop separately, as this should be the number
          // that takes away during the calculation.
          this.numST.push(numST.pop() - secondNumber);
          break;
        }
        case DIVIDE: {
          float secondNumber = numST.pop();
          // Need to store the first pop separately, as this should be the number
          // that takes away during the calculation.
          this.numST.push(numST.pop() / secondNumber);
          break;
        }
        case TIME: {
          this.numST.push(numST.pop() * numST.pop());
          break;
        }

        default: {
          throw new InvalidExpression(
              "Incompatible operator; please correct the expression: " + expr);
        }
      }
    }

    in.close();
    float calculation = numST.pop();
    
    if (numST.size() != 0) {
      throw new InvalidExpression(
          "Improper expression given; please correct the expression: " + expr);
    }
    //Ensures expr does not have more than 2 numbers per symbol.

    return calculation;
  }

}
