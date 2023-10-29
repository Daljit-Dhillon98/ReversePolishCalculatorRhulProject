package uk.ac.rhul.cs2800;

public class OpStack {
  private final Stack opStack = new Stack();

  public void push(Symbol s) {
    this.opStack.push(new Entry(s));
  }

  public int size() {
    return this.opStack.size();
  }

}
