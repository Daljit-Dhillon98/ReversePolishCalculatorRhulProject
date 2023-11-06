package uk.ac.rhul.cs2800;

import application.InvalidExpression;

public class RevPolishCalc {

  public float evaluate(String expr) throws InvalidExpression {
    if(expr.equals(null) || expr.equals("")) {
      throw new InvalidExpression("Operation cannot be performed on empty/null String");
    }
    return 0;
  }

}
