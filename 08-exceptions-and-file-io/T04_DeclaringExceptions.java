/*
 * 083 | Declaring exceptions
 * What: A throws clause in a method header lists exception types that may reach its caller.
 * Why: The caller can choose a response based on what it was trying to do.
 * Run from this folder with JDK 25: javac T04_DeclaringExceptions.java && java T04_DeclaringExceptions
 * A caller can also declare a checked type with throws and let its own caller handle it.
 */
// Imports let us use these library classes by their short names.
import java.io.IOException;

public class T04_DeclaringExceptions {
    public static void main(String[] args) {
        readAvailable();
        displayStatus();
        loadReport();
    }

    private static String readLabel(boolean online) throws IOException {
        if (!online) {
            throw new IOException("Offline");
        }
        return "Open";
    }

    // Example 1 - A declaration allows success
    private static void readAvailable() {
        try {
            System.out.println(readLabel(true));
        } catch (IOException problem) {
            System.out.println("Try again");
        }
    }
    // Output (JDK 25)
    // Open

    // Example 2 - A caller handles the declared failure
    private static void displayStatus() {
        try {
            System.out.println(readLabel(false)); // The source is offline.
        } catch (IOException problem) {
            System.out.println("Status unavailable");
        }
    }
    // Output (JDK 25)
    // Status unavailable

    // Simulate a report service and its required reader.
    private static void openReport(boolean online, boolean installed)
            throws IOException, ClassNotFoundException {
        if (!online) {
            throw new IOException("Offline");
        }
        if (!installed) {
            throw new ClassNotFoundException("Report reader");
        }
    }

    // Example 3 - Plan for two different checked failures
    private static void loadReport() {
        try {
            openReport(true, false);
            System.out.println("Report ready");
        } catch (IOException problem) {
            System.out.println("Check the connection");
        } catch (ClassNotFoundException problem) {
            System.out.println("Install the report reader");
        }
    }
    // Output (JDK 25)
    // Install the report reader

    /* Common mistakes
     * Do not put throws inside the method body. Declaring a failure leaves handling to a
     * caller.
     */
}
