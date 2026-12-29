/*
Topic  045 | Private fields and encapsulation
What   Encapsulation keeps data and the methods that protect it together inside a class.
Why    One check inside the class protects every caller and makes later changes easier.
Run    In this folder, use JDK 25.
       javac T01_PrivateFieldsAndEncapsulation.java
       java T01_PrivateFieldsAndEncapsulation
*/

public class T01_PrivateFieldsAndEncapsulation {
    public static void main(String[] args) {
        openGate();
        reserveSeats();
        readTravelTime();
    }

    // Example 1 - Use a public action to change private state
    static void openGate() {
        // Encapsulation keeps the private state and the public actions in one class.
        T01Gate gate = new T01Gate();
        // gate.open = true; // Compile error. Only the gate can access open directly.
        gate.unlock();
        System.out.println("Can enter = " + gate.canEnter());
    }
    // Output (JDK 25)
    // Can enter = true

    // Example 2 - Keep the seat count valid
    static void reserveSeats() {
        T01Show show = new T01Show();
        show.reserve(2);
        show.reserve(5); // Only one seat remains. This request fails.
        System.out.println("Seats left = " + show.seatsLeft());
    }
    // Output (JDK 25)
    // Seats left = 1

    // Example 3 - Hide the way a journey stores time
    static void readTravelTime() {
        T01Trip trip = new T01Trip();
        // The schedule can keep this call even if the trip later stores total minutes.
        System.out.println("Travel time in minutes = " + trip.totalMinutes());
    }
    // Output (JDK 25)
    // Travel time in minutes = 95
}

class T01Gate {
    private boolean open = false;

    public void unlock() {
        open = true;
    }

    public boolean canEnter() {
        return open;
    }
}

class T01Show {
    private int seats = 3;

    public void reserve(int count) {
        if (count > 0 && count <= seats) {
            seats -= count;
        }
    }

    public int seatsLeft() {
        return seats;
    }
}

class T01Trip {
    private int hours = 1;
    private int minutes = 35;

    public int totalMinutes() {
        return hours * 60 + minutes; // Only this class needs the conversion rule.
    }
}

/*
Common mistakes
A private field still needs careful methods. Check a request before changing the field.
Making a field public to fix an access error lets callers bypass the rules.
*/
