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
  /**
   * Test 2
   */
  void testPushPop() {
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
}
