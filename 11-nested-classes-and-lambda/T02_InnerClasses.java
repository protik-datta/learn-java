/*
 * Topic 122 - Inner classes
 * What - A non-static member class is an inner class linked to an enclosing object.
 * Why - An inner object can read and change the state of its own enclosing object.
 * Run from this folder with JDK 25.
 * javac T02_InnerClasses.java
 * java T02_InnerClasses
 */

public class T02_InnerClasses {
    public static void main(String[] args) {
        attachCounter();
        shareDoorTotal();
        compareDoors();
    }

    // Example 1 - Attach a counter to a door
    private static void attachCounter() {
        T02_Door door = new T02_Door();
        T02_Door.Counter counter = door.new Counter(); // Select the enclosing door.
        counter.enter();
        System.out.println(counter.total());
    }
    // Output (JDK 25)
    // 1

    // Example 2 - Share one door total
    private static void shareDoorTotal() {
        T02_Door door = new T02_Door();
        T02_Door.Counter left = door.new Counter();
        T02_Door.Counter right = door.new Counter();
        left.enter();
        right.enter();
        System.out.println("Left reads " + left.total());
        System.out.println("Right reads " + right.total());
    }
    // Output (JDK 25)
    // Left reads 2
    // Right reads 2

    // Example 3 - Count visitors at separate doors
    private static void compareDoors() {
        T02_Door north = new T02_Door();
        T02_Door south = new T02_Door();
        T02_Door.Counter a = north.makeCounter();
        T02_Door.Counter b = south.makeCounter();
        a.enter();
        a.enter();
        b.enter();
        System.out.println("North " + a.total() + ", South " + b.total());
    }
    // Output (JDK 25)
    // North 2, South 1
}

class T02_Door {
    private int entries;

    class Counter {
        void enter() {
            entries++; // This field belongs to the enclosing door.
        }

        int total() {
            return entries;
        }
    }

    Counter makeCounter() {
        return new Counter(); // This door supplies the enclosing instance.
    }
}

/*
Common mistakes
A static main has no current outer object. Supply one when creating an inner object.
Choosing the wrong outer object can change the wrong total even when the code compiles.
*/
