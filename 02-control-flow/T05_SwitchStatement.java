// Topic - 017 | The switch statement
// What - A switch selects a starting case by comparing one value with constant case
// labels.
// Why - Use it for named choices represented by fixed values such as menu numbers.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T05_SwitchStatement.java
// Run - java -cp /tmp/learn-java-control-flow T05_SwitchStatement
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// The switch expression is evaluated once. Execution starts at the matching case. If no
// case matches, default runs when it is present.
// case labels must be distinct constant values compatible with the expression. These
// examples use int. String works too. Without preview features, double and boolean
// cannot be used as the switch expression.
// break exits the switch. Without it, execution continues into the following case
// statements, even when their labels do not match. This is fall-through.
// Several empty case labels can intentionally share one body. default is optional. Put it
// last for clarity.
// A comment explaining intentional fall-through helps readers recognize that the missing
// break is deliberate.

public class T05_SwitchStatement {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        showChoice();
        showBenefits();
        assignDesk();
    }

    // Example 1
    static void showChoice() {
        // Simple example: choose a message from a fixed number.
        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            default:
                System.out.println("Unknown number");
        }
    }
    // Output (JDK 25)
    // Two

    // Example 2
    static void showBenefits() {
        // Real-life example: premium membership includes the basic benefit.
        int membership = 2;
        switch (membership) {
            case 2:
                System.out.println("Workshop access");
                // Intentional fall-through: premium also gets library access.
            case 1:
                System.out.println("Library access");
                break;
            default:
                System.out.println("No membership");
        }
    }
    // Output (JDK 25)
    // Workshop access
    // Library access

    // Example 3
    static void assignDesk() {
        // Two codes share one service desk. An unknown code goes to reception.
        int service = 9;
        switch (service) {
            case 1:
            case 2:
                System.out.println("Student desk");
                break;
            default:
                System.out.println("Reception");
        }
    }
    // Output (JDK 25)
    // Reception
}

/*
Common mistakes
A missing break may run unwanted case bodies.
Do not repeat a case label.
A case label is a fixed value, not a comparison such as choice > 1.
*/
