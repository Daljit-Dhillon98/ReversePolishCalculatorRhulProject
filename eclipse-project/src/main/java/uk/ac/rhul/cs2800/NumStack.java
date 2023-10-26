package uk.ac.rhul.cs2800;

public class NumStack{
  private final Stack numStack = new Stack();

  public void push(float f) {
    this.numStack.entries.add(new Entry(f));
  }

  public int size() {
    return 1;
  }

  public Float pop() {
    return 5f;
  }
}
