/*
Topic  034 | Classes and objects
What   A class describes a kind of thing. An object is one instance of that class.
Why    A model lets us track the parts of a real thing that matter to a program.
Run    In this folder, use JDK 25.
       javac T02_ClassesAndObjects.java
       java T02_ClassesAndObjects
*/

public class T02_ClassesAndObjects {
    public static void main(String[] args) {
        switchOnLamp();
        checkCapacity();
        borrowLibraryBook();
    }

    // Example 1 - A lamp changes state
    static void switchOnLamp() {
        // T02Lamp is the class. Each new lamp is an object of that class.
        T02Lamp desk = new T02Lamp(); // desk refers to one lamp.
        System.out.println(desk.on);
        desk.switchOn();
        System.out.println(desk.on);
    }
    // Output (JDK 25)
    // false
    // true

    // Example 2 - Read the state without changing it
    static void checkCapacity() {
        T02Room lab = new T02Room();
        System.out.println("Free seats = " + lab.freeSeats());
        System.out.println("Still occupied = " + lab.occupied);
    }
    // Output (JDK 25)
    // Free seats = 4
    // Still occupied = 16

    // Example 3 - Model a library book
    static void borrowLibraryBook() {
        T02Book copy = new T02Book();
        System.out.println(copy.title + " available = " + copy.available);
        copy.borrow();
        System.out.println(copy.title + " available = " + copy.available);
    }
    // Output (JDK 25)
    // River Tales available = true
    // River Tales available = false
}

class T02Lamp {
    boolean on = false; // State

    void switchOn() {   // Behavior
        on = true;
    }
}

class T02Room {
    int capacity = 20;
    int occupied = 16;

    int freeSeats() {
        return capacity - occupied; // A calculation leaves both fields alone.
    }
}

class T02Book {
    String title = "River Tales";
    boolean available = true;

    void borrow() {
        available = false; // Borrowing changes availability. The title stays the same.
    }
}

/*
Common mistakes
A class name describes the kind of thing. Give each actual object its own variable.
A method that reports a value may leave every field unchanged. Read its body before
predicting the state.
*/
