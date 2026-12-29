/*
Topic  072 | Using abstract classes
What   An abstract class reference can point to an object of a concrete subclass.
Why    One piece of code can use several related objects through the same methods.
Run    In this folder, use JDK 25.
       javac T03_UsingAbstractClasses.java
       java T03_UsingAbstractClasses
*/

public class T03_UsingAbstractClasses {
    public static void main(String[] args) {
        useBaseReference();
        switchDeliveryMethod();
        totalTravelFares();
    }

    // Use extends, implement the abstract methods, then create the concrete class.
    // Example 1 - Create a subclass object and call its override
    static void useBaseReference() {
        T03Pet pet = new T03Cat(); // T03Pet is the reference type.
        System.out.println(pet.voice());
        // pet.climb(); // Only T03Cat declares climb().
    }
    // Output (JDK 25)
    // Meow

    // Example 2 - Change the object held by one reference
    static void switchDeliveryMethod() {
        T03Delivery delivery = new T03Pickup();
        System.out.println("Pickup = " + delivery.fee());
        delivery = new T03Courier(); // The reference type stays the same.
        System.out.println("Courier = " + delivery.fee());
    }
    // Output (JDK 25)
    // Pickup = 0
    // Courier = 60

    // Example 3 - Use one loop for different kinds of tickets
    static void totalTravelFares() {
        T03Ticket[] trip = {new T03Bus(), new T03Train(), new T03Bus()};
        int total = 0;
        for (T03Ticket ticket : trip) {
            total += ticket.fare(); // Each ticket supplies its own fare.
        }
        System.out.println("Trip total = " + total);
    }
    // Output (JDK 25)
    // Trip total = 140
}

abstract class T03Pet {
    abstract String voice();
}

class T03Cat extends T03Pet {
    @Override
    String voice() { return "Meow"; }

    void climb() { System.out.println("Climbing"); }
}

abstract class T03Delivery {
    abstract int fee();
}

class T03Pickup extends T03Delivery {
    @Override
    int fee() { return 0; }
}

class T03Courier extends T03Delivery {
    @Override
    int fee() { return 60; }
}

abstract class T03Ticket {
    abstract int fare();
}

class T03Bus extends T03Ticket {
    @Override
    int fare() { return 20; }
}

class T03Train extends T03Ticket {
    @Override
    int fare() { return 100; }
}

/*
Common mistakes
Use extends with an abstract superclass. Do not try to create the superclass directly.
You cannot call a subclass-only method through a reference whose type lacks that method.
*/
