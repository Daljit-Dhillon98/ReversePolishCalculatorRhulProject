package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;
  private boolean isInFix;

  private void handleMultiply() {}

  private void handleTypeChange() {}

  CalcController(CalcModel model, ViewInterface view) {
    this.myModel = model;
    this.myView = view;
    expressionTypeChange();
    calculate();
  }

  /**
   * Uses the methods from CalcView to determine calculation type for the program.
   */
  public void expressionTypeChange() {
    myView.addTypeObserver(opType -> {
      if (opType == OpType.STANDARD) {
        this.isInFix = true;
      } else if (opType == OpType.REV_POLISH) {
        this.isInFix = false;
      }
    });
  }

  /**
   * Uses methods from CalcView to call and receive output from chosen evaluate method.
   */
  public void calculate() {
    myView.addCalculateObserver(() -> {
      try {
        String expression = myView.getExpression();
        System.out.println(expression);
        float result = myModel.evaluate(expression, isInFix);
        myView.setAnswer(String.valueOf(result));
      } catch (InvalidExpression e) {
        e.printStackTrace();
        myView.setAnswer("Invalid Expression");
      }
    });
  }
}
