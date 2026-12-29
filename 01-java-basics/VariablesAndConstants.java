// Topic - 004 | Identifiers, variables, and constants
// What - A variable is a named place for a value. A constant keeps its assigned value.
// Why - Names make stored information understandable and let a program reuse values.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes VariablesAndConstants.java
// Run - java -cp /tmp/learn-java-classes VariablesAndConstants
// Create the output directory first. See JavaAndTools for Windows commands.

// A declaration gives a variable a type and a name. int stores a whole number, explained
// with the other types in PrimitiveTypes. Initialization supplies the first value. Assignment can later
// replace it.
// An identifier names a class or variable. It cannot begin with a digit, contain spaces, or
// be a keyword such as class or int. Java letters, digits, underscore and dollar sign are
// permitted subject to the first-character rule. Use simple English letters and meaningful
// names here.
// Names are case-sensitive. Prefer lowerCamelCase for variables, UpperCamelCase for classes,
// and UPPER_SNAKE_CASE for constants.
// Keywords, true, false, null and a lone underscore (_) cannot be identifiers.
// final prevents reassignment after initialization. Give a local variable a value before
// reading it.
// The + sign between text and a value joins them for printing. Strings explains this use.

public class VariablesAndConstants {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        updateAge();
        showCapacity();
        trackCaseSensitiveNames();
    }

    // Example 1
    static void updateAge() {
        // Simple example: declare, assign, and replace a value.
        int age;
        age = 18;
        System.out.println("Age: " + age);
        age = 19;
        System.out.println("New age: " + age);
    }
    // Output (JDK 25)
    // Age: 18
    // New age: 19

    // Example 2
    static void showCapacity() {
        // Real-life example: a classroom has a fixed capacity.
        final int MAX_SEATS = 30;
        int bookedSeats = 12;
        System.out.println("Capacity: " + MAX_SEATS);
        System.out.println("Booked: " + bookedSeats);
    }
    // Output (JDK 25)
    // Capacity: 30
    // Booked: 12

    // Example 3
    static void trackCaseSensitiveNames() {
        // These names are different to Java. Use clearer names in your own programs.
        int room = 12;
        int Room = 21;
        System.out.println("room = " + room);
        System.out.println("Room = " + Room);
    }
    // Output (JDK 25)
    // room = 12
    // Room = 21
}

/*
Common mistakes
Do not read an uninitialized local variable.
Do not assign a second value to a final variable.
Do not use a keyword or start a name with a digit.
*/
