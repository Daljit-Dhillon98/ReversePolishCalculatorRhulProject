package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestOpStack {
  private OpStack os;

  @BeforeEach
  public void base() {
    os = new OpStack();
  }

  @Test
  /*
   * Test 1
   */
  void testPush() {
    os.push(Symbol.LEFT_BRACKET);
    assertEquals(os.size(), 1, "Push on a stack should result in size 1");
  }

}
