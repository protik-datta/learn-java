/*
 * 102 | Defining generic classes
 * What: A generic class declares a type parameter such as T after its name.
 * Why: The field, constructor, getter and setter can all agree on one type.
 * Run from this folder with JDK 25: javac T04_GenericBox.java && java T04_GenericBox
 */
public class T04_GenericBox<T> {
    // T names the type chosen for this box.
    private T value;

    public T04_GenericBox(T initial) {
        value = initial;
    }

    public T get() {
        return value;
    }

    public void set(T replacement) {
        value = replacement;
    }

    public static void main(String[] args) {
        readInitialValue();
        updateStock();
        changePickupPoint();
    }

    // Example 1 - Use the constructor and getter
    private static void readInitialValue() {
        T04_GenericBox<String> greeting = new T04_GenericBox<>("Hello");
        String text = greeting.get(); // T stands for String here.
        System.out.println(text);
    }
    // Output (JDK 25)
    // Hello

    // Example 2 - Replace the value through a setter
    private static void updateStock() {
        T04_GenericBox<Integer> stock = new T04_GenericBox<>(10);
        stock.set(stock.get() - 2); // Read, subtract and store the new count.
        // stock.set("eight"); // Compile error. The setter requires an Integer.
        System.out.println("In stock = " + stock.get());
    }
    // Output (JDK 25)
    // In stock = 8

    // Example 3 - Keep two orders independent
    private static void changePickupPoint() {
        T04_GenericBox<String> first = new T04_GenericBox<>("Gate A");
        T04_GenericBox<String> second = new T04_GenericBox<>("Gate B");
        first.set("Gate C"); // Only the first order changes.
        System.out.println("First pickup = " + first.get());
        System.out.println("Second pickup = " + second.get());
    }
    // Output (JDK 25)
    // First pickup = Gate C
    // Second pickup = Gate B

    /* Common mistakes
     * Declare T before using it. Do not repeat <T> on the constructor name. A setter for
     * a String box cannot take a number.
     */
}
