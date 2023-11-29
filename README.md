# CS2800

Project Name: Calculator

Description----------
This program performs postfix and infix calculations. The GUI and ASCII versions are fully implemented.

To switch to AsciiView:
Give the argument 'a' (case insensitive) to the program when running. 

To switch to GUI version:
Will run the GUI version by default.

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

