package uk.ac.rhul.cs2800;

import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * A class to create a stack data structure following the last in first out
 * principle.
 * 
 * <p>The stack makes use of Entry objects as the data that it holds.
 * The stack allows for size, push, pop and top methods to be performed.
 * 
 * <p>The stack itself is made by using an ArrayList.
 *
 * @author Daljit Singh Dhillon
 */
public class Stack {

  int size = 0;
  ArrayList<Entry> entries = new ArrayList<>(); 
  // Dynamic data structure needed as the size of the array is not predetermined.

  /**
   * Displays the current size of the stack.
   *
   * @return returns the size variable of the class
   */
  public int size() {
    return size;
  }

  /**
   * Adds an element to the top of the stack.
   *
   * @param en the element to be pushed onto the stack
   */
  public void push(Entry en) {
    entries.add(en); // Uses the add method from the ArrayList 
    size += 1;
  }

  /**
   * Removes and returns the top element of the stack.
   *
   * @return returns the top element of the stack whilst removing it
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public Entry pop() {
    if (size == 0) {
      throw new EmptyStackException();
    }
    size -= 1;
    return entries.remove(size);
  }

  /**
   * Returns the top element of the stack.
   *
   * @return returns the top element of the stack
   * @throws EmptyStackException the exception thrown if the method is used on an empty stack
   */
  public Entry top() {
    if (size == 0) {
      throw new EmptyStackException();
    }
    return entries.get(size - 1);
  }

}
