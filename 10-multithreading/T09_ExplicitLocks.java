/*
 * Topic 120 - Explicit locks
 * What - A Lock gives the program explicit methods to acquire and release a lock.
 * Why - Workers can take turns on shared data even when a method exits early.
 * Run from this folder with JDK 25.
 * javac T09_ExplicitLocks.java
 * java T09_ExplicitLocks
 * Either shop can pay first. The final balance is the same.
 */

// These imports give short names to the lock interface and its implementation.
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class T09_ExplicitLocks {
    public static void main(String[] args) throws InterruptedException {
        protectUpdate();
        rejectAndRetry();
        payAtTwoShops();
    }

    // Example 1 - Acquire a lock and release it
    private static void protectUpdate() {
        Lock lock = new ReentrantLock();
        int points = 10;
        lock.lock(); // Acquire before entering try.
        try {
            points += 5;
        } finally {
            lock.unlock(); // Also runs if the update throws.
        }
        System.out.println("Points = " + points);
    }
    // Output (JDK 25)
    // Points = 15

    // Example 2 - Release the lock on an early return
    private static void rejectAndRetry() {
        T09Wallet wallet = new T09Wallet();
        System.out.println("Spend 70 = " + wallet.spend(70)); // Returns early.
        System.out.println("Spend 20 = " + wallet.spend(20));
        System.out.println("Balance = " + wallet.balance);
    }
    // Output (JDK 25)
    // Spend 70 = false
    // Spend 20 = true
    // Balance = 30

    // Example 3 - Protect a shared wallet at two shops
    private static void payAtTwoShops() throws InterruptedException {
        T09Wallet wallet = new T09Wallet();
        // () -> supplies a task. Both shops use the same wallet lock.
        Thread cafe = new Thread(() -> wallet.spend(30));
        Thread store = new Thread(() -> wallet.spend(30));
        cafe.start();
        store.start();
        cafe.join();
        store.join();
        System.out.println("Balance after two attempts = " + wallet.balance);
    }
    // Output (JDK 25)
    // Balance after two attempts = 20
}

class T09Wallet {
    private final Lock lock = new ReentrantLock();
    int balance = 50;

    boolean spend(int cost) {
        lock.lock(); // A competing shop waits here until the owner unlocks.
        try {
            if (cost <= 0 || cost > balance) {
                return false; // finally still releases the lock.
            }
            balance -= cost;
            return true;
        } finally {
            lock.unlock();
        }
    }
}

/*
Common mistakes
Forgetting unlock can leave another thread waiting indefinitely.
Only the thread holding the lock should release it. Avoid a new lock for each update.
*/
