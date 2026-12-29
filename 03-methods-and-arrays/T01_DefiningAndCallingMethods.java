/*
Topic  022 | Defining and calling methods
What   A method is a named block of code that runs when you call it.
Why    Give a repeated task one name so you can update its steps in one place.
Run    In this folder, use JDK 25.
       javac T01_DefiningAndCallingMethods.java
       java T01_DefiningAndCallingMethods

Declare a method inside the class, outside main. The declaration gives its name and the
body between braces. For these examples, static lets main call it directly and void
means it sends back no value.
The basic signature is the name and ordered parameter types. For a method with no
inputs, write the signature as drawLine(). The empty parentheses still belong in each
call.
Java starts in main. A call runs the method body and then continues at the next
statement. A method may call another method. Declaration order does not control the
order of the output.
*/
public class T01_DefiningAndCallingMethods {
    public static void main(String[] args) {
        // Example 1 - Draw a divider twice
        System.out.println("Example 1 - Draw a divider twice");
        drawLine();
        System.out.println("Methods");
        drawLine();
        // Output (JDK 25)
        // Example 1 - Draw a divider twice
        // ------
        // Methods
        // ------

        // Example 2 - Print a library notice
        System.out.println("Example 2 - Print a library notice");
        printHours();
        System.out.println("Bring your student ID.");
        // Output (JDK 25)
        // Example 2 - Print a library notice
        // Campus library
        // Open from 9 AM to 5 PM
        // Bring your student ID.

        // Example 3 - Reuse one receipt heading
        System.out.println("Example 3 - Reuse one receipt heading");
        printHeading();
        System.out.println("Tea   20");
        printHeading();
        System.out.println("Rice  60");
        // Output (JDK 25)
        // Example 3 - Reuse one receipt heading
        // Campus Cafe
        // Item  Tk
        // Tea   20
        // Campus Cafe
        // Item  Tk
        // Rice  60

        // Example 4 - Put the lab steps in order
        System.out.println("Example 4 - Put the lab steps in order");
        openLab();
        System.out.println("Start the exercise.");
        // Output (JDK 25)
        // Example 4 - Put the lab steps in order
        // Sign in.
        // Check the keyboard.
        // Check the mouse.
        // Start the exercise.
    }

    // Example 1
    static void drawLine() {
        System.out.println("------");
    }

    // Example 2
    static void printHours() {
        System.out.println("Campus library");
        System.out.println("Open from 9 AM to 5 PM");
    }

    // Example 3
    static void printHeading() {
        System.out.println("Campus Cafe");
        System.out.println("Item  Tk");
    }

    // Example 4
    static void openLab() {
        System.out.println("Sign in.");
        checkEquipment(); // After this call, openLab finishes.
    }

    static void checkEquipment() {
        System.out.println("Check the keyboard.");
        System.out.println("Check the mouse.");
    }
}

/*
Common mistakes
Keep method declarations outside main. Put calls inside a method.
Writing a declaration alone produces no output. Include () and a semicolon in a call.
*/
