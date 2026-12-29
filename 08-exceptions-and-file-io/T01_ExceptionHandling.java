/*
 * 080 | Exception handling
 * What: An exception is an object that reports a problem and interrupts the current flow of code.
 * Why: A separate handler lets the normal steps stay together and gives the user a useful response.
 * Run from this folder with JDK 25: javac T01_ExceptionHandling.java && java T01_ExceptionHandling
 * Java skips the rest of the interrupted block and looks for a matching handler.
 */
public class T01_ExceptionHandling {
    public static void main(String[] args) {
        interruptCalculation();
        readQuantity();
        priceOrders();
    }

    // Example 1 - Follow a failed calculation
    private static void interruptCalculation() {
        int groups = 0;
        try {
            System.out.println("Starting");
            System.out.println(12 / groups);
            System.out.println("Shared"); // Skipped when division fails.
        } catch (ArithmeticException problem) {
            System.out.println("Need at least one group");
        }
        System.out.println("Ready");
    }
    // Output (JDK 25)
    // Starting
    // Need at least one group
    // Ready

    // Example 2 - Handle an invalid quantity
    // Sample input: "five"
    private static void readQuantity() {
        try {
            int quantity = Integer.parseInt("five");
            System.out.println(quantity + " items");
        } catch (NumberFormatException problem) {
            System.out.println("Enter a whole number");
        }
    }
    // Output (JDK 25)
    // Enter a whole number

    // Example 3 - Keep processing the next order
    // Sample input: "2", "?", "3"
    private static void priceOrders() {
        String[] orders = {"2", "?", "3"};
        for (String order : orders) {
            try {
                int count = Integer.parseInt(order);
                System.out.println("Bill " + count * 50);
            } catch (NumberFormatException problem) {
                System.out.println("Check order " + order);
            }
        }
    }
    // Output (JDK 25)
    // Bill 100
    // Check order ?
    // Bill 150

    /* Common mistakes
     * Do not assume every line in try runs. An empty handler can hide both the failure
     * and unfinished work.
     */
}
