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
   */
  void testReverseExpr() throws InvalidExpression {
    sc.evaluate("1 2 3");
    assertEquals("1", sc.token, "Only value left should be 1.");
  }

  @Test
  /*
   * Test 2 set a protected variable token which will hold the current digit/operator to be looked
   * at during the evaluate method. Made a while loop that only runs when the StrStack has at least
   * a size of 1, and then pops the stacks value to token.
   */
  void testTokenValue() throws InvalidExpression {
    sc.evaluate("5 4 2");
    assertEquals("5", sc.token, "Only value left should be 5.");
  }

  @Test
  /*
   * Test 4 implemented a StringBuilder that currently appends digits to the String if the current
   * token is a digit and should be expected to be a number.
   * 
   * Test 7 updated to expect equals to fully reverse String as the number flag is correctly reset.
   */
  void testStringBuilder() throws InvalidExpression {
    sc.evaluate("6 1 9");
    assertEquals("9 1 6 ", sc.revPolExpr.toString(),
        "The StringBuilder should return the head of the list.");
  }

  @Test
  /*
   * Test 5 added a protected variable that stores the symbol found through evaluate. The symbol is
   * determined by a for loop comparing the string values of each symbol possibility with the
   * current token.
   * 
   * Test 7 had to change the comparison value in the test to values.pop as check was no longer
   * being used as a protected variable.
   */
  void testSymbolCheck() throws InvalidExpression {
    sc.evaluate("6 * 1");
    assertEquals(Symbol.TIME, sc.values.pop(),
        "The symbol given to evaluate should return as Symbol.TIME");
  }

  @Test
  /*
   * Test 6 Added a switch block and implemented a default case to store the current symbol into the
   * OpStack.
   */
  void testDefaultCase() throws InvalidExpression {
    sc.evaluate("62 * (3 * 2)");
    assertEquals("*", sc.values.pop().toString(), ("Should append operators to OpStack."));
  }

  @Test
  /*
   * Test 8 Added a case for when Left brackets are found which will start a sequence to append all
   * operators in the OpStack before a left bracket is found.
   */
  void testCaseLeftBracket() throws InvalidExpression {
    sc.evaluate("62 * (3 * 2)");
    assertEquals("2 3 * 62 ", sc.revPolExpr.toString(),
        ("Append all numbers in a given string, along with any operators within any brackets."));
  }

}
