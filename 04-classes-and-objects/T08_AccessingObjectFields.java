/*
Topic  040 | Accessing object fields
What   The dot operator selects a field of the object reached through a reference.
Why    Choosing the right object lets you read or update one record without changing another.
Run    In this folder, use JDK 25.
       javac T08_AccessingObjectFields.java
       java T08_AccessingObjectFields
*/

public class T08_AccessingObjectFields {
    public static void main(String[] args) {
        readAField();
        changeAField();
        moveStock();
    }

    // Example 1 - Read a field into a local variable
    static void readAField() {
        T08Bus bus = new T08Bus();
        int seats = bus.capacity; // Read the value to the right of the dot.
        System.out.println("Seats = " + seats);
    }
    // Output (JDK 25)
    // Seats = 32

    // Example 2 - Replace a value and then increase it
    static void changeAField() {
        T08Meter meter = new T08Meter();
        meter.reading = 120;
        int before = meter.reading; // Save the number before the update.
        meter.reading += 8;
        System.out.println("Before = " + before);
        System.out.println("After = " + meter.reading);
    }
    // Output (JDK 25)
    // Before = 120
    // After = 128

    // Example 3 - Update fields on two different objects
    static void moveStock() {
        T08Bin shelf = new T08Bin();
        T08Bin counter = new T08Bin();
        shelf.count = 12;
        counter.count = 2;
        shelf.count -= 3; // Three items leave the shelf.
        counter.count += 3;
        System.out.println("Shelf = " + shelf.count);
        System.out.println("Counter = " + counter.count);
        System.out.println("Total = " + (shelf.count + counter.count));
    }
    // Output (JDK 25)
    // Shelf = 9
    // Counter = 5
    // Total = 14
}

class T08Bus {
    int capacity = 32;
}

class T08Meter {
    int reading;
}

class T08Bin {
    int count;
}

/*
Common mistakes
A field name has no call parentheses. Use bin.count to read it.
Using the same reference on both sides of a transfer can leave the other object
unchanged.
*/
