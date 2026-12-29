// Topic - 008 | Relational and logical operators
// What - A comparison produces a boolean value. Logical operators combine or reverse boolean
// values.
// Why - Conditions let a program decide whether rules such as an age limit are satisfied.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes RelationalAndLogical.java
// Run - java -cp /tmp/learn-java-classes RelationalAndLogical
// Create the output directory first. See JavaAndTools for Windows commands.

// Use == and != to compare primitive values for equality and inequality. For String content
// use equals, as taught in Strings.
// Use >, <, >=, and <= for greater than, less than, greater than or equal, and less than or
// equal.
// && gives true only when both conditions are true. || gives true when at least one
// condition is true. ! reverses true and false.
// && skips the right condition if the left is false. || skips the right condition if the
// left is true. This is short-circuit evaluation.
// Use parentheses around comparisons when combining them. Conditions will control branches
// in Folder 02.

public class RelationalAndLogical {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        compareValues();
        checkLabEntry();
        checkLibraryAccess();
    }

    // Example 1
    static void compareValues() {
        // Simple example: compare two whole numbers.
        int first = 5;
        int second = 3;
        System.out.println(first == second);
        System.out.println(first != second);
        System.out.println(first > second);
        System.out.println(first < second);
        System.out.println(first >= 5);
        System.out.println(second <= 3);
        System.out.println(true && false);
        System.out.println(first != second || second == 3);
        System.out.println(!true);
        int divisor = 0;
        // Division is skipped because the first condition is false.
        System.out.println((divisor != 0) && (10 / divisor > 1));
    }
    // Output (JDK 25)
    // false
    // true
    // true
    // false
    // true
    // true
    // false
    // true
    // false
    // false

    // Example 2
    static void checkLabEntry() {
        // Real-life example: an adult with an ID can enter a lab.
        int age = 19;
        boolean hasId = true;
        boolean eligible = (age >= 18) && hasId;
        System.out.println("Can enter: " + eligible);
    }
    // Output (JDK 25)
    // Can enter: true

    // Example 3
    static void checkLibraryAccess() {
        // Either pass works, but a suspended account blocks both.
        boolean studentPass = false;
        boolean guestPass = true;
        boolean suspended = false;
        boolean allowed = (studentPass || guestPass) && !suspended;
        System.out.println("Library access = " + allowed);
    }
    // Output (JDK 25)
    // Library access = true
}

/*
Common mistakes
Use == for numeric equality and = for assignment.
Write (age >= 18) && (age <= 25), not 18 <= age <= 25.
Use equals for text content.
Place the protective condition first when using short-circuit evaluation.
*/
