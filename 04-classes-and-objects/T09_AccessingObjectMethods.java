/*
Topic  041 | Accessing object methods
What   An instance method is an action or calculation that runs on a particular object.
Why    Calling a method lets the object use its own fields to do the work.
Run    In this folder, use JDK 25.
       javac T09_AccessingObjectMethods.java
       java T09_AccessingObjectMethods
*/

public class T09_AccessingObjectMethods {
    public static void main(String[] args) {
        ringBell();
        recordPoints();
        compareFares();
    }

    // Example 1 - Call a method with no arguments
    static void ringBell() {
        T09Bell door = new T09Bell();
        door.ring(); // Parentheses make this a call.
    }
    // Output (JDK 25)
    // Ding

    // Example 2 - Pass arguments to a method that changes state
    static void recordPoints() {
        T09Team team = new T09Team();
        team.score(2);
        team.score(3); // Both calls update the same team.
        System.out.println("Points = " + team.points);
    }
    // Output (JDK 25)
    // Points = 5

    // Example 3 - Use return values from two objects
    static void compareFares() {
        T09Route local = new T09Route(20);
        T09Route express = new T09Route(35);
        int localCost = local.costFor(3);
        int expressCost = express.costFor(3); // Same argument, different fare.
        System.out.println("Savings = " + (expressCost - localCost));
    }
    // Output (JDK 25)
    // Savings = 45
}

class T09Bell {
    void ring() {
        System.out.println("Ding");
    }
}

class T09Team {
    int points = 0;

    void score(int amount) {
        points += amount;
    }
}

class T09Route {
    int fare;

    T09Route(int price) {
        fare = price;
    }

    int costFor(int riders) {
        return fare * riders;
    }
}

/*
Common mistakes
Even a call with no arguments needs parentheses.
A void call cannot supply a value for an assignment. Call the action first, then read
the result if needed.
*/
