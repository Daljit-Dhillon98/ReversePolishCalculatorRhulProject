package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.*;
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
   * Test 1 set the StrStack to be used that will hold the expr in reverse; needed for Djikstra's
   * shunting algorithm. Added a Scanner and while loop which will push the items to the stack in
   * reverse.
   * 
   * Test 3 adjusted test for updates StandardCalc class; can no longer do pops on the revStandard
   * stack for tests as setting the token value will make the evaluate method leave it at a size of
   * 0. Done to avoid EmptyStackException.
   * 
   * Test 10 updated to fit StandardCalc format.
   */
  void testReverseExpr() throws InvalidExpression {
    sc.evaluate("1 + 2 + 3");
    assertEquals("1", sc.token, "Only value left should be 1.");
  }

  @Test
  /*
   * Test 2 set a protected variable token which will hold the current digit/operator to be looked
   * at during the evaluate method. Made a while loop that only runs when the StrStack has at least
   * a size of 1, and then pops the stacks value to token. Test 11 updated to fit StandardCalc
   * format.
   */
  void testTokenValue() throws InvalidExpression {
    sc.evaluate("5 + 4 + 2");
    assertEquals("5", sc.token, "Only value left should be 5.");
  }

  @Test
  /*
   * Test 4 implemented a StringBuilder that currently appends digits to the String if the current
   * token is a digit and should be expected to be a number.
   * 
   * Test 7 updated to expect equals to fully reverse String as the number flag is correctly reset.
   * Test 12 updated to fit StandardCalc format.
   */
  void testStringBuilder() throws InvalidExpression {
    sc.evaluate("6 + 1 + 9");
    assertEquals("9 1 6 + + ", sc.revPolExpr.toString(),
        "The argument String should return (9 1 6 + + )");
  }

  @Test
  /*
   * Test 5 added a protected variable that stores the symbol found through evaluate. The symbol is
   * determined by a for loop comparing the string values of each symbol possibility with the
   * current token.
   * 
   * Test 7 had to change the comparison value in the test to values.pop as check was no longer
   * being used as a protected variable.
   * 
   * Test 13 updated to test result of expression, rather than just the OpStack containing the *
   * symbol.
   */
  void testSymbolCheck() throws InvalidExpression {
    assertEquals(6, sc.evaluate("6 * 1"),
        "The symbol given to evaluate should result in 6 * 1 which is 6");
  }

  @Test
  /*
   * Test 6 Added a switch block and implemented a default case to store the current symbol into the
   * OpStack.
   * 
   * Test 14 updated to show result of calculation.
   */
  void testDefaultCase() throws InvalidExpression {

    assertEquals(372, sc.evaluate("62 * (3 * 2)"), ("Argument String should result in 372"));
  }

  @Test
  /*
   * Test 8 Added a case for when Left brackets are found which will start a sequence to append all
   * operators in the OpStack before a left bracket is found.
   * 
   * Test 15 updated to now include operators outside of brackets.
   */
  void testCaseLeftBracket() throws InvalidExpression {
    sc.evaluate("62 * (3 * 2)");
    assertEquals("2 3 * 62 * ", sc.revPolExpr.toString(),
        ("Append all numbers in a given string, along with all operators correctly."));
  }

  @Test
  /*
   * Test 9 Added a while loop which adds the remaining operators in the OpStack to the
   * StringBuilder string. Throws the InvalidExpression if any brackets are remaining in the OpStack
   * as this is caused by an improper expression given.
   */
  void testRemainingOperators() throws InvalidExpression {
    assertEquals(400, sc.evaluate("100 * (2 * 2)"), ("Should result in correct calculation"));
  }

  @Test
  /*
   * Test 16 implemented another StrStack which holds the values of expr in the correct
   * order. Needed to hold the values in the correct order otherwise complex standard
   * infix expressions were handled incorrectly.
   */
  void testUmlExample() throws InvalidExpression {
    sc.evaluate("( 5 * ( 6 + 7 ) ) - 2 ");
    System.out.println(sc.revPolExpr);
    assertEquals(63, sc.evaluate("( 5 * ( 6 + 7 ) ) - 2 "),
        "Should result in 63, as per the example given.");
  }
}
