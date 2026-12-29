// Topic - 012 | Elementary programming problems
// What - An elementary program reads or stores input, calculates a result, and displays it.
// Why - Breaking a problem into these steps makes formulas easier to implement and check.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes ElementaryProblems.java
// Run - java -cp /tmp/learn-java-classes ElementaryProblems
// Create the output directory first. See JavaAndTools for Windows commands.

// For each problem, list the inputs, choose types, write the formula, and decide what output
// is useful.
// Use a whole-number type for counts. Use double when fractional values are needed. Keep
// units consistent.
// Write the calculation using parentheses where needed. Use a decimal divisor when an
// average should have a fractional result.
// Check the result by hand for at least one small input. A program can compile and still
// calculate the wrong answer.
// The rectangle example uses fixed values. The marks example reads three numbers. Use values
// from 0 through 100 here. Input validation is taught in later folders.
// The main structure, types, operators, output, and Scanner have already been introduced in
// lessons 003-011.

import java.util.Scanner; // Import makes Scanner available by its short name.

public class ElementaryProblems {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        findDeskArea();
        averageMarks();
        convertMinutes();
    }

    // Example 1
    static void findDeskArea() {
        // Simple example: find the area of a rectangular desk.
        double width = 1.2; // Metres.
        double height = 0.5; // Metres.
        double area = width * height;
        System.out.printf(java.util.Locale.US, "Desk area: %.2f square metres%n", area);
    }
    // Output (JDK 25)
    // Desk area: 0.60 square metres

    // Example 2
    // Sample input
    // 70
    // 80
    // 90
    static void averageMarks() {
        // Real-life example: calculate the average of three exam marks.
        Scanner input = new Scanner(System.in);
        input.useLocale(java.util.Locale.US);
        System.out.println("Enter three marks from 0 to 100:");
        double first = input.nextDouble();
        double second = input.nextDouble();
        double third = input.nextDouble();
        double average = (first + second + third) / 3.0;
        System.out.printf(java.util.Locale.US, "Average mark: %.2f%n", average);
        input.close();
    }
    // Output (JDK 25)
    // Enter three marks from 0 to 100:
    // Average mark: 80.00

    // Example 3
    static void convertMinutes() {
        // Use whole minutes. Check by hand that 2 hours and 5 minutes make 125 minutes.
        int totalMinutes = 125;
        int hours = totalMinutes / 60;
        int minutes = totalMinutes % 60;
        System.out.println(hours + " h " + minutes + " min");
    }
    // Output (JDK 25)
    // 2 h 5 min
}

/*
Common mistakes
Check the formula before blaming Java for an incorrect result.
Use matching units for measurements.
Do not accidentally divide only the final mark by three.
Do not use integer division when a fractional result is required.
*/
