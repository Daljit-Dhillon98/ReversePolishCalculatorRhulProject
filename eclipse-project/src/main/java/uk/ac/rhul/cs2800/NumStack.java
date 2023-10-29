package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

public class NumStack{
  private final Stack numStack = new Stack();

  public void push(float f) {
    this.numStack.entries.add(new Entry(f));
    this.numStack.size ++;
  }

  public int size() {
    return this.numStack.size;
  }

  public float pop() {
    if (this.numStack.size == 0) {
      throw new EmptyStackException();
    }
    this.numStack.size -= 1;
    try {
      return this.numStack.entries.remove(this.numStack.size).getValue();
    } catch (BadType e) {
      e.printStackTrace();
    }
    // Base return case; brute forced to let method compile.
    return 0;
  }
}
