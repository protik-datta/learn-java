// Topic - 014 | If-else and the ternary operator
// What - If-else chooses one of two branches. A ternary expression chooses one of two
// values.
// Why - Use a two-way decision when both possible outcomes need a response.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T02_IfElseAndTernary.java
// Run - java -cp /tmp/learn-java-control-flow T02_IfElseAndTernary
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// When the condition is true, the if body runs. Otherwise, the else body runs. Exactly one
// branch is selected.
// else has no condition. The braces show which statements belong to each branch.
// The ternary form condition ? valueWhenTrue : valueWhenFalse produces a value. It is
// useful for a short choice assigned to a variable. Keep longer actions in if-else.
// The example compares an age to the inclusive limit 18. Its two messages represent the
// allowed and disallowed outcomes.

public class T02_IfElseAndTernary {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        classifyNumber();
        checkAge();
        calculateDelivery();
    }

    // Example 1
    static void classifyNumber() {
        // Simple example: select one of two messages.
        int number = -2;
        if (number >= 0) {
            System.out.println("Non-negative");
        } else {
            System.out.println("Negative");
        }
    }
    // Output (JDK 25)
    // Negative

    // Example 2
    static void checkAge() {
        // Real-life example: decide whether a learner meets an age limit.
        int age = 18;
        if (age >= 18) {
            System.out.println("Registration allowed");
        } else {
            System.out.println("Registration unavailable");
        }
        // The same age decision can choose a short text value.
        String status = age >= 18 ? "Eligible" : "Too young";
        System.out.println(status);
    }
    // Output (JDK 25)
    // Registration allowed
    // Eligible

    // Example 3
    static void calculateDelivery() {
        // Choose a number with the ternary operator and use it in a calculation.
        int order = 450;
        int delivery = order >= 500 ? 0 : 40;
        System.out.println("Total due = " + (order + delivery));
    }
    // Output (JDK 25)
    // Total due = 490
}

/*
Common mistakes
An else belongs to the nearest unmatched if. Use braces to make this clear.
The ternary operator needs both ? and :.
Use >= when the boundary value must be included.
*/
