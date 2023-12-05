package application;

import java.util.function.Consumer;

/**
 * Used by the test suite as a View - it is convenient to have a mock view with public fields.
 */
public class MockView implements ViewInterface {
  public Runnable functionToBeSeen = null;
  public Consumer<OpType> typeToBeSeen = null;
  public String expression = null;

  @Override
  public void addCalculateObserver(Runnable f) {
    functionToBeSeen = f;
  }

  @Override
  public void addTypeObserver(Consumer<OpType> c) {
    typeToBeSeen = c;
  }

  @Override
  public String getExpression() {
    return expression;
  }

  @Override
  public void setAnswer(String answer) {
    System.out.println(answer);
  }
  
  public void startView() {

  }
}
