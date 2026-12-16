package corejava;

public class NestedLoops {
  public static void main(String[] args) {

    // ==========================================
    // Nested Loops - Pattern Printing
    // ==========================================

    // A nested loop is a loop inside another loop.
    // The outer loop controls the number of rows.
    // The inner loop controls how many stars are printed in each row.

    // Outer loop: Starts from 5 and decreases by 1 in each iteration.
    // It controls the total number of rows in the pattern.
    for (int i = 5; i >= 1; i--) {

      // Inner loop: Starts from 1 and runs up to the current value of i.
      // It prints the required number of stars in each row.
      for (int j = 1; j <= i; j++) {

        // print() displays the star on the same line.
        // The space after '*' separates the stars.
        System.out.print("* ");
      }

      // println() moves the cursor to the next line
      // after all stars in the current row have been printed.
      System.out.println();
    }
  }
}
