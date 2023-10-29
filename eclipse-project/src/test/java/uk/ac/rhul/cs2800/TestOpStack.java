package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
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
  
  @Test
  /*
   * Test 2
   */
  void testPopPushPop() throws EmptyStackException, BadType {
    assertThrows(EmptyStackException.class, () -> os.pop(),
        "Pop cannot be commited to an empty stack");
    os.push(Symbol.LEFT_BRACKET);
    assertEquals(Symbol.LEFT_BRACKET, os.pop(),"Pop on a numStack after a push of a float value 5");
  }
  
  @Test
  /*
   * Test 3 
   */
  void pushSizePopSizePop() throws BadType {
    os.push(Symbol.LEFT_BRACKET);
    assertEquals(os.size(), 1,
        "After pushing 1 item, the size of the stack should be 1");
    assertEquals(os.pop(), Symbol.LEFT_BRACKET,
        "Push then pop should return the most recent value; Symbol.LEFT_BRACKET");
    assertEquals(os.size(), 0,
        "After popping the only pushed item, the size should be 0");
    assertThrows(EmptyStackException.class, () -> os.pop(),
        "Pop on an empty stack should throw an exception");
  }
  
  @Test
  /*
   * Test 4 
   */
  void top() throws BadType {
    os.push(Symbol.LEFT_BRACKET);
    assertEquals(Symbol.LEFT_BRACKET, os.top(),
        "Top of the stack after 1 push should return the single item");
  }
  
  @Test
  /*
   * Test 5
   */
  void topWhenEmpty() throws EmptyStackException, BadType {
    assertThrows(EmptyStackException.class, () -> os.top(),
        "Pop on an empty stack should throw an exception");
  }

}
