package uk.ac.rhul.cs2800;

public class StrStack {
  private final Stack strStack = new Stack();

  public void push(String s) {
    this.strStack.push(new Entry(s));
  }

  public int size() {
    return this.strStack.size();
  }

}
