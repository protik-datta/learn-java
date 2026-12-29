// Topic - 010 | Console output
// What - Console output displays text and values in the terminal.
// Why - Output lets a user see results and helps you check your calculations.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes ConsoleOutput.java
// Run - java -cp /tmp/learn-java-classes ConsoleOutput
// Create the output directory first. See JavaAndTools for Windows commands.

// print leaves the cursor on the same line. println moves to a new line after the value.
// printf uses a format string with placeholders.
// Use %s for text, %d for a whole number, %f for a decimal number, and %.2f for two digits
// after the decimal point. Use %n for a platform-appropriate line ending and %% for a
// literal percent sign.
// Supply arguments in the same order as the placeholders. Match each argument to the format
// type.
// Formatted decimal output follows a locale. java.util.Locale.US fixes the example to a
// decimal point so its output is reproducible. Locale is a library setting, not a new
// object-design topic.
// Formatting changes the displayed text, not the stored numeric value. Parentheses group
// arithmetic before it is joined to text.

public class ConsoleOutput {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        printLines();
        printReceipt();
        showRoundedDistance();
    }

    // Example 1
    static void printLines() {
        // Simple example: same-line and next-line output.
        System.out.print("Java ");
        System.out.println("25");
        System.out.println("Ready");
        System.out.printf("Count: %d%n", 3);
    }
    // Output (JDK 25)
    // Java 25
    // Ready
    // Count: 3

    // Example 2
    static void printReceipt() {
        // Real-life example: print a short receipt.
        String item = "Notebook";
        int quantity = 2;
        double price = 45.5;
        double total = quantity * price;
        System.out.printf("Item: %s%n", item);
        System.out.printf("Quantity: %d%n", quantity);
        // Locale.US makes the decimal separator a dot on every machine.
        System.out.printf(java.util.Locale.US, "Total: %.2f taka%n", total);
        System.out.printf("Discount: 0%%%n");
    }
    // Output (JDK 25)
    // Item: Notebook
    // Quantity: 2
    // Total: 91.00 taka
    // Discount: 0%

    // Example 3
    static void showRoundedDistance() {
        // Formatting rounds the display. The next line prints the stored value.
        double distance = 1.256;
        System.out.printf(java.util.Locale.US, "Map distance = %.2f km%n", distance);
        System.out.println("Measured distance = " + distance + " km");
    }
    // Output (JDK 25)
    // Map distance = 1.26 km
    // Measured distance = 1.256 km
}

/*
Common mistakes
printf does not add a newline unless the format includes one.
%d cannot format a double.
A placeholder needs a matching argument.
Use %% to print a percent sign in a format string.
*/
