/*
Topic  070 | Abstract classes
What   An abstract class is a base class you cannot create directly. It supports abstraction by exposing useful operations and hiding details from callers.
Why    Related classes can share fields and code while callers work with specific objects such as labs.
Run    In this folder, use JDK 25.
       javac T01_AbstractClasses.java
       java T01_AbstractClasses
*/

public class T01_AbstractClasses {
    public static void main(String[] args) {
        useConcreteMethod();
        setRoomNumbers();
        spendMealCredit();
    }

    // An abstract class can hold fields, constructors and methods with bodies.
    // Example 1 - Use a method with a body
    static void useConcreteMethod() {
        // T01Tool tool = new T01Tool(); // An abstract class cannot be created directly.
        T01Pen pen = new T01Pen();
        System.out.println(pen.purpose()); // Inherited from the abstract class.
    }
    // Output (JDK 25)
    // Writing

    // Example 2 - Initialize each object's own field
    static void setRoomNumbers() {
        T01Lab first = new T01Lab(201);
        T01Lab second = new T01Lab(305);
        System.out.println(first.label());
        System.out.println(second.label());
    }
    // Output (JDK 25)
    // Room 201
    // Room 305

    // Example 3 - Hide the balance update behind one operation
    static void spendMealCredit() {
        T01MealCard card = new T01MealCard(150);
        card.pay(40); // The caller only needs the amount.
        card.pay(120); // The card checks the balance before paying.
        System.out.println("Credit left = " + card.credit());
    }
    // Output (JDK 25)
    // Payment declined
    // Credit left = 110
}

abstract class T01Tool {
    String purpose() { return "Writing"; }
}

class T01Pen extends T01Tool {
}

abstract class T01Room {
    private int number;

    T01Room(int number) { this.number = number; }
    String label() { return "Room " + number; }
}

class T01Lab extends T01Room {
    T01Lab(int number) { super(number); } // Initialize the room part of this lab.
}

abstract class T01Card {
    private int balance;

    T01Card(int balance) { this.balance = balance; }

    void pay(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Payment declined");
        }
    }

    int credit() { return balance; }
}

class T01MealCard extends T01Card {
    T01MealCard(int credit) { super(credit); }
}

/*
Common mistakes
Do not write new T01Room(201). The class is abstract even though it has a constructor.
If the parent requires a number, pass it with super(number) at the start of the
child constructor.
*/
