// Topic - 003 | First Java program
// What - A Java program starts running at its main method.
// Why - The basic structure gives Java a clear place to begin executing your instructions.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes FirstProgram.java
// Run - java -cp /tmp/learn-java-classes FirstProgram
// Create the output directory first. See JavaAndTools for Windows commands.

// Save this file with its exact name, including .java. The public class name must match the
// filename. Java is case-sensitive.
// public class declares the program container. Classes are taught fully in Folder 04.
// public static void main(String[] args) is the entry point. public allows access, static
// lets Java call it without creating an object, and void means it returns no value. String[]
// args holds command-line text. Methods and arrays are taught in Folder 03.
// Braces group the class and method bodies. Each statement below ends with a semicolon.
// Indentation makes these groups easier to see.
// System.out.println(...) prints a value and moves to a new line. Text is written inside
// double quotes.
// A // comment ends at the end of a line. A /* comment */ can cover several lines. A /**
// documentation comment */ documents a declaration. Comments do not execute.
// Compile first using javac -d to keep .class files outside the repo. Run using java -cp to
// tell Java where the compiled file is. See JavaAndTools for the Windows path alternative.
// A missing semicolon or mismatched brace causes a compilation error. Read the filename and
// line number in the compiler message, correct the source, and compile again.

public class FirstProgram {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        printGreeting();
        printCampusNotice();
        fixMissingSemicolon();
    }

    // Example 1
    static void printGreeting() {
        // Simple example: print a greeting.
        System.out.println("Hello, Java!");
    }
    // Output (JDK 25)
    // Hello, Java!

    // Example 2
    static void printCampusNotice() {
        /* Real-life example: print a short campus notice. */
        System.out.println("Welcome to the programming lab.");
        System.out.println("Bring your student ID.");
    }
    // Output (JDK 25)
    // Welcome to the programming lab.
    // Bring your student ID.

    // Example 3
    static void fixMissingSemicolon() {
        // The first line would fail to compile. Only the corrected line runs.
        // System.out.println("Lab starts at nine.")
        System.out.println("Lab starts at nine.");
    }
    // Output (JDK 25)
    // Lab starts at nine.
}

/*
Common mistakes
Writing Main instead of main changes the method name.
A missing closing quote or brace prevents compilation.
The public class name must match the file name exactly.
*/
