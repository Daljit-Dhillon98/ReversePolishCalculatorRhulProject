package application;

import java.util.function.Consumer;

/**
 * Used by the test suite as a View - it is convenient to have a mock view with public fields.
 */
public class MockView implements ViewInterface {
  public Runnable f = null;
  public Consumer<OpType> c = null;

  @Override
  public void addCalculateObserver(Runnable f) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void addTypeObserver(Consumer<OpType> c) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public String getExpression() {
    // TODO Auto-generated method stub
    return null;
  }

  @Override
  public void setAnswer(String a) {
    // TODO Auto-generated method stub
    
  }
  
  public void startView() {

  }
}
