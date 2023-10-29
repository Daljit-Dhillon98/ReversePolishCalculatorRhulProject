package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

public class StrStack {
  private final Stack strStack = new Stack();

  public void push(String s) {
    this.strStack.push(new Entry(s));
  }

  public int size() {
    return this.strStack.size();
  }

  public String pop() throws EmptyStackException, BadType {
    return this.strStack.pop().getString();
  }

  public String top() throws EmptyStackException, BadType {
    return this.strStack.top().getString();
  }

}
