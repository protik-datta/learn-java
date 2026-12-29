/*
Topic  054 | Class variable scope
What   Scope is the part of a program where a name can be used. Repeated names can refer to different variables.
Why    Finding the declaration behind a name helps you tell which value a statement reads or changes.
Run    In this folder, use JDK 25.
       javac T10_ClassVariableScope.java
       java T10_ClassVariableScope
*/

public class T10_ClassVariableScope {
    public static void main(String[] args) {
        reuseLocalNames();
        compareParameterAndField();
        calculateInvoice();
    }

    // Example 1 - Use the same name in separate blocks
    static void reuseLocalNames() {
        int morningSales = 2;
        if (morningSales > 0) {
            int amount = morningSales * 2;
            System.out.println("Morning = " + amount);
        }
        // System.out.println(amount); // Compile error. The first block ended.
        int amount = 9; // The morning amount is now out of scope.
        System.out.println("Evening = " + amount);
    }
    // Output (JDK 25)
    // Morning = 4
    // Evening = 9

    // Example 2 - A parameter hides an instance field
    static void compareParameterAndField() {
        T10Box box = new T10Box();
        box.preview(12);
        System.out.println("Stored = " + box.size);
    }
    // Output (JDK 25)
    // Proposed = 12
    // Stored = 8

    // Example 3 - Distinguish the parameter, local and two fields
    static void calculateInvoice() {
        T10Invoice bill = new T10Invoice();
        System.out.println("Special total = " + bill.total(5));
        System.out.println("Usual fee = " + T10Invoice.fee);
    }
    // Output (JDK 25)
    // Special total = 105
    // Usual fee = 10
}

class T10Box {
    int size = 8;

    void preview(int size) {
        System.out.println("Proposed = " + size); // The parameter wins here.
    }
}

class T10Invoice {
    static int fee = 10; // Shared class field
    int price = 100;     // Instance field

    int total(int fee) {
        int due = price + fee; // Local due uses the parameter fee.
        return due;
    }
}

/*
Common mistakes
A value can still exist when its name is hidden. Check the nearest declaration.
Static code cannot read an instance field without an object reference.
*/
