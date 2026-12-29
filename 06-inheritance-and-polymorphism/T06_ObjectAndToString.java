/*
Topic  062 | Object and toString()
What   Object is the common superclass of all Java classes. Its toString() method returns text for an object.
Why    Useful text makes printed records and messages easy to read.
Run    In this folder, use JDK 25.
       javac T06_ObjectAndToString.java
       java T06_ObjectAndToString
*/

public class T06_ObjectAndToString {
    public static void main(String[] args) {
        inspectDefaultText();
        describePoint();
        printReceipt();
    }

    // Example 1 - Recognize inherited Object behavior
    static void inspectDefaultText() {
        T06Marker marker = new T06Marker();
        String name = marker.getClass().getName(); // getClass() comes from Object.
        System.out.println(name);
        // Check the stable prefix because the hash code can vary.
        System.out.println(marker.toString().startsWith(name + "@"));
    }
    // Output (JDK 25)
    // T06Marker
    // true

    // Example 2 - Return text instead of printing inside toString
    static void describePoint() {
        T06Point point = new T06Point(2, 5);
        String text = point.toString();
        System.out.println(text);
    }
    // Output (JDK 25)
    // (2, 5)

    // Example 3 - Use a description in two print contexts
    static void printReceipt() {
        T06Item item = new T06Item("Pen", 15);
        System.out.println(item); // println uses the item's toString().
        System.out.println("Sold " + item);
    }
    // Output (JDK 25)
    // Pen (15 Tk)
    // Sold Pen (15 Tk)
}

class T06Marker {
    // With no extends clause this class inherits directly from Object.
}

class T06Point {
    int x, y;

    T06Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() { return "(" + x + ", " + y + ")"; }
}

class T06Item {
    String name;
    int price;

    T06Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() { return name + " (" + price + " Tk)"; }
}

/*
Common mistakes
Printing inside toString() can add unwanted lines. Return a String instead.
Joining this to a string inside toString() calls the same method again. Use individual
fields.
*/
