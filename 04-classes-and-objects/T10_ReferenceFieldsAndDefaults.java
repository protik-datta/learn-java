/*
Topic  042 | Reference fields and defaults
What   Java gives each field an initial value before field initializers and constructor code run.
Why    Knowing these values helps you spot a missing assignment before using an object.
Run    In this folder, use JDK 25.
       javac T10_ReferenceFieldsAndDefaults.java
       java T10_ReferenceFieldsAndDefaults
*/

public class T10_ReferenceFieldsAndDefaults {
    public static void main(String[] args) {
        showPrimitiveDefaults();
        initializeLocals();
        assignARoom();
    }

    // Example 1 - Display default values of primitive fields
    static void showPrimitiveDefaults() {
        // With no initializers, these fields keep the defaults assigned by Java.
        T10Record record = new T10Record();
        System.out.println("Count = " + record.count);
        System.out.println("Cost = " + record.cost);
        System.out.println("Active = " + record.active);
        // Cast to int to make the invisible zero character visible.
        System.out.println("Grade code = " + (int) record.grade);
        System.out.println("Digit code = " + (int) '0');
    }
    // Output (JDK 25)
    // Count = 0
    // Cost = 0.0
    // Active = false
    // Grade code = 0
    // Digit code = 48

    // Example 2 - Assign local variables before reading them
    static void initializeLocals() {
        int count;
        String label;
        // System.out.println(count); // Compile error because count has no value yet.
        // System.out.println(label); // The same rule applies to a local reference.
        count = 2;
        label = "Guests";
        System.out.println(label + " = " + count);
    }
    // Output (JDK 25)
    // Guests = 2

    // Example 3 - Check a reference field before following it
    static void assignARoom() {
        T10Booking booking = new T10Booking();
        if (booking.room == null) { // The booking exists but has no room yet.
            System.out.println("Waiting for a room");
        }
        booking.room = new T10Room();
        System.out.println("Assigned room " + booking.room.number);
    }
    // Output (JDK 25)
    // Waiting for a room
    // Assigned room 204
}

class T10Record {
    int count;
    double cost;
    boolean active;
    char grade;
}

class T10Booking {
    T10Room room; // A reference field starts at null.
}

class T10Room {
    int number = 204;
}

/*
Common mistakes
The zero character is invisible. Convert it to int to check its code.
A null reference and an empty string are different. Calling a method on null throws
NullPointerException.
Reading an unassigned local variable causes a compile error.
*/
