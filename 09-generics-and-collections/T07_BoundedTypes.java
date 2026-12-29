/*
 * 105 | Bounded types
 * What: An upper bound limits a type parameter to a named type and its subtypes.
 * Why: A bound lets the compiler check that every allowed value has the methods our calculation needs.
 * Run from this folder with JDK 25: javac T07_BoundedTypes.java && java T07_BoundedTypes
 */
public class T07_BoundedTypes {
    public static void main(String[] args) {
        convertNumbers();
        keepOriginalType();
        averageReadings();
    }

    private static <T extends Number> double twice(T amount) {
        return amount.doubleValue() * 2;
    }

    // Example 1 - Call a method promised by Number
    private static void convertNumbers() {
        System.out.println(twice(5)); // Integer fits the bound.
        System.out.println(twice(2.25)); // So does Double.
        // twice("5"); // Compile error. String is outside the bound.
    }
    // Output (JDK 25)
    // 10.0
    // 4.5

    private static <T extends Number> T higher(T a, T b) {
        // Compare these small values as doubles but return an original object.
        if (a.doubleValue() >= b.doubleValue()) {
            return a;
        }
        return b;
    }

    // Example 2 - Compare numbers and return one input
    private static void keepOriginalType() {
        Integer best = higher(73, 88); // Result stays Integer.
        Double peak = higher(2.75, 2.5);
        System.out.println("Best mark = " + best);
        System.out.println("Peak = " + peak);
    }
    // Output (JDK 25)
    // Best mark = 88
    // Peak = 2.75

    private static <T extends Number> double mean(T[] readings) {
        // This batch must contain at least one reading.
        double total = 0;
        for (T reading : readings) {
            total += reading.doubleValue();
        }
        return total / readings.length;
    }

    // Example 3 - Average a batch of sensor readings
    private static void averageReadings() {
        Double[] readings = {18.5, 20.0, 21.5};
        System.out.println("Mean temperature = " + mean(readings));
    }
    // Output (JDK 25)
    // Mean temperature = 20.0

    /* Common mistakes
     * Use extends in the bound. Avoid adding two T variables directly. Calling intValue()
     * can discard a fractional part.
     */
}
