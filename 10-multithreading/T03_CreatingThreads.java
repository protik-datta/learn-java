/*
 * Topic 114 - Creating threads
 * What - A Thread can run a Runnable on a separate path of execution.
 * Why - Workers can handle independent jobs while the caller continues.
 * Run from this folder with JDK 25.
 * javac T03_CreatingThreads.java
 * java T03_CreatingThreads
 * East and West may print in either order.
 */

public class T03_CreatingThreads {
    public static void main(String[] args) throws InterruptedException {
        callDirectly();
        startClerk();
        openDesks();
    }

    // Example 1 - Call run directly
    private static void callDirectly() {
        // Give the thread a task and a name. Construction alone starts no work.
        Thread clerk = new Thread(new T03Report(), "Clerk");
        clerk.run(); // The name belongs to the new object. The caller is still main.
    }
    // Output (JDK 25)
    // Report by main

    // Example 2 - Start a named worker
    private static void startClerk() throws InterruptedException {
        Thread clerk = new Thread(new T03Report(), "Clerk");
        clerk.start(); // The JVM calls run on Clerk.
        clerk.join(); // Keep this example separate from the next one.
    }
    // Output (JDK 25)
    // Report by Clerk

    // Example 3 - Let two desks use the same reporting task
    private static void openDesks() throws InterruptedException {
        Runnable report = new T03Report(); // This task has no changing fields.
        Thread east = new Thread(report, "East");
        Thread west = new Thread(report, "West");
        east.start();
        west.start();
        east.join();
        west.join();
        System.out.println("Both desks finished");
    }
    // Output (JDK 25)
    // Report by East
    // Report by West
    // Both desks finished
}

class T03Report implements Runnable {
    @Override
    public void run() {
        System.out.println("Report by " + Thread.currentThread().getName());
    }
}

/*
Common mistakes
Calling run() directly leaves a new thread unstarted.
Calling start() twice on one Thread throws IllegalThreadStateException.
*/
