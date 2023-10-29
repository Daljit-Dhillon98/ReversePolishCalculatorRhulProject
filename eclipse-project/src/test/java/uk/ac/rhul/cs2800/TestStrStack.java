package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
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

  @Test
  /*
   * Test 2
   */
  void testPopPushPop() throws EmptyStackException, BadType {
    assertThrows(EmptyStackException.class, () -> ss.pop(),
        "Pop cannot be commited to an empty stack");
    ss.push("Message");
    assertEquals("Message", ss.pop(),
        "Pop on a strStack after a push of 'Hello' should result in 'Hello'");
  }

}
