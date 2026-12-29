/*
 * 104 | Generic methods
 * What: A generic method declares its own type parameters before its return type.
 * Why: One method can work with several types and still return a value the caller can use directly.
 * Run from this folder with JDK 25: javac T06_GenericMethods.java && java T06_GenericMethods
 */
public class T06_GenericMethods {
    public static void main(String[] args) {
        inferType();
        readLastEntry();
        printReceipt();
    }

    private static <T> T echo(T value) {
        return value;
    }

    // Example 1 - Choose a type at each call
    private static void inferType() {
        String word = echo("Hi");
        Integer number = T06_GenericMethods.<Integer>echo(7); // Explicit choice.
        System.out.println(word + " " + number);
    }
    // Output (JDK 25)
    // Hi 7

    private static <T> T last(T[] values) {
        // The caller supplies at least one item.
        return values[values.length - 1];
    }

    // Example 2 - Return an element of the supplied array
    private static void readLastEntry() {
        String[] stops = {"Park", "Market"};
        Integer[] counts = {20, 16, 12};
        String destination = last(stops);
        int remaining = last(counts); // Integer result unboxes to int.
        System.out.println(destination + " has " + remaining + " seats");
    }
    // Output (JDK 25)
    // Market has 12 seats

    private static <K, V> void printLine(K key, V value) {
        System.out.println(key + " = " + value);
    }

    // Example 3 - Use two independent type parameters
    private static void printReceipt() {
        printLine("Ticket", 24);
        printLine(24, "Paid"); // K and V change places on this call.
    }
    // Output (JDK 25)
    // Ticket = 24
    // 24 = Paid

    /* Common mistakes
     * Put <T> before the return type. A return type of T alone does not declare T. A T[]
     * parameter accepts reference arrays such as Integer[], so int[] will not fit.
     */
}
