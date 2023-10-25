package uk.ac.rhul.cs2800;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestStack {

  private Stack st;
  private Entry en;

  @BeforeEach
  public void base() {
    st = new Stack();
  }

  @Test
  /*
   * Test 1 Faked a size of 0 as an empty stack contains nothing.
   */
  void testSize() {
    assertEquals(st.size(), 0, "Newly created stack's size should be zero");
  }

  @Test
  /*
   * Test 2 Faked the size method to return 1 as a stack with 1 item added has a size of 1. The push
   * method adds 1 to the class private variable size. 
   * Test 6 Changed the test to adjust to the push method making use of the Entry class 
   * and the arrayList.
   */
  void testPush() {
    en = new Entry(5);
    st.push(en);
    assertEquals(st.size(), 1, "Push on a stack should result in size 1");
  }

  @Test
  /*
   * Test 3 Faked pop to return 0 when called, and made it throw an error if called when the stack
   * size is 0.
   */
  void testPopWhenEmpty() {
    assertThrows(EmptyStackException.class, () -> st.pop(),
        "Pop cannot be commited to an empty stack");
  }

  @Test
  /*
   * Test 4 Faked pop to return 3 when called to make it seem as if it adapts to given parameters.
   * The pop method now decreases the size of pop if the empty error is not thrown. The size method
   * now returns the variable size. 
   * Test 7 Changed the test to adjust to the push method making use of the Entry class and the 
   * arrayList. The value of the pop method is now obtained by calling the getValue method on it.
   */
  void pushSizePopSizePop() throws BadType {
    en = new Entry(5);
    st.push(en);
    assertEquals(st.size(), 1,
        "After pushing 1 item, the size of the stack should be 1");
    assertEquals(st.pop().getValue(), 5,
        "Push then pop should return the most recent value; 5");
    assertEquals(st.size(), 0,
        "After popping the only pushed item, the size should be 0");
    assertThrows(EmptyStackException.class, () -> st.pop(),
        "Pop on an empty stack should throw an exception");
  }

  @Test
  /*
   * Test 5 The Stack class now uses an array of size 10 to hold values. The push method now appends
   * the argument given at the array[size] memory address. The pop method now returns the value held
   * at the array[size-1] memory address. Changed the test to adjust to the push method making use
   * of the Entry class and the arrayList. The value of the pop method is now obtained by calling
   * the getValue method on it.
   */
  void pushMultipleNumbers() throws BadType {
    en = new Entry(5);
    st.push(en);
    en = new Entry(10);
    st.push(en);
    assertEquals(st.size(), 2, "Double push should result in a stack of size 2");
    assertEquals(st.pop().getValue(), 10,
        "Popping after two pushes should return second item pushed");
    assertEquals(st.pop().getValue(), 5, "Second pop should return first item pushed");
    assertEquals(st.size(), 0, "Double push into double pop should lead to an empty stack");
    assertThrows(EmptyStackException.class, () -> st.pop(),
        "Push, pop, pop should throw an exception");
  }

  @Test
  /*
   * Test 8 Push method now makes use of the arrayList method add to append the given Entry objects
   * to the arrayList in the stack class. The pop method now makes use of the arrayList method
   * remove to delete the data held at the end of the arrayList. The values of the pop method are
   * retrieved by using the getters defined in the Entry class.
   */
  void pushMultipleTypes() throws BadType {
    en = new Entry(5);
    st.push(en);
    en = new Entry("Hello");
    st.push(en);
    assertEquals(st.pop().getString(), "Hello",
        "Popping after two pushes should return second item pushed");
    assertEquals(st.pop().getValue(), 5, "Second pop should return first item pushed");
  }

  @Test
  /*
   * Test 9 No changes were required; done to see if my Entry arrayList could handle large
   * quantities of data.
   */
  void testCapacity() {
    // Pushes only 1000 times to not waste too many resources on this specific test
    for (int i = 0; i < 1000; i++) {
      en = new Entry(i + 1);
      st.push(en);
      assertEquals(st.size(), i + 1,
          "Pushing to the stack should make it's size equal to the value of i + 1");
    }
  }

  @Test
  /*
   * Test 10 Faked the top method to send back the hello message.
   */
  void topBruteForce() throws BadType {
    en = new Entry("Hello");
    st.push(en);
    assertEquals("Hello", st.top().getString(),
        "Top of the stack after 1 push should return the single item");
  }

  @Test
  /*
   * Test 11 Implemented an exception to throw an error whenever the top method is called when the
   * size of the stack is 0.
   */
  void topWhenEmpty() {
    assertThrows(EmptyStackException.class, () -> st.top(),
        "Top cannot be commited to an empty stack");
  }

  @Test
  /*
   * Test 12 The top method now correctly retrieves the item at the end of the arrayList.
   */
  void topThoroughly() throws BadType {
    en = new Entry("Mysterio");
    st.push(en);
    assertEquals(st.top().getString(), "Mysterio", "The top of the string should be 'Mysterio'");
    en = new Entry(619);
    st.push(en);
    assertEquals(st.top().getValue(), 619, "The top of the stack should now equal 619");
  }

  @Test
  /*
   * Test 13 No changes required; wanted to test if the top method responded correctly to being
   * called after push and pop sequentially.
   */
  void pushTopPopTop() throws BadType {
    en = new Entry("Hello");
    st.push(en);
    assertEquals("Hello", st.top().getString(),
        "Top of the stack after 1 push should return the single item");
    assertEquals(st.pop().getString(), "Hello",
        "Pushing then immediately popping should return the most recent value; 'Hello'");
    assertThrows(EmptyStackException.class, () -> st.top(),
        "Stack should be empty after comming push, top, then pop thus throwing an exception");
  }

}
