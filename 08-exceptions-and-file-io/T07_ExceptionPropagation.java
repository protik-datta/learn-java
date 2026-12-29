/*
 * 086 | Exception propagation
 * What: Propagation moves an unhandled exception from a method to its caller.
 * Why: The caller may have enough context to help the user even when the failing method cannot.
 * Run from this folder with JDK 25: javac T07_ExceptionPropagation.java && java T07_ExceptionPropagation
 * The call stack records active calls. Java searches back from the failing method to its callers.
 */
public class T07_ExceptionPropagation {
    public static void main(String[] args) {
        catchInCaller();
        traceCalls();
        useNearestHandler();
    }

    private static void checkStock() {
        throw new IllegalStateException("Empty shelf");
    }

    // Example 1 - Find the handler one call back
    private static void catchInCaller() {
        try {
            checkStock();
            System.out.println("Reserved"); // The failed call skips this.
        } catch (IllegalStateException problem) {
            System.out.println("No stock");
        }
    }
    // Output (JDK 25)
    // No stock

    private static void prepareCart() {
        System.out.println("Preparing cart");
        checkStock(); // No handler here, so the caller gets the failure.
        System.out.println("Cart ready");
    }

    // Example 2 - Follow a failure through two calls
    private static void traceCalls() {
        try {
            prepareCart();
        } catch (IllegalStateException problem) {
            System.out.println("Caller handles the failure");
        }
        System.out.println("Cart open");
    }
    // Output (JDK 25)
    // Preparing cart
    // Caller handles the failure
    // Cart open

    private static int quotedPrice(String quote) {
        try {
            return Integer.parseInt(quote);
        } catch (NumberFormatException problem) {
            System.out.println("Using last known price");
            return 80; // A normal return stops propagation.
        }
    }

    // Example 3 - Recover close to the problem
    // Sample input: "pending"
    private static void useNearestHandler() {
        // Without any matching handler, the current thread would end.
        int price = quotedPrice("pending");
        System.out.println("Estimated price " + price);
    }
    // Output (JDK 25)
    // Using last known price
    // Estimated price 80

    /* Common mistakes
     * Do not expect a method to resume where it failed. A handler in an unrelated method
     * cannot catch the failure.
     */
}
