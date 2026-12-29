/*
Topic  025 | Local variables and method scope
What   Scope is the part of a program where you can use a name.
Why    Keep temporary values near their work and avoid mixing data from different calls.
Run    In this folder, use JDK 25.
       javac T04_LocalVariablesAndScope.java
       java T04_LocalVariablesAndScope

A parameter is available throughout its method body. Each call has its own parameters
and local variables. A method cannot read a variable declared inside main by name.
A local variable belongs to its enclosing block from its declaration to the closing
brace. Give it a value before reading it. An inner block can use an outer local
variable.
An if block can have its own names. A counter declared in a for header is available in
the loop, then goes out of scope. Separate methods and separate, non-overlapping blocks
may reuse names.
*/
public class T04_LocalVariablesAndScope {
    public static void main(String[] args) {
        // Example 1 - Reuse a name in separate methods
        System.out.println("Example 1 - Reuse a name in separate methods");
        int total = 100;
        showTotal(3);
        showTotal(7);
        System.out.println("Main total = " + total);
        // Output (JDK 25)
        // Example 1 - Reuse a name in separate methods
        // Method total = 6
        // Method total = 14
        // Main total = 100

        // Example 2 - Apply a shop discount
        System.out.println("Example 2 - Apply a shop discount");
        printDue(600);
        printDue(300);
        // Output (JDK 25)
        // Example 2 - Apply a shop discount
        // Discount = 60
        // Due = 540
        // Due = 300

        // Example 3 - Track two weeks separately
        System.out.println("Example 3 - Track two weeks separately");
        trackWeeks();
        // Output (JDK 25)
        // Example 3 - Track two weeks separately
        // Week one = 12
        // Both weeks = 22

        // Example 4 - Choose a fee in either branch
        System.out.println("Example 4 - Choose a fee in either branch");
        printDelivery(true);
        printDelivery(false);
        // Output (JDK 25)
        // Example 4 - Choose a fee in either branch
        // Delivery = 20
        // Delivery = 50
    }

    // Example 1
    static void showTotal(int number) {
        int total = number * 2; // A fresh local for each call.
        System.out.println("Method total = " + total);
    }

    // Example 2
    static void printDue(int bill) {
        int due = bill;
        if (bill >= 500) {
            int discount = bill / 10;
            due -= discount;
            System.out.println("Discount = " + discount);
        }
        // Only bill and due are still in scope here.
        System.out.println("Due = " + due);
    }

    // Example 3
    static void trackWeeks() {
        int pages = 0;
        for (int day = 1; day <= 3; day++) {
            pages += day * 2;
        }
        System.out.println("Week one = " + pages);
        for (int day = 1; day <= 2; day++) {
            pages += 5; // A new day counter, the same running total.
        }
        System.out.println("Both weeks = " + pages);
    }

    // Example 4
    static void printDelivery(boolean nearby) {
        int fee; // Both branches assign it before the print statement.
        if (nearby) {
            fee = 20;
        } else {
            fee = 50;
        }
        System.out.println("Delivery = " + fee);
    }
}

/*
Common mistakes
Do not read a local before assigning a value or after its block ends.
Do not redeclare a parameter or an enclosing local inside a nested block.
*/
