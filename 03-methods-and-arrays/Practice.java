/*
Topic  Lab 2 | Methods, library methods and arrays
What   Run four warm-ups, then solve the 14 numbered questions below.
Why    Predict each result first so you can check your own reasoning.
Run    In this folder, use JDK 25.
       javac Practice.java
       java Practice
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class Practice {
    public static void main(String[] args) {
        // Warm-up 1 - Pass a value
        System.out.println("Warm-up 1 - Pass a value");
        int start = 6;
        System.out.println("Next = " + nextNumber(start));
        System.out.println("Start = " + start);

        // Warm-up 2 - Check a delivery limit
        System.out.println("Warm-up 2 - Check a delivery limit");
        int parcels = 14;
        int capacity = 10;
        int loaded = Math.min(parcels, capacity);
        System.out.println("Loaded = " + loaded);
        System.out.println("Waiting = " + (parcels - loaded));

        // Warm-up 3 - Read a room label
        System.out.println("Warm-up 3 - Read a room label");
        String room = "  Lab 3  ".trim();
        System.out.println("Room = " + room);
        System.out.println("Last character = " + room.charAt(room.length() - 1));

        // Warm-up 4 - Update a copy of the order
        System.out.println("Warm-up 4 - Update a copy of the order");
        int[] order = {2, 4, 3};
        int[] extra = order.clone();
        for (int i = 0; i < extra.length; i++) {
            extra[i]++;
        }
        System.out.println("Before = " + Arrays.toString(order));
        System.out.println("More = " + Arrays.toString(extra));
    }

    // Warm-up 1
    static int nextNumber(int value) {
        return value + 1;
    }

    /*
    Lab 2 exercises
    Try each task before reading the same question number in Solutions.java.
    Put calls in main and declarations below main. Use the sample data given.
    Questions 1 to 8 start with the basics. Questions 9 to 14 combine skills.

    Question 1 - Print a lab heading
    Define a void method labHeading() that prints CSE110 and Lab 2 on separate lines.
    Call it twice.

    Question 2 - Calculate a lunch bill
    Write int bill(int meals, int price, int voucher). Subtract the voucher once from
    the total. Use 3 meals at 65 each and a voucher of 20. Store and print the result.

    Question 3 - Trace a local bonus
    Start with 48 marks. Pass the score to void preview(int score). Add a local bonus
    of 5 only if the score is below 50. Print the preview and the original. Repeat
    with 60. Explain where bonus is in scope.

    Question 4 - Overload an area method
    Overload area for a square with side 6 and a rectangle with sides 6 and 4. Use int
    parameters and return int results. Make one version call the other.

    Question 5 - Measure a walk
    Write double distance(int x, int y) for the distance from (0, 0). Use Math.pow and
    Math.sqrt. For (-5, 12), also print the longer and shorter absolute coordinates
    with Math.abs, max and min.

    Question 6 - Read an ID
    Trim "  CSE-110  ". Print its length, first character and both parts. Use indexOf
    and substring. For "CSE110" print Invalid ID because the dash is missing. Reject
    an empty part as well.

    Question 7 - Reserve seats safely
    Create four int entries. Fill them with 1 for free. Use void reserve(int[] seats,
    int index) to set a valid position to 0. Try 0, 3 and 4. Report an invalid index
    and print the final array.

    Question 8 - Display both routes
    Use {"Hall", "Cafe", "Lab"}. Print each outward stop with an enhanced for loop.
    Print the return stops in reverse with an indexed loop including both ends.

    Question 9 - Summarize readings
    Write void report(int[] values). For {-8, -2, -5, -3}, print the sum, decimal
    average, minimum and maximum. Also call it with an empty array and print No data.

    Question 10 - Find repeated codes
    Use {7, 3, 7, 9, 3} and requests {7, 3, 8}. Use nested loops to print the count
    and first index for each request. Use -1 when missing. Do not stop at the first
    match.

    Question 11 - Apply a capped bonus
    Write void award(int[] marks, int bonus). Add 5 to {45, 97, 100} in place and stop
    each result at 100. Print the caller's array and compare it with {50, 100, 100}
    using Arrays.equals.

    Question 12 - Return the two lowest prices
    Write int[] lowestTwo(int[] prices). Clone and sort the copy. Return up to two
    lowest values using Arrays.copyOfRange. Preserve the input. Test {85, 45, 60, 40},
    {72} and an empty array.

    Question 13 - Join two class lists
    Write int[] combine(int[] a, int[] b) for {11, 15} and {18, 21, 25}. Use
    Arrays.copyOf and System.arraycopy. Return a new array in the same order. Edit the
    first result entry to 99 and show that the first input stays unchanged.

    Question 14 - Total the library loans
    Each row holds one branch's loans for three days. Start with {{4, 2, 3}, {1, 5, 2}}.
    Correct the second branch's first day to 3. Display the table with Arrays.deepToString.
    Pass it to void printTotals(int[][] loans). Use nested loops to print the total
    for each branch and the totals for each day. Assume a nonempty rectangular table.
    */
}

/*
Common mistakes
Use different names or signatures for different tasks. Keep declarations outside main.
Check array bounds. Make a copy before sorting if the original order matters.

Expected output (captured using JDK 25; typed input is not echoed)
Warm-up 1 - Pass a value
Next = 7
Start = 6
Warm-up 2 - Check a delivery limit
Loaded = 10
Waiting = 4
Warm-up 3 - Read a room label
Room = Lab 3
Last character = 3
Warm-up 4 - Update a copy of the order
Before = [2, 4, 3]
More = [3, 5, 4]
*/
