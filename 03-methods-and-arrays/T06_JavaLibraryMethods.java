/*
Topic  027 | Java library methods
What   A library method is a ready-made operation that you can call from your code.
Why    Reuse tested operations for calculations and text instead of repeating the steps.
Run    In this folder, use JDK 25.
       javac T06_JavaLibraryMethods.java
       java T06_JavaLibraryMethods

Math and String are available automatically. Use Math.method(arguments) for
calculations. Math.sqrt(x) finds a square root and Math.pow(x, y) raises x to power y.
Both return double.
Math.abs(x) gives the magnitude for ordinary values. Math.min(a, b) and Math.max(a, b)
select the smaller and larger value. Nest calls to compare more than two numbers.
Call text methods on a String value. length() counts UTF-16 units. charAt(0) reads the
first one. substring(start, end) leaves out end. indexOf returns -1 for a missing match.
trim() removes ordinary end spaces. Case conversion and replace return strings. Keep
their results. Use equals for exact text and equalsIgnoreCase when case can differ.
*/
public class T06_JavaLibraryMethods {
    public static void main(String[] args) {
        computePowers();
        comparePrices();
        measureDiagonal();
        readCourseCode();
    }

    static void computePowers() {
        // Example 1 - Calculate roots and powers
        System.out.println("Example 1 - Calculate roots and powers");
        double root = Math.sqrt(81);
        double cube = Math.pow(3, 3);
        System.out.println("Root = " + root);
        System.out.println("Cube = " + cube);
        System.out.println("Difference = " + Math.abs(root - cube));
    }
    // Output (JDK 25)
    // Example 1 - Calculate roots and powers
    // Root = 9.0
    // Cube = 27.0
    // Difference = 18.0

    static void comparePrices() {
        // Example 2 - Compare three shop prices
        System.out.println("Example 2 - Compare three shop prices");
        int a = 85;
        int b = 70;
        int c = 90;
        int low = Math.min(a, Math.min(b, c));
        int high = Math.max(a, Math.max(b, c));
        System.out.println("Lowest = " + low);
        System.out.println("Highest = " + high);
        System.out.println("Saving = " + Math.abs(a - low));
    }
    // Output (JDK 25)
    // Example 2 - Compare three shop prices
    // Lowest = 70
    // Highest = 90
    // Saving = 15

    static void measureDiagonal() {
        // Example 3 - Measure a diagonal path
        System.out.println("Example 3 - Measure a diagonal path");
        int dx = 4 - 1;
        int dy = 6 - 2;
        double squared = Math.pow(dx, 2) + Math.pow(dy, 2);
        double distance = Math.sqrt(squared);
        System.out.println("Distance = " + distance + " m");
        System.out.println("Round trip = " + (2 * distance) + " m");
    }
    // Output (JDK 25)
    // Example 3 - Measure a diagonal path
    // Distance = 5.0 m
    // Round trip = 10.0 m

    static void readCourseCode() {
        // Example 4 - Read a course code
        System.out.println("Example 4 - Read a course code");
        String raw = "  cse-110  ";
        String code = raw.trim().toUpperCase();
        int dash = code.indexOf("-");
        System.out.println("Code = " + code);
        System.out.println("Length = " + code.length());
        System.out.println("First = " + code.charAt(0));
        if (dash >= 0) {
            System.out.println("Department = " + code.substring(0, dash));
            System.out.println("Number = " + code.substring(dash + 1));
        }
        System.out.println("Compact = " + code.replace("-", ""));
        System.out.println("Exact match = " + code.equals("cse-110"));
        System.out.println("Same course = " + code.equalsIgnoreCase("cse-110"));
    }
    // Output (JDK 25)
    // Example 4 - Read a course code
    // Code = CSE-110
    // Length = 7
    // First = C
    // Department = CSE
    // Number = 110
    // Compact = CSE110
    // Exact match = false
    // Same course = true
}

/*
Common mistakes
Keep the double result of sqrt or pow. The ^ symbol does not mean power in Java.
The last valid charAt index is length() - 1. An empty string has no valid index.
*/
