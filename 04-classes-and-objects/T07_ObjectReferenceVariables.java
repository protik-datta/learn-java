/*
Topic  039 | Object reference variables
What   A variable of a class type can hold a reference that leads to an object.
Why    A reference lets a program reach the same object again or select a different one.
Run    In this folder, use JDK 25.
       javac T07_ObjectReferenceVariables.java
       java T07_ObjectReferenceVariables
*/

public class T07_ObjectReferenceVariables {
    public static void main(String[] args) {
        assignAReference();
        shareOneNote();
        changeSelectedRoute();
    }

    // Example 1 - Declare first and assign later
    static void assignAReference() {
        T07Pen pen; // T07Pen is the reference type.
        pen = new T07Pen();
        System.out.println(pen.color);
    }
    // Output (JDK 25)
    // Blue

    // Example 2 - Two names reach one object
    static void shareOneNote() {
        T07Note original = new T07Note();
        T07Note shared = original; // Both references lead to the same note.
        shared.text = "Meet at noon";
        System.out.println(original.text);
    }
    // Output (JDK 25)
    // Meet at noon

    // Example 3 - Choose another route without editing either route
    static void changeSelectedRoute() {
        T07Route east = new T07Route("East");
        T07Route west = new T07Route("West");
        T07Route selected = east;
        System.out.println("First choice = " + selected.name);
        selected = west; // Change the reference stored in selected.
        System.out.println("New choice = " + selected.name);
        System.out.println("Original route = " + east.name);
    }
    // Output (JDK 25)
    // First choice = East
    // New choice = West
    // Original route = East
}

class T07Pen {
    String color = "Blue";
}

class T07Note {
    String text = "Draft";
}

class T07Route {
    String name;

    T07Route(String direction) {
        name = direction;
    }
}

/*
Common mistakes
A local reference needs a value before you read it. Declaring a name alone is
insufficient.
Copying a reference does not create an independent object. Trace which object each name
reaches.
*/
