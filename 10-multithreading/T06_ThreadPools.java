/*
 * Topic 117 - Thread pools
 * What - A fixed thread pool keeps a limited number of workers to run submitted tasks.
 * Why - Reusing workers saves the cost of creating a new thread for every small job.
 * Run from this folder with JDK 25.
 * javac T06_ThreadPools.java
 * java T06_ThreadPools
 * Worker names can vary. Parcel lines may appear in any order.
 */

// These imports give short names to the pool interface, its factory and time units.
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class T06_ThreadPools {
    private static void waitForPool(ExecutorService pool) throws InterruptedException {
        if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
            throw new IllegalStateException("Pool still busy");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        runOneJob();
        reuseWorker();
        packOrders();
    }

    // Example 1 - Run one task and close the pool
    private static void runOneJob() throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(1);
        try {
            pool.execute(() -> System.out.println("Receipt ready")); // () -> supplies the task.
        } finally {
            pool.shutdown(); // Finish accepted jobs and refuse new ones.
        }
        System.out.println("Closed = " + pool.awaitTermination(5, TimeUnit.SECONDS));
    }
    // Output (JDK 25)
    // Receipt ready
    // Closed = true

    // Example 2 - See one worker handle two jobs
    private static void reuseWorker() throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(1);
        try {
            Runnable identify = () -> System.out.println(Thread.currentThread().getName());
            pool.execute(identify);
            pool.execute(identify); // The same worker takes the next task.
        } finally {
            pool.shutdown();
        }
        waitForPool(pool);
    }
    // Output (JDK 25)
    // pool-2-thread-1
    // pool-2-thread-1

    // Example 3 - Share three parcel jobs between two workers
    private static void packOrders() throws InterruptedException {
        // At most two jobs run at once. Any extra jobs wait in a queue.
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            for (String item : new String[] {"Book", "Pen", "Bag"}) {
                pool.execute(() -> System.out.println("Packed " + item));
            }
        } finally {
            pool.shutdown();
        }
        waitForPool(pool);
        System.out.println("Orders complete");
    }
    // Output (JDK 25)
    // Packed Pen
    // Packed Bag
    // Packed Book
    // Orders complete
}

/*
Common mistakes
Leaving a pool open can keep the program alive. Submitting after shutdown can fail.
Do not assume shutdown waits for completion or that every task gets a new worker.
*/
