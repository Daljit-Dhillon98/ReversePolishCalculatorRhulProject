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
   * Test 1 Implemented a scanner which makes use of delimiters to handle expressions where
   * symbols are right next to numbers. Made a StrStack which holds each 'next' of the 
   * Scanner.
   */
  void testPushExprToStack() throws InvalidExpression {
    sc.evaluate("1 +2");
    assertEquals("2", sc.revStandard.pop(), "Head should be 2.");
    assertEquals("+", sc.revStandard.pop(), "Head should be +.");
    assertEquals(" ", sc.revStandard.pop(), "Head should be whitespace.");
    assertEquals("1", sc.revStandard.pop(), "Head should be 1.");
  }

}
