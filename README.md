# CS2800

Project Name: Calculator

Description----------
This program performs postfix and infix calculations. The GUI version is fully functional, while AsciiView is in development (currently supports only infix expressions).

To switch to AsciiView:
Remove the following lines in the Driver class:

if (System.console() == null) {
    System.out.println("hello");
    view = CalcView.getInstance();
}

Installation----------
Prerequisites:

Java Development Kit (JDK) 11 or higher
Maven

Steps to Install and Build the Project:

Clone the Repository:
git clone https://gitlab.cim.rhul.ac.uk/zeac037/CS2800.git

Navigate to the Project Directory:
cd CS2800

Build the Project:
mvn clean install

Running the Application
Run using Maven (GUI version):
mvn javafx:run

Run the JAR file (GUI version):
java -jar target/Calculator-0.0.1-SNAPSHOT-jar-with-dependencies.jar

Testing and Coverage----------

Testing with JUnit:
mvn test

View Test Coverage:
After running tests, view coverage at:
target/site/jacoco/index.html

