// Topic - 019 | The do-while loop
// What - A do-while loop runs its body before checking whether to repeat.
// Why - Use it when an action must happen at least once, such as asking for an input.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T07_DoWhileLoop.java
// Run - java -cp /tmp/learn-java-control-flow T07_DoWhileLoop
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// The body runs once even when the condition is initially false. After each body
// execution, Java evaluates the condition.
// The closing while (condition) needs a semicolon. This differs from the opening line of a
// while loop.
// Update or read the control value inside the body. The example asks again when the user
// enters 1 and stops for another integer.
// Scanner is already taught in Folder 01. This program expects whole-number input. Non-
// numeric input handling is taught later.

import java.util.Scanner; // Import makes the short name Scanner available.

public class T07_DoWhileLoop {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        checkOnce();
        requestTickets();
        countSavingsDays();
    }

    // Example 1
    static void checkOnce() {
        // Simple example: the condition is false, but the body runs once.
        int count = 5;
        do {
            System.out.println("Count: " + count);
            count++;
        } while (count < 3);
    }
    // Output (JDK 25)
    // Count: 5

    // Example 2
    // Sample input
    // 1
    // 0
    static void requestTickets() {
        // Real-life example: let a visitor request another ticket.
        Scanner input = new Scanner(System.in);
        int again; // The body assigns a value before the condition reads it.
        do {
            System.out.println("Ticket requested");
            System.out.println("Enter 1 for another ticket, or 0 to finish:");
            again = input.nextInt();
        } while (again == 1);
        System.out.println("Finished");
        input.close();
    }
    // Output (JDK 25)
    // Ticket requested
    // Enter 1 for another ticket, or 0 to finish:
    // Ticket requested
    // Enter 1 for another ticket, or 0 to finish:
    // Finished

    // Example 3
    static void countSavingsDays() {
        // Test the updated balance after each deposit, including the final one.
        int savings = 0;
        int days = 0;
        do {
            savings += 40;
            days++;
        } while (savings < 100);
        System.out.println("Days to reach the goal = " + days);
        System.out.println("Saved = " + savings);
    }
    // Output (JDK 25)
    // Days to reach the goal = 3
    // Saved = 120
}

/*
Common mistakes
Do not omit the final semicolon.
Do not expect the condition to prevent the first iteration.
Assign the control value before the condition reads it.
*/
