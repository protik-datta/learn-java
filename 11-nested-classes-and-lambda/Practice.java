/*
 * Practice - Nested classes and lambdas
 * Run from this folder with JDK 25.
 * javac Practice.java
 * java Practice
 */

// Try each question in a separate method. Compare your results with Solutions.java.
public class Practice {
    public static void main(String[] args) {

        // Nest a static Legend class in Atlas. Give it a symbol field set to "River". Create a
        // legend without an atlas and print the symbol.
        System.out.println("Question 1 - Map legend (Easy)");

        // Give Library a private books field starting at 4. Create an inner Loan from one
        // library. Let borrow() reduce the count by one and print the count after two calls.
        System.out.println("Question 2 - Book loan (Easy)");

        // Give Bag a static unit "g" and a weight of 250. Write a static nested Label whose
        // text(Bag bag) method returns the weight and unit. Print the result.
        System.out.println("Question 3 - Weight label (Easy)");

        // In a method, set a local prefix to "D". Declare a local Ticket class that uses the
        // prefix and a number. Print tickets D7 and D8 using two objects.
        System.out.println("Question 4 - Desk tickets (Easy)");

        // Capture the local string "Quiz" in an anonymous Runnable. Print "Quiz today" from
        // run(). Write a lambda for the same task and run both.
        System.out.println("Question 5 - Two reminders (Easy)");

        // Use the name limit for a Hall field of 90, an inner Room field of 40 and a print
        // parameter of 25. Print the parameter, inner field and outer field in that order.
        System.out.println("Question 6 - Room limits (Medium)");

        // Declare an annotated functional interface Rule with int apply(int value). Implement
        // it in a class that adds 5. Call it through a Rule variable with 17 and print the
        // result.
        System.out.println("Question 7 - Bonus rule (Medium)");

        // Use a two-parameter lambda to multiply quantity by price and add a captured delivery
        // fee of 20. Use a block body. Print the bill for 3 items at 15 each.
        System.out.println("Question 8 - Delivery bill (Medium)");

        // Use a one-parameter boolean lambda to check for at least 3 seats. Process an
        // ArrayList containing 2, 5, 3 and 0 with forEach. Print only the counts that qualify.
        System.out.println("Question 9 - Available seats (Medium)");

        // Give Gate a private count and an inner Scanner that increments it. Create two gates.
        // Capture the first gate in a zero-parameter report lambda. Scan twice at the first
        // gate and once at the second, then run the report for the first.
        System.out.println("Question 10 - Gate report (Medium)");
    }
    // Output (JDK 25)
    // Question 1 - Map legend (Easy)
    // Question 2 - Book loan (Easy)
    // Question 3 - Weight label (Easy)
    // Question 4 - Desk tickets (Easy)
    // Question 5 - Two reminders (Easy)
    // Question 6 - Room limits (Medium)
    // Question 7 - Bonus rule (Medium)
    // Question 8 - Delivery bill (Medium)
    // Question 9 - Available seats (Medium)
    // Question 10 - Gate report (Medium)
}
