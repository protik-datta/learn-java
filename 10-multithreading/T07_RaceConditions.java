/*
 * Topic 118 - Race conditions
 * What - A race condition occurs when timing can change the correctness of a result.
 * Why - Two updates to one shared value can leave only one change in the final result.
 * Run from this folder with JDK 25.
 * javac T07_RaceConditions.java
 * java T07_RaceConditions
 * The gates may write in either order. Both read zero before either writes.
 */

// This import gives a short name to the countdown used to stage a race.
import java.util.concurrent.CountDownLatch;

public class T07_RaceConditions {
    public static void main(String[] args) throws InterruptedException {
        shareCounter();
        traceLostUpdate();
        countArrivals();
    }

    // Example 1 - Read shared state after a worker finishes
    private static void shareCounter() throws InterruptedException {
        T07Counter counter = new T07Counter();
        // () -> supplies a task that uses the same counter object as main.
        Thread visitor = new Thread(() -> counter.value++);
        visitor.start();
        visitor.join(); // The worker's change is visible after join.
        System.out.println("Visits = " + counter.value);
    }
    // Output (JDK 25)
    // Visits = 1

    // Example 2 - Trace two stale copies by hand
    private static void traceLostUpdate() {
        // A lost update happens when one write hides another change.
        int seats = 5;
        int deskA = seats; // Both desks read 5 before either writes.
        int deskB = seats;
        seats = deskA - 1;
        seats = deskB - 1; // Replaces 4 with 4. Two sales should leave 3.
        System.out.println("Seats left = " + seats);
    }
    // Output (JDK 25)
    // Seats left = 4

    // Example 3 - Force two gates to count from the same value
    private static void countArrivals() throws InterruptedException {
        T07Counter counter = new T07Counter();
        CountDownLatch readByBoth = new CountDownLatch(2); // Wait until both gates have read.
        Runnable admit = () -> {
            int old = counter.value; // The critical section begins here.
            readByBoth.countDown(); // Each reader lowers the count once.
            try {
                readByBoth.await(); // At zero, both can continue with their old copies.
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }
            counter.value = old + 1; // Both write 1. The critical section ends here.
        };
        Thread north = new Thread(admit);
        Thread south = new Thread(admit);
        north.start();
        south.start();
        north.join();
        south.join();
        System.out.println("Expected = 2");
        System.out.println("Recorded = " + counter.value);
    }
    // Output (JDK 25)
    // Expected = 2
    // Recorded = 1
}

class T07Counter {
    int value; // Starts at zero.
}

/*
Common mistakes
A correct total in one run does not prove that the code is safe.
Protecting only the write leaves the earlier read exposed.
*/
