package uk.ac.rhul.cs2800;

import application.InvalidExpression;
import java.util.Scanner;

public class StandardCalc {
  protected StrStack revStandard = null;

  public float evaluate(String expr) throws InvalidExpression {
    revStandard = new StrStack();
    // The stack that holds the values of the expression given.
    Scanner in = new Scanner(expr);
    in.useDelimiter("(?<=\\D)(?=\\d)|(?=\\D)|(?<=\\d)(?=\\D)");
    // Prevents tokens such as "2)" being seen as 1 item to be pushed on the StrStack.

    while (in.hasNext()) {
      this.revStandard.push(in.next());
    }
    in.close();
    
    return 0;
  }

}
