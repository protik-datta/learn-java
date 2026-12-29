/*
 * 085 | Try-catch
 * What: A catch block runs when its parameter type matches the exception from the associated try block.
 * Why: Separate handlers can give different advice for different failures.
 * Run from this folder with JDK 25: javac T06_TryCatch.java && java T06_TryCatch
 * The first matching catch runs. Putting a parent first makes a later child catch unreachable.
 */
public class T06_TryCatch {
    public static void main(String[] args) {
        continueAfterCatch();
        matchTicketFailure();
        validateBookings();
    }

    // Example 1 - Continue after handling
    // Sample input: "x"
    private static void continueAfterCatch() {
        try {
            System.out.println(Integer.parseInt("x"));
        } catch (NumberFormatException problem) {
            System.out.println("Invalid code");
        }
        System.out.println("Next entry");
    }
    // Output (JDK 25)
    // Invalid code
    // Next entry

    // Example 2 - Select one of two handlers
    // Sample input: "?", "3", "0"
    private static void matchTicketFailure() {
        int[] prices = {20, 30};
        for (String seat : new String[] {"?", "3", "0"}) {
            try {
                System.out.println(prices[Integer.parseInt(seat)]);
            } catch (NumberFormatException problem) {
                System.out.println("Use a seat number");
            } catch (ArrayIndexOutOfBoundsException problem) {
                System.out.println("Unknown seat");
            }
        }
    }
    // Output (JDK 25)
    // Use a seat number
    // Unknown seat
    // 20

    // Example 3 - Catch a child before its parent
    // Sample input: "many", "-1"
    private static void validateBookings() {
        for (String text : new String[] {"many", "-1"}) {
            try {
                int seats = Integer.parseInt(text);
                if (seats < 1) {
                    throw new IllegalArgumentException("Too few seats");
                }
            } catch (NumberFormatException problem) {
                System.out.println("Use digits");
            } catch (IllegalArgumentException problem) {
                System.out.println("Book at least one seat");
            }
        }
    }
    // Output (JDK 25)
    // Use digits
    // Book at least one seat

    /* Common mistakes
     * Putting a parent catch first makes a later catch for its child unreachable. The
     * failed statement is never retried automatically.
     */
}
