
/*
Topic  032 | Arrays with methods
What   An array can be an argument, a method parameter or a returned result.
Why    Separate calculations, changes and copies so the caller can choose what to keep.
Run    In this folder, use JDK 25.
       javac T11_ArraysWithMethods.java
       java T11_ArraysWithMethods

Use int[] for a parameter or a return type. Pass the array name in a call. Java copies
the reference value. Both names initially lead to the same array. A write to a[i] is
visible to the caller. Reassigning a changes only the local parameter.
Return a new array to preserve the input. Arrays.copyOf(a, n) copies the first n
elements or pads a longer int array with zeros. Arrays.copyOfRange(a, from, to) starts
at from and stops before to. A valid start can equal the length. An end beyond the
length adds padding.
System.arraycopy(source, start, destination, offset, count) writes count elements into
an existing array. Both ranges must fit. Use compatible element types. The final
argument is a count.
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class T11_ArraysWithMethods {
    public static void main(String[] args) {
        // Example 1 - Pass an array and return a sum
        System.out.println("Example 1 - Pass an array and return a sum");
        int[] values = { 3, 5, 8 };
        System.out.println("Sum = " + sum(values));
        System.out.println("Empty sum = " + sum(new int[0]));
        // Output (JDK 25)
        // Example 1 - Pass an array and return a sum
        // Sum = 16
        // Empty sum = 0

        // Example 2 - Restock shelves and trace a new assignment
        System.out.println("Example 2 - Restock shelves and trace a new assignment");
        int[] stock = { 4, 0, 8 };
        restock(stock, 2);
        System.out.println("After restock = " + Arrays.toString(stock));
        tryReplacement(stock);
        System.out.println("Caller still sees = " + Arrays.toString(stock));
        // Output (JDK 25)
        // Example 2 - Restock shelves and trace a new assignment
        // After restock = [6, 2, 10]
        // Local replacement = [0, 0, 0]
        // Caller still sees = [6, 2, 10]

        // Example 3 - Return a longer score sheet
        System.out.println("Example 3 - Return a longer score sheet");
        int[] scores = { 62, 75, 81 };
        int[] expanded = addSlots(scores, 2);
        System.out.println("Expanded = " + Arrays.toString(expanded));
        expanded[3] = 96;
        System.out.println("Original = " + Arrays.toString(scores));
        System.out.println("Updated = " + Arrays.toString(expanded));
        int[] firstTwo = Arrays.copyOf(expanded, 2);
        System.out.println("Short copy = " + Arrays.toString(firstTwo));
        // Output (JDK 25)
        // Example 3 - Return a longer score sheet
        // Expanded = [62, 75, 81, 0, 0]
        // Original = [62, 75, 81]
        // Updated = [62, 75, 81, 96, 0]
        // Short copy = [62, 75]

        // Example 4 - Copy a shift and join two teams
        System.out.println("Example 4 - Copy a shift and join two teams");
        int[] roster = { 101, 102, 103, 104, 105 };
        int[] afternoon = Arrays.copyOfRange(roster, 1, 4);
        int[] evening = { 201, 202 };
        int[] combined = join(afternoon, evening);
        System.out.println("Afternoon = " + Arrays.toString(afternoon));
        System.out.println("Combined = " + Arrays.toString(combined));
        // Output (JDK 25)
        // Example 4 - Copy a shift and join two teams
        // Afternoon = [102, 103, 104]
        // Combined = [102, 103, 104, 201, 202]
    }

    // Example 1
    static long sum(int[] data) {
        long total = 0;
        for (int value : data) {
            total += value;
        }
        return total;
    }

    // Example 2
    static void restock(int[] items, int extra) {
        for (int i = 0; i < items.length; i++) {
            items[i] += extra; // The caller sees these writes.
        }
    }

    static void tryReplacement(int[] items) {
        items = new int[items.length]; // Only the parameter now points here.
        System.out.println("Local replacement = " + Arrays.toString(items));
    }

    // Example 3
    static int[] addSlots(int[] marks, int extra) {
        return Arrays.copyOf(marks, marks.length + extra);
    }

    // Example 4
    static int[] join(int[] first, int[] second) {
        int[] result = new int[first.length + second.length];
        System.arraycopy(first, 0, result, 0, first.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }
}

/*
 * Common mistakes
 * Pass the name alone, as in sum(values). Use [] in the parameter type.
 * Store a returned copy if you need it. Reassigning a parameter cannot replace
 * the caller's variable.
 * Do not confuse the exclusive end of copyOfRange with the count in arraycopy.
 */
