package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
   * Test 1 created the RevPolishCalc class. Has one method that throws the Invalid Expression
   * exception when evaluate is given an 'empty' string.
   */
  void testEmptyExpression() {
    assertThrows(InvalidExpression.class, () -> rp.evaluate(""),
        "Pop cannot be commited to an empty stack");
  }

  @Test
  /*
   * Test 2 Created instances of the NumStack and Scanner variables to be used
   * in the RevPolishCalc class. Implemented a while loop that pushes float values
   * onto the NumStack if the current segment of the string expression is a number.
   */
  void testPushExpression() throws InvalidExpression {
    rp.evaluate("10 2 3");
    assertEquals(3, rp.numST.size(), "When given a string containing 3 numbers, the NumStack within the RevPolishCalc instance should have a size of 3");
  }
  
  @Test
  /*
   * Test 3 added a for loop which cycles through the values of the symbol enum to determine
   * what the symbol value in the expr string is. Needed to add a continue statement in
   * the while loop to avoid excess iterations.
   */
  void testExpressionSymbol() throws InvalidExpression {
    rp.evaluate("5 3 +");
    assertEquals(Symbol.PLUS, rp.check, "The value of check in rp should be Symbol.Plus after running the evaluate method.");
  }

}
