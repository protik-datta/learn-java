/*
Topic  057 | Inheritance and subclasses
What   A subclass extends a superclass and inherits its accessible fields and methods.
Why    Put shared behavior in one place so related classes can use it without copying it.
Run    In this folder, use JDK 25.
       javac T01_InheritanceAndSubclasses.java
       java T01_InheritanceAndSubclasses
*/

public class T01_InheritanceAndSubclasses {
    public static void main(String[] args) {
        readInheritedField();
        useInheritedMethod();
        printStudentBadge();
    }

    // Example 1 - Read a field declared in the superclass
    static void readInheritedField() {
        T01Bike bike = new T01Bike();
        // A bike IS-A vehicle. The wheels field comes from T01Vehicle.
        System.out.println("Wheels = " + bike.wheels);
    }
    // Output (JDK 25)
    // Wheels = 2

    // Example 2 - Call a method that uses private data
    static void useInheritedMethod() {
        T01Lamp lamp = new T01Lamp();
        lamp.switchOn(); // Both methods come from the superclass.
        System.out.println("On = " + lamp.isOn());
    }
    // Output (JDK 25)
    // On = true

    // Example 3 - Combine inherited data with a new method
    static void printStudentBadge() {
        T01Student student = new T01Student();
        student.name = "Rina"; // Inherited from T01Person.
        student.id = 24;       // Added by T01Student.
        System.out.println(student.badge());
    }
    // Output (JDK 25)
    // Rina #24
}

class T01Vehicle {
    int wheels = 2;
}

// A subclass can extend only one direct superclass.
class T01Bike extends T01Vehicle {
}

class T01Device {
    private boolean on;

    void switchOn() { on = true; }
    boolean isOn() { return on; }
}

class T01Lamp extends T01Device {
    // boolean state() { return on; } // Error. on is private in T01Device.
}

class T01Person {
    String name;
    String displayName() { return name; }
}

class T01Student extends T01Person {
    int id;
    String badge() { return displayName() + " #" + id; }
}

/*
Common mistakes
Reusing a field name in the subclass can hide the inherited field. Use the inherited one
when it means the same thing.
Do not use extends just to borrow a method from an unrelated class.
*/
