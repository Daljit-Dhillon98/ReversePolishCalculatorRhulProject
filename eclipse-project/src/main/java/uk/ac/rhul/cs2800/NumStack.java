package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

public class NumStack{
  private final Stack numStack = new Stack();

  public void push(float f) {
    this.numStack.push(new Entry(f));
  }

  public int size() {
    return this.numStack.size();
  }

  public float pop() throws EmptyStackException{
    try {
      return this.numStack.pop().getValue();
    } catch (BadType e) {
      e.printStackTrace();
      return Float.POSITIVE_INFINITY;
    }
  }
}
