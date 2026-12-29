// Topic - 001 | Course overview and programming fundamentals
// What - Programming means writing ordered instructions that a computer can run.
// Why - A clear set of steps helps you turn a real problem into a working program.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes CourseAndProgramming.java
// Run - java -cp /tmp/learn-java-classes CourseAndProgramming
// Create the output directory first. See JavaAndTools for Windows commands.

// CSE110 introduces object-oriented programming in Java. It has 3 theory credits and 1.5 lab
// credits. The outline assumes CSE103, but these lessons explain the basics needed here.
// The goal is to design and test Java programs that solve real problems using objects.
// For 13 weeks, spend three hours a week in theory and three in the lab. In the lab,
// run a solution, compare its results with your prediction and explain any differences.
// The course moves from Java basics to objects, inheritance, interfaces, exceptions, files,
// generics, threads, nested classes, lambdas, and a JavaFX project. JDBC is optional.
// Input is the information supplied. Processing works with that information. Output is the
// result.
// Before coding, identify what is given, what must be calculated, and what result is needed.
// Start with this file, then read lessons 002-012 in checklist order. Attempt Practice.java before reading
// Solutions.java.
// To start from zero, install JDK 25 as explained in JavaAndTools. The commands below compile outside
// the repository. Open a terminal in this folder. On macOS/Linux create the output folder
// with mkdir -p /tmp/learn-java-classes. On Windows use mkdir "%TEMP%\learn-java-classes"
// and replace /tmp/learn-java-classes in commands with "%TEMP%\learn-java-classes".
// The class and main lines are our starter structure, explained in FirstProgram.
// System.out.println displays a line of text. Quoted text is explained in Strings.

public class CourseAndProgramming {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        showSteps();
        showPenBill();
        findMissingSeats();
    }

    // Example 1
    static void showSteps() {
        // Simple example: instructions run from top to bottom.
        System.out.println("Input -> Processing -> Output");
    }
    // Output (JDK 25)
    // Input -> Processing -> Output

    // Example 2
    static void showPenBill() {
        // Real-life example: a shop calculates the cost of two pens.
        System.out.println("Input: 2 pens, 10 taka each");
        System.out.println("Processing: 2 times 10");
        System.out.println("Output: 20 taka");
    }
    // Output (JDK 25)
    // Input: 2 pens, 10 taka each
    // Processing: 2 times 10
    // Output: 20 taka

    // Example 3
    static void findMissingSeats() {
        // The question asks how many seats are still free. Ignore the room number.
        System.out.println("Room 12 has 30 seats and 24 students.");
        System.out.println("Subtract the student count from the seat count.");
        System.out.println("6 seats are free.");
    }
    // Output (JDK 25)
    // Room 12 has 30 seats and 24 students.
    // Subtract the student count from the seat count.
    // 6 seats are free.
}

/*
 * Common mistakes
 * Computers follow the written steps, so unclear or missing steps produce wrong
 * results.
 * Typing a calculation inside quotes only displays it as text.
 */
