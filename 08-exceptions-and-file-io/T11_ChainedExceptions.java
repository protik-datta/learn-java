/*
 * 090 | Chained exceptions
 * What: A chained exception adds context to a failure and keeps the original exception as its cause.
 * Why: A caller can explain which task failed while retaining the reason for diagnosis.
 * Run from this folder with JDK 25: javac T11_ChainedExceptions.java && java T11_ChainedExceptions
 * Pass the caught object as the cause. The caller can inspect it with getCause().
 */
public class T11_ChainedExceptions {
    public static void main(String[] args) {
        readCause();
        checkForCause();
        importInvoice();
    }

    // Example 1 - Read the original message
    private static void readCause() {
        Exception original = new Exception("Offline");
        Exception report = new Exception("Sync failed", original);
        System.out.println(report.getMessage());
        System.out.println(report.getCause().getMessage());
    }
    // Output (JDK 25)
    // Sync failed
    // Offline

    // Example 2 - Handle an absent cause
    private static void checkForCause() {
        Exception problem = new Exception("No selection");
        if (problem.getCause() == null) {
            System.out.println("No earlier failure");
        }
    }
    // Output (JDK 25)
    // No earlier failure

    private static int readAmount(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException original) {
            // Preserve the actual failure as the second argument.
            throw new IllegalArgumentException("Bad amount on invoice 42", original);
        }
    }

    // Example 3 - Keep a conversion failure with the invoice number
    // Sample input: "ten"
    private static void importInvoice() {
        try {
            readAmount("ten");
        } catch (IllegalArgumentException problem) {
            System.out.println(problem.getMessage());
            if (problem.getCause() instanceof NumberFormatException) {
                System.out.println("Cause was a number conversion");
            }
        }
    }
    // Output (JDK 25)
    // Bad amount on invoice 42
    // Cause was a number conversion

    /* Common mistakes
     * Copying only the old message loses the original object. Do not assume every
     * exception has a cause.
     */
}
