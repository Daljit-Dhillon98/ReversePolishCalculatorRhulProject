package uk.ac.rhul.cs2800;

import java.util.EmptyStackException;

public class OpStack {
  private final Stack opStack = new Stack();

  public void push(Symbol s) {
    this.opStack.push(new Entry(s));
  }

  public int size() {
    return this.opStack.size();
  }

  public Symbol pop() throws EmptyStackException, BadType {
    return this.opStack.pop().getSymbol();
  }

  public Symbol top() throws EmptyStackException, BadType {
    return this.opStack.top().getSymbol();
  }

}
