// Topic - 015 | The else-if ladder
// What - An else-if ladder selects the first true condition from several choices.
// Why - Use it to assign a value to one of several categories.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T03_ElseIfLadder.java
// Run - java -cp /tmp/learn-java-control-flow T03_ElseIfLadder
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// Conditions are checked from top to bottom. After one is true, its body runs and the
// remaining branches are skipped.
// An optional final else handles the case where every earlier condition was false.
// When checking lower limits such as mark >= 80, test the highest limit first. Otherwise a
// broad earlier condition may hide a later one.
// The practice mark bands below are example labels, not the university grading scale. The
// example assumes a mark from 0 to 100.

public class T03_ElseIfLadder {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        classifyNumber();
        giveFeedback();
        checkStock();
    }

    // Example 1
    static void classifyNumber() {
        // Simple example: classify a number.
        int number = 0;
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
    // Output (JDK 25)
    // Zero

    // Example 2
    static void giveFeedback() {
        // Real-life example: select a practice feedback band.
        int mark = 75;
        if (mark >= 80) {
            System.out.println("Strong result");
        } else if (mark >= 50) {
            System.out.println("Satisfactory result");
        } else {
            System.out.println("More practice needed");
        }
    }
    // Output (JDK 25)
    // Satisfactory result

    // Example 3
    static void checkStock() {
        // No final else is needed. Only low stock needs a warning.
        int stock = 8;
        if (stock == 0) {
            System.out.println("Sold out");
        } else if (stock < 5) {
            System.out.println("Restock soon");
        }
        System.out.println("Stock check complete");
    }
    // Output (JDK 25)
    // Stock check complete
}

/*
Common mistakes
Separate if statements can run multiple bodies. A ladder chooses at most one.
Check restrictive limits before broader limits.
Do not add a condition after the final else.
*/
