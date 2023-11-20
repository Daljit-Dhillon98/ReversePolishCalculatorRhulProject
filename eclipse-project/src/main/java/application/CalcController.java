package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;
  private boolean infix;

  private void handleMultiply() {}

  private void handleTypeChange() {}

  CalcController(CalcModel model, ViewInterface view) {
    this.myModel = model;
    this.myView = view;
    myView.addTypeObserver(opType -> {
      if (opType == OpType.STANDARD) {
        this.infix = true;
      } else if (opType == OpType.REV_POLISH) {
        this.infix = false;
      }
    });
    myView.addCalculateObserver(() -> {
      try {
        String expression = view.getExpression();
        float result = myModel.evaluate(expression, infix);
        myView.setAnswer(String.valueOf(result));
      } catch (InvalidExpression e) {
        myView.setAnswer("Invalid Expression");
      }
    });
  }
}
