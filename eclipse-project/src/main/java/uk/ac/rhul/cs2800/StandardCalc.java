package uk.ac.rhul.cs2800;

import java.util.Scanner;
import application.InvalidExpression;

public class StandardCalc {
  protected StrStack revStandard = null;

  public float evaluate(String expr) throws InvalidExpression{
    this.revStandard = new StrStack();
    Scanner in = new Scanner(expr);
    
    while(in.hasNext()) {
      this.revStandard.push(in.next());
    }
    
    return 0;
    
  }
}
