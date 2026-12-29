/*
 * Solutions for topics 112-120
 * Run with JDK 25 from this folder.
 * javac Solutions.java
 * java Solutions
 * Question 5 explains JavaFXApplicationThread. Question 6 can print jobs in any order.
 */

// Imports let us refer to pool and lock classes by their short names.
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Solutions {
    public static void main(String[] args) throws InterruptedException {
        // () -> supplies a Runnable body for a thread or pool.
        question1();
        question2();
        question3();
        question4();
        question5();
        question6();
        question7();
        question8();
        question9();
    }

    // Print the name of the thread running main.
    private static void question1() {
        System.out.println("Question 1 - Easy");
        System.out.println(Thread.currentThread().getName());
    }
    // Output (JDK 25)
    // Question 1 - Easy
    // main

    // Implement Runnable to print a course code. Call one task directly twice.
    private static void question2() {
        System.out.println("Question 2 - Easy");
        Runnable notice = new SolutionsNotice("CSE110");
        notice.run();
        notice.run();
    }
    // Output (JDK 25)
    // Question 2 - Easy
    // CSE110
    // CSE110

    // Give a thread the name Lab. Print the current thread name using run(), then start() and join().
    private static void question3() throws InterruptedException {
        System.out.println("Question 3 - Easy");
        Thread lab = new Thread(() -> System.out.println(Thread.currentThread().getName()), "Lab");
        lab.run(); // The caller is main.
        lab.start();
        lab.join();
    }
    // Output (JDK 25)
    // Question 3 - Easy
    // main
    // Lab

    // Interrupt a sleeping task or its next sleep. Join it and print its final isAlive().
    private static void question4() throws InterruptedException {
        System.out.println("Question 4 - Medium");
        Thread timer = new Thread(() -> {
            try {
                while (true) {
                    Thread.sleep(500);
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                System.out.println("Timer stopped");
            }
        });
        timer.start();
        timer.interrupt(); // Even a request just before sleep is detected.
        timer.join();
        System.out.println("Alive = " + timer.isAlive());
    }
    // Output (JDK 25)
    // Question 4 - Medium
    // Timer stopped
    // Alive = false

    // In JavaFXApplicationThread, which thread adds the scores? How should it send the total to the label?
    private static void question5() {
        System.out.println("Question 5 - Easy");
        // This is a reading question. Run JavaFXApplicationThread for the live JavaFX update.
        System.out.println("The worker adds the scores.");
        System.out.println("Platform.runLater(() -> status.setText(\"Total = \" + total));");
        System.out.println("The JavaFX Application Thread runs the queued update.");
    }
    // Output (JDK 25)
    // Question 5 - Easy
    // The worker adds the scores.
    // Platform.runLater(() -> status.setText("Total = " + total));
    // The JavaFX Application Thread runs the queued update.

    // Use a fixed pool of two for jobs A, B and C. Close it and wait for completion.
    private static void question6() throws InterruptedException {
        System.out.println("Question 6 - Medium");
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            for (String job : new String[] {"A", "B", "C"}) {
                pool.execute(() -> System.out.println("Job " + job));
            }
        } finally {
            pool.shutdown();
        }
        if (!pool.awaitTermination(5, TimeUnit.SECONDS)) {
            throw new IllegalStateException("Jobs still running");
        }
        System.out.println("All done");
    }
    // Output (JDK 25)
    // Question 6 - Medium
    // Job B
    // Job A
    // Job C
    // All done

    // Trace two readers of 10 who each add 2 to their copy. Print the expected and lost-update totals.
    private static void question7() {
        System.out.println("Question 7 - Medium");
        int total = 10;
        int first = total;
        int second = total;
        total = first + 2;
        total = second + 2; // The second write replaces the first.
        System.out.println("Expected 14, got " + total);
    }
    // Output (JDK 25)
    // Question 7 - Medium
    // Expected 14, got 12

    // Two threads each add 2 to a shared total of 10. Use a synchronized method and print the result.
    private static void question8() throws InterruptedException {
        System.out.println("Question 8 - Medium");
        SolutionsTotal total = new SolutionsTotal();
        Thread a = new Thread(() -> total.addTwo());
        Thread b = new Thread(() -> total.addTwo());
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Total = " + total.value);
    }
    // Output (JDK 25)
    // Question 8 - Medium
    // Total = 14

    // Two buyers each try to take 3 of 5 books. Use one ReentrantLock and finally. Print stock left.
    private static void question9() throws InterruptedException {
        System.out.println("Question 9 - Medium");
        SolutionsShelf shelf = new SolutionsShelf();
        Thread a = new Thread(() -> shelf.takeThree());
        Thread b = new Thread(() -> shelf.takeThree());
        a.start();
        b.start();
        a.join();
        b.join();
        System.out.println("Books left = " + shelf.stock);
    }
    // Output (JDK 25)
    // Question 9 - Medium
    // Books left = 2
}

class SolutionsNotice implements Runnable {
    private final String course;

    SolutionsNotice(String course) {
        this.course = course;
    }

    @Override
    public void run() {
        System.out.println(course);
    }
}

class SolutionsTotal {
    int value = 10;

    synchronized void addTwo() {
        value += 2;
    }
}

class SolutionsShelf {
    private final Lock lock = new ReentrantLock();
    int stock = 5;

    void takeThree() {
        lock.lock();
        try {
            if (stock >= 3) {
                stock -= 3;
            }
        } finally {
            lock.unlock();
        }
    }
}
