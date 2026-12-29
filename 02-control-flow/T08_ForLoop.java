// Topic - 020 | The for loop
// What - A for loop places initialization, a condition, and an update in one header.
// Why - Use it when a counter controls the repetitions.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T08_ForLoop.java
// Run - java -cp /tmp/learn-java-control-flow T08_ForLoop
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// Initialization runs once. The condition is checked before each iteration. The body runs
// when it is true, then the update runs before the next check.
// Separate the three header parts with semicolons. Increase a counter with ++ or decrease
// it with --.
// An accumulator stores a running total. Set it to zero before adding values.
// break exits the nearest loop. continue skips the rest of the current iteration. In a for
// loop, continue still leads to the update and then the condition check.
// With i = 1 and i <= 3 the body runs three times. Changing <= to < would skip the last
// value.

public class T08_ForLoop {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        sumNumbers();
        allocateSeats();
        printDepartureTimes();
    }

    // Example 1
    static void sumNumbers() {
        // Simple example: count upward and accumulate the numbers.
        int total = 0;
        for (int i = 1; i <= 3; i++) {
            total += i;
        }
        System.out.println("Sum: " + total);
    }
    // Output (JDK 25)
    // Sum: 6

    // Example 2
    static void allocateSeats() {
        // Real-life example: allocate descending seat numbers.
        // Seat 4 is reserved. Stop before seats 2 and 1, which are closed.
        for (int seat = 5; seat >= 1; seat--) {
            if (seat == 4) {
                continue; // Skip printing seat 4; the seat-- update still runs.
            }
            if (seat == 2) {
                break; // Leave the loop entirely.
            }
            System.out.println("Available seat " + seat);
        }
    }
    // Output (JDK 25)
    // Available seat 5
    // Available seat 3

    // Example 3
    static void printDepartureTimes() {
        // Departures start at minute 0. Stop before the next hour.
        for (int minute = 0; minute < 60; minute += 15) {
            System.out.println("Departure at minute " + minute);
        }
    }
    // Output (JDK 25)
    // Departure at minute 0
    // Departure at minute 15
    // Departure at minute 30
    // Departure at minute 45
}

/*
Common mistakes
Do not update a descending counter in the increasing direction.
Initialize an accumulator before the loop.
continue skips one iteration; break exits the loop.
Check whether the last value requires < or <=.
*/
