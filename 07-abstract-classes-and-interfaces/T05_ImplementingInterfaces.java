/*
Topic  074 | Implementing interfaces
What   A class uses implements to accept the requirements of one or more interfaces.
Why    One object can provide several useful behaviors, such as printing and scanning.
Run    In this folder, use JDK 25.
       javac T05_ImplementingInterfaces.java
       java T05_ImplementingInterfaces
*/

public class T05_ImplementingInterfaces {
    public static void main(String[] args) {
        providePublicMethod();
        implementBothOperations();
        copyDocument();
    }

    // A concrete class must provide or inherit every required public method.
    // Example 1 - Implement one public method
    static void providePublicMethod() {
        T05Lamp lamp = new T05Lamp();
        lamp.turnOn();
    }
    // Output (JDK 25)
    // Light on

    // Example 2 - Keep state in the implementing object
    static void implementBothOperations() {
        T05Counter counter = new T05Counter();
        counter.increment();
        counter.increment();
        System.out.println("Count = " + counter.value());
    }
    // Output (JDK 25)
    // Count = 2

    // Example 3 - Give one machine two roles
    static void copyDocument() {
        T05Copier machine = new T05Copier();
        String page = machine.scan();
        machine.print(page); // The same object handles both operations.
    }
    // Output (JDK 25)
    // Printed admission form
}

interface T05Switchable {
    void turnOn();
}

class T05Lamp implements T05Switchable {
    // void turnOn() {} // This would give the method weaker access.
    @Override
    public void turnOn() { System.out.println("Light on"); }
}

interface T05Countable {
    void increment();
    int value();
}

class T05Counter implements T05Countable {
    private int count; // Each counter stores its own value.

    @Override
    public void increment() { count++; }

    @Override
    public int value() { return count; }
}

interface T05Scanner {
    String scan();
}

interface T05Printer {
    void print(String page);
}

class T05Copier implements T05Scanner, T05Printer {
    @Override
    public String scan() { return "admission form"; }

    @Override
    public void print(String page) { System.out.println("Printed " + page); }
}

/*
Common mistakes
Without public, a method can have weaker access than the interface requires.
A concrete class that implements two interfaces must meet both sets of requirements.
*/
