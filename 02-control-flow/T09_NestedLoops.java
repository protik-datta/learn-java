// Topic - 021 | Nested loops
// What - A nested loop is a loop inside another loop.
// Why - Use it when data or output has rows and columns.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow T09_NestedLoops.java
// Run - java -cp /tmp/learn-java-control-flow T09_NestedLoops
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// For each outer iteration, the inner loop starts again and runs through its repetitions.
// In these examples, the outer counter selects a row and the inner counter selects a
// column.
// A two-row loop containing a three-column loop executes the inner body six times.
// Use print for values on the same row, then println after the inner loop to finish the
// row.
// Use different counter names for the two loops. Resetting the inner counter in its for
// initialization lets every row print correctly.

public class T09_NestedLoops {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        printNumberGrid();
        showHall();
        printSteps();
    }

    // Example 1
    static void printNumberGrid() {
        // Simple example: a number pattern with two rows and three columns.
        for (int row = 1; row <= 2; row++) {
            for (int column = 1; column <= 3; column++) {
                System.out.print(column);
            }
            System.out.println(); // End this row after all columns are printed.
        }
    }
    // Output (JDK 25)
    // 123
    // 123

    // Example 2
    static void showHall() {
        // Real-life example: show a small hall with three rows of four seats.
        // Each * character represents one seat.
        for (int row = 1; row <= 3; row++) {
            System.out.print("Row " + row + ": ");
            for (int seat = 1; seat <= 4; seat++) {
                System.out.print('*');
            }
            System.out.println();
        }
    }
    // Output (JDK 25)
    // Row 1: ****
    // Row 2: ****
    // Row 3: ****

    // Example 3
    static void printSteps() {
        // The row number sets a different inner limit on every pass.
        for (int row = 1; row <= 4; row++) {
            for (int column = 1; column <= row; column++) {
                System.out.print('#');
            }
            System.out.println();
        }
    }
    // Output (JDK 25)
    // #
    // ##
    // ###
    // ####
}

/*
Common mistakes
Printing a newline inside the inner loop puts each item on its own line.
Do not accidentally update the outer counter inside the inner loop.
Check both loop limits when a pattern has the wrong size.
*/
