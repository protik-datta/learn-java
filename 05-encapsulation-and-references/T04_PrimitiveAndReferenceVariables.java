/*
Topic  048 | Primitive and reference variables
What   A primitive variable stores a value such as 7. A reference variable can point to an object or hold null.
Why    Knowing what an assignment copies helps you predict which changes another variable can see.
Run    In this folder, use JDK 25.
       javac T04_PrimitiveAndReferenceVariables.java
       java T04_PrimitiveAndReferenceVariables
*/

public class T04_PrimitiveAndReferenceVariables {
    public static void main(String[] args) {
        copyNumber();
        shareCounter();
        clearSelection();
    }

    // Example 1 - Copy a primitive value
    static void copyNumber() {
        int first = 7;
        int second = first;
        second++; // Only the copy changes.
        System.out.println("Numbers = " + first + ", " + second);
    }
    // Output (JDK 25)
    // Numbers = 7, 8

    // Example 2 - Copy a reference to one counter
    static void shareCounter() {
        T04Counter first = new T04Counter();
        T04Counter second = first; // No new object here.
        second.value++;
        System.out.println("Counter readings = " + first.value + ", " + second.value);
    }
    // Output (JDK 25)
    // Counter readings = 8, 8

    // Example 3 - Clear a selection while keeping the booking
    static void clearSelection() {
        T04Booking saved = new T04Booking();
        T04Booking selected = saved;
        selected = null; // The saved reference still leads to the booking.
        if (selected == null) {
            System.out.println("Nothing selected");
        }
        System.out.println("Saved seat = " + saved.seat);
    }
    // Output (JDK 25)
    // Nothing selected
    // Saved seat = 14
}

class T04Counter {
    int value = 7;
}

class T04Booking {
    int seat = 14;
}

/*
Common mistakes
Copying a reference does not duplicate an object. Count the new expressions that run.
A null reference cannot reach any fields. A separate reference may still reach the
original object.
*/
