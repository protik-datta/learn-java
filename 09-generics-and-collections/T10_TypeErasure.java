/*
 * 108 | Type erasure
 * What: Type erasure is how Java translates generic code into code that uses ordinary runtime types.
 * Why: Erasure lets different type arguments share one compiled class and lets older code use it.
 * Run from this folder with JDK 25: javac T10_TypeErasure.java && java T10_TypeErasure
 * Uses T04_GenericBox.java from this folder.
 */
public class T10_TypeErasure {
    public static void main(String[] args) {
        compareBoxClasses();
        inspectValues();
        readDestination();
    }

    // Example 1 - Compare two runtime classes
    private static void compareBoxClasses() {
        T04_GenericBox<String> text = new T04_GenericBox<>("West");
        T04_GenericBox<Integer> count = new T04_GenericBox<>(8);
        // getClass() reports the class of the box itself.
        System.out.println(text.getClass() == count.getClass());
        System.out.println(text.getClass().getSimpleName());
    }
    // Output (JDK 25)
    // true
    // T04_GenericBox

    // Example 2 - Look inside the boxes
    private static void inspectValues() {
        T04_GenericBox<String> gate = new T04_GenericBox<>("West");
        T04_GenericBox<Integer> seats = new T04_GenericBox<>(8);
        // These calls inspect the stored objects.
        System.out.println(gate.get().getClass().getSimpleName());
        System.out.println(seats.get().getClass().getSimpleName());
    }
    // Output (JDK 25)
    // String
    // Integer

    // Example 3 - Use a typed result after erasure
    private static void readDestination() {
        T04_GenericBox<String> trip = new T04_GenericBox<>("Dhaka");
        // The erased getter returns Object. The compiler inserts a String cast here.
        String city = trip.get();
        // trip.set(100); // Rejected before erasure.
        System.out.println("Destination length = " + city.length());
    }
    // Output (JDK 25)
    // Destination length = 5

    /* Common mistakes
     * Do not expect a separate runtime class for each type argument. Erasure does not
     * turn the stored object into an object of a different class.
     */
}
