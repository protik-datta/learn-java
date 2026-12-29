/*
Topic  037 | Constructors
What   A constructor runs as part of creating an object and sets up its starting state.
Why    A constructor puts the setup in one place so each new object starts ready to use.
Run    In this folder, use JDK 25.
       javac T05_Constructors.java
       java T05_Constructors
*/

public class T05_Constructors {
    public static void main(String[] args) {
        useDefaultConstructor();
        setStartingValue();
        openTwoOrders();
    }

    // Example 1 - Let the compiler supply the constructor
    static void useDefaultConstructor() {
        // The compiler supplies a default constructor only if we declare none.
        T05Badge badge = new T05Badge(); // No constructor was written.
        System.out.println(badge.text);
    }
    // Output (JDK 25)
    // Visitor

    // Example 2 - Write an explicit no-argument constructor
    static void setStartingValue() {
        T05Timer timer = new T05Timer();
        System.out.println("Seconds = " + timer.seconds);
    }
    // Output (JDK 25)
    // Seconds = 60

    // Example 3 - Trace when each order opens
    static void openTwoOrders() {
        System.out.println("Before the first order");
        T05Order first = new T05Order();
        first.items++;
        T05Order second = new T05Order(); // Runs the constructor again.
        System.out.println("Item counts = " + first.items + ", " + second.items);
    }
    // Output (JDK 25)
    // Before the first order
    // Order opened
    // Order opened
    // Item counts = 1, 0
}

class T05Badge {
    String text = "Visitor"; // This field initializer supplies the text.
}

class T05Timer {
    int seconds;

    T05Timer() { // Same name as the class and no return type.
        seconds = 60;
    }
}

class T05Order {
    int items;

    T05Order() {
        items = 0;
        System.out.println("Order opened");
    }
}

/*
Common mistakes
Adding void turns the declaration into a method. It will not run automatically during
new.
An explicit no-argument constructor is written by the programmer. The term default
constructor means the one supplied by the compiler.
*/
