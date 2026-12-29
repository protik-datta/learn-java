/*
 * 100 | Generics and their benefits
 * What: Generics let one declaration work with types chosen by the programmer.
 * Why: The compiler can catch wrong values early. A clear type also makes code easier to read.
 * Run from this folder with JDK 25: javac T02_GenericsBenefits.java && java T02_GenericsBenefits
 */
// For now, use this slot as given. Its type argument sets the type of value.
class T02Slot<T> { T value; }

public class T02_GenericsBenefits {
    public static void main(String[] args) {
        readAnObject();
        checkText();
        reportOrder();
    }

    // Example 1 - Read through Object
    private static void readAnObject() {
        Object entry = "Rafi"; // Object could also hold a number.
        String name = (String) entry; // The programmer must check or cast.
        System.out.println(name);
    }
    // Output (JDK 25)
    // Rafi

    // Example 2 - Let the compiler check a write
    private static void checkText() {
        T02Slot<String> name = new T02Slot<String>();
        name.value = "Mina";
        // name.value = 12; // Compile error. This slot accepts text.
        System.out.println(name.value.length()); // No cast needed.
    }
    // Output (JDK 25)
    // 4

    // Example 3 - Read an order label and quantity
    private static void reportOrder() {
        T02Slot<String> item = new T02Slot<String>();
        T02Slot<Integer> quantity = new T02Slot<Integer>();
        item.value = "Pencils";
        quantity.value = 6;
        // The two types say which value can take part in arithmetic.
        System.out.println(item.value + " left = " + (quantity.value - 1));
    }
    // Output (JDK 25)
    // Pencils left = 5

    /* Common mistakes
     * An Object reference does not promise a String. A cast can fail. Choose the intended
     * type instead of making every slot accept Object.
     */
}
