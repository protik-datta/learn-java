/*
 * Topic 127 - Lambda applications
 * What - A lambda can calculate a value, test a condition or perform an action.
 * Why - The caller can choose a rule while the surrounding steps stay the same.
 * Run from this folder with JDK 25.
 * javac T08_LambdaApplications.java
 * java T08_LambdaApplications
 */

import java.util.ArrayList; // Makes the ArrayList type available by its short name.

public class T08_LambdaApplications {
    public static void main(String[] args) {
        calculateCost();
        checkPassMark();
        printPassingScores();
        runReport();
    }

    // Example 1 - Calculate a line total
    private static void calculateCost() {
        T08_Cost cost = (units, price) -> units * price;
        System.out.println("Cost " + cost.total(4, 15));
    }
    // Output (JDK 25)
    // Cost 60

    // Example 2 - Test the cutoff
    private static void checkPassMark() {
        T08_Test pass = mark -> mark >= 50;
        System.out.println(pass.accepts(49));
        System.out.println(pass.accepts(50)); // The cutoff itself passes.
    }
    // Output (JDK 25)
    // false
    // true

    // Example 3 - Process a list in order
    private static void printPassingScores() {
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(72);
        scores.add(48);
        scores.add(50);
        T08_Test pass = mark -> mark >= 50;
        scores.forEach(mark -> { // Run this action once per score.
            if (pass.accepts(mark)) {
                System.out.println("Pass " + mark);
            }
        });
    }
    // Output (JDK 25)
    // Pass 72
    // Pass 50

    // Example 4 - Shorten and run a report task
    private static void runReport() {
        Runnable full = new Runnable() {
            @Override
            public void run() {
                System.out.println("Report ready");
            }
        };
        Runnable brief = () -> System.out.println("Report ready");
        full.run();
        brief.run(); // Direct calls run in this order on the current thread.
    }
    // Output (JDK 25)
    // Report ready
    // Report ready
}

@FunctionalInterface
interface T08_Cost {
    int total(int units, int price);
}

@FunctionalInterface
interface T08_Test {
    boolean accepts(int mark);
}

/*
Common mistakes
A test returns true or false. Printing a comparison alone cannot supply that boolean.
Creating a task and calling it are separate steps. Inside forEach, avoid adding or removing list elements.
*/
