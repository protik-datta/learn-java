/*
 * Topic 119 - Synchronized methods and blocks
 * What - The synchronized keyword lets only one thread at a time hold a given object lock.
 * Why - Sharing one lock keeps competing updates from overwriting each other.
 * Run from this folder with JDK 25.
 * javac T08_SynchronizedMethodsAndBlocks.java
 * java T08_SynchronizedMethodsAndBlocks
 * Either buyer can win. Only one can buy the seat.
 */

public class T08_SynchronizedMethodsAndBlocks {
    public static void main(String[] args) throws InterruptedException {
        countVisits();
        useSeparateGates();
        sellLastSeat();
    }

    // Example 1 - Count arrivals with one instance lock
    private static void countVisits() throws InterruptedException {
        T08Gate gate = new T08Gate();
        Thread first = new Thread(() -> gate.enter()); // () -> supplies a task.
        Thread second = new Thread(() -> gate.enter()); // Same gate, same lock.
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Visits = " + gate.visits);
    }
    // Output (JDK 25)
    // Visits = 2

    // Example 2 - Keep two independent counters separate
    private static void useSeparateGates() throws InterruptedException {
        T08Gate east = new T08Gate();
        T08Gate west = new T08Gate();
        Thread a = new Thread(() -> east.enter());
        Thread b = new Thread(() -> west.enter()); // A different instance has its own lock.
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("East = " + east.visits + ", West = " + west.visits);
    }
    // Output (JDK 25)
    // East = 1, West = 1

    // Example 3 - Guard the last seat with a shared lock object
    private static void sellLastSeat() throws InterruptedException {
        T08Booth booth = new T08Booth();
        Thread a = new Thread(() -> booth.buy("A"));
        Thread b = new Thread(() -> booth.buy("B"));
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Seats left = " + booth.seats);
    }
    // Output (JDK 25)
    // A bought a seat
    // B found no seats
    // Seats left = 0
}

class T08Gate {
    int visits;

    synchronized void enter() { // Competing calls on this gate must take turns.
        visits++;
    }
}

class T08Booth {
    private final Object lock = new Object();
    int seats = 1;

    void buy(String customer) {
        synchronized (lock) { // The other buyer waits until this block ends.
            if (seats > 0) {
                seats--; // Check and change while holding the same lock.
                System.out.println(customer + " bought a seat");
            } else {
                System.out.println(customer + " found no seats");
            }
        }
    }
}

/*
Common mistakes
A new lock per call gives each worker a different lock.
Checking stock before acquiring the lock can let two customers buy the last item.
*/
