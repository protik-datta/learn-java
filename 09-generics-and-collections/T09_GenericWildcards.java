/*
 * 107 | Generic wildcards
 * What: A wildcard is a question mark that stands for an unknown type argument.
 * Why: Wildcards let a method use boxes of related types while keeping unsafe writes out.
 * Run from this folder with JDK 25: javac T09_GenericWildcards.java && java T09_GenericWildcards
 * Uses T04_GenericBox.java from this folder.
 */
public class T09_GenericWildcards {
    public static void main(String[] args) {
        showInvariance();
        readUnknownValue();
        readNumericValue();
        saveScore();
    }

    // Example 1 - Protect an Integer box
    private static void showInvariance() {
        T04_GenericBox<Integer> count = new T04_GenericBox<>(3);
        // T04_GenericBox<Number> numbers = count; // Compile error.
        // If allowed, numbers.set(2.5) could put a Double in an Integer box.
        System.out.println(count.get() + 1);
    }
    // Output (JDK 25)
    // 4

    // Example 2 - Read any box as Object
    private static void readUnknownValue() {
        T04_GenericBox<?> any = new T04_GenericBox<>("Lab 1");
        Object value = any.get(); // No more specific type is guaranteed.
        // any.set("Lab 2"); // Compile error. The exact type is unknown.
        System.out.println(value);
    }
    // Output (JDK 25)
    // Lab 1

    // Example 3 - Read from an upper bound
    private static void readNumericValue() {
        T04_GenericBox<Integer> count = new T04_GenericBox<>(6);
        T04_GenericBox<? extends Number> source = count;
        Number amount = source.get();
        // source.set(4); // Compile error. The view could also refer to a Double box.
        System.out.println(amount.doubleValue());
    }
    // Output (JDK 25)
    // 6.0

    private static void saveMark(T04_GenericBox<? super Integer> target, int mark) {
        target.set(mark); // Integer fits Integer, Number and Object boxes.
        // A read through target would guarantee only Object.
    }

    // Example 4 - Write through a lower bound
    private static void saveScore() {
        T04_GenericBox<Number> record = new T04_GenericBox<>(72.5);
        System.out.println("Previous value = " + record.get());
        saveMark(record, 86);
        System.out.println("Saved mark = " + record.get());
    }
    // Output (JDK 25)
    // Previous value = 72.5
    // Saved mark = 86

    /* Common mistakes
     * Do not treat a box of Integer as a box of Number. An upper bound gives no
     * permission to insert an Integer. A lower bound gives no promise of an Integer
     * result.
     */
}
