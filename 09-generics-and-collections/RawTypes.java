/*
 * 106 | Raw types
 * What: A raw type uses the name of a generic class without its type arguments.
 * Why: Java accepts raw types so older code can still use classes that later became generic.
 * Run from this folder with JDK 25: javac RawTypes.java && java RawTypes
 * Uses GenericBox.java from this folder.
 * To see both warning types, compile with javac -Xlint:rawtypes,unchecked RawTypes.java
 */
public class RawTypes {
    public static void main(String[] args) {
        readLegacyValue();
        showUnsafeWrite();
        useWildcardView();
        keepTicketTyped();
    }

    // Before generics, code used class names without type arguments.
    private static Object legacyRead(GenericBox box) {
        return box.get(); // Without a type argument the getter returns Object.
    }

    // Example 1 - Read a box through an old method
    private static void readLegacyValue() {
        GenericBox<String> label = new GenericBox<String>("Desk A");
        Object result = legacyRead(label);
        System.out.println(result);
    }
    // Output (JDK 25)
    // Desk A

    // Example 2 - See where an unsafe write fails
    private static void showUnsafeWrite() {
        GenericBox<String> ticket = new GenericBox<>("Gate B");
        GenericBox raw = ticket; // Same box, but the raw alias omits String.
        raw.set(42); // Intentional unchecked warning. This puts an Integer in the box.
        try {
            String gate = ticket.get(); // Java checks the promised type on this read.
            System.out.println(gate);
        } catch (ClassCastException problem) {
            System.out.println("Cannot read the gate as text");
        }
    }
    // Output (JDK 25)
    // Cannot read the gate as text

    // Example 3 - Use a parameterized wildcard view
    private static void useWildcardView() {
        GenericBox<String> ticket = new GenericBox<String>("Gate B");
        GenericBox<?> view = ticket; // Same object, with its element type hidden.
        // view.set(42); // Compile error: the wildcard view cannot safely accept a value.
        System.out.println(view.get());
    }
    // Output (JDK 25)
    // Gate B

    // Example 4 - Check a ticket update at compile time
    private static void keepTicketTyped() {
        GenericBox<String> ticket = new GenericBox<String>("Gate A");
        // ticket.set(42); // Compile error. This prevents the bad write.
        ticket.set("Gate B");
        System.out.println("Board at " + ticket.get());
    }
    // Output (JDK 25)
    // Board at Gate B

    /* Common mistakes
     * Raw and Object have different meanings. A box of Object explicitly accepts several
     * types. A raw reference drops checks. A wildcard reference keeps the type unknown
     * while preventing unsafe writes.
     */
}
