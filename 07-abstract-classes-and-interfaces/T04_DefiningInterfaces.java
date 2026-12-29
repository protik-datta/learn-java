/*
Topic  073 | Defining interfaces
What   An interface names a set of behaviors that different classes can promise to provide.
Why    Unrelated classes can agree on the same operations without sharing a superclass of your design.
Run    In this folder, use JDK 25.
       javac T04_DefiningInterfaces.java
       java T04_DefiningInterfaces
*/

public class T04_DefiningInterfaces {
    public static void main(String[] args) {
        declareBehavior();
        readSharedLimit();
        checkLibraryLoan();
    }

    // A method signature ending in a semicolon here is public and abstract.
    // Example 1 - Name the operation a caller needs
    static void declareBehavior() {
        T04Door door = new T04Door();
        System.out.println(door.status());
    }
    // Output (JDK 25)
    // Closed

    // Example 2 - Read a constant without creating an object
    static void readSharedLimit() {
        System.out.println("Seat limit = " + T04Booking.MAX_SEATS);
        // T04Booking.MAX_SEATS = 8; // The constant is final.
    }
    // Output (JDK 25)
    // Seat limit = 4

    // Example 3 - Combine a constant and a method with a parameter
    static void checkLibraryLoan() {
        T04Book book = new T04Book();
        System.out.println("14 days allowed = " + book.canBorrow(14));
        System.out.println("15 days allowed = " + book.canBorrow(15));
    }
    // Output (JDK 25)
    // 14 days allowed = true
    // 15 days allowed = false
}

interface T04Status {
    String status(); // Every provider must return a String.
}

// implements means this class agrees to supply the interface methods.
class T04Door implements T04Status {
    public String status() { return "Closed"; }
}

interface T04Booking {
    int MAX_SEATS = 4; // Java supplies public static final.
    boolean reserve(int seats);
}

interface T04Borrowable {
    int MAX_DAYS = 14;
    boolean canBorrow(int days); // A yes or no answer for a requested duration.
}

class T04Book implements T04Borrowable {
    public boolean canBorrow(int days) {
        return days > 0 && days <= T04Borrowable.MAX_DAYS;
    }
}

/*
Common mistakes
Do not put a constructor or a per-object balance in an interface.
A constant cannot be reassigned. A required method without a body ends with a semicolon.
*/
