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
   * Test 1 set the StrStack to be used that will hold the expr in reverse; needed for
   * Djikstra's shunting algorithm. Added a Scanner and while loop which will push the
   * items to the stack in reverse.
   */
  void testReverseExpr() throws InvalidExpression {
    sc.evaluate("1 2 3");
    assertEquals("3", sc.revStandard.pop().toString(), "Head item should be 3.");
    assertEquals("2", sc.revStandard.pop().toString(), "Head item should be 3.");
    assertEquals("1", sc.revStandard.pop().toString(), "Head item should be 3.");
  }

}
