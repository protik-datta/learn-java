// Topic - 009 | Basic type conversion
// What - Type conversion changes how a value is represented. A cast explicitly requests a
// conversion.
// Why - Calculations and assignments often combine different numeric types.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes TypeConversion.java
// Run - java -cp /tmp/learn-java-classes TypeConversion
// Create the output directory first. See JavaAndTools for Windows commands.

// Java can automatically widen an int to a double. Widening goes to a type with a wider
// numeric range, but some conversions such as long to float can still lose precision.
// A narrowing conversion such as double to int needs an explicit cast. A cast uses a type in
// parentheses before the value.
// Casting a decimal value to an integer discards its fractional part toward zero. It does
// not round to the nearest integer.
// An int combined with a double in arithmetic is converted to double. Cast before division
// to keep a fractional result. Casting an already truncated integer result cannot restore
// the fraction.
// Assigning a String directly to an int is incompatible. boolean cannot be converted to a
// number with a numeric cast.

public class TypeConversion {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        convertNumbers();
        shareWater();
        showPrecisionLoss();
    }

    // Example 1
    static void convertNumbers() {
        // Simple example: widening and narrowing.
        int count = 5;
        double widened = count;
        double measurement = 8.9;
        int whole = (int) measurement;
        System.out.println("Widened: " + widened);
        System.out.println("Whole part: " + whole);
        System.out.println("Negative whole part: " + (int) -8.9);
        System.out.println("Cast after division: " + (double) (5 / 2));
    }
    // Output (JDK 25)
    // Widened: 5.0
    // Whole part: 8
    // Negative whole part: -8
    // Cast after division: 2.0

    // Example 2
    static void shareWater() {
        // Real-life example: share five litres equally between two pots.
        int litres = 5;
        int pots = 2;
        double perPot = (double) litres / pots;
        System.out.println("Litres per pot: " + perPot);
    }
    // Output (JDK 25)
    // Litres per pot: 2.5

    // Example 3
    static void showPrecisionLoss() {
        // Widening the range can still lose digits in a large counter.
        long visits = 16777217L;
        float estimate = visits;
        System.out.println("Actual visits = " + visits);
        System.out.println("After conversion = " + (long) estimate);
    }
    // Output (JDK 25)
    // Actual visits = 16777217
    // After conversion = 16777216
}

/*
 * Common mistakes
 * A cast does not round a decimal to the nearest integer.
 * Casting after integer division loses the fraction.
 * A narrowing conversion may lose information.
 * Text cannot be assigned directly to a numeric variable.
 */
