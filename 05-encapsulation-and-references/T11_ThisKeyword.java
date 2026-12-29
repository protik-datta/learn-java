/*
Topic  055 | The this keyword
What   Inside an instance method or constructor, this refers to the current object.
Why    It tells Java which field you mean and lets one constructor reuse another constructor's setup.
Run    In this folder, use JDK 25.
       javac T11_ThisKeyword.java
       java T11_ThisKeyword
*/

public class T11_ThisKeyword {
    public static void main(String[] args) {
        resolveNameConflict();
        callCurrentMethod();
        chainConstructors();
    }

    // Example 1 - Separate a field from a matching parameter
    static void resolveNameConflict() {
        T11Badge badge = new T11Badge("Nila");
        badge.setName("Mira");
        System.out.println("Badge = " + badge.getName());
    }
    // Output (JDK 25)
    // Badge = Mira

    // Example 2 - Call another method on the current object
    static void callCurrentMethod() {
        T11Item pen = new T11Item(15);
        T11Item bag = new T11Item(90);
        System.out.println(pen.pairCost() + " and " + bag.pairCost());
        // System.out.println(this); // Compile error. A static method has no current object.
    }
    // Output (JDK 25)
    // 30 and 180

    // Example 3 - Set standard options before a custom choice
    static void chainConstructors() {
        T11Ticket ticket = new T11Ticket("Mira");
        System.out.println(ticket.label());
    }
    // Output (JDK 25)
    // Mira in zone A
}

class T11Badge {
    private String name;

    T11Badge(String name) {
        this.name = name; // Field on the left, parameter on the right.
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

class T11Item {
    private int price;

    T11Item(int price) {
        this.price = price;
    }

    int cost(int count) {
        return price * count;
    }

    int pairCost() {
        return this.cost(2); // The receiver is the item that got the pairCost call.
    }
}

class T11Ticket {
    private String name;
    private String zone;

    T11Ticket() {
        name = "Guest";
        zone = "A";
    }

    T11Ticket(String name) {
        this(); // First run the no-argument constructor on this same ticket.
        this.name = name; // Keep the standard zone and replace the name.
    }

    String label() {
        return name + " in zone " + zone;
    }
}

/*
Common mistakes
The statement row = row assigns the parameter to itself. Use this.row = row to change
the field.
Java 25 allows argument checks before this(...). Check that the argument
list matches another constructor.
*/
