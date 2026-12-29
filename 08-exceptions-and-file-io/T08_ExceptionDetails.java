/*
 * 087 | Exception details
 * What: An exception can report a message, a type and the sequence of calls that led to it.
 * Why: A message can explain a bad value. A stack trace can show where to look in the source.
 * Run from this folder with JDK 25: javac T08_ExceptionDetails.java && java T08_ExceptionDetails
 * Read a trace from the top. The first frame here gives the source line of the throw.
 */
public class T08_ExceptionDetails {
    public static void main(String[] args) {
        showMessage();
        showType();
        traceBooking();
    }

    // Example 1 - Read the detail text
    private static void showMessage() {
        Exception problem = new Exception("Missing seat count");
        System.out.println(problem.getMessage());
    }
    // Output (JDK 25)
    // Missing seat count

    // Example 2 - Include the exception type
    private static void showType() {
        IllegalArgumentException problem = new IllegalArgumentException("Seat 0");
        System.out.println(problem.toString());
    }
    // Output (JDK 25)
    // java.lang.IllegalArgumentException: Seat 0

    private static int parseSeats(String text) {
        if ("full".equals(text)) {
            throw new IllegalArgumentException("Sold out");
        }
        return Integer.parseInt(text);
    }

    // Example 3 - Read a booking trace from the top
    // Sample input: "full"
    private static void traceBooking() {
        try {
            parseSeats("full");
        } catch (IllegalArgumentException problem) {
            // Keep this trace with the other output. Edits can change line numbers.
            problem.printStackTrace(System.out);
        }
    }
    // Output (JDK 25)
    // java.lang.IllegalArgumentException: Sold out
    // 	at T08_ExceptionDetails.parseSeats(T08_ExceptionDetails.java:33)
    // 	at T08_ExceptionDetails.traceBooking(T08_ExceptionDetails.java:42)
    // 	at T08_ExceptionDetails.main(T08_ExceptionDetails.java:12)

    /* Common mistakes
     * A message alone may omit the type. Do not read the last frame as the location where
     * the failure began.
     */
}
