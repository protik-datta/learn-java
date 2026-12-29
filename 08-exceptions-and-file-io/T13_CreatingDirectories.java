/*
 * 092 | Creating directories
 * What: mkdir() creates a single directory. mkdirs() can also create missing parent directories.
 * Why: A report may need several folders before it can be saved.
 * Run from this folder with JDK 25: javac T13_CreatingDirectories.java && java T13_CreatingDirectories
 * A false result may mean the folder already exists. Check isDirectory() to find out.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class T13_CreatingDirectories {
    public static void main(String[] args) throws IOException {
        makeOneFolder();
        makeNestedFolders();
        prepareArchive();
    }

    // Create an isolated workspace in the system temporary directory.
    private static File workspace() throws IOException {
        File folder = Files.createTempDirectory("cse110-").toFile();
        folder.deleteOnExit();
        return folder;
    }

    // Example 1 - Create one level
    private static void makeOneFolder() throws IOException {
        File reports = new File(workspace(), "reports");
        reports.deleteOnExit();
        System.out.println("Created " + reports.mkdir());
        System.out.println("Directory " + reports.isDirectory());
    }
    // Output (JDK 25)
    // Created true
    // Directory true

    // Example 2 - Create a missing parent and its child
    private static void makeNestedFolders() throws IOException {
        File year = new File(workspace(), "2026");
        File term = new File(year, "spring");
        year.deleteOnExit();
        term.deleteOnExit(); // Registered last, so removed first.
        System.out.println("One level " + term.mkdir());
        System.out.println("All levels " + term.mkdirs());
        System.out.println("Parent ready " + year.isDirectory());
    }
    // Output (JDK 25)
    // One level false
    // All levels true
    // Parent ready true

    // Example 3 - Recognize an existing archive
    private static void prepareArchive() throws IOException {
        File archive = new File(workspace(), "archive");
        archive.deleteOnExit();
        for (int attempt = 1; attempt <= 2; attempt++) {
            if (archive.mkdir()) {
                System.out.println("Archive created");
            } else if (archive.isDirectory()) {
                System.out.println("Archive already exists");
            } else {
                System.out.println("Cannot prepare archive");
            }
        }
    }
    // Output (JDK 25)
    // Archive created
    // Archive already exists

    /* Common mistakes
     * Always check the result. An existing ordinary file can block creation of a
     * directory with the same name.
     */
}
