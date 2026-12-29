/*
Topic  069 | Final methods
What   A final instance method can be inherited and called when accessible, but subclasses cannot override it.
Why    Keep a shared rule in one implementation while letting subclasses customize other actions.
Run    In this folder, use JDK 25.
       javac T13_FinalMethods.java
       java T13_FinalMethods
*/

public class T13_FinalMethods {
    public static void main(String[] args) {
        callInheritedMethod();
        overloadFinalMethod();
        chargeForParking();
    }

    // Example 1 - Call a final method through a subclass
    static void callInheritedMethod() {
        T13Reader reader = new T13Reader();
        System.out.println("Limit = " + reader.limit());
    }
    // Output (JDK 25)
    // Limit = 5

    // Example 2 - Add a different parameter list
    static void overloadFinalMethod() {
        T13Badge badge = new T13Badge();
        System.out.println(badge.label());
        System.out.println(badge.label(42));
    }
    // Output (JDK 25)
    // Guest
    // Guest #42

    // Example 3 - Keep the formula fixed and vary the rate
    static void chargeForParking() {
        T13Parking regular = new T13Parking();
        T13Parking student = new T13StudentParking();
        System.out.println(regular.charge(3));
        System.out.println(student.charge(3));
    }
    // Output (JDK 25)
    // 60
    // 30
}

class T13Member {
    public final int limit() { return 5; }
}

class T13Reader extends T13Member {
    // public int limit() { return 8; } // Compile error. limit() is final.
}

class T13Pass {
    public final String label() { return "Guest"; }
}

class T13Badge extends T13Pass {
    public String label(int id) { // Overload with one parameter.
        return label() + " #" + id; // Calls the inherited final method.
    }
}

class T13Parking {
    int hourlyRate() { return 20; }

    public final int charge(int hours) {
        return hours * hourlyRate(); // The formula stays the same.
    }
}

class T13StudentParking extends T13Parking {
    @Override
    int hourlyRate() { return 10; } // Only the rate changes.
}

/*
Common mistakes
Using the same signature in a subclass would override the final method and fail to
compile.
A final method can return different values for different data. Only its implementation
is fixed.
*/
