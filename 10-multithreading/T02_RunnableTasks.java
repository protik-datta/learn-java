/*
 * Topic 113 - Runnable tasks
 * What - A Runnable describes work in a public void run() method.
 * Why - The same task can be reused or given to a thread later.
 * Run from this folder with JDK 25.
 * javac T02_RunnableTasks.java
 * java T02_RunnableTasks
 * The printed lines have a fixed order.
 */

public class T02_RunnableTasks {
    public static void main(String[] args) {
        createNotice();
        repeatReminder();
        sendReminders();
    }

    // Example 1 - Create a task and then run it
    private static void createNotice() {
        // Runnable describes a job. Its public run method contains the steps.
        Runnable notice = new T02Notice();
        System.out.println("Notice created");
        notice.run(); // An ordinary call on the main thread.
    }
    // Output (JDK 25)
    // Notice created
    // Class begins

    // Example 2 - Reuse one task with stored data
    private static void repeatReminder() {
        Runnable reminder = new T02Reminder("Lab at 10");
        reminder.run();
        reminder.run(); // Same object, same message.
    }
    // Output (JDK 25)
    // Lab at 10
    // Lab at 10

    // Example 3 - Process different reminders in a list
    private static void sendReminders() {
        Runnable[] jobs = {new T02Reminder("Return book"), new T02Reminder("Pay fee")};
        for (Runnable job : jobs) {
            job.run(); // The loop handles any Runnable.
        }
    }
    // Output (JDK 25)
    // Return book
    // Pay fee
}

class T02Notice implements Runnable {
    @Override
    public void run() {
        System.out.println("Class begins");
    }
}

class T02Reminder implements Runnable {
    private final String message;

    T02Reminder(String message) {
        this.message = message;
    }

    @Override
    public void run() {
        System.out.println(message);
    }
}

/*
Common mistakes
A constructor alone does not execute run().
Keep run() public. A method such as run(int n) does not implement Runnable.run().
*/
