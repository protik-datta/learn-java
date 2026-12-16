package corejava;

public class ContinueDemo {
  public static void main(String[] args) {

    // A for loop iterates through numbers from 0 to 10.
    // The loop starts at 0 and increases i by 1 after each iteration.
    for (int i = 0; i <= 10; i++) {

      // Check whether the current number is even.
      // The modulus (%) operator returns the remainder after division.
      // If i % 2 == 0, the number is even.
      if (i % 2 == 0) {

        // The continue statement skips the remaining code
        // in the current iteration and moves to the next iteration.
        continue;
      }

      // This statement executes only when the number is odd.
      // Even numbers are skipped because of the continue statement.
      System.out.println(i);
    }
  }
}
