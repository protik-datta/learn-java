/*
Topic  033 | OOP principles
What   Object-oriented programming (OOP) groups related data and actions in objects.
Why    Each object can take care of one job, such as keeping a fare balance valid.
Run    In this folder, use JDK 25.
       javac T01_OOPPrinciples.java
       java T01_OOPPrinciples
*/

public class T01_OOPPrinciples {
    public static void main(String[] args) {
        groupDataAndActions();
        protectTheBalance();
        reusePassBehavior();
        chargeDifferentFares();
    }

    // Example 1 - Keep a counter with its action
    static void groupDataAndActions() {
        // Group the rider count and the action that changes it in one object.
        // new creates an object. The dot reaches its data or asks it to act.
        T01Counter gate = new T01Counter();
        gate.countRider();
        System.out.println("Riders = " + gate.riders);
    }
    // Output (JDK 25)
    // Riders = 1

    // Example 2 - Encapsulation and abstraction
    static void protectTheBalance() {
        T01Card card = new T01Card();
        // Encapsulation keeps the balance and its safety check inside the card.
        // Abstraction lets the rider ask to pay without handling those steps.
        System.out.println(card.payFare(30));
        System.out.println(card.payFare(30)); // Only 20 remains.
        // card.balance = -5; // Compile error because balance is private.
    }
    // Output (JDK 25)
    // true
    // false

    // Example 3 - Inheritance
    static void reusePassBehavior() {
        T01StudentPass student = new T01StudentPass();
        // T01StudentPass gets the zone method from its parent, T01Pass.
        System.out.println(student.zone());
    }
    // Output (JDK 25)
    // City

    // Example 4 - Polymorphism at a ticket gate
    static void chargeDifferentFares() {
        T01Pass pass = new T01Pass();
        System.out.println("Regular = " + pass.fare());
        pass = new T01StudentPass();
        // Polymorphism means the same call now uses the student object's version.
        System.out.println("Student = " + pass.fare());
    }
    // Output (JDK 25)
    // Regular = 30
    // Student = 15
}

class T01Counter {
    int riders = 0;

    void countRider() {
        riders++;
    }
}

class T01Card {
    private int balance = 50; // Only code inside this class changes it.

    boolean payFare(int fare) {
        if (fare <= 0 || fare > balance) {
            return false;
        }
        balance -= fare;
        return true;
    }
}

class T01Pass {
    String zone() {
        return "City";
    }

    int fare() {
        return 30;
    }
}

// extends lets the student pass inherit behavior from the regular pass.
class T01StudentPass extends T01Pass {
    int fare() {
        return 15;
    }
}

/*
Common mistakes
Changing a balance directly would bypass the safety check. Ask the card to pay instead.
A student pass can inherit a method and supply its own fare. Check which object receives
the call.
*/
