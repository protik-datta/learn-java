/*
Topic  029 | Array elements
What   An index is the integer position of one element. The first index is zero.
Why    Use positions to read a particular item or update just the entries that changed.
Run    In this folder, use JDK 25.
       javac T08_ArrayElements.java
       java T08_ArrayElements

For length n, valid indexes run from 0 through n - 1. Use a.length with no parentheses.
An empty array has length zero and no first or last element.
Read with a[i]. Assign with a[i] = value. Check i >= 0 && i < a.length before using an
uncertain index. An invalid access throws ArrayIndexOutOfBoundsException and can stop
the program.
Arrays.fill(a, from, to, value) changes indexes from through to - 1. A valid range has 0
<= from <= to <= a.length. A single index cannot equal a.length.
Assigning b = a shares the array. For an independent copy of an int array, use
a.clone(). Arrays.equals(a, b) compares lengths and corresponding elements in order.
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class T08_ArrayElements {
    public static void main(String[] args) {
        readEndpoints();
        updateStock();
        checkSeatIndexes();
        copySchedule();
    }

    static void readEndpoints() {
        // Example 1 - Read the first and last values
        System.out.println("Example 1 - Read the first and last values");
        int[] numbers = {4, 8, 15, 16};
        int last = numbers.length - 1;
        System.out.println("Length = " + numbers.length);
        System.out.println("First = " + numbers[0]);
        System.out.println("Last index = " + last);
        System.out.println("Last value = " + numbers[last]);
    }
    // Output (JDK 25)
    // Example 1 - Read the first and last values
    // Length = 4
    // First = 4
    // Last index = 3
    // Last value = 16

    static void updateStock() {
        // Example 2 - Update shelf quantities
        System.out.println("Example 2 - Update shelf quantities");
        int[] stock = {12, 7, 9};
        int sold = 3;
        stock[1] -= sold;
        stock[stock.length - 1] += 5;
        System.out.println("Second shelf = " + stock[1]);
        System.out.println("Stock = " + Arrays.toString(stock));
    }
    // Output (JDK 25)
    // Example 2 - Update shelf quantities
    // Second shelf = 4
    // Stock = [12, 4, 14]

    static void checkSeatIndexes() {
        // Example 3 - Check seat numbers before access
        System.out.println("Example 3 - Check seat numbers before access");
        showSeat(1);
        showSeat(-1);
        showSeat(3);
        String[] waiting = new String[0];
        if (waiting.length == 0) {
            System.out.println("No waiting seats");
        }
    }
    // Output (JDK 25)
    // Example 3 - Check seat numbers before access
    // Seat index 1 = Booked
    // Invalid index -1
    // Invalid index 3
    // No waiting seats

    static void copySchedule() {
        // Example 4 - Keep a copy of the old schedule
        System.out.println("Example 4 - Keep a copy of the old schedule");
        int[] hours = {8, 8, 8, 8, 6};
        int[] shared = hours; // Both names lead to the same elements.
        int[] old = hours.clone();
        System.out.println("Equal before = " + Arrays.equals(old, hours));
        Arrays.fill(shared, 1, 4, 7); // Change indexes 1, 2 and 3.
        System.out.println("Now = " + Arrays.toString(hours));
        System.out.println("Old = " + Arrays.toString(old));
        System.out.println("Equal after = " + Arrays.equals(old, hours));
    }
    // Output (JDK 25)
    // Example 4 - Keep a copy of the old schedule
    // Equal before = true
    // Now = [8, 7, 7, 7, 6]
    // Old = [8, 8, 8, 8, 6]
    // Equal after = false

    // Example 3
    static void showSeat(int index) {
        String[] seats = {"Free", "Booked", "Free"};
        if (index >= 0 && index < seats.length) {
            System.out.println("Seat index " + index + " = " + seats[index]);
        } else {
            System.out.println("Invalid index " + index);
        }
    }
}

/*
Common mistakes
Use array.length for an array and text.length() for a String.
Check both ends of the index range. Use Arrays.equals to compare contents.
Keep a copy before editing if you need the old values later.
*/
