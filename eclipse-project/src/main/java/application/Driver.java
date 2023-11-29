package application;

/**
 * A driver class that sets up the MVC framework and begins the application.
 */
public class Driver {

  /**
   * The entry point for the calculator.
   * 
   * @param args the command line argument used to determine what view the user wants.
   *        Will load the GUI version by default and will only launch the Ascii version
   *        if the user gives the argument 'a' - case insensitive.
   */
  public static void main(String[] args) {
    ViewInterface view = new AsciiView();

    CalcModel model = new CalcModel();

    // Check if the first argument is 'a' (case insensitive)
    if (args.length > 0 && args[0].equalsIgnoreCase("a")) {
      System.out.println("AsciiView chosen");
      view = new AsciiView();
    } else {
      System.out.println("GUI view chosen");
      view = CalcView.getInstance();
    }

    new CalcController(model, view);
    view.startView();
  }
}
