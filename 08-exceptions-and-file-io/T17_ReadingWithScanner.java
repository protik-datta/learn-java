/*
 * 096 | Reading files with Scanner
 * What: A Scanner reads a file as words, lines or values such as integers.
 * Why: You can process a saved list one entry at a time and compute a result.
 * Run from this folder with JDK 25: javac T17_ReadingWithScanner.java && java T17_ReadingWithScanner
 * Pass a File to read its contents. Passing a String makes Scanner read that string.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class T17_ReadingWithScanner {
    public static void main(String[] args) throws IOException {
        readWords();
        readNames();
        totalExpenses();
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

    // Example 1 - Read two words and close explicitly
    // Sample input: "red blue"
    private static void readWords() throws IOException {
        File file = sampleFile("red blue");
        Scanner in = new Scanner(file, "UTF-8");
        try {
            System.out.println(in.next());
            System.out.println(in.next());
        } finally {
            in.close();
        }
    }
    // Output (JDK 25)
    // red
    // blue

    // Example 2 - Keep spaces inside names
    // Sample input: "Mina Roy\nSami Ali\n"
    private static void readNames() throws IOException {
        File file = sampleFile("Mina Roy\nSami Ali\n");
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNextLine()) {
                System.out.println("Name " + in.nextLine());
            }
        }
    }
    // Output (JDK 25)
    // Name Mina Roy
    // Name Sami Ali

    // Example 3 - Add integer expenses
    // Sample input: "20 35\n15"
    private static void totalExpenses() throws IOException {
        File file = sampleFile("20 35\n15");
        int total = 0;
        try (Scanner in = new Scanner(file, "UTF-8")) {
            while (in.hasNextInt()) {
                total += in.nextInt();
            }
        }
        System.out.println("Total " + total);
    }
    // Output (JDK 25)
    // Total 70

    /* Common mistakes
     * new Scanner("notes.txt") reads the name itself. Pass a File object to read the
     * contents. Do not read beyond the end.
     */
}
