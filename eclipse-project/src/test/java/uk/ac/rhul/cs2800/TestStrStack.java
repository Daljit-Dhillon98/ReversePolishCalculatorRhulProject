package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStrStack {

  private StrStack ss;

  @BeforeEach
  public void base() {
    ss = new StrStack();
  }

  @Test
  /*
   * Test 1
   */
  void testPush() {
    ss.push("Hello");
    assertEquals(ss.size(), 1, "Push on a stack should result in size 1");
  }

}
