// Topic - 013 | The if statement
// What - An if statement runs its body only when a condition is true.
// Why - Use it when an action is needed only in a particular situation.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T01_IfStatement.java
// Run - java -cp /tmp/learn-java-control-flow T01_IfStatement
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// Read Folder 01 first. These lessons use its variables, operators, text, output, and
// Scanner input.
// Put a boolean condition in parentheses after if. Put the statements to run inside
// braces. If the condition is false, Java skips that body and continues after it.
// An if without else has no alternative branch. Use braces even for one statement. Indent
// the body so the structure is clear.

public class T01_IfStatement {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        checkSign();
        checkBook();
        applyDiscount();
    }

    // Example 1
    static void checkSign() {
        // Simple example: a true condition runs the body.
        int number = 5;
        if (number > 0) {
            System.out.println("Positive number");
        }
    }
    // Output (JDK 25)
    // Positive number

    // Example 2
    static void checkBook() {
        // Real-life example: issue a reminder only for an overdue book.
        int daysLate = 0;
        if (daysLate > 0) {
            System.out.println("Please return the book.");
        }
        System.out.println("Book check complete."); // Runs after the if either way.
    }
    // Output (JDK 25)
    // Book check complete.

    // Example 3
    static void applyDiscount() {
        // One true condition controls both statements inside the braces.
        int bill = 500;
        if (bill >= 500) {
            bill -= 50;
            System.out.println("Discount applied");
        }
        System.out.println("Amount due = " + bill);
    }
    // Output (JDK 25)
    // Discount applied
    // Amount due = 450
}

/*
Common mistakes
Do not put a semicolon immediately after if (...). It ends the intended body early.
Use a boolean condition, not an integer.
Use == for comparison and = for assignment.
*/
