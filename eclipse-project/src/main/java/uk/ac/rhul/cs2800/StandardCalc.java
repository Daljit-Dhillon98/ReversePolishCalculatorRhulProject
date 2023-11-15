package uk.ac.rhul.cs2800;

import java.util.Scanner;
import application.InvalidExpression;

public class StandardCalc {
  protected StrStack revStandard = null;
  protected String token = null;

  public float evaluate(String expr) throws InvalidExpression{
    this.revStandard = new StrStack();
    @SuppressWarnings("resource")
    Scanner in = new Scanner(expr);
    
    while(in.hasNext()) {
      this.revStandard.push(in.next());
    }
    
    while(this.revStandard.size() >= 1){
      token = this.revStandard.pop();
    }
    return 0;
    
  }
}
