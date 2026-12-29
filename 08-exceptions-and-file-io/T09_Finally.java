/*
 * 088 | Finally
 * What: A finally block runs as control leaves a try statement during normal execution or a failure.
 * Why: One cleanup block can release a shared resource on several paths.
 * Run from this folder with JDK 25: javac T09_Finally.java && java T09_Finally
 * Cleanup runs before a pending return or before the failure reaches the caller.
 */
public class T09_Finally {
    public static void main(String[] args) {
        finishNormally();
        finishAfterCatch();
        releaseOnFailure();
    }

    // Example 1 - Finish a successful task
    private static void finishNormally() {
        try {
            System.out.println("Saved");
        } finally {
            System.out.println("Close panel");
        }
    }
    // Output (JDK 25)
    // Saved
    // Close panel

    // Example 2 - Clean up after a handler
    // Sample input: "late"
    private static void finishAfterCatch() {
        try {
            System.out.println(Integer.parseInt("late"));
        } catch (NumberFormatException problem) {
            System.out.println("Invalid time");
        } finally {
            System.out.println("Clear entry");
        }
    }
    // Output (JDK 25)
    // Invalid time
    // Clear entry

    private static void printTicket() {
        try {
            throw new IllegalStateException("Paper jam");
        } finally {
            System.out.println("Printer released");
        }
    }

    // Example 3 - Release a printer before the caller responds
    private static void releaseOnFailure() {
        try {
            printTicket();
        } catch (IllegalStateException problem) {
            System.out.println("Queue for retry");
        }
    }
    // Output (JDK 25)
    // Printer released
    // Queue for retry

    /* Common mistakes
     * Do not return or throw from finally. Doing so can hide the original result or
     * failure.
     */
}
