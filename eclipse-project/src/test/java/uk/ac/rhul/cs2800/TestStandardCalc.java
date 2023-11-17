package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import application.InvalidExpression;

class TestStandardCalc {
  private StandardCalc sc;

  @BeforeEach
  public void base() {
    sc = new StandardCalc();
  }

  @Test
  /*
   * Test 1 Implemented a scanner which makes use of delimiters to handle expressions where symbols
   * are right next to numbers. Made a StrStack which holds each 'next' of the Scanner.
   * 
   * Test 2 Implemented another stack (correctOrder), which the first stack (revStandard) pushes to.
   * Done to make future operations easier. Removed revStandard pops during testing.
   * 
   * Test 3 Implemented a StringBuilder which holds the numerical values popped by correctOrder. A
   * while loop pops correctOrder into a string variable 'token'. This token is checked if it is a
   * digit and that the flag isNumber is true and only then appends the value of the Token to the
   * StringBuilder string. Due to the pops done on the correctOrder stack, the previous test had to
   * be amended as it was rendered invalid.
   * 
   * Test 7 Updated test to expect correct reverse polish String.
   */
  void testStringBuilder() throws InvalidExpression {
    sc.evaluate("1 + 2");
    assertEquals("1 2 + ", sc.revPolExpr.toString(),
        "The stringbuilder should return converted reverse polish String.");
  }

  @Test
  /*
   * Test 4 Implemented a else case after previous if statement that compares extrapolates the
   * symbol value of the token being looked at. Implemented a switch block in the else branch which
   * currently deals with INVALID and default cases. In the case of an invalid symbol, break the
   * switch block and in the default cause push the symbol to the OpStack values.
   * 
   * Test 8 Updated test to expect correct reverse polish String as the values OpStack will
   * no longer have any items left to compare with for tests.
   */
  void testCaseDefaultInvalid() throws InvalidExpression {
    sc.evaluate("1 + 2");
    assertEquals("1 2 + ", sc.revPolExpr.toString(),
        "The stringbuilder should correctly add symbols to the reverse polish String.");
  }

  @Test
  /*
   * Test 5 Implemented a case for a right bracket being detected which pops the OpStack and
   * attempts to append the value to the stringBuilder. This will happen until a left bracket is
   * met, indicating the end of this specific pair of brackets. If the empty stack exception is
   * thrown this means that the given expression was invalid.
   * 
   * Test 9 Updated test to expect the fully converted reverse polish string.
   */
  void testCaseRightBracket() throws InvalidExpression {
    sc.evaluate("1 + 2 - (3 + 1)");
    assertEquals("1 2 3 1 + - + ", sc.revPolExpr.toString(),
        "Evaluate method now correclty makes the reverse polish string.");
  }

  @Test
  /*
   * Test 6 Implemented a while loop which handles operators remaining in the OpStack.
   * The while loop will append to revPolExpr if the popped value does not raise the empty
   * stack exception, nor if it is any bracket.
   */
  void testRemainingOperators() throws InvalidExpression {
    sc.evaluate("1 + (2 - 1)");
    assertEquals("1 2 1 - + ", sc.revPolExpr.toString(),
        "The evaluate method should now fully convert infix to postfix.");
  }
  
  @Test
  /*
   * Test 10 Changed the return value from 0 (done initially to let class compile), to
   * the reverse polish calculation output based on the string made from the StringBuilder.
   */
  void testUMLexampleProblem() throws InvalidExpression {
    assertEquals(63, sc.evaluate("( 5 * ( 6 + 7 ) ) - 2"),
        "The evaluate method should now fully convert infix to postfix.");
  }
}
