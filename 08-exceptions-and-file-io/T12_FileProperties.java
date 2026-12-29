/*
 * 091 | File and directory properties
 * What: A File represents a path that may name a file, a directory or a missing entry.
 * Why: Check the path and its properties before choosing how to use it.
 * Run from this folder with JDK 25: javac T12_FileProperties.java && java T12_FileProperties
 * A File names a path. Constructing it alone creates nothing on disk.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class T12_FileProperties {
    public static void main(String[] args) throws IOException {
        resolvePath();
        checkDirectory();
        inspectReport();
    }

    // Create an isolated workspace in the system temporary directory.
    private static File workspace() throws IOException {
        File folder = Files.createTempDirectory("cse110-").toFile();
        folder.deleteOnExit();
        return folder;
    }

    // Example 1 - Resolve a relative name without opening it
    private static void resolvePath() throws IOException {
        File relative = new File("scores.txt");
        File absolute = relative.getAbsoluteFile();
        System.out.println("Relative " + !relative.isAbsolute());
        System.out.println("Absolute " + absolute.isAbsolute());
        System.out.println(absolute.getName());
    }
    // Output (JDK 25)
    // Relative true
    // Absolute true
    // scores.txt

    // Example 2 - Distinguish a folder and a missing child
    private static void checkDirectory() throws IOException {
        File folder = workspace();
        File child = new File(folder, "missing.txt");
        System.out.println("Directory " + folder.isDirectory());
        System.out.println("Child exists " + child.exists());
        System.out.println("Child is a file " + child.isFile());
    }
    // Output (JDK 25)
    // Directory true
    // Child exists false
    // Child is a file false

    // Example 3 - Check the size and access of a report
    // Sample input: three bytes for ABC
    private static void inspectReport() throws IOException {
        File report = File.createTempFile("report-", ".txt");
        report.deleteOnExit();
        Files.write(report.toPath(), new byte[] {65, 66, 67}); // ABC
        System.out.println("Regular file " + report.isFile());
        System.out.println("Bytes " + report.length());
        // Access depends on the account and file system.
        System.out.println("Readable " + report.canRead());
        System.out.println("Writable " + report.canWrite());
        System.out.println("Executable " + report.canExecute());
    }
    // Output (JDK 25)
    // Regular file true
    // Bytes 3
    // Readable true
    // Writable true
    // Executable false

    /* Common mistakes
     * A zero length alone cannot distinguish a missing file from an empty one.
     * Permissions may change before an operation.
     */
}
