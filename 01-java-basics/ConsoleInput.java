// Topic - 011 | Console input using Scanner
// What - Scanner reads typed values from the console.
// Why - Input allows the same program to work with different user-supplied data.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes ConsoleInput.java
// Run - java -cp /tmp/learn-java-classes ConsoleInput
// Create the output directory first. See JavaAndTools for Windows commands.

// import java.util.Scanner lets this file use the short class name Scanner.
// new Scanner(System.in) creates a reader for keyboard input. new creates an object and the
// dot calls a method. Objects and methods are taught fully in later folders.
// nextInt reads an integer token. nextDouble reads a decimal token. next reads a word ending
// at whitespace. nextLine reads the rest of the current line without its line ending.
// After reading a number, the line ending is still waiting. Call nextLine once to consume
// the rest of that line before reading a new full line.
// This example uses java.util.Locale.US so decimal input uses a dot. Type 12.5, not 12,5.
// The example expects the shown input types. Invalid numeric input causes an exception.
// Validation and exception handling are taught later.
// Closing this Scanner also closes System.in. Close it only after all console input for this
// program is finished. Each lesson runs as a separate process.

import java.util.Scanner; // Import makes Scanner available by its short name.

public class ConsoleInput {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        Scanner input = new Scanner(System.in); // Read from the keyboard.
        input.useLocale(java.util.Locale.US); // Decimal input uses a dot.
        readNumbers(input);
        readStudent(input);
        readSameLine();
        input.close(); // No more keyboard input is needed in this program.
    }

    // Example 1
    // Sample input
    // 19
    // 12.5
    static void readNumbers(Scanner input) {
        // Simple example: read an integer and a decimal number.
        System.out.println("Enter your age:");
        int age = input.nextInt();
        System.out.println("Enter your travel cost (use a dot):");
        double cost = input.nextDouble();
        System.out.println("Age: " + age);
        System.out.println("Travel cost: " + cost);
    }
    // Output (JDK 25)
    // Enter your age:
    // Enter your travel cost (use a dot):
    // Age: 19
    // Travel cost: 12.5

    // Example 2
    // Sample input
    // CSE110
    // Asha Rahman
    static void readStudent(Scanner input) {
        // Real-life example: collect a course code and a student's full name.
        System.out.println("Enter one course code:");
        String course = input.next();
        input.nextLine(); // Consume the rest of the course-code line.
        System.out.println("Enter your full name:");
        String fullName = input.nextLine();
        System.out.println("Student: " + fullName);
        System.out.println("Course: " + course);
    }
    // Output (JDK 25)
    // Enter one course code:
    // Enter your full name:
    // Student: Asha Rahman
    // Course: CSE110

    // Example 3
    static void readSameLine() {
        // Sample input is built in. The item name follows the quantity on the same line.
        Scanner order = new Scanner("3 blue pens");
        int quantity = order.nextInt();
        String item = order.nextLine(); // Keep the space before "blue".
        System.out.println("Order for " + quantity + item);
        order.close();
    }
    // Output (JDK 25)
    // Order for 3 blue pens
}

/*
Common mistakes
next reads one word, so use nextLine for a name containing spaces.
Do not forget the leftover line ending after token input.
Type a numeric value when nextInt or nextDouble expects one.
Do not close the reader before the final input.
*/
