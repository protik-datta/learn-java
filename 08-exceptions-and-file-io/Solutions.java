/*
 * Solutions | Exceptions and file I/O
 * Run from this folder with JDK 25: javac Solutions.java && java Solutions
 * All sample inputs appear with their questions. Files are temporary.
 */
// Imports let us use library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.util.Scanner;

public class Solutions {
    public static void main(String[] args) throws IOException {
        classify();
        share();
        validate();
        findSeat();
        load();
        finishJob();
        chain();
        makeFolders();
        moveFile();
        sumMarks();
        readRecord();
        revise();
    }

    // Create an isolated workspace in the system temporary directory.
    private static File workspace() throws IOException {
        File folder = Files.createTempDirectory("cse110-").toFile();
        folder.deleteOnExit();
        return folder;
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

    // Question 1 - Two branches
    // Use instanceof to classify an IOException and a sample Error as Exception or Error.
    // Which object requires a catch or declaration if thrown?
    private static void classify() {
        System.out.println("Question 1 - Two branches");
        Throwable read = new IOException("Read failed");
        Throwable serious = new Error("Example only");
        System.out.println("Read is an Exception " + (read instanceof Exception));
        System.out.println("Serious is an Error " + (serious instanceof Error));
        // IOException is checked. Error is unchecked.
        System.out.println("Checked type is IOException");
    }
    // Output (JDK 25)
    // Question 1 - Two branches
    // Read is an Exception true
    // Serious is an Error true
    // Checked type is IOException

    // Question 2 - Share a bill
    // Divide 120 by group sizes 0 and 3. Catch integer division by zero and continue with
    // the next group.
    private static void share() {
        System.out.println("Question 2 - Share a bill");
        for (int size : new int[] {0, 3}) {
            try {
                System.out.println("Share " + 120 / size);
            } catch (ArithmeticException problem) {
                System.out.println("No group");
            }
        }
    }
    // Output (JDK 25)
    // Question 2 - Share a bill
    // No group
    // Share 40

    // Question 3 - Validate a mark
    // For "A", "105" and "85", catch a bad integer and use an if statement to check the
    // range 0 to 100.
    private static void validate() {
        System.out.println("Question 3 - Validate a mark");
        for (String text : new String[] {"A", "105", "85"}) {
            try {
                int mark = Integer.parseInt(text);
                if (mark < 0 || mark > 100) {
                    System.out.println("Outside range");
                } else {
                    System.out.println("Accepted " + mark);
                }
            } catch (NumberFormatException problem) {
                System.out.println("Use digits");
            }
        }
    }
    // Output (JDK 25)
    // Question 3 - Validate a mark
    // Use digits
    // Outside range
    // Accepted 85

    // Question 4 - Choose a handler
    // Look up seats "X", "2" and "0" in the one-name array {"Mina"}. Handle a bad number
    // and a bad index separately.
    private static void findSeat() {
        System.out.println("Question 4 - Choose a handler");
        String[] names = {"Mina"};
        for (String seat : new String[] {"X", "2", "0"}) {
            try {
                System.out.println(names[Integer.parseInt(seat)]);
            } catch (NumberFormatException problem) {
                System.out.println("Bad number");
            } catch (ArrayIndexOutOfBoundsException problem) {
                System.out.println("Bad index");
            }
        }
    }
    // Output (JDK 25)
    // Question 4 - Choose a handler
    // Bad number
    // Bad index
    // Mina

    private static void loadService(boolean online) throws IOException {
        if (!online) {
            throw new IOException("No connection");
        }
    }

    // Question 5 - Pass a checked failure
    // Write a method that declares IOException and throws it for an offline service. Call
    // it with false and print its message in the caller.
    private static void load() {
        System.out.println("Question 5 - Pass a checked failure");
        try {
            loadService(false);
        } catch (IOException problem) {
            System.out.println(problem.getMessage());
        }
    }
    // Output (JDK 25)
    // Question 5 - Pass a checked failure
    // No connection

    // Question 6 - Trace cleanup
    // Try to convert "7" and "bad" to integers. Print the result or a warning, then print
    // Done from finally for each entry.
    private static void finishJob() {
        System.out.println("Question 6 - Trace cleanup");
        for (String text : new String[] {"7", "bad"}) {
            try {
                System.out.println(Integer.parseInt(text));
            } catch (NumberFormatException problem) {
                System.out.println("Check value");
            } finally {
                System.out.println("Done");
            }
        }
    }
    // Output (JDK 25)
    // Question 6 - Trace cleanup
    // 7
    // Done
    // Check value
    // Done

    private static int quantity(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException original) {
            throw new IllegalArgumentException("Invalid quantity", original);
        }
    }

    // Question 7 - Keep the cause
    // Convert "six" to a quantity. Wrap the conversion failure in an
    // IllegalArgumentException. Print the new message and test the cause type.
    private static void chain() {
        System.out.println("Question 7 - Keep the cause");
        try {
            quantity("six");
        } catch (IllegalArgumentException problem) {
            System.out.println(problem.getMessage());
            System.out.println("Conversion failure " +
                    (problem.getCause() instanceof NumberFormatException));
        }
    }
    // Output (JDK 25)
    // Question 7 - Keep the cause
    // Invalid quantity
    // Conversion failure true

    // Question 8 - Prepare folders
    // Under a fresh temporary directory, create term/lab in one call. Report success and
    // confirm both paths are directories.
    private static void makeFolders() throws IOException {
        System.out.println("Question 8 - Prepare folders");
        File term = new File(workspace(), "term");
        File lab = new File(term, "lab");
        term.deleteOnExit();
        lab.deleteOnExit();
        System.out.println("Created " + lab.mkdirs());
        System.out.println("Both folders " + (term.isDirectory() && lab.isDirectory()));
    }
    // Output (JDK 25)
    // Question 8 - Prepare folders
    // Created true
    // Both folders true

    // Question 9 - Rename and clean up
    // Create an empty temporary file inside a new temporary folder. Rename it to done.txt,
    // check its length, then delete the file and folder. Report each result.
    private static void moveFile() throws IOException {
        System.out.println("Question 9 - Rename and clean up");
        File folder = workspace();
        File file = File.createTempFile("work-", ".txt", folder);
        File done = new File(folder, "done.txt");
        file.deleteOnExit();
        done.deleteOnExit();
        if (file.renameTo(done)) {
            System.out.println("Renamed to " + done.getName());
            System.out.println("Bytes " + done.length());
            System.out.println("Deleted file " + done.delete());
        } else {
            System.out.println("Rename failed");
        }
        System.out.println("Deleted folder " + folder.delete());
    }
    // Output (JDK 25)
    // Question 9 - Rename and clean up
    // Renamed to done.txt
    // Bytes 0
    // Deleted file true
    // Deleted folder true

    // Question 10 - Save and total marks
    // Write 60, 70 and 95 on separate lines with PrintWriter. Reopen the temporary file
    // with Scanner and print the sum. Close both automatically.
    private static void sumMarks() throws IOException {
        System.out.println("Question 10 - Save and total marks");
        File file = temporaryFile();
        try (PrintWriter out = new PrintWriter(file, "UTF-8")) {
            for (int mark : new int[] {60, 70, 95}) {
                out.println(mark);
            }
        }
        int sum = 0;
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNextInt()) {
                sum += in.nextInt();
            }
        }
        System.out.println("Sum " + sum);
    }
    // Output (JDK 25)
    // Question 10 - Save and total marks
    // Sum 225

    // Question 11 - Read a mixed record
    // Use the sample file "18\nMina Roy\n10 absent 20\n". Read the ID and full name, then
    // sum the integer tokens, skipping other words.
    private static void readRecord() throws IOException {
        System.out.println("Question 11 - Read a mixed record");
        File file = sampleFile("18\nMina Roy\n10 absent 20\n");
        try (Scanner in = new Scanner(file, "UTF-8")) {
            int id = in.nextInt();
            in.nextLine(); // Finish the ID line.
            String name = in.nextLine();
            int sum = 0;
            while (in.hasNext()) {
                if (in.hasNextInt()) {
                    sum += in.nextInt();
                } else {
                    in.next();
                }
            }
            System.out.println(id + " " + name + " " + sum);
        }
    }
    // Output (JDK 25)
    // Question 11 - Read a mixed record
    // 18 Mina Roy 30

    // Question 12 - Update a notice
    // Copy "Lab A\nHall B\nLab A\n" to another temporary file. Replace every "Lab A" with
    // "Lab C". Check all three saved lines and the end of the file.
    private static void revise() throws IOException {
        System.out.println("Question 12 - Update a notice");
        File source = sampleFile("Lab A\nHall B\nLab A\n");
        File copy = temporaryFile();
        try (Scanner in = new Scanner(source, "UTF-8");
             PrintWriter out = new PrintWriter(copy, "UTF-8")) {
            while (in.hasNextLine()) {
                out.println(in.nextLine().replace("Lab A", "Lab C"));
            }
        }
        // Reopen the copy after the writer closes.
        try (Scanner check = new Scanner(copy, "UTF-8")) {
            boolean correct = true;
            for (String expected : new String[] {"Lab C", "Hall B", "Lab C"}) {
                if (!check.hasNextLine() || !expected.equals(check.nextLine())) {
                    correct = false;
                    break;
                }
            }
            System.out.println("Copy verified " + (correct && !check.hasNextLine()));
        }
    }
    // Output (JDK 25)
    // Question 12 - Update a notice
    // Copy verified true
}
