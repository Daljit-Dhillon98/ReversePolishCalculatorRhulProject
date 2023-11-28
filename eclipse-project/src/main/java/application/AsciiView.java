package application;

import java.util.Scanner;
import java.util.function.Consumer;

/**
 * Skeleton code for a terminal based calculator that reads an expression from the user and
 * evaluates it and prints out the answer.
 */
public class AsciiView implements ViewInterface {
  // The current question that the calculator must solve: entered like ?3*(5+4)
  private String question;
  private String state = "";

  // This method will be injected so we can ask the controller to calculate
  Runnable doCalculation = null;

  // This method changes how the calculator will evaluate the question
  Consumer<OpType> setCalculatorType = null;


  private void menu() {
    Scanner s = new Scanner(System.in);
    boolean finished = false;
    help();

    while (!finished && s.hasNext()) {
      String t = s.next();
      s.nextLine();
      switch (t.toUpperCase().charAt(0)) {
        case 'C':
          this.doCalculation.run();
          System.out.println("Calculation complete");
          break;
        case '?':
          System.out.println("Please enter your expression");
          question = s.nextLine();// Set current question.
          System.out.println("Expression set!");
          break;
        case 'S':
          System.out.println("Set to Standard calculations");
          updateState("Standard"); // Set state for comparison.
          break;
        case 'R':
          System.out.println("Set to Reverse polish");
          updateState("Reverse"); // Set state for comparison.
          break;
        case 'Q':
          System.out.println("Bye");
          finished = true;
          break;
        default:
          help();
      }
    }
    s.close();
  }

  private void help() {
    System.out.println("Use one of the following:");
    System.out.println("  ?Expression - to set expression");
    System.out.println("  C - to calculate");
    System.out.println("  S - change to a standard calculator");
    System.out.println("  R - change to a reverse polish calculator");
    System.out.println("  Q - to exit");
  }

  @Override
  public String getExpression() {
    return question;
  }

  @Override
  public void setAnswer(String answer) {
    System.out.println(answer);
  }

  @Override
  public void addCalculateObserver(Runnable f) {
    // Makes the doCalculation variable an injected function; as set right now, it functions
    // as a portable version of the calculate method from CalcController.
    this.doCalculation = f;
  }

  @Override
  public void addTypeObserver(Consumer<OpType> c) {
    if (state.equals("") || state.equals("Standard")) {
      c.accept(OpType.STANDARD);
      System.out.println("OpType set to standard");
    } else {
      c.accept(OpType.REV_POLISH);
      System.out.println("OpType set to rev");
    }
    System.out.println("Type observer ascii");
  }

  public void updateState(String newState) {
    this.state = newState;
    // Notify observers about the OpType change
    addTypeObserver(c -> {
    }); // Trigger the observer logic again
  }

  @Override
  public void startView() {
    menu();
  }

}
