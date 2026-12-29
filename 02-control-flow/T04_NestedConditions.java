// Topic - 016 | Nested conditional statements
// What - A nested condition places one if statement inside another branch.
// Why - Use it when a second decision only matters after a first decision succeeds.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T04_NestedConditions.java
// Run - java -cp /tmp/learn-java-control-flow T04_NestedConditions
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// The outer condition is checked first. An inner if runs only if Java reaches the branch
// that contains it.
// Each pair of braces belongs to one body. Indent inner statements one extra level.
// An else matches the closest unmatched if in the same structure. Braces make that
// relationship visible.

public class T04_NestedConditions {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        checkSingleDigit();
        checkBooking();
        checkDelivery();
    }

    // Example 1
    static void checkSingleDigit() {
        // Simple example: check the upper limit only after the lower limit.
        int number = 7;
        if (number > 0) {
            if (number < 10) {
                System.out.println("Positive single-digit number");
            }
        }
    }
    // Output (JDK 25)
    // Positive single-digit number

    // Example 2
    static void checkBooking() {
        // Real-life example: check a lab booking before checking an ID.
        boolean hasBooking = true;
        boolean hasId = false;
        if (hasBooking) {
            if (hasId) {
                System.out.println("Enter the lab");
            } else {
                System.out.println("Show your ID"); // Inner else handles a missing ID.
            }
        } else {
            System.out.println("Book a lab session first"); // Outer else handles no booking.
        }
    }
    // Output (JDK 25)
    // Show your ID

    // Example 3
    static void checkDelivery() {
        // The outer else runs here. Java skips the inner distance check.
        boolean shopOpen = false;
        int distance = 2;
        if (shopOpen) {
            if (distance <= 5) {
                System.out.println("Local delivery available");
            }
        } else {
            System.out.println("Shop closed");
        }
    }
    // Output (JDK 25)
    // Shop closed
}

/*
Common mistakes
Indentation alone does not group statements. Braces determine the structure.
Do not assume the inner condition is always evaluated.
Check which if owns each else.
*/
