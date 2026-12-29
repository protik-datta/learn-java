/*
 * 098 | Replacing text in a file
 * What: Text replacement reads the source, substitutes matching text and saves the edited result.
 * Why: A separate output file lets you check the changes while keeping the original safe.
 * Run from this folder with JDK 25: javac T19_ReplacingText.java && java T19_ReplacingText
 * Read and write different files. Each output line ends with the system line separator.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class T19_ReplacingText {
    public static void main(String[] args) throws IOException {
        replaceRoom();
        replaceRepeatedWords();
        updateSchedule();
    }

    // A fresh file protects existing work. Remove it when this JVM exits.
    private static File temporaryFile() throws IOException {
        File file = File.createTempFile("cse110-", ".txt");
        file.deleteOnExit();
        return file;
    }

    // Write the stated sample input to a fresh file before reading it.
    private static File sampleFile(String text) throws IOException {
        File file = temporaryFile();
        try (PrintWriter out = new PrintWriter(file, "UTF-8")) {
            out.print(text);
        }
        return file;
    }

    // Use a new destination so opening the writer cannot erase the source.
    private static File replaceLines(File source, String find, String replacement)
            throws IOException {
        File result = temporaryFile();
        try (Scanner in = new Scanner(source, "UTF-8");
             PrintWriter out = new PrintWriter(result, "UTF-8")) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                // replace returns a new string and changes every literal match.
                out.println(line.replace(find, replacement));
            }
            if (in.ioException() != null) {
                throw in.ioException();
            }
            if (out.checkError()) {
                throw new IOException("Could not write the replacement");
            }
        }
        return result;
    }

    // Example 1 - Check one changed line
    // Sample input: "Room A\n"
    private static void replaceRoom() throws IOException {
        File source = sampleFile("Room A\n");
        File result = replaceLines(source, "Room A", "Room B");
        try (Scanner check = new Scanner(result, "UTF-8")) {
            String line = check.nextLine();
            System.out.println(line);
            boolean correct = "Room B".equals(line) && !check.hasNextLine();
            System.out.println("Verified " + correct);
        }
    }
    // Output (JDK 25)
    // Room B
    // Verified true

    // Example 2 - Check repeated matches and case
    // Sample input: "tea Tea tea\n"
    private static void replaceRepeatedWords() throws IOException {
        File source = sampleFile("tea Tea tea\n");
        File result = replaceLines(source, "tea", "juice");
        try (Scanner check = new Scanner(result, "UTF-8")) {
            String line = check.nextLine();
            System.out.println(line);
            System.out.println("Verified " + "juice Tea juice".equals(line));
        }
    }
    // Output (JDK 25)
    // juice Tea juice
    // Verified true

    // Example 3 - Check changed and unchanged schedule lines
    // Sample input: "Lab Mon\nQuiz Tue\nTalk Mon\n"
    private static void updateSchedule() throws IOException {
        File source = sampleFile("Lab Mon\nQuiz Tue\nTalk Mon\n");
        File result = replaceLines(source, "Mon", "Wed");
        String[] expected = {"Lab Wed", "Quiz Tue", "Talk Wed"};
        boolean correct = true;
        try (Scanner check = new Scanner(result, "UTF-8")) {
            for (String target : expected) {
                if (!check.hasNextLine() || !target.equals(check.nextLine())) {
                    correct = false;
                    break;
                }
            }
            correct = correct && !check.hasNextLine(); // No extra lines.
        }
        System.out.println("Schedule verified " + correct);
        try (Scanner original = new Scanner(source, "UTF-8")) {
            System.out.println("Original first line " + original.nextLine());
        }
    }
    // Output (JDK 25)
    // Schedule verified true
    // Original first line Lab Mon

    /* Common mistakes
     * Opening the source for writing can erase it. A line-by-line replacement cannot
     * match text across a line break.
     */
}
