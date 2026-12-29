/*
 * 109 | Generic restrictions
 * What: Java limits how type parameters can be used in declarations, object creation and runtime checks.
 * Why: These rules prevent ambiguous methods and checks that cannot be performed after erasure.
 * Run from this folder with JDK 25: javac T11_GenericRestrictions.java && java T11_GenericRestrictions
 * Uses T04_GenericBox.java from this folder.
 */
class T11Label<T> {
    // static T latest; // A shared field cannot use the class type parameter.
    static int count; // One counter for all labels.
    T value; // Each label has its own value.

    T11Label(T value) {
        this.value = value;
        count++;
    }
}

public class T11_GenericRestrictions {
    public static void main(String[] args) {
        useAWrapper();
        supplyObjects();
        identifyParcel();
        printDispatch();
    }

    // Example 1 - Replace a primitive type argument
    private static void useAWrapper() {
        // T04_GenericBox<int> wrong = new T04_GenericBox<>(7); // Use a reference type.
        T04_GenericBox<Integer> id = new T04_GenericBox<>(7);
        System.out.println("ID = " + id.get());
    }
    // Output (JDK 25)
    // ID = 7

    private static <T> void storeFirst(T[] slots, T value) {
        // T made = new T(); // Cannot construct the unknown type.
        // T[] other = new T[2]; // Cannot create an array of T.
        slots[0] = value; // The caller supplies at least one slot.
    }

    // Example 2 - Let the caller create the value and array
    private static void supplyObjects() {
        String[] rooms = new String[2]; // The caller knows the component type.
        storeFirst(rooms, "Lab A");
        System.out.println(rooms[0]);
    }
    // Output (JDK 25)
    // Lab A

    // Example 3 - Check the box and its contents separately
    private static void identifyParcel() {
        Object parcel = new T04_GenericBox<>("Book");
        // boolean text = parcel instanceof T04_GenericBox<String>; // Type argument erased.
        if (parcel instanceof T04_GenericBox<?>) {
            T04_GenericBox<?> box = (T04_GenericBox<?>) parcel;
            System.out.println("Item is text = " + (box.get() instanceof String));
        }
    }
    // Output (JDK 25)
    // Item is text = true

    // These would both erase to print(T11Label).
    // private static void print(T11Label<String> label) { }
    // private static void print(T11Label<Integer> label) { }

    // One method can handle both kinds.
    private static void printLabel(T11Label<?> label) {
        System.out.println(label.value);
    }

    // Example 4 - Share a counter and avoid an erased overload
    private static void printDispatch() {
        T11Label<String> route = new T11Label<>("North");
        T11Label<Integer> bin = new T11Label<>(4);
        printLabel(route);
        printLabel(bin);
        System.out.println("Labels made = " + T11Label.count);
    }
    // Output (JDK 25)
    // North
    // 4
    // Labels made = 2

    /* Common mistakes
     * Declaring T[] is legal. Creating new T[3] is illegal. Changing only the type
     * arguments of a box parameter does not create a distinct overload.
     */
}
