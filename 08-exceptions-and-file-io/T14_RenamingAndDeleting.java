/*
 * 093 | Renaming and deleting files and directories
 * What: renameTo() moves an entry to a new path. delete() removes a file or an empty directory.
 * Why: Checking each result helps prevent data loss and avoids reporting changes that failed.
 * Run from this folder with JDK 25: javac T14_RenamingAndDeleting.java && java T14_RenamingAndDeleting
 * Use the new path after a successful rename. Only empty directories can be deleted.
 * Each run uses fresh temporary paths. No input files are needed.
 */
// Imports let us use these library classes by their short names.
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class T14_RenamingAndDeleting {
    public static void main(String[] args) throws IOException {
        renameDraft();
        moveFolder();
        clearExport();
    }

    // Create an isolated workspace in the system temporary directory.
    private static File workspace() throws IOException {
        File folder = Files.createTempDirectory("cse110-").toFile();
        folder.deleteOnExit();
        return folder;
    }

    // Example 1 - Rename a temporary file
    private static void renameDraft() throws IOException {
        File folder = workspace();
        File draft = File.createTempFile("draft-", ".txt", folder);
        File ready = new File(folder, "ready.txt");
        draft.deleteOnExit();
        ready.deleteOnExit();
        boolean moved = draft.renameTo(ready);
        System.out.println("Renamed " + moved);
        if (moved) {
            System.out.println("Old path exists " + draft.exists());
            System.out.println("New file " + ready.isFile());
        }
    }
    // Output (JDK 25)
    // Renamed true
    // Old path exists false
    // New file true

    // Example 2 - Rename and remove an empty directory
    private static void moveFolder() throws IOException {
        File parent = workspace();
        File old = new File(parent, "today");
        File archive = new File(parent, "yesterday");
        old.deleteOnExit();
        archive.deleteOnExit();
        if (old.mkdir() && old.renameTo(archive)) {
            System.out.println("New folder " + archive.isDirectory());
            System.out.println("Removed " + archive.delete());
        } else {
            System.out.println("Could not prepare archive");
        }
    }
    // Output (JDK 25)
    // New folder true
    // Removed true

    // Example 3 - Remove the file before its directory
    private static void clearExport() throws IOException {
        File folder = workspace();
        File report = File.createTempFile("export-", ".txt", folder);
        report.deleteOnExit();
        System.out.println("Delete nonempty folder " + folder.delete());
        System.out.println("Delete report " + report.delete());
        System.out.println("Delete empty folder " + folder.delete());
    }
    // Output (JDK 25)
    // Delete nonempty folder false
    // Delete report true
    // Delete empty folder true

    /* Common mistakes
     * Never test delete() on personal files. Do not assume a directory can be deleted
     * while it contains files.
     */
}
