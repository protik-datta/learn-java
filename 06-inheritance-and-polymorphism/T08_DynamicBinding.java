/*
Topic  064 | Dynamic binding
What   Dynamic binding selects the implementation of an overridden instance method at runtime.
Why    It explains how the same call can produce different results when the object changes.
Run    In this folder, use JDK 25.
       javac T08_DynamicBinding.java
       java T08_DynamicBinding
*/

public class T08_DynamicBinding {
    public static void main(String[] args) {
        compareFieldAndMethod();
        findClosestOverride();
        calculateBalance();
    }

    // Example 1 - Separate declared type from actual type
    static void compareFieldAndMethod() {
        // T08Base is the declared type. T08Child is the actual object type.
        T08Base ref = new T08Child();
        System.out.println(ref.label);  // Field selected from T08Base.
        System.out.println(ref.read()); // Method selected from T08Child.
    }
    // Output (JDK 25)
    // Base
    // Child

    // Example 2 - Look up a method across three levels
    static void findClosestOverride() {
        T08User user = new T08SeniorEditor();
        System.out.println(user.role()); // The nearest override is in T08Editor.
    }
    // Output (JDK 25)
    // Editor

    // Example 3 - Trace a call inside an inherited method
    static void calculateBalance() {
        T08Account account = new T08StudentAccount();
        System.out.println("Remaining = " + account.afterFee(100));
    }
    // Output (JDK 25)
    // Remaining = 95
}

class T08Base {
    String label = "Base";
    String read() { return label; }
}

class T08Child extends T08Base {
    String label = "Child"; // Hides the field for this comparison only.

    @Override
    String read() { return label; }
}

class T08User {
    String role() { return "Reader"; }
}

class T08Editor extends T08User {
    @Override
    String role() { return "Editor"; }
}

class T08SeniorEditor extends T08Editor {
}

class T08Account {
    int fee() { return 20; }

    int afterFee(int balance) {
        return balance - fee(); // The actual account selects fee().
    }
}

class T08StudentAccount extends T08Account {
    @Override
    int fee() { return 5; }
}

/*
Common mistakes
Reading a field and calling an instance method follow different rules.
A subclass that supplies no override uses the nearest inherited implementation.
*/
