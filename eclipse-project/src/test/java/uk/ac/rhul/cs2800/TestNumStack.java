package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestNumStack {
  private NumStack ns;

  @BeforeEach
  public void base() {
    ns = new NumStack();
  }

  @Test
  /*
   * Test 1 Declared a final instance of a stack which will act as the number
   * stack. Push and size methods make use of respective methods from the base
   * stack class.
   */
  void testPush() {
    ns.push((float) 5);
    assertEquals(ns.size(), 1, "Push on a stack should result in size 1");
  }

  @Test
  /*
   * Test 2 Pop method calls the pop method from the base stack class on the final
   * instance of the stack
   * Test 6 Updated the constructor of the test to now throw the 2 exceptions as the
   * constructor for the method in the NumStack class was changed.
   * Test 7
   */
  void testPushPop() throws EmptyStackException {
    ns.push((float) 5);
    assertEquals(5f, ns.pop(), "Pop on a numStack after a push of a float value 5");
  }

  @Test
  /*
   * Test 3 Checks that the pop method correctly throws the EmptyStackException
   * exception when called on an empty stack.
   */
  void testPopWhenEmpty() {
    assertThrows(EmptyStackException.class, () -> ns.pop(),
        "Pop cannot be commited to an empty stack");
  }

  @Test
  /*
   * Test 4 Test added to check how well the methods adapt to different circumstances.
   * No changes made to the programs.
   */
  void pushSizePopSizePop() {
    ns.push((float) 5);
    assertEquals(ns.size(), 1, "After pushing 1 item, the size of the stack should be 1");
    assertEquals(ns.pop(), 5, "Push then pop should return the most recent value; 5");
    assertEquals(ns.size(), 0, "After popping the only pushed item, the size should be 0");
    assertThrows(EmptyStackException.class, () -> ns.pop(),
        "Pop on an empty stack should throw an exception");
  }

  @Test
  /*
   * Test 5 Top method calls the top method from the base stack class on the final
   * instance of the stack.
   */
  void testTop() {
    ns.push((float) 5);
    assertEquals(5, ns.top(), "Top of the stack after 1 push should return the single item");
  }
}
