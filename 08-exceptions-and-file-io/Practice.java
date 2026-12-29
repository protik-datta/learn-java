/*
 * Practice | Exceptions and file I/O
 * Run from this folder with JDK 25: javac Practice.java && java Practice
 * Solve each problem with its sample values. Use fresh temporary files only.
 * Questions 1-6 are easy. Questions 7-12 are medium.
 */
public class Practice {
    public static void main(String[] args) {

        // Use instanceof to classify an IOException and a sample Error as Exception or Error.
        // Which object requires a catch or declaration if thrown?
        System.out.println("Question 1 - Two branches");

        // Divide 120 by group sizes 0 and 3. Catch integer division by zero and continue with
        // the next group.
        System.out.println("Question 2 - Share a bill");

        // For "A", "105" and "85", catch a bad integer and use an if statement to check the
        // range 0 to 100.
        System.out.println("Question 3 - Validate a mark");

        // Look up seats "X", "2" and "0" in the one-name array {"Mina"}. Handle a bad number
        // and a bad index separately.
        System.out.println("Question 4 - Choose a handler");

        // Write a method that declares IOException and throws it for an offline service. Call
        // it with false and print its message in the caller.
        System.out.println("Question 5 - Pass a checked failure");

        // Try to convert "7" and "bad" to integers. Print the result or a warning, then print
        // Done from finally for each entry.
        System.out.println("Question 6 - Trace cleanup");

        // Convert "six" to a quantity. Wrap the conversion failure in an
        // IllegalArgumentException. Print the new message and test the cause type.
        System.out.println("Question 7 - Keep the cause");

        // Under a fresh temporary directory, create term/lab in one call. Report success and
        // confirm both paths are directories.
        System.out.println("Question 8 - Prepare folders");

        // Create an empty temporary file inside a new temporary folder. Rename it to done.txt,
        // check its length, then delete the file and folder. Report each result.
        System.out.println("Question 9 - Rename and clean up");

        // Write 60, 70 and 95 on separate lines with PrintWriter. Reopen the temporary file
        // with Scanner and print the sum. Close both automatically.
        System.out.println("Question 10 - Save and total marks");

        // Use the sample file "18\nMina Roy\n10 absent 20\n". Read the ID and full name, then
        // sum the integer tokens, skipping other words.
        System.out.println("Question 11 - Read a mixed record");

        // Copy "Lab A\nHall B\nLab A\n" to another temporary file. Replace every "Lab A" with
        // "Lab C". Check all three saved lines and the end of the file.
        System.out.println("Question 12 - Update a notice");
    }
    // Output (JDK 25)
    // Question 1 - Two branches
    // Question 2 - Share a bill
    // Question 3 - Validate a mark
    // Question 4 - Choose a handler
    // Question 5 - Pass a checked failure
    // Question 6 - Trace cleanup
    // Question 7 - Keep the cause
    // Question 8 - Prepare folders
    // Question 9 - Rename and clean up
    // Question 10 - Save and total marks
    // Question 11 - Read a mixed record
    // Question 12 - Update a notice
}
