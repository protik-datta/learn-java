/*
Topic  038 | Parameterized constructors
What   A parameterized constructor accepts values from the caller to initialize a new object.
Why    The same class can create objects with different starting values in one step.
Run    In this folder, use JDK 25.
       javac T06_ParameterizedConstructors.java
       java T06_ParameterizedConstructors
*/

public class T06_ParameterizedConstructors {
    public static void main(String[] args) {
        chooseStartingScore();
        labelAProduct();
        bookRooms();
    }

    // Example 1 - Pass a value for each object
    static void chooseStartingScore() {
        T06Score first = new T06Score(5);
        T06Score second = new T06Score(12);
        System.out.println(first.points + " and " + second.points);
        // new T06Score(); // Compile error because an int is required.
    }
    // Output (JDK 25)
    // 5 and 12

    // Example 2 - Match arguments to fields in order
    static void labelAProduct() {
        T06Product item = new T06Product("Pen", 15);
        System.out.println(item.name + " costs " + item.price);
    }
    // Output (JDK 25)
    // Pen costs 15

    // Example 3 - Offer standard and custom booking lengths
    static void bookRooms() {
        // Overloads share a name and differ in their parameter lists.
        T06Booking standard = new T06Booking();
        T06Booking extended = new T06Booking(3); // Selects the int overload.
        System.out.println("Standard nights = " + standard.nights);
        System.out.println("Extended nights = " + extended.nights);
    }
    // Output (JDK 25)
    // Standard nights = 1
    // Extended nights = 3
}

class T06Score {
    int points;

    T06Score(int start) {
        points = start; // Field on the left, parameter on the right.
    }
}

class T06Product {
    String name;
    int price;

    T06Product(String label, int cost) {
        name = label;
        price = cost;
    }
}

class T06Booking {
    int nights;

    T06Booking() {
        nights = 1;
    }

    T06Booking(int stay) {
        nights = stay;
    }
}

/*
Common mistakes
Reversing the assignment changes the parameter and leaves the field unchanged.
Renaming a parameter alone cannot create another overload. Check the types in order.
*/
