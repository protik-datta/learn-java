/*
Topic  044 | Instance and static methods
What   An instance method runs on a chosen object. A static method belongs to the class.
Why    The call tells the reader whether an operation needs a particular object's state.
Run    In this folder, use JDK 25.
       javac T12_InstanceAndStaticMethods.java
       java T12_InstanceAndStaticMethods
*/

public class T12_InstanceAndStaticMethods {
    public static void main(String[] args) {
        callInstanceMethod();
        callStaticMethod();
        checkDelivery();
    }

    // Example 1 - Read state through a particular object
    static void callInstanceMethod() {
        // Choose an instance method when the answer depends on a particular object.
        T12Battery phone = new T12Battery();
        System.out.println("Minutes = " + phone.minutesLeft());
    }
    // Output (JDK 25)
    // Minutes = 80

    // Example 2 - Use a calculation that needs only an argument
    static void callStaticMethod() {
        int minutes = T12Time.toMinutes(3); // No T12Time object is needed.
        System.out.println("Minutes = " + minutes);
    }
    // Output (JDK 25)
    // Minutes = 180

    // Example 3 - Combine an order total with a shared rule
    static void checkDelivery() {
        // A static method has no current object. Pass the order it should check.
        T12Order order = new T12Order();
        order.quantity = 3;
        System.out.println("Total = " + order.total());
        System.out.println("Free delivery = " + T12Order.qualifies(order));
    }
    // Output (JDK 25)
    // Total = 600
    // Free delivery = true
}

class T12Battery {
    int percent = 40;

    int minutesLeft() {
        return percent * 2; // Uses this battery's charge.
    }
}

class T12Time {
    static int toMinutes(int hours) {
        return hours * 60;
    }
}

class T12Order {
    int quantity;
    static int minimum = 500;

    int total() {
        return quantity * 200;
    }

    static boolean qualifies(T12Order order) {
        // return total() >= minimum; // Compile error. Which order?
        return order.total() >= minimum; // The parameter supplies the object.
    }
}

/*
Common mistakes
A static method cannot use an instance field by name alone. Choose an object first.
Calling an instance method with just a class name gives a compile error. Use a reference
to the intended object.
*/
