/*
 * 084 | Throwing exceptions
 * What: The throw statement sends one exception object to a matching handler.
 * Why: A method can stop invalid work immediately and explain which rule failed.
 * Run from this folder with JDK 25: javac T05_ThrowingExceptions.java && java T05_ThrowingExceptions
 * Use throw with one object in the body and throws with types in the header.
 */
// Imports let us use these library classes by their short names.
import java.io.IOException;

public class T05_ThrowingExceptions {
    public static void main(String[] args) {
        rejectCount();
        guardPrinter();
        submitOrder();
    }

    // Example 1 - Give an invalid value a clear message
    private static void rejectCount() {
        int count = -2;
        try {
            if (count < 0) {
                throw new IllegalArgumentException("Negative count " + count);
            }
        } catch (IllegalArgumentException problem) {
            System.out.println(problem.getMessage()); // Read the supplied message.
        }
    }
    // Output (JDK 25)
    // Negative count -2

    // Example 2 - Use a failure that describes the device state
    private static void guardPrinter() {
        boolean ready = false;
        try {
            if (!ready) {
                throw new IllegalStateException("Printer is offline");
            }
            System.out.println("Printing");
        } catch (IllegalStateException problem) {
            System.out.println(problem.getMessage());
        }
    }
    // Output (JDK 25)
    // Printer is offline

    private static void sendOrder(boolean connected) throws IOException {
        if (!connected) {
            throw new IOException("Order link down"); // This line signals the failure.
        }
    }

    // Example 3 - Declare and throw a checked failure
    private static void submitOrder() {
        try {
            sendOrder(false);
            System.out.println("Sent");
        } catch (IOException problem) {
            System.out.println(problem.getMessage());
        }
    }
    // Output (JDK 25)
    // Order link down

    /* Common mistakes
     * Throw an object, not a string or a class name. Do not confuse throw with the
     * declaration keyword throws.
     */
}
