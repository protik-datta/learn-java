// Topic - Practice | Questions 01-10
// What - These exercises practise topics 013-021.
// Why - Writing and tracing code checks whether you understand its execution order.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow Practice.java
// Run - java -cp /tmp/learn-java-control-flow Practice
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// Answer in scratch .java files outside the repository. Use the main structure already
// taught. The runner below displays instructions. Match each question with its number in
// Solutions.java.
// Q01 (Easy). Write an if that prints Positive only when number is greater than 0. Use
// number = 5. Explain what would happen for 0.
// Q02 (Easy). For mark = 49, use if-else to print Pass for marks at least 50 and Retry
// otherwise. Then choose the same text with a ternary expression.
// Q03 (Easy). Use an else-if ladder for feedback: Strong at 80 or above, Satisfactory at
// 50 or above, Practice below 50. Use mark = 80. Assume marks are from 0 to 100.
// Q04 (Medium). Use nested conditions for lab entry. If booked, check hasId and print
// Enter or Show ID. Otherwise print Book first. Use booked = false and hasId = true.
// Q05 (Easy). Use switch for choice = 0. Print Tea for 1, Water for 2, Unknown otherwise.
// Prevent accidental fall-through. Explain the role of break.
// Q06 (Easy). Use while to print 1, 2, 3. Explain what happens if the counter update is
// removed.
// Q07 (Easy). Start count at 5. Use do-while to print count, increase it, and repeat while
// count < 3. Explain the one printed value.
// Q08 (Medium). Use for to sum 1 through 5. Then print a descending countdown from 3
// through 1.
// Q09 (Medium). Loop from 1 through 5. Skip 2 using continue and stop at 4 using break.
// Print the remaining values.
// Q10 (Medium). Use nested loops to print three rows containing 12, then two rows
// containing ***. Explain which loop controls rows.

public class Practice {
    public static void main(String[] args) {
        // Simple example: display the exercise count.
        System.out.println("10 control-flow questions are listed above.");
        // Real-life example: follow the practice order for a lab session.
        System.out.println("Try the questions, run your answers, then read Solutions.java.");
    }
}

/*
Common mistakes
Trace boundary values by hand as well as checking the given sample.
Do not read the solutions before attempting the questions.

Expected output (captured using JDK 25; typed input is not echoed)
10 control-flow questions are listed above.
Try the questions, run your answers, then read Solutions.java.
*/
