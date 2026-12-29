/*
Topic  059 | Superclass methods
What   Inside a subclass, super.method() calls an accessible superclass implementation on the current object.
Why    Reuse a calculation or action before adding the part that is specific to the subclass.
Run    In this folder, use JDK 25.
       javac T03_SuperclassMethods.java
       java T03_SuperclassMethods
*/

public class T03_SuperclassMethods {
    public static void main(String[] args) {
        reuseGreeting();
        countPair();
        quoteDelivery();
    }

    // Example 1 - Use an inherited method directly and through super
    static void reuseGreeting() {
        T03Host host = new T03Host();
        System.out.println(host.greeting());
        System.out.println(host.welcome("Asha"));
    }
    // Output (JDK 25)
    // Hello
    // Hello, Asha

    // Example 2 - Change the same object through a superclass method
    static void countPair() {
        T03PairCounter counter = new T03PairCounter();
        counter.addPair();
        System.out.println("Count = " + counter.value());
    }
    // Output (JDK 25)
    // Count = 2

    // Example 3 - Add a delivery fee to an existing calculation
    static void quoteDelivery() {
        T03Delivery order = new T03Delivery();
        System.out.println("Total = " + order.total(3));
    }
    // Output (JDK 25)
    // Total = 260
}

class T03Greeter {
    String greeting() { return "Hello"; }
}

class T03Host extends T03Greeter {
    String welcome(String name) {
        return super.greeting() + ", " + name;
    }
}

class T03Counter {
    private int count;
    void addOne() { count++; }
    int value() { return count; }
}

class T03PairCounter extends T03Counter {
    void addPair() {
        super.addOne();
        super.addOne(); // Both calls update this counter.
    }
}

class T03Order {
    int subtotal(int items) { return items * 80; }
}

class T03Delivery extends T03Order {
    int total(int items) {
        return super.subtotal(items) + 20; // Add the fee once per order.
    }
}

/*
Common mistakes
super() calls a constructor. Use a dot and a method name to call a superclass method.
A static method has no current object, so it cannot use super directly.
*/
