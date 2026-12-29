/*
 * 097 | How Scanner reads
 * What: A token is a piece of input separated by delimiters. A line extends to a line break or the end.
 * Why: Choosing the right check prevents lost words, skipped lines and loops that never advance.
 * Run from this folder with JDK 25: javac T18_HowScannerReads.java && java T18_HowScannerReads
 * By default, whitespace separates tokens. A hasNext check leaves the input in place.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class T18_HowScannerReads {
    public static void main(String[] args) throws IOException {
        splitWhitespace();
        keepBlankLines();
        skipBadMarks();
        readStudent();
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

    // Example 1 - Read tokens across whitespace
    // Sample input: "red  blue\tgreen\nwhite"
    private static void splitWhitespace() throws IOException {
        File file = sampleFile("red  blue\tgreen\nwhite");
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNext()) {
                System.out.println(in.next());
            }
        }
    }
    // Output (JDK 25)
    // red
    // blue
    // green
    // white

    // Example 2 - Keep an empty line visible
    // Sample input: "A\n\nB"
    private static void keepBlankLines() throws IOException {
        File file = sampleFile("A\n\nB");
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNextLine()) {
                System.out.println("[" + in.nextLine() + "]");
            }
        }
    }
    // Output (JDK 25)
    // [A]
    // []
    // [B]

    // Example 3 - Move past a nonnumeric token
    // Sample input: "40 absent 50"
    private static void skipBadMarks() throws IOException {
        File file = sampleFile("40 absent 50");
        int total = 0;
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNext()) {
                if (in.hasNextInt()) {
                    total += in.nextInt();
                } else {
                    System.out.println("Skipped " + in.next()); // Advance past the word.
                }
            }
        }
        System.out.println("Total " + total);
    }
    // Output (JDK 25)
    // Skipped absent
    // Total 90

    // Example 4 - Switch from an ID to a full name
    // Sample input: "17\nMina Roy\n"
    private static void readStudent() throws IOException {
        File file = sampleFile("17\nMina Roy\n");
        try (Scanner in = new Scanner(file, "UTF-8")) {
            if (in.hasNextInt()) {
                int id = in.nextInt();
                String rest = in.nextLine(); // Finish the ID line first.
                System.out.println("Remainder [" + rest + "]");
                if (in.hasNextLine()) {
                    System.out.println(id + " " + in.nextLine());
                }
            }
        }
    }
    // Output (JDK 25)
    // Remainder []
    // 17 Mina Roy

    /* Common mistakes
     * An invalid token stays in place after hasNextInt() returns false. Consume it before
     * testing again. Only discard a line remainder if you know it is unneeded.
     */
}
