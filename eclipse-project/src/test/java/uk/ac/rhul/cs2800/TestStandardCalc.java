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
   */
  void testCorrectOrderofStack() throws InvalidExpression {
    sc.evaluate("1 +2");
    assertEquals("1", sc.correctOrder.pop(), "Head should be 1.");
    assertEquals(" ", sc.correctOrder.pop(), "Head should be whitespace.");
    assertEquals("+", sc.correctOrder.pop(), "Head should be +.");
    assertEquals("2", sc.correctOrder.pop(), "Head should be 2.");
  }
}
