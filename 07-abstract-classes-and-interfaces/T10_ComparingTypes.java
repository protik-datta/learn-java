/*
Topic  079 | Concrete classes, abstract classes, and interfaces
What   A concrete class describes objects you can create. An abstract class can share state. An interface describes a role.
Why    Choose a class for related objects with shared data and an interface for a behavior that different classes can offer.
Run    In this folder, use JDK 25.
       javac T10_ComparingTypes.java
       java T10_ComparingTypes
*/

public class T10_ComparingTypes {
    public static void main(String[] args) {
        createConcreteObject();
        shareBaseState();
        printStaffBadge();
    }

    // Example 1 - Construct an object with all methods ready
    static void createConcreteObject() {
        T10Desk desk = new T10Desk(12);
        System.out.println(desk.label());
    }
    // Output (JDK 25)
    // Desk 12

    // Example 2 - Use an abstract constructor and a concrete override
    static void shareBaseState() {
        // T10Pass pass = new T10Pass(3); // Only concrete classes allow direct creation.
        T10Pass pass = new T10DayPass(3);
        System.out.println("Pass cost = " + pass.total());
    }
    // Output (JDK 25)
    // Pass cost = 90

    // Example 3 - Combine shared data with an interface role
    static void printStaffBadge() {
        T10Assistant staff = new T10Assistant("Nila");
        T10Badge badge = staff; // Both references point to the same concrete object.
        System.out.println(badge.text());
    }
    // Output (JDK 25)
    // Lab - Nila
}

// A concrete class can store fields, initialize them and implement its methods.
class T10Desk {
    private int number;

    T10Desk(int number) { this.number = number; }
    String label() { return "Desk " + number; }
}

abstract class T10Pass {
    private int days;

    T10Pass(int days) { this.days = days; } // Runs for a new day pass.
    abstract int dailyRate();
    int total() { return days * dailyRate(); }
}

class T10DayPass extends T10Pass {
    T10DayPass(int days) { super(days); }

    @Override
    int dailyRate() { return 30; }
}

// No constructor or instance fields. Interface default and static methods can have bodies.
interface T10Badge {
    String PREFIX = "Lab - "; // A shared constant.
    String text();
}

abstract class T10Staff {
    private String name;
    T10Staff(String name) { this.name = name; }
    String name() { return name; }
}

// A class can extend one class and implement several interfaces.
// An interface can extend multiple interfaces.
class T10Assistant extends T10Staff implements T10Badge {
    T10Assistant(String name) { super(name); }

    @Override
    public String text() { return T10Badge.PREFIX + name(); }
}

/*
Common mistakes
Do not store a different value for each object in an interface constant.
Write extends before implements. A concrete subclass must finish any missing methods.
*/
