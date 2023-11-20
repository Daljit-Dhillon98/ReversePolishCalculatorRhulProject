package application;

import uk.ac.rhul.cs2800.RevPolishCalc;
import uk.ac.rhul.cs2800.StandardCalc;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  private StandardCalc sc = new StandardCalc();
  private RevPolishCalc rp = new RevPolishCalc();

  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {
    if (infix) {
      return sc.evaluate(expression);
    } else {
      return rp.evaluate(expression);
    }
  }
}
