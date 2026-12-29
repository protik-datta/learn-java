/*
Topic  077 | Implementing compareTo()
What   The sign of a.compareTo(b) tells whether a comes before, ties with or comes after b.
Why    An array sort can use one comparison rule to order custom objects.
Run    In this folder, use JDK 25.
       javac T08_ImplementingCompareTo.java
       java T08_ImplementingCompareTo
*/

// This import lets us use Arrays by its short name for sorting.
import java.util.Arrays;

public class T08_ImplementingCompareTo {
    public static void main(String[] args) {
        readAllThreeSigns();
        recognizeATie();
        sortRaceResults();
    }

    // Negative means earlier, zero means tied, and positive means later.
    // Example 1 - Compare against one target time
    static void readAllThreeSigns() {
        T08Run target = new T08Run("Target", 15);
        System.out.println(new T08Run("A", 12).compareTo(target));
        System.out.println(new T08Run("B", 15).compareTo(target));
        System.out.println(new T08Run("C", 18).compareTo(target));
        // Integer.compare gives -1, 0 or 1 here. Only the sign is required.
    }
    // Output (JDK 25)
    // -1
    // 0
    // 1

    // Example 2 - Detect a tie between different runners
    static void recognizeATie() {
        T08Run a = new T08Run("Ria", 14);
        T08Run b = new T08Run("Sam", 14);
        if (a.compareTo(b) == 0) { // Names do not affect the result.
            System.out.println(a.name + " and " + b.name + " tied");
        }
    }
    // Output (JDK 25)
    // Ria and Sam tied

    // Example 3 - Sort the race times from fastest to slowest
    static void sortRaceResults() {
        T08Run[] runs = {new T08Run("Lina", 16), new T08Run("Ali", 12),
                         new T08Run("Nila", 14)};
        Arrays.sort(runs); // Calls compareTo to put the array in natural order.
        for (T08Run run : runs) {
            System.out.println(run.name + " " + run.seconds + " s");
        }
    }
    // Output (JDK 25)
    // Ali 12 s
    // Nila 14 s
    // Lina 16 s
}

// <T08Run> means compareTo takes another T08Run.
class T08Run implements Comparable<T08Run> {
    String name;
    int seconds;

    T08Run(String name, int seconds) {
        this.name = name;
        this.seconds = seconds;
    }

    @Override
    public int compareTo(T08Run other) {
        return Integer.compare(seconds, other.seconds); // Shorter time wins.
    }
}

/*
Common mistakes
Testing only for -1 misses other negative results. Subtracting two integers can
overflow.
A zero result can mean two different runners finished in the same time.
*/
