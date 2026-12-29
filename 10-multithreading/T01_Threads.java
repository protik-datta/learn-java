/*
 * Topic 112 - Threads
 * What - A thread follows one path of instructions through a program.
 * Why - Separate tasks can make progress during the same period.
 * Run from this folder with JDK 25.
 * javac T01_Threads.java
 * java T01_Threads
 * Toast and juice can print in either order. Serving always comes last.
 */

public class T01_Threads {
    public static void main(String[] args) throws InterruptedException {
        identifyMain();
        prepareTea();
        prepareOrder();
    }

    // Example 1 - Find the thread running main
    private static void identifyMain() {
        Thread here = Thread.currentThread();
        System.out.println("Running on " + here.getName());
    }
    // Output (JDK 25)
    // Running on main

    // Example 2 - Follow two steps on one thread
    private static void prepareTea() {
        System.out.println("Boil water");
        System.out.println("Brew tea"); // This call follows the first one.
    }
    // Output (JDK 25)
    // Boil water
    // Brew tea

    // Example 3 - Prepare two parts of a cafe order concurrently
    private static void prepareOrder() throws InterruptedException {
        // () -> supplies the work. start runs it on a new thread.
        // The two jobs can take turns on one core or run in parallel on two cores.
        Thread baker = new Thread(() -> System.out.println("Toast ready"));
        baker.start();
        System.out.println("Juice ready"); // The main thread does its own job.
        baker.join(); // Wait for the baker. An interrupted wait can throw InterruptedException.
        System.out.println("Serve order");
    }
    // Output (JDK 25)
    // Juice ready
    // Toast ready
    // Serve order
}

/*
Common mistakes
Do not assume that a worker prints first just because it starts first.
Concurrency does not require two CPU cores.
*/
