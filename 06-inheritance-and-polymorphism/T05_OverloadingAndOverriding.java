/*
Topic  061 | Overloading and overriding
What   Overloads share a name with different parameters. An override replaces an inherited instance method's behavior.
Why    Distinguishing the two steps lets you predict exactly which method body will run.
Run    In this folder, use JDK 25.
       javac T05_OverloadingAndOverriding.java
       java T05_OverloadingAndOverriding
*/

public class T05_OverloadingAndOverriding {
    public static void main(String[] args) {
        chooseByCount();
        overrideOneSignature();
        routeMessages();
    }

    // Example 1 - Overload in one class by parameter count
    static void chooseByCount() {
        T05Label label = new T05Label();
        System.out.println(label.make("Tea"));
        System.out.println(label.make("Tea", 2)); // Picks the two-parameter version.
    }
    // Output (JDK 25)
    // Tea
    // Tea x 2

    // Example 2 - Override only one of two inherited methods
    static void overrideOneSignature() {
        T05Screen screen = new T05Screen();
        screen.show(4);   // Inherited.
        screen.show("A"); // Overridden.
    }
    // Output (JDK 25)
    // Number 4
    // Screen A

    // Example 3 - Select a signature first, then dispatch it
    static void routeMessages() {
        T05Printer printer = new T05DeskPrinter(); // A parent variable can hold a child.
        Object message = "Paid"; // Object is the common superclass of Java classes.
        printer.print(message);  // Compile time selects print(Object). The desk override runs.
        printer.print("Paid");   // print(String) is inherited unchanged.
    }
    // Output (JDK 25)
    // Desk item
    // Text receipt
}

class T05Label {
    String make(String item) { return item; }
    String make(String item, int count) { return item + " x " + count; }
}

class T05Display {
    void show(int n) { System.out.println("Number " + n); }
    void show(String s) { System.out.println("Text " + s); }
}

class T05Screen extends T05Display {
    @Override
    void show(String s) { System.out.println("Screen " + s); }
}

class T05Printer {
    void print(Object item) { System.out.println("Generic item"); }
    void print(String text) { System.out.println("Text receipt"); }
}

class T05DeskPrinter extends T05Printer {
    @Override
    void print(Object item) { System.out.println("Desk item"); }
}

/*
Common mistakes
Changing only a return type cannot create an overload.
An overload added only in the subclass is unavailable through a superclass reference.
Runtime dispatch does not reconsider overloads based on the actual argument object.
*/
