package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.Before;
import org.junit.jupiter.api.Test;

class TestController {
  private CalcController testController = null;
  private ViewInterface view = null;
  private CalcModel model = null;

  @Before
  public void setup() {
    this.model = new CalcModel();
  }
  
  @Test
  void testConstructor() {
    this.view = new AsciiView();
    this.testController = new CalcController(model, view);
    assertNotNull(testController, "Default Controller construction test");
  }

}
