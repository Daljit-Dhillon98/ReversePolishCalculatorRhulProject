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
  
  @Test
  /*
   * Test 3 
   */
  void pushSizePopSizePop() throws BadType {
    ss.push("Jatt");
    assertEquals(ss.size(), 1,
        "After pushing 1 item, the size of the stack should be 1");
    assertEquals(ss.pop(), "Jatt",
        "Push then pop should return the most recent value; Jatt");
    assertEquals(ss.size(), 0,
        "After popping the only pushed item, the size should be 0");
    assertThrows(EmptyStackException.class, () -> ss.pop(),
        "Pop on an empty stack should throw an exception");
  }
  
  @Test
  /*
   * Test 4 
   */
  void top() throws BadType {
    ss.push("da Muqabla");
    assertEquals("da Muqabla", ss.top(),
        "Top of the stack after 1 push should return the single item");
  }
  
  @Test
  /*
   * Test 5
   */
  void topWhenEmpty() throws EmptyStackException, BadType {
    assertThrows(EmptyStackException.class, () -> ss.top(),
        "Pop on an empty stack should throw an exception");
  }

}
