/*
Topic  050 | Changing objects inside methods
What   A method can change a shared object or redirect its own reference parameter.
Why    Tracing these two actions tells you which changes the caller will see after the method returns.
Run    In this folder, use JDK 25.
       javac T06_ChangingObjectsInsideMethods.java
       java T06_ChangingObjectsInsideMethods
*/

public class T06_ChangingObjectsInsideMethods {
    public static void main(String[] args) {
        changeSharedObject();
        replaceLocalReference();
        reviseDelivery();
    }

    // Example 1 - Change a field through the parameter
    static void changeSharedObject() {
        T06Counter counter = new T06Counter();
        // Compare a field update here with the parameter assignment in example 2.
        T06Counter.advance(counter);
        System.out.println("After advance = " + counter.value);
    }
    // Output (JDK 25)
    // After advance = 6

    // Example 2 - Assign a new object to the parameter
    static void replaceLocalReference() {
        T06Box box = new T06Box();
        T06Box.replace(box);
        System.out.println("Caller size = " + box.size);
    }
    // Output (JDK 25)
    // Inside size = 9
    // Caller size = 1

    // Example 3 - Make changes before and after reassignment
    static void reviseDelivery() {
        T06Parcel parcel = new T06Parcel();
        T06Parcel.revise(parcel);
        System.out.println("Original room = " + parcel.room);
    }
    // Output (JDK 25)
    // New parcel room = 305
    // Original room = 204
}

class T06Counter {
    int value = 5;

    static void advance(T06Counter target) {
        target.value++; // Both references still lead to this counter.
    }
}

class T06Box {
    int size = 1;

    static void replace(T06Box target) {
        target = new T06Box(); // Only the parameter now reaches this new box.
        target.size = 9;
        System.out.println("Inside size = " + target.size);
    }
}

class T06Parcel {
    int room = 101;

    static void revise(T06Parcel current) {
        current.room = 204; // The caller sees this update.
        current = new T06Parcel();
        current.room = 305; // This update belongs to a different parcel.
        System.out.println("New parcel room = " + current.room);
    }
}

/*
Common mistakes
Check which object the parameter reaches at each line. An earlier field update survives
a later reassignment.
A return value only replaces the caller's variable if the caller stores it there.
*/
