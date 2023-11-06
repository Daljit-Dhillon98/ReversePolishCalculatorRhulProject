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
        "Giving evaluate an empty string as a parameter should throw the InvalidExpression exception.");
  }

  @Test
  /*
   * Test 2 Created instances of the NumStack and Scanner variables to be used in the RevPolishCalc
   * class. Implemented a while loop that pushes float values onto the NumStack if the current
   * segment of the string expression is a number.
   * 
   * Test 5 updated test to now throw exception as a series of numbers with no symbol will result in
   * an error.
   */
  void testPushExpression() throws InvalidExpression {
    assertThrows(InvalidExpression.class, () -> rp.evaluate("10 2 3"),
        "A string that does not end with a symbol will result in an invalid expression");
  }

  @Test
  /*
   * Test 3 added a for loop which cycles through the values of the symbol enum to determine what
   * the symbol value in the expr string is. Needed to add a continue statement in the while loop to
   * avoid excess iterations.
   */
  void testExpressionSymbol() throws InvalidExpression {
    rp.evaluate("5 3 +");
    assertEquals(Symbol.PLUS, rp.check,
        "The value of check in rp should be Symbol.Plus after running the evaluate method.");
  }

  @Test
  /*
   * Test 4 added a switch block which takes the 'check' symbol variable and executes a block of
   * code corresponding to it's value. Implemented the PLUS condition, which pushes the addition of
   * two pops of the NumStack onto the NumStack. The evaluate method now returns a pop on the
   * NumStack, which holds the expected value of the string as a reverse polish calculation.
   */
  void testCasePlus() throws InvalidExpression {
    assertEquals(9, rp.evaluate("4 5 +"),
        "The evaluate method should return a float value 9 with the given parameter.");
  }

  @Test
  /*
   * Test 6 added MINUS case to the switch block which stores the subtraction as a Entry in the
   * NumStack stack. During the calculation, two pops are done to extrapolate the values needed for
   * the calculation. The first pop is done separately and stored in a variable to ensure the
   * subtraction is done correctly.
   */
  void testCaseMinus() throws InvalidExpression {
    assertEquals(-1, rp.evaluate("4 5 -"),
        "The evaluate method should return a float value -1 with the given parameter.");
  }

  @Test
  /*
   * Test 7 added DIVIDE case to the switch block which stores the division as a Entry in the
   * NumStack stack.
   */
  void testCaseDivide() throws InvalidExpression {
    assertEquals(3, rp.evaluate("12 4 /"),
        "The evaluate method should return a float value 3 with the given parameter.");
  }

  @Test
  /*
   * Test 8 added TIME case to the switch block which stores the multiplication as a Entry in the
   * NumStack stack.
   */
  void testCaseTime() throws InvalidExpression {
    assertEquals(50, rp.evaluate("10 5 *"),
        "The evaluate method should return a float value 50 with the given parameter.");
  }

  @Test
  /*
   * Test 9 added a check after the while loop to see the size of the NumStack. When given a
   * balanced expression, the NumStack should be empty. Throws the InvalidExpression exception in
   * the case of the size being greater than 0.
   */
  void testImproperExpression() throws InvalidExpression {
    assertThrows(InvalidExpression.class, () -> rp.evaluate("10 5 3 *"),
        "A string with more than 2 numbers per symbol should return as unbalanced.");
  }

  @Test
  /*
   * Test 10 added a test to check the result of the default case.
   */
  void testDefaultCase() throws InvalidExpression {
    assertThrows(InvalidExpression.class, () -> rp.evaluate("10 5 )"),
        "A string with an unsuitable symbol should throw the InvalidExpression exception.");
  }

  @Test
  /*
   * Test 11 changed the check for potential null parameters from 'expr.equals(null)' to 'expr ==
   * null'.
   */
  void testNullExpression() throws InvalidExpression {
    assertThrows(InvalidExpression.class, () -> rp.evaluate(null),
        "Giving evaluate null as a parameter should result in the InvalidExpression error being thrown.");
  }

  @Test
  /*
   * Test 12 No changes made; done for coverage.
   */
  void testExampleExpression() throws InvalidExpression {
    assertEquals(63, rp.evaluate("5 6 7 + * 2 -"), "The result of the operation should be 63.");
  }
}
