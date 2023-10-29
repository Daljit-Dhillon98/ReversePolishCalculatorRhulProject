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
   * Test 1
   */
  void testPush() {
    ns.push((float)5);
    assertEquals(ns.size(), 1, "Push on a stack should result in size 1");
  }
  
  @Test
  /*
   * Test 2
   * Test 6 Updated the constructor of the test to now throw the 2 
   * exceptions as the constructor for the method in the NumStack class 
   * was changed.
   */
  void testPushPop() throws EmptyStackException, BadType {
    ns.push((float)5);
    assertEquals(5f, ns.pop(),"Pop on a numStack after a push of a float value 5");
  }
  
  @Test
  /*
   * Test 3 
   */
  void testPopWhenEmpty() {
    assertThrows(EmptyStackException.class, () -> ns.pop(),
        "Pop cannot be commited to an empty stack");
  }
  
  @Test
  /*
   * Test 4 
   */
  void pushSizePopSizePop() throws BadType {
    ns.push((float)5);
    assertEquals(ns.size(), 1,
        "After pushing 1 item, the size of the stack should be 1");
    assertEquals(ns.pop(), 5,
        "Push then pop should return the most recent value; 5");
    assertEquals(ns.size(), 0,
        "After popping the only pushed item, the size should be 0");
    assertThrows(EmptyStackException.class, () -> ns.pop(),
        "Pop on an empty stack should throw an exception");
  }
  
  @Test
  /*
   * Test 5 
   */
  void topBruteForce() throws BadType {
    ns.push((float)5);
    assertEquals(5, ns.top(),
        "Top of the stack after 1 push should return the single item");
  }
}
