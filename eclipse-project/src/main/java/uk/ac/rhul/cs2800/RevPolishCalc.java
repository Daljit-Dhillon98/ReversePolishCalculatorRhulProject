package uk.ac.rhul.cs2800;

import application.InvalidExpression;
import java.util.EmptyStackException;
import java.util.Scanner;

/**
 * A class implementing the reverse polish notation through the NumStack class.
 *
 * @author Daljit Singh Dhillon
 */
public class RevPolishCalc {

  protected NumStack numST = null;
  // Declared protected to allow NumStack methods to be called on RevPolishCalc
  // instances.
  protected Symbol check;
  // Declared protected to allow package classes to view it's value.
  // Used specifically for testing.

  /**
   * A method that takes an expression and calculates it's reverse polish value.
   * 
   * <p>
   * The method first checks that the expression given is not null or empty. Once validated, a new
   * instance of the NumStack and Scanner class is created. The NumStack stack holds the float
   * values extrapolated from the expr parameter, which will be used to determine the value of the
   * expression. The scanner is used to identify the float and symbol values within the given
   * expression.
   * 
   * <p>
   * The NumStack pushes the float values identified by the scanner to the head of the stack. The
   * symbol value is determined in the for loop which cycles through all possible values of the
   * symbol enumerator and saves the (if identified) symbol in the check variable.
   * 
   * <p>
   * A switch case is called on the value of the check variable which determines which operation
   * needs to be done. The default case throws an error that declares the type of symbol given in
   * the parameter of the evaluate method is unidentifiable.
   * 
   * <p>
   * The NumStack is then checked to make sure it's size is not greater than 0. If it is, then the
   * given expression was an unbalanced one such as '5 3 1 +'.
   * 
   * @param expr the reverse polish expression to be calculated
   * @return returns the value of the reverse polish expression given
   * @throws InvalidExpression the exception thrown when the given expression is identified as
   *         invalid
   */
  public float evaluate(String expr) throws InvalidExpression {
    if (expr == null || expr.equals("")) {
      throw new InvalidExpression("Operation cannot be performed on empty/null String");
    }

    numST = new NumStack();
    try (Scanner in = new Scanner(expr)) {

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
        try {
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
        } catch (EmptyStackException e) {
          throw new InvalidExpression("Improper expression given; please correct the expression");
        }
      }
    } 
    // The scanner is closed to prevent memory leakage.
    float calculation = numST.pop();

    if (numST.size() != 0) {
      throw new InvalidExpression(
          "Improper expression given; please correct the expression: " + expr);
    }
    // Ensures expr does not have more than 2 numbers per symbol.

    return calculation;
  }

}
