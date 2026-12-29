/*
Topic  032A | Two-dimensional arrays
What   A two-dimensional array is an array of rows. Each row is an array.
Why    Use two indexes to find a value by both its row and its column.

Run    In this folder, use JDK 25.
       mkdir -p /tmp/learn-java-classes
       javac -d /tmp/learn-java-classes T12_TwoDimensionalArrays.java
       java -cp /tmp/learn-java-classes T12_TwoDimensionalArrays

Declare a table with int[][] table. Create two rows of three zeros with new int[2][3].
For known values, put each row in its own braces inside the initializer.
Both indexes start at zero. table[1][0] is the first value in the second row.
Use table.length for the row count and table[r].length for the size of row r.
Arrays.deepToString shows the contents of every row.
Pass the table name to a method with an int[][] parameter. A row sum keeps the row
fixed while the column changes. A column sum keeps the column fixed while the row changes.
*/
import java.util.Arrays; // The import lets us use the short name Arrays.

public class T12_TwoDimensionalArrays {
    public static void main(String[] args) {
        markSeat();
        printRows();
        int[][] sales = {{4, 2, 5}, {3, 6, 1}}; // Two stalls, three days.
        printStallTotals(sales);
        printDailyTotals(sales);
    }

    // Example 1 - Create a seating chart and book one seat
    static void markSeat() {
        System.out.println("Example 1 - Create a seating chart and book one seat");
        int[][] seats;
        seats = new int[2][3]; // Zero means free.
        seats[1][0] = 1;
        System.out.println("Second row, first seat = " + seats[1][0]);
        System.out.println(Arrays.deepToString(seats));
    }
    // Output (JDK 25)
    // Example 1 - Create a seating chart and book one seat
    // Second row, first seat = 1
    // [[0, 0, 0], [1, 0, 0]]

    // Example 2 - Walk along each row
    static void printRows() {
        System.out.println("Example 2 - Walk along each row");
        int[][] grid = {{7, 8, 9}, {4, 5, 6}};
        for (int row = 0; row < grid.length; row++) {
            System.out.print("Row " + row);
            for (int col = 0; col < grid[row].length; col++) {
                System.out.print(" " + grid[row][col]);
            }
            System.out.println(); // The next row starts on a new line.
        }
    }
    // Output (JDK 25)
    // Example 2 - Walk along each row
    // Row 0 7 8 9
    // Row 1 4 5 6

    // Example 3 - Sum each stall's sales across the days
    static void printStallTotals(int[][] sales) {
        System.out.println("Example 3 - Sum each stall's sales across the days");
        for (int stall = 0; stall < sales.length; stall++) {
            int total = 0; // Reset at the start of each row.
            for (int day = 0; day < sales[stall].length; day++) {
                total += sales[stall][day];
            }
            System.out.println("Stall " + (stall + 1) + " = " + total);
        }
    }
    // Output (JDK 25)
    // Example 3 - Sum each stall's sales across the days
    // Stall 1 = 11
    // Stall 2 = 10

    // Example 4 - Sum each day's sales across the stalls
    static void printDailyTotals(int[][] sales) {
        System.out.println("Example 4 - Sum each day's sales across the stalls");
        // Here every stall reports the same days and there is at least one stall.
        for (int day = 0; day < sales[0].length; day++) {
            int total = 0; // Reset at the start of each column.
            for (int stall = 0; stall < sales.length; stall++) {
                total += sales[stall][day];
            }
            System.out.println("Day " + (day + 1) + " = " + total);
        }
    }
    // Output (JDK 25)
    // Example 4 - Sum each day's sales across the stalls
    // Day 1 = 7
    // Day 2 = 8
    // Day 3 = 6
}

/*
Common mistakes
Keep the row index first even when the outer loop counts columns.
Reset each total inside the outer loop. Otherwise earlier totals carry over.
Check that a row exists before reading its length. Use grid[row].length for columns.
*/
