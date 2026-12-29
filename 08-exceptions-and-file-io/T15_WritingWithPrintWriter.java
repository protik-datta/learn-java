/*
 * 094 | Writing with PrintWriter
 * What: PrintWriter writes text and printable values to a destination such as a text file.
 * Why: You can save a receipt or report in a format that another person can read.
 * Run from this folder with JDK 25: javac T15_WritingWithPrintWriter.java && java T15_WritingWithPrintWriter
 * Opening the writer clears the destination. Always close it before reading the result.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;

public class T15_WritingWithPrintWriter {
    public static void main(String[] args) throws IOException {
        writeHeading();
        writeScores();
        writeReceipt();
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

    // Example 1 - Write a line and read it back
    private static void writeHeading() throws IOException {
        File file = temporaryFile();
        PrintWriter out = new PrintWriter(file, "UTF-8");
        try {
            out.println("Attendance");
        } finally {
            out.close();
        }
        System.out.print(contents(file));
    }
    // Output (JDK 25)
    // Attendance

    // Example 2 - Write one number on each line
    private static void writeScores() throws IOException {
        File file = temporaryFile();
        PrintWriter out = new PrintWriter(file, "UTF-8");
        try {
            for (int mark : new int[] {78, 92}) {
                out.println(mark);
            }
        } finally {
            out.close();
        }
        System.out.print(contents(file));
    }
    // Output (JDK 25)
    // 78
    // 92

    // Example 3 - Combine labels and calculated totals
    private static void writeReceipt() throws IOException {
        File file = temporaryFile();
        PrintWriter out = new PrintWriter(file, "UTF-8");
        try {
            out.print("Books ");
            out.println(3);
            out.println("Total " + 3 * 80);
        } finally {
            out.close();
        }
        if (out.checkError()) {
            System.out.println("Write failed");
        } else {
            System.out.print(contents(file));
        }
    }
    // Output (JDK 25)
    // Books 3
    // Total 240

    /* Common mistakes
     * Opening the writer again can erase earlier lines. Close it before reading back the
     * result.
     */
}
