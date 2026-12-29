/*
Topic  031 | Processing array data and array library methods
What   Processing uses the elements of an array to calculate a result or find a match.
Why    Turn many readings into a total, an average, a range, a count or a position.
Run    In this folder, use JDK 25.
       javac T10_ProcessingArrayData.java
       java T10_ProcessingArrayData

Start a sum and count at zero. Add each value to the sum. Increase the count only for a
match. Cast the sum to double before division to keep the fraction.
An empty array has sum zero and no average, minimum or maximum. Check the length first.
For a nonempty array, start both extremes at the first value. Compare every remaining
value with each extreme.
For a linear search, start the answer at -1. Check indexes from zero. Save the first
matching index and break. If the loop never finds the target, -1 remains. Check the
answer before using it as an index.

Arrays.toString shows the elements. Arrays.copyOf makes a new array of the requested
length. Arrays.sort puts the values in ascending order in place. Sort a copy to keep
the original order. Arrays.equals checks the length and each value in order.
Arrays.fill sets every element to the same value. System.arraycopy copies a block into
an existing array. Give the source, its start index, the destination, its start index
and the number of elements. Both ranges must fit.
*/
import java.util.Arrays; // The import lets us write Arrays instead of java.util.Arrays.

public class T10_ProcessingArrayData {
    public static void main(String[] args) {
        sumAndAverage();
        checkTemperatures();
        countMarks();
        findTickets();
    }

    static void sumAndAverage() {
        // Example 1 - Find the sum and average
        System.out.println("Example 1 - Find the sum and average");
        int[] values = {4, 7, 9, 10};
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        System.out.println("Sum = " + sum);
        if (values.length > 0) {
            double average = (double) sum / values.length;
            System.out.println("Average = " + average);
        } else {
            System.out.println("No average");
        }
    }
    // Output (JDK 25)
    // Example 1 - Find the sum and average
    // Sum = 30
    // Average = 7.5

    static void checkTemperatures() {
        // Example 2 - Find freezer temperature extremes
        System.out.println("Example 2 - Find freezer temperature extremes");
        int[] readings = {-6, -2, -9, -4};
        if (readings.length > 0) {
            int low = readings[0];
            int high = readings[0];
            for (int i = 1; i < readings.length; i++) {
                low = Math.min(low, readings[i]);
                high = Math.max(high, readings[i]);
            }
            System.out.println("Minimum = " + low);
            System.out.println("Maximum = " + high);

            // Check the two extremes without losing the order of the readings.
            int[] sorted = Arrays.copyOf(readings, readings.length);
            Arrays.sort(sorted);
            System.out.println("Sorted = " + Arrays.toString(sorted));
            System.out.println("Same order = " + Arrays.equals(readings, sorted));
            System.out.println("Original = " + Arrays.toString(readings));
        } else {
            System.out.println("No readings");
        }
    }
    // Output (JDK 25)
    // Example 2 - Find freezer temperature extremes
    // Minimum = -9
    // Maximum = -2
    // Sorted = [-9, -6, -4, -2]
    // Same order = false
    // Original = [-6, -2, -9, -4]

    static void countMarks() {
        // Example 3 - Count passing and full marks
        System.out.println("Example 3 - Count passing and full marks");
        int[] marks = {49, 50, 82, 100, 37, 100};
        int passing = 0;
        int fullMarks = 0;
        for (int mark : marks) {
            if (mark >= 50) {
                passing++;
            }
            if (mark == 100) {
                fullMarks++; // A perfect score also counts as a pass.
            }
        }
        System.out.println("Passed = " + passing);
        System.out.println("Full marks = " + fullMarks);

        // Two students still need marks. Reserve one place at each end.
        int[] sheet = new int[marks.length + 2];
        Arrays.fill(sheet, -1); // A zero would look like a real mark.
        System.arraycopy(marks, 0, sheet, 1, marks.length);
        System.out.println("Mark sheet = " + Arrays.toString(sheet));
    }
    // Output (JDK 25)
    // Example 3 - Count passing and full marks
    // Passed = 4
    // Full marks = 2
    // Mark sheet = [-1, 49, 50, 82, 100, 37, 100, -1]

    static void findTickets() {
        // Example 4 - Look up two ticket numbers
        System.out.println("Example 4 - Look up two ticket numbers");
        int[] tickets = {17, 25, 31, 25};
        int[] requests = {25, 99};
        for (int target : requests) {
            int first = -1; // Reset the result for every request.
            for (int i = 0; i < tickets.length; i++) {
                if (tickets[i] == target) {
                    first = i;
                    break;
                }
            }
            System.out.println("First index of " + target + " = " + first);
        }
    }
    // Output (JDK 25)
    // Example 4 - Look up two ticket numbers
    // First index of 25 = 1
    // First index of 99 = -1
}

/*
Common mistakes
Dividing two ints drops the fraction before it reaches a double variable.
Starting the maximum at zero can fail for all-negative readings.
Index zero is a valid match. Do not use it to mean missing.
Sorting the original changes its indexes. The last argument of arraycopy is a count.
*/
