package uk.ac.rhul.cs2800;

import java.util.Scanner;
import application.InvalidExpression;

public class RevPolishCalc {

  protected NumStack numST = null;
  //Declared protected to allow NumStack methods to be called on RevPolishCalc
  // instances.

  public float evaluate(String expr) throws InvalidExpression {
    if(expr.equals(null) || expr.equals("")) {
      throw new InvalidExpression("Operation cannot be performed on empty/null String");
    }
    
    numST = new NumStack();
    Scanner in = new Scanner(expr);
    
    while(in.hasNext()) {
      if(in.hasNextFloat()) {
        this.numST.push(in.nextFloat());
      }
    }
    in.close();
    return 0;
  }

}
