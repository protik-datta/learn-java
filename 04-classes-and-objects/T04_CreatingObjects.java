/*
Topic  036 | Creating objects
What   A new expression creates an instance of a class and gives back a reference to it.
Why    Separate objects let the same code track different people, rooms or orders.
Run    In this folder, use JDK 25.
       javac T04_CreatingObjects.java
       java T04_CreatingObjects
*/

public class T04_CreatingObjects {
    public static void main(String[] args) {
        fillOneCup();
        trackSeparateScores();
        issueTickets();
    }

    // Example 1 - Create one instance and use it again
    static void fillOneCup() {
        T04Cup cup = new T04Cup();
        cup.water += 100;
        cup.water += 50; // Use the same cup for the second pour.
        System.out.println("Water in ml = " + cup.water);
    }
    // Output (JDK 25)
    // Water in ml = 150

    // Example 2 - Two objects start alike and change separately
    static void trackSeparateScores() {
        T04Player red = new T04Player();
        T04Player blue = new T04Player();
        red.points += 3; // Only red scores.
        System.out.println("Red = " + red.points);
        System.out.println("Blue = " + blue.points);
    }
    // Output (JDK 25)
    // Red = 3
    // Blue = 0

    // Example 3 - Create a fresh ticket for each visitor
    static void issueTickets() {
        for (int visitor = 1; visitor <= 3; visitor++) {
            T04Ticket ticket = new T04Ticket(); // This line runs three times.
            ticket.number = 100 + visitor;
            System.out.println("Ticket " + ticket.number);
        }
    }
    // Output (JDK 25)
    // Ticket 101
    // Ticket 102
    // Ticket 103
}

class T04Cup {
    int water = 0;
}

class T04Player {
    int points = 0;
}

class T04Ticket {
    int number;
}

/*
Common mistakes
A declaration alone creates no object. Count the times new runs.
Creating a fresh object each time you want to update a total loses the previous object's
running total.
*/
