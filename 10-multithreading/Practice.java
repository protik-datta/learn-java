/*
 * Practice for topics 112-120
 * Run with JDK 25 from this folder.
 * javac Practice.java
 * java Practice
 * Solve each question separately, then compare with the matching number in Solutions.
 * In question 6 the three job lines can appear in any order.
 */
public class Practice {
    public static void main(String[] args) {
        System.out.println("Question 1 - Easy - "
                + "Print the name of the thread running main.");
        System.out.println("Question 2 - Easy - "
                + "Implement Runnable to print a course code. Call one task directly twice.");
        System.out.println("Question 3 - Easy - "
                + "Give a thread the name Lab. Print the current thread name using run(), then start() and join().");
        System.out.println("Question 4 - Medium - "
                + "Interrupt a sleeping task or its next sleep. Join it and print its final isAlive().");
        System.out.println("Question 5 - Easy - "
                + "In JavaFXApplicationThread, which thread adds the scores? How should it send the total to the label?");
        System.out.println("Question 6 - Medium - "
                + "Use a fixed pool of two for jobs A, B and C. Close it and wait for completion.");
        System.out.println("Question 7 - Medium - "
                + "Trace two readers of 10 who each add 2 to their copy. Print the expected and lost-update totals.");
        System.out.println("Question 8 - Medium - "
                + "Two threads each add 2 to a shared total of 10. Use a synchronized method and print the result.");
        System.out.println("Question 9 - Medium - "
                + "Two buyers each try to take 3 of 5 books. Use one ReentrantLock and finally. Print stock left.");
    }
    // Output (JDK 25)
    // Question 1 - Easy - Print the name of the thread running main.
    // Question 2 - Easy - Implement Runnable to print a course code. Call one task directly twice.
    // Question 3 - Easy - Give a thread the name Lab. Print the current thread name using run(), then start() and join().
    // Question 4 - Medium - Interrupt a sleeping task or its next sleep. Join it and print its final isAlive().
    // Question 5 - Easy - In JavaFXApplicationThread, which thread adds the scores? How should it send the total to the label?
    // Question 6 - Medium - Use a fixed pool of two for jobs A, B and C. Close it and wait for completion.
    // Question 7 - Medium - Trace two readers of 10 who each add 2 to their copy. Print the expected and lost-update totals.
    // Question 8 - Medium - Two threads each add 2 to a shared total of 10. Use a synchronized method and print the result.
    // Question 9 - Medium - Two buyers each try to take 3 of 5 books. Use one ReentrantLock and finally. Print stock left.
}
