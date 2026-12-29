/*
Topic  028 | Creating and initializing arrays
What   An array holds a fixed number of elements of one declared type under a single name.
Why    Store related values together, such as the scores for a whole class.
Run    In this folder, use JDK 25.
       javac T07_CreatingAndInitializingArrays.java
       java T07_CreatingAndInitializingArrays

Declare an array variable with int[] scores;. This alone gives a local variable no array
to use. Allocate with scores = new int[3];. The length is fixed when the array is
created. Zero is a valid length.
Use braces for known values at declaration. For a later assignment use new int[] {8, 9}.
Java counts the values. Do not put a size inside the brackets when listing values.
New numeric elements start at zero, boolean at false, char at the zero character and
String at null. These defaults apply to the elements of a newly allocated array.
The import lets you call java.util.Arrays by its short name. Arrays.toString displays
the contents. Arrays.fill changes existing elements to the supplied value.
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class T07_CreatingAndInitializingArrays {
    public static void main(String[] args) {
        allocateCounts();
        recordQuizMarks();
        checkBookingDefaults();
        setStartingStock();
    }

    static void allocateCounts() {
        // Example 1 - Declare and allocate
        System.out.println("Example 1 - Declare and allocate");
        int[] counts; // The local variable has no value yet.
        counts = new int[3];
        System.out.println("Counts = " + Arrays.toString(counts));
        int[] empty = new int[0];
        System.out.println("Empty = " + Arrays.toString(empty));
    }
    // Output (JDK 25)
    // Example 1 - Declare and allocate
    // Counts = [0, 0, 0]
    // Empty = []

    static void recordQuizMarks() {
        // Example 2 - Record two sets of quiz marks
        System.out.println("Example 2 - Record two sets of quiz marks");
        int[] morning = {75, 82, 91};
        int[] evening;
        evening = new int[] {80, 68, 94, 77};
        System.out.println("Morning = " + Arrays.toString(morning));
        System.out.println("Evening = " + Arrays.toString(evening));
    }
    // Output (JDK 25)
    // Example 2 - Record two sets of quiz marks
    // Morning = [75, 82, 91]
    // Evening = [80, 68, 94, 77]

    static void checkBookingDefaults() {
        // Example 3 - Check a new booking sheet
        System.out.println("Example 3 - Check a new booking sheet");
        double[] charges = new double[2];
        boolean[] booked = new boolean[2];
        String[] names = new String[2];
        System.out.println("Charges = " + Arrays.toString(charges));
        System.out.println("Booked = " + Arrays.toString(booked));
        System.out.println("Names = " + Arrays.toString(names));
    }
    // Output (JDK 25)
    // Example 3 - Check a new booking sheet
    // Charges = [0.0, 0.0]
    // Booked = [false, false]
    // Names = [null, null]

    static void setStartingStock() {
        // Example 4 - Set the starting stock
        System.out.println("Example 4 - Set the starting stock");
        int[] stock = new int[4];
        Arrays.fill(stock, 12); // All shelves start with the same quantity.
        System.out.println("Opening = " + Arrays.toString(stock));
        Arrays.fill(stock, 0);
        System.out.println("After clearing = " + Arrays.toString(stock));
    }
    // Output (JDK 25)
    // Example 4 - Set the starting stock
    // Opening = [12, 12, 12, 12]
    // After clearing = [0, 0, 0, 0]
}

/*
Common mistakes
Allocate an array before using its contents. A new String array starts with null entries.
Use new int[] {2, 3} for a later assignment. Bare braces work only in a declaration.
*/
