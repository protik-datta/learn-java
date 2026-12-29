/*
 * 089 | When to use exceptions
 * What: Conditions handle ordinary choices. Exceptions report a failure that stops a task.
 * Why: Checking predictable limits first keeps input decisions easy to follow.
 * Run from this folder with JDK 25: javac T10_WhenToUseExceptions.java && java T10_WhenToUseExceptions
 * Check routine choices with if. Handle failures that prevent an operation from finishing.
 */
// Imports let us use these library classes by their short names.
import java.io.IOException;

public class T10_WhenToUseExceptions {
    public static void main(String[] args) {
        checkMark();
        checkGroupSize();
        saveRegistration();
    }

    // Example 1 - Validate a routine range
    // Sample input: 105
    private static void checkMark() {
        int mark = 105;
        if (mark >= 0 && mark <= 100) {
            System.out.println("Accepted");
        } else {
            System.out.println("Use 0 to 100");
        }
    }
    // Output (JDK 25)
    // Use 0 to 100

    // Example 2 - Handle an empty group before dividing
    // Sample input: empty marks array
    private static void checkGroupSize() {
        int[] marks = {};
        if (marks.length == 0) {
            System.out.println("No marks yet");
        } else {
            int total = 0;
            for (int mark : marks) {
                total += mark;
            }
            System.out.println((double) total / marks.length);
        }
    }
    // Output (JDK 25)
    // No marks yet

    private static void save(String id) throws IOException {
        // Simulate an outage even though the ID is present.
        throw new IOException("Service unavailable");
    }

    // Example 3 - Separate validation from a service failure
    // Sample input: "S20"
    private static void saveRegistration() {
        String id = "S20";
        if (id.trim().isEmpty()) {
            System.out.println("Enter an ID");
            return;
        }
        try {
            save(id);
        } catch (IOException problem) {
            System.out.println("Keep the form and retry later");
        }
    }
    // Output (JDK 25)
    // Keep the form and retry later

    /* Common mistakes
     * Do not catch every Exception for a simple input decision. Avoid pretending a failed
     * operation succeeded.
     */
}
