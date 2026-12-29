// Topic - 006 | Basic strings and text comparison
// What - A String stores text. equals() compares the characters in two strings.
// Why - Programs need text for names, messages, and records, and must compare that text
// correctly.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes Strings.java
// Run - java -cp /tmp/learn-java-classes Strings
// Create the output directory first. See JavaAndTools for Windows commands.

// String is a reference type, not one of the eight primitive types. Use double quotes around
// a text literal. A char uses single quotes and holds one UTF-16 code unit.
// The + operator concatenates text. Concatenation means joining values into one string.
// Evaluation goes from left to right for a chain of + operations.
// Use \n for a newline, \t for a tab, \" for a double quote, and \\ for a backslash inside a
// string literal.
// Use first.equals(second) to compare text content. It returns true when the characters
// match exactly, including case. The dot calls an operation supplied by String. Methods are
// taught in Folder 03.
// The == operator compares whether two references point to the same object. It cannot
// reliably test text content. Identical literals may share an object, which can make ==
// appear to work.
// new String("Asha") creates a separate String object for this demonstration. Object
// creation is taught in Folder 04. The numeric and reference == operator is introduced
// briefly here and revisited in RelationalAndLogical.
// An empty string "" contains no characters. null means no object. Calling equals on null
// fails, so comparing from a known literal such as "yes".equals(answer) avoids that issue.

public class Strings {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        joinText();
        compareNames();
        checkBlankAnswers();
    }

    // Example 1
    static void joinText() {
        // Simple example: join text and show escape sequences.
        String name = "Asha";
        char initial = 'A';
        System.out.println("Hello, " + name);
        System.out.println("Initial: " + initial);
        System.out.println("Line one\nLine two");
        System.out.println("She said \"Hi\".");
        System.out.println("Folder: C:\\Java");
    }
    // Output (JDK 25)
    // Hello, Asha
    // Initial: A
    // Line one
    // Line two
    // She said "Hi".
    // Folder: C:\Java

    // Example 2
    static void compareNames() {
        // Real-life example: compare a typed name with a stored name.
        String storedName = "Asha";
        String typedName = new String("Asha"); // Separate object, same text.
        System.out.println("Same text: " + storedName.equals(typedName));
        System.out.println("Same object: " + (storedName == typedName));
        System.out.println("Same case: " + storedName.equals("asha"));
    }
    // Output (JDK 25)
    // Same text: true
    // Same object: false
    // Same case: false

    // Example 3
    static void checkBlankAnswers() {
        // A blank answer has zero characters. A missing answer has no String object.
        String blank = "";
        String missing = null;
        System.out.println("Blank is empty? " + "".equals(blank));
        System.out.println("Missing is empty? " + "".equals(missing));
    }
    // Output (JDK 25)
    // Blank is empty? true
    // Missing is empty? false
}

/*
Common mistakes
Do not use == to decide whether text matches.
String comparison using equals is case-sensitive.
Do not write String with a lowercase s.
Use an escape before a quote that belongs inside text.
*/
