/*
 * 095 | Try-with-resources
 * What: Try-with-resources declares a resource in parentheses and closes it when the block ends.
 * Why: Automatic closing prevents a forgotten close on a successful path or after an exception.
 * Run from this folder with JDK 25: javac T16_TryWithResources.java && java T16_TryWithResources
 * Java closes resources in reverse order before any matching catch runs.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;

public class T16_TryWithResources {
    public static void main(String[] args) throws IOException {
        saveNote();
        keepPartialLog();
        splitReports();
    }

    // A fresh file protects existing work. Remove it when this JVM exits.
    private static File temporaryFile() throws IOException {
        File file = File.createTempFile("cse110-", ".txt");
        file.deleteOnExit();
        return file;
    }

    // Read back small UTF-8 examples after closing the writer.
    private static String contents(File file) throws IOException {
        return new String(Files.readAllBytes(file.toPath()), "UTF-8");
    }

    // Example 1 - Close automatically after success
    private static void saveNote() throws IOException {
        File note = temporaryFile();
        try (PrintWriter out = new PrintWriter(note, "UTF-8")) {
            out.println("Meeting at noon");
        }
        System.out.print(contents(note)); // The writer is closed.
    }
    // Output (JDK 25)
    // Meeting at noon

    // Example 2 - Close even when conversion fails
    // Sample input: "bad"
    private static void keepPartialLog() throws IOException {
        File log = temporaryFile();
        try (PrintWriter out = new PrintWriter(log, "UTF-8")) {
            out.println("Import started");
            out.println(Integer.parseInt("bad"));
        } catch (NumberFormatException problem) {
            // The first line is already flushed when this handler runs.
            System.out.print(contents(log));
            System.out.println("Import stopped");
        }
    }
    // Output (JDK 25)
    // Import started
    // Import stopped

    // Example 3 - Manage two writers together
    private static void splitReports() throws IOException {
        File passed = temporaryFile();
        File review = temporaryFile();
        try (PrintWriter good = new PrintWriter(passed, "UTF-8");
             PrintWriter low = new PrintWriter(review, "UTF-8")) {
            for (int score : new int[] {45, 81}) {
                if (score >= 50) {
                    good.println(score);
                } else {
                    low.println(score);
                }
            }
        } // low closes first, then good.
        System.out.print("Pass " + contents(passed));
        System.out.print("Review " + contents(review));
    }
    // Output (JDK 25)
    // Pass 81
    // Review 45

    /* Common mistakes
     * Do not reuse a closed writer. Automatic closing does not undo text already written
     * if the task fails.
     */
}
