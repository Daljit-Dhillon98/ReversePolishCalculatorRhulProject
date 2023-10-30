package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

public class NumStack {
  private final Stack numStack = new Stack();

  public void push(float f) {
    this.numStack.push(new Entry(f));
  }

  public int size() {
    return this.numStack.size();
  }

  public float pop() throws EmptyStackException {
    try {
      return this.numStack.pop().getValue();
    } catch (BadType e) {
      // Unreachable exception; signature of push(float) forces this.
      // Needs to return an error float to let class compile.
      return Float.POSITIVE_INFINITY;
    }
  }

  public float top() throws EmptyStackException {
    try {
      return this.numStack.top().getValue();
    } catch (BadType e) {
      // Unreachable exception; signature of push(float) forces this.
      // Needs to return an error float to let class compile.
      return Float.POSITIVE_INFINITY;
    }
  }
}
