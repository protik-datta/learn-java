/*
Topic  030 | Traversing arrays
What   Traversal means visiting the elements of an array in a chosen order.
Why    Use a loop to display every item even when the array length changes.
Run    In this folder, use JDK 25.
       javac T09_TraversingArrays.java
       java T09_TraversingArrays

An ordinary for loop keeps an index. Start at zero and continue while i < a.length. Use
a[i] when you need positions, an update, or a different order. For reverse order start
at a.length - 1 and stop after zero.
An enhanced for loop reads successive elements from first to last. Read the colon as
'in'. For an int array each iteration copies one int into the loop variable. Assigning
to that variable cannot update the array.
Both loops can handle an empty array with zero iterations. Arrays.sort(a) rearranges the
array in ascending order. Arrays.sort(a, from, to) sorts just the range ending before
to. Clone the array first to preserve the original.
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class T09_TraversingArrays {
    public static void main(String[] args) {
        displayIndexes();
        readDeliveries();
        reverseRoute();
        rankTimes();
    }

    static void displayIndexes() {
        // Example 1 - Display index and value
        System.out.println("Example 1 - Display index and value");
        int[] values = {6, 2, 8};
        for (int i = 0; i < values.length; i++) {
            System.out.println(i + " -> " + values[i]);
        }
    }
    // Output (JDK 25)
    // Example 1 - Display index and value
    // 0 -> 6
    // 1 -> 2
    // 2 -> 8

    static void readDeliveries() {
        // Example 2 - Read the delivery list
        System.out.println("Example 2 - Read the delivery list");
        String[] deliveries = {"Gate", "Library", "Lab"};
        for (String stop : deliveries) {
            System.out.println("Deliver to " + stop);
        }
    }
    // Output (JDK 25)
    // Example 2 - Read the delivery list
    // Deliver to Gate
    // Deliver to Library
    // Deliver to Lab

    static void reverseRoute() {
        // Example 3 - Plan the return route
        System.out.println("Example 3 - Plan the return route");
        String[] stops = {"Gate", "Library", "Lab"};
        for (int i = stops.length - 1; i >= 0; i--) {
            int step = stops.length - i;
            System.out.println("Return " + step + " - " + stops[i]);
        }
    }
    // Output (JDK 25)
    // Example 3 - Plan the return route
    // Return 1 - Lab
    // Return 2 - Library
    // Return 3 - Gate

    static void rankTimes() {
        // Example 4 - Rank times without losing entry order
        System.out.println("Example 4 - Rank times without losing entry order");
        int[] times = {42, 36, 39, 35, 41};
        int[] ranked = times.clone();
        Arrays.sort(ranked);
        for (int i = 0; i < ranked.length; i++) {
            System.out.println("Place " + (i + 1) + " = " + ranked[i] + " s");
        }
        System.out.println("Original = " + Arrays.toString(times));
        int[] middle = times.clone();
        Arrays.sort(middle, 1, 4); // Leave the two end positions alone.
        System.out.println("Middle sorted = " + Arrays.toString(middle));
        // Count entries in the original order without needing their indexes.
        int underForty = 0;
        for (int time : times) {
            if (time < 40) {
                underForty++;
            }
        }
        System.out.println("Under 40 s = " + underForty);
    }
    // Output (JDK 25)
    // Example 4 - Rank times without losing entry order
    // Place 1 = 35 s
    // Place 2 = 36 s
    // Place 3 = 39 s
    // Place 4 = 41 s
    // Place 5 = 42 s
    // Original = [42, 36, 39, 35, 41]
    // Middle sorted = [42, 35, 36, 39, 41]
    // Under 40 s = 3
}

/*
Common mistakes
The forward condition i <= a.length goes one step too far.
Include index zero in reverse order. Use i >= 0.
To update an int array, assign to a[i]. Changing the loop variable only changes a copy.
*/
