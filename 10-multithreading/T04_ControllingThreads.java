/*
 * Topic 115 - Controlling threads
 * What - Thread methods let us pause, wait for completion and request cancellation.
 * Why - A caller may need a finished result or a way to end a long wait.
 * Run from this folder with JDK 25.
 * javac T04_ControllingThreads.java
 * java T04_ControllingThreads
 * The last two print jobs can finish in either order.
 */

public class T04_ControllingThreads {
    public static void main(String[] args) throws InterruptedException {
        pauseBriefly();
        trackDelivery();
        cancelReminder();
        suggestPriority();
    }

    // Example 1 - Pause the calling thread
    private static void pauseBriefly() throws InterruptedException {
        System.out.println("Waiting");
        Thread.sleep(20); // Pause main for about 20 ms. An interrupt can end the wait early.
        System.out.println("Resumed");
    }
    // Output (JDK 25)
    // Waiting
    // Resumed

    // Example 2 - Check a delivery before starting and after joining
    private static void trackDelivery() throws InterruptedException {
        // () -> gives the Runnable body.
        Thread courier = new Thread(() -> System.out.println("Delivered"));
        System.out.println("Before start = " + courier.isAlive());
        courier.start();
        courier.join(); // Wait until the courier has finished.
        System.out.println("After join = " + courier.isAlive());
    }
    // Output (JDK 25)
    // Before start = false
    // Delivered
    // After join = false

    // Example 3 - Cancel a waiting reminder
    private static void cancelReminder() throws InterruptedException {
        // isAlive stays true from start until the worker finishes.
        Thread reminder = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(1000); // A pending interrupt also ends this wait.
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt(); // Restore the cleared flag before exiting.
                System.out.println("Reminder cancelled");
            }
        });
        reminder.start();
        System.out.println("Active = " + reminder.isAlive());
        reminder.interrupt(); // Request cancellation. The worker decides how to respond.
        reminder.join();
    }
    // Output (JDK 25)
    // Active = true
    // Reminder cancelled

    // Example 4 - Offer scheduling hints to two print jobs
    private static void suggestPriority() throws InterruptedException {
        Thread draft = new Thread(() -> {
            Thread.yield(); // The scheduler may ignore this hint.
            System.out.println("Draft printed");
        });
        Thread bill = new Thread(() -> System.out.println("Bill printed"));
        bill.setPriority(Thread.NORM_PRIORITY + 1); // No promise that the bill wins.
        draft.start();
        bill.start();
        draft.join();
        bill.join();
    }
    // Output (JDK 25)
    // Draft printed
    // Bill printed
}

/*
Common mistakes
Calling sleep through a worker reference still pauses the caller.
Do not swallow InterruptedException and continue waiting. Priority cannot enforce order.
*/
