/*
Topic  065 | Upcasting
What   Upcasting converts a subclass reference to a superclass reference automatically.
Why    A caller can use the shared part of an object without depending on its exact class.
Run    In this folder, use JDK 25.
       javac T09_Upcasting.java
       java T09_Upcasting
*/

public class T09_Upcasting {
    public static void main(String[] args) {
        shareObject();
        checkAvailableMethods();
        returnDelivery();
    }

    // Example 1 - Confirm both references point to one object
    static void shareObject() {
        T09Dog dog = new T09Dog();
        T09Pet pet = dog; // Automatic upcast.
        System.out.println(pet == dog);
        pet.name = "Spot";
        System.out.println(dog.name);
    }
    // Output (JDK 25)
    // true
    // Spot

    // Example 2 - Call shared and specialized operations
    static void checkAvailableMethods() {
        T09Camera camera = new T09Camera();
        T09Device device = camera;
        device.start(); // The override is still used.
        // device.focus(); // Compile error. T09Device has no focus() method.
        camera.focus();
    }
    // Output (JDK 25)
    // Camera on
    // Focused

    // Example 3 - Upcast at a return statement
    static void returnDelivery() {
        T09Delivery packageTrip = T09Shop.schedule();
        System.out.println("Arrival in " + packageTrip.days() + " day");
    }
    // Output (JDK 25)
    // Arrival in 1 day
}

class T09Pet {
    String name;
}

class T09Dog extends T09Pet {
}

class T09Device {
    void start() { System.out.println("On"); }
}

class T09Camera extends T09Device {
    @Override
    void start() { System.out.println("Camera on"); }

    void focus() { System.out.println("Focused"); }
}

class T09Delivery {
    int days() { return 4; }
}

class T09Express extends T09Delivery {
    @Override
    int days() { return 1; }
}

class T09Shop {
    static T09Delivery schedule() {
        return new T09Express(); // The return type requests an upcast.
    }
}

/*
Common mistakes
The assignment does not copy the object. A change through one reference can be seen
through the other.
A subclass-only method still exists, but a superclass variable cannot call it directly.
*/
