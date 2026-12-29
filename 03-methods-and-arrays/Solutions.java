/*
Topic  Lab 2 | Worked solutions
What   Run the answers to Questions 1 through 14 in Practice.java.
Why    Compare the method calls, results and edge cases with your own answers.
Run    In this folder, use JDK 25.
       javac Solutions.java
       java Solutions
*/
import java.util.Arrays; // Makes the Arrays utility methods available by class name.

public class Solutions {
    public static void main(String[] args) {
        // Question 1 - Print a lab heading
        System.out.println("Question 1 - Print a lab heading");
        labHeading();
        labHeading();

        // Question 2 - Calculate a lunch bill
        System.out.println("Question 2 - Calculate a lunch bill");
        int due = bill(3, 65, 20);
        System.out.println("Due = " + due);

        // Question 3 - Trace a local bonus
        System.out.println("Question 3 - Trace a local bonus");
        int mark = 48;
        preview(mark);
        System.out.println("Original = " + mark);
        mark = 60;
        preview(mark);
        System.out.println("Original = " + mark);

        // Question 4 - Overload an area method
        System.out.println("Question 4 - Overload an area method");
        System.out.println("Square = " + area(6));
        System.out.println("Rectangle = " + area(6, 4));

        // Question 5 - Measure a walk
        System.out.println("Question 5 - Measure a walk");
        int x = -5;
        int y = 12;
        System.out.println("Distance = " + distance(x, y));
        System.out.println("Longer = " + Math.max(Math.abs(x), Math.abs(y)));
        System.out.println("Shorter = " + Math.min(Math.abs(x), Math.abs(y)));

        // Question 6 - Read an ID
        System.out.println("Question 6 - Read an ID");
        readId("  CSE-110  ");
        readId("CSE110");

        // Question 7 - Reserve seats safely
        System.out.println("Question 7 - Reserve seats safely");
        int[] seats = new int[4];
        Arrays.fill(seats, 1);
        reserve(seats, 0);
        reserve(seats, 3);
        reserve(seats, 4);
        System.out.println("Seats = " + Arrays.toString(seats));

        // Question 8 - Display both routes
        System.out.println("Question 8 - Display both routes");
        String[] route = {"Hall", "Cafe", "Lab"};
        for (String stop : route) {
            System.out.println("Out " + stop);
        }
        for (int i = route.length - 1; i >= 0; i--) {
            System.out.println("Back " + route[i]);
        }

        // Question 9 - Summarize readings
        System.out.println("Question 9 - Summarize readings");
        int[] readings = {-8, -2, -5, -3};
        report(readings);
        report(new int[0]);

        // Question 10 - Find repeated codes
        System.out.println("Question 10 - Find repeated codes");
        int[] codes = {7, 3, 7, 9, 3};
        int[] requests = {7, 3, 8};
        for (int target : requests) {
            int count = 0;
            int first = -1;
            for (int i = 0; i < codes.length; i++) {
                if (codes[i] == target) {
                    if (first == -1) {
                        first = i;
                    }
                    count++;
                }
            }
            System.out.println(target + " count = " + count + ", first = " + first);
        }

        // Question 11 - Apply a capped bonus
        System.out.println("Question 11 - Apply a capped bonus");
        int[] marks = {45, 97, 100};
        award(marks, 5);
        int[] expected = {50, 100, 100};
        System.out.println("Updated = " + Arrays.toString(marks));
        System.out.println("Matches = " + Arrays.equals(marks, expected));

        // Question 12 - Return the two lowest prices
        System.out.println("Question 12 - Return the two lowest prices");
        int[] prices = {85, 45, 60, 40};
        int[] best = lowestTwo(prices);
        System.out.println("Lowest = " + Arrays.toString(best));
        System.out.println("Original = " + Arrays.toString(prices));
        System.out.println("One = " + Arrays.toString(lowestTwo(new int[] {72})));
        System.out.println("Empty = " + Arrays.toString(lowestTwo(new int[0])));

        // Question 13 - Join two class lists
        System.out.println("Question 13 - Join two class lists");
        int[] groupA = {11, 15};
        int[] groupB = {18, 21, 25};
        int[] both = combine(groupA, groupB);
        System.out.println("Together = " + Arrays.toString(both));
        both[0] = 99;
        System.out.println("Edited = " + Arrays.toString(both));
        System.out.println("Group A = " + Arrays.toString(groupA));

        // Question 14 - Total the library loans
        System.out.println("Question 14 - Total the library loans");
        int[][] loans = {{4, 2, 3}, {1, 5, 2}};
        loans[1][0] = 3; // Second branch, first day.
        System.out.println("Loans = " + Arrays.deepToString(loans));
        printTotals(loans);
    }

    // Question 1
    static void labHeading() {
        System.out.println("CSE110");
        System.out.println("Lab 2");
    }

    // Question 2
    static int bill(int meals, int price, int voucher) {
        int total = meals * price;
        return total - voucher;
    }

    // Question 3
    static void preview(int score) {
        if (score < 50) {
            int bonus = 5; // Only available inside this if block.
            score += bonus; // The argument was copied.
        }
        System.out.println("Preview = " + score);
    }

    // Question 4
    static int area(int side) {
        return area(side, side);
    }

    static int area(int width, int height) {
        return width * height;
    }

    // Question 5
    static double distance(int x, int y) {
        return Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
    }

    // Question 6
    static void readId(String raw) {
        String id = raw.trim();
        int dash = id.indexOf("-");
        if (dash <= 0 || dash == id.length() - 1) {
            System.out.println("Invalid ID");
            return;
        }
        System.out.println("Length = " + id.length());
        System.out.println("First = " + id.charAt(0));
        System.out.println("Prefix = " + id.substring(0, dash));
        System.out.println("Number = " + id.substring(dash + 1));
    }

    // Question 7
    static void reserve(int[] seats, int index) {
        if (index >= 0 && index < seats.length) {
            seats[index] = 0;
        } else {
            System.out.println("Invalid index " + index);
        }
    }

    // Question 9
    static void report(int[] values) {
        if (values.length == 0) {
            System.out.println("No data");
            return;
        }
        long sum = 0;
        int low = values[0];
        int high = values[0];
        for (int value : values) {
            sum += value;
            low = Math.min(low, value);
            high = Math.max(high, value);
        }
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + (double) sum / values.length);
        System.out.println("Minimum = " + low);
        System.out.println("Maximum = " + high);
    }

    // Question 11
    static void award(int[] marks, int bonus) {
        for (int i = 0; i < marks.length; i++) {
            marks[i] = Math.min(100, marks[i] + bonus);
        }
    }

    // Question 12
    static int[] lowestTwo(int[] prices) {
        int[] sorted = prices.clone();
        Arrays.sort(sorted);
        int end = Math.min(2, sorted.length); // Avoid padding a short input.
        return Arrays.copyOfRange(sorted, 0, end);
    }

    // Question 13
    static int[] combine(int[] a, int[] b) {
        int[] both = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, both, a.length, b.length);
        return both;
    }

    // Question 14
    static void printTotals(int[][] loans) {
        int[] dayTotals = new int[loans[0].length];
        for (int branch = 0; branch < loans.length; branch++) {
            int branchTotal = 0; // Start a new sum for this row.
            for (int day = 0; day < loans[branch].length; day++) {
                branchTotal += loans[branch][day];
                dayTotals[day] += loans[branch][day]; // Keep adding down each column.
            }
            System.out.println("Branch " + (branch + 1) + " = " + branchTotal);
        }
        System.out.println("Day totals = " + Arrays.toString(dayTotals));
    }
}

/*
Common mistakes
Use a decimal division for the average. Check length before reading index zero.
Reset the count and first index for each target. Keep counting after the first match.
Sort a copy when the problem asks you to preserve the original order.

Expected output (captured using JDK 25; typed input is not echoed)
Question 1 - Print a lab heading
CSE110
Lab 2
CSE110
Lab 2
Question 2 - Calculate a lunch bill
Due = 175
Question 3 - Trace a local bonus
Preview = 53
Original = 48
Preview = 60
Original = 60
Question 4 - Overload an area method
Square = 36
Rectangle = 24
Question 5 - Measure a walk
Distance = 13.0
Longer = 12
Shorter = 5
Question 6 - Read an ID
Length = 7
First = C
Prefix = CSE
Number = 110
Invalid ID
Question 7 - Reserve seats safely
Invalid index 4
Seats = [0, 1, 1, 0]
Question 8 - Display both routes
Out Hall
Out Cafe
Out Lab
Back Lab
Back Cafe
Back Hall
Question 9 - Summarize readings
Sum = -18
Average = -4.5
Minimum = -8
Maximum = -2
No data
Question 10 - Find repeated codes
7 count = 2, first = 0
3 count = 2, first = 1
8 count = 0, first = -1
Question 11 - Apply a capped bonus
Updated = [50, 100, 100]
Matches = true
Question 12 - Return the two lowest prices
Lowest = [40, 45]
Original = [85, 45, 60, 40]
One = [72]
Empty = []
Question 13 - Join two class lists
Together = [11, 15, 18, 21, 25]
Edited = [99, 15, 18, 21, 25]
Group A = [11, 15]
Question 14 - Total the library loans
Loans = [[4, 2, 3], [3, 5, 2]]
Branch 1 = 9
Branch 2 = 10
Day totals = [7, 7, 5]
*/
