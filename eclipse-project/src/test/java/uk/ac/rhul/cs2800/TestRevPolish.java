package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import application.InvalidExpression;

class TestRevPolish {
  private RevPolishCalc rp;
  
  @BeforeEach
  public void base() {
    rp = new RevPolishCalc();
  }
  
  @Test
  /*
   * Test 1 created the RevPolishCalc class. Has one method that throws the Invalid
   * Expression exception when evaluate is given an 'empty' string.
   */
  void testEmptyExpression() {
    assertThrows(InvalidExpression.class, () -> rp.evaluate(""),
        "Pop cannot be commited to an empty stack");
  }

}
