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
      // Needed to return a float value to let the class compile.
      // Thus the positive infinity value of float was chosen as a suitable
      // error value.
      return Float.POSITIVE_INFINITY;
    }
  }

  public float top() throws EmptyStackException, BadType {
    return this.numStack.top().getValue();
  }
}
