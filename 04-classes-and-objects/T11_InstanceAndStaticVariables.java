/*
Topic  043 | Instance and static variables
What   Each object has its own instance fields. A static field belongs to the class and is shared.
Why    One shared field can hold a common rate while each object keeps its own quantity.
Run    In this folder, use JDK 25.
       javac T11_InstanceAndStaticVariables.java
       java T11_InstanceAndStaticVariables
*/

public class T11_InstanceAndStaticVariables {
    public static void main(String[] args) {
        keepSeparateCounts();
        countRegistrations();
        changeTicketPrice();
    }

    // Example 1 - Each object has its own field
    static void keepSeparateCounts() {
        T11Basket first = new T11Basket();
        T11Basket second = new T11Basket();
        first.items++;
        System.out.println(first.items + " and " + second.items);
    }
    // Output (JDK 25)
    // 1 and 0

    // Example 2 - Count new objects in a shared field
    static void countRegistrations() {
        System.out.println("Before = " + T11Member.count);
        T11Member first = new T11Member();
        T11Member second = new T11Member();
        System.out.println("Member IDs = " + first.id + ", " + second.id);
        System.out.println("Registered = " + T11Member.count);
    }
    // Output (JDK 25)
    // Before = 0
    // Member IDs = 1, 2
    // Registered = 2

    // Example 3 - Observe a shared change on existing bookings
    static void changeTicketPrice() {
        T11Ticket a = new T11Ticket();
        T11Ticket b = new T11Ticket();
        b.seats = 3;
        System.out.println("Before = " + a.total() + ", " + b.total());
        T11Ticket.price = 60; // Both totals use this price on their next call.
        System.out.println("After = " + a.total() + ", " + b.total());
    }
    // Output (JDK 25)
    // Before = 50, 150
    // After = 60, 180
}

class T11Basket {
    int items = 0; // One copy per basket
}

class T11Member {
    static int count = 0; // One count for the whole class
    int id;

    T11Member() {
        count++;
        id = count; // Each member keeps its own number.
    }
}

class T11Ticket {
    int seats = 1;
    static int price = 50;

    int total() {
        return seats * price;
    }
}

/*
Common mistakes
Making a seat count static would force every booking to share one count.
Access a shared field through the class name. Object syntax can hide the fact that a
change affects everyone.
*/
