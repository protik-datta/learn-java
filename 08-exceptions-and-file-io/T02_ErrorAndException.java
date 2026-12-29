/*
 * 081 | Error and Exception
 * What: Throwable is the parent of Error and Exception. Both branches contain objects Java can throw.
 * Why: The type helps you decide whether the application has a useful way to recover.
 * Run from this folder with JDK 25: javac T02_ErrorAndException.java && java T02_ErrorAndException
 * Error and Exception both extend Throwable. Applications rarely handle an Error.
 */
public class T02_ErrorAndException {
    public static void main(String[] args) {
        identifyBranches();
        classifyMemoryFailure();
        correctTicketCount();
    }

    // Example 1 - Identify the two branches
    private static void identifyBranches() {
        Throwable first = new Exception("Missing entry");
        Throwable second = new Error("Demonstration only");
        System.out.println(first instanceof Exception);
        System.out.println(second instanceof Error);
    }
    // Output (JDK 25)
    // true
    // true

    // Example 2 - Inspect a serious failure safely
    private static void classifyMemoryFailure() {
        // This object models a failure without using up memory.
        Throwable failure = new OutOfMemoryError("Sample");
        System.out.println("Error branch " + (failure instanceof Error));
        System.out.println("Exception branch " + (failure instanceof Exception));
    }
    // Output (JDK 25)
    // Error branch true
    // Exception branch false

    // Example 3 - Give a customer a way to recover
    // Sample input: "two"
    private static void correctTicketCount() {
        try {
            int count = Integer.parseInt("two");
            System.out.println(count);
        } catch (NumberFormatException problem) {
            System.out.println(problem instanceof Exception);
            System.out.println("Type the ticket count in digits");
        }
    }
    // Output (JDK 25)
    // true
    // Type the ticket count in digits

    /* Common mistakes
     * Avoid catching Throwable for routine input. Never exhaust memory to demonstrate an
     * Error.
     */
}
