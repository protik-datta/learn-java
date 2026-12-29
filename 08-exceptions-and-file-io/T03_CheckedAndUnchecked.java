/*
 * 082 | Checked and unchecked exceptions
 * What: For a checked exception, the compiler requires a matching handler or a declaration.
 * Why: The rule makes callers plan for failures such as a read error. Unchecked failures can still interrupt a run.
 * Run from this folder with JDK 25: javac T03_CheckedAndUnchecked.java && java T03_CheckedAndUnchecked
 * IOException is checked. The four runtime exception types below are unchecked.
 */
// Imports let us use these library classes by their short names.
import java.io.IOException;

public class T03_CheckedAndUnchecked {
    public static void main(String[] args) {
        handleReadFailure();
        divideByZero();
        inspectRosters();
        parsePrice();
    }

    // Example 1 - Meet the compiler requirement
    private static void handleReadFailure() {
        try {
            // Simulate a failed read so no external file is needed.
            throw new IOException("Read failed");
        } catch (IOException problem) {
            System.out.println("Checked failure handled");
        }
    }
    // Output (JDK 25)
    // Checked failure handled

    // Example 2 - Divide integers
    private static void divideByZero() {
        int people = 0;
        try {
            System.out.println(60 / people);
        } catch (ArithmeticException problem) {
            System.out.println("ArithmeticException");
        }
    }
    // Output (JDK 25)
    // ArithmeticException

    // Example 3 - Distinguish a missing array from a bad index
    private static void inspectRosters() {
        String[][] rosters = {null, {"Mina"}};
        for (String[] roster : rosters) {
            try {
                System.out.println(roster[1]); // The second seat.
            } catch (NullPointerException problem) {
                System.out.println("No roster");
            } catch (ArrayIndexOutOfBoundsException problem) {
                System.out.println("No second seat");
            }
        }
    }
    // Output (JDK 25)
    // No roster
    // No second seat

    // Example 4 - Convert a price to whole taka
    // Sample input: "40tk"
    private static void parsePrice() {
        try {
            System.out.println(Integer.parseInt("40tk"));
        } catch (NumberFormatException problem) {
            System.out.println("Remove the currency label");
        }
    }
    // Output (JDK 25)
    // Remove the currency label

    /* Common mistakes
     * Unchecked does not mean harmless. A null array and a valid array with a bad index
     * fail for different reasons.
     */
}
