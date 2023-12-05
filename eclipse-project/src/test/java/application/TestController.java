package application;

import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestController {
  private CalcController testController = null;
  private MockView view = null;
  private CalcModel model = null;
  private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
  private final PrintStream originalOut = System.out;

  @BeforeEach
  public void setup() {
    this.model = new CalcModel();
    System.setOut(new PrintStream(outContent));
  }

  @AfterEach
  public void restoreStream() {
    System.setOut(originalOut);
  }

  @Test
  /*
   * Test 1 Implemented the MockView class that currently implements the base methods from the
   * ViewInterface class.
   */
  void testConstructor() {
    this.view = new MockView();
    this.testController = new CalcController(model, view);
    assertNotNull(testController, "Default Controller construction test");
  }

  @Test
  /*
   * Test 2 Implemented 3 global variables that will keep the values of the evaluate function,
   * current OpType, and expression given by the user. Methods now update relevant variables, with
   * the setAnswer printing the argument given to the user.
   */
  void testRevSimple() {
    this.view = new MockView();
    this.testController = new CalcController(model, view);
    this.view.typeToBeSeen.accept(OpType.REV_POLISH);
    this.view.expression = ("5 7 -1 + +");
    this.view.functionToBeSeen.run();
    String output = outContent.toString().trim();
    assertEquals("11.0", output,
        "Check if controller produces correct postfix output when specified to and given appropriate string.");
  }

  @Test
  /*
   * Test 3 No changes required; done to test what happens when the controller deals with isInFix
   * being false.
   */
  void testStandSimple() {
    this.view = new MockView();
    this.testController = new CalcController(model, view);
    this.view.typeToBeSeen.accept(OpType.STANDARD);
    this.view.expression = ("60 + (88 - 8)");
    this.view.functionToBeSeen.run();
    String output = outContent.toString().trim();
    assertEquals("140.0", output,
        "Check if controller produces correct infix output when specified to and given appropriate string.");
  }

  @Test
  /*
   * Test 4 No changes required; done to test what happens when an invalid expression is set for the
   * view and then used for the calculation.
   */
  void testInvalidExpression() {
    this.view = new MockView();
    this.testController = new CalcController(model, view);
    this.view.typeToBeSeen.accept(OpType.STANDARD);
    this.view.expression = ("Hello");
    this.view.functionToBeSeen.run();
    String output = outContent.toString().trim();
    assertEquals("Invalid Expression, please correct: Hello", output,
        "Setting the expression as Hello should cause an error message to be printed to the console.");
  }

  @Test
  /*
   * Test 5 No changes required; done to test what happens when the OpType is switched back and
   * forth. Checks if the calculation still happens correctly.
   */
  void testRevComplex() {
    this.view = new MockView();
    this.testController = new CalcController(model, view);
    this.view.typeToBeSeen.accept(OpType.STANDARD);
    this.view.expression = ("5 6 7 + * 2 -");
    this.view.typeToBeSeen.accept(OpType.REV_POLISH);
    this.view.functionToBeSeen.run();
    String output = outContent.toString().trim();
    assertEquals("63.0", output,
        "Check if controller produces correct postfix output when initially set for infix calculations and then switching to postfix.");
  }
}
