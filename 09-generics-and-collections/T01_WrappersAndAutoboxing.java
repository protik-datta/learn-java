/*
 * 099 | Wrappers and autoboxing
 * What: A wrapper is an object that represents a primitive value.
 * Why: Wrappers let us use numbers, letters and true or false values where Java requires references.
 * Run from this folder with JDK 25: javac T01_WrappersAndAutoboxing.java && java T01_WrappersAndAutoboxing
 */
public class T01_WrappersAndAutoboxing {
    public static void main(String[] args) {
        wrapAndRead();
        calculateFare();
        checkBoarding();
        reportMissingMark();
    }

    // Example 1 - Wrap and extract a value explicitly
    private static void wrapAndRead() {
        Integer seats = Integer.valueOf(24); // Box the int.
        int available = seats.intValue();    // Read its primitive value.
        System.out.println(available);
    }
    // Output (JDK 25)
    // 24

    // Example 2 - Let Java convert numbers automatically
    private static void calculateFare() {
        Double fare = 12.5; // Autobox double to Double.
        Integer trips = 3;
        double total = fare * trips; // Unbox both values for multiplication.
        System.out.println("Total fare = " + total);
    }
    // Output (JDK 25)
    // Total fare = 37.5

    // Example 3 - Use a boxed flag and letter
    private static void checkBoarding() {
        Boolean checkedIn = true;
        Character group = 'B';
        if (checkedIn) { // The condition needs a boolean.
            char letter = group;
            System.out.println("Board group " + letter);
        }
    }
    // Output (JDK 25)
    // Board group B

    // Example 4 - Handle a missing exam mark
    private static void reportMissingMark() {
        Integer mark = null; // No result has been entered.
        if (mark == null) {
            System.out.println("Result pending");
            return;
        }
    }
    // Output (JDK 25)
    // Result pending

    /* Common mistakes
     * Use Integer for a boxed int. Unboxing null throws NullPointerException. A missing
     * mark and a mark of zero mean different things.
     */
}
