// Topic - 018 | The while loop
// What - A while loop repeats a body while its condition is true.
// Why - Use it when repetition depends on a condition checked before each iteration.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T06_WhileLoop.java
// Run - java -cp /tmp/learn-java-control-flow T06_WhileLoop
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// Initialize the control variable before the loop. Java checks the condition before each
// iteration, so the body can run zero times.
// Update the control variable inside the body so the loop can eventually stop. A counter-
// controlled loop uses that variable to count iterations.
// For values 1 through 3, start at 1, test <= 3, and increase by 1. After the last
// iteration the value is 4.
// Trace the counter and condition to check that the loop performs the intended number of
// repetitions.

public class T06_WhileLoop {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        countUp();
        printLabels();
        clearQueue();
    }

    // Example 1
    static void countUp() {
        // Simple example: count from one to three.
        int count = 1;
        while (count <= 3) {
            System.out.println(count);
            count++; // Move toward the stopping condition.
        }
    }
    // Output (JDK 25)
    // 1
    // 2
    // 3

    // Example 2
    static void printLabels() {
        // Real-life example: print three numbered packing labels.
        int packageNumber = 1;
        int packageCount = 3;
        while (packageNumber <= packageCount) {
            System.out.println("Package " + packageNumber);
            packageNumber++;
        }
    }
    // Output (JDK 25)
    // Package 1
    // Package 2
    // Package 3

    // Example 3
    static void clearQueue() {
        // An empty queue makes the first test false. The body runs zero times.
        int waiting = 0;
        int served = 0;
        while (waiting > 0) {
            waiting--;
            served++;
        }
        System.out.println("Customers served = " + served);
    }
    // Output (JDK 25)
    // Customers served = 0
}

/*
Common mistakes
Forgetting the update can create an infinite loop.
A semicolon after while (...) makes an empty loop body.
Starting at 0 with <= 3 gives four iterations, not three.
*/
