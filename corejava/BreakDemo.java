package corejava;
import java.util.Scanner;

public class BreakDemo {
  public static void main(String[] args) {

    // Create a Scanner object to read input from the keyboard.
    Scanner sc = new Scanner(System.in);

    // Initialize sum to 0.
    // This variable will store the total of all entered numbers.
    int sum = 0;

    // ==========================================
    // 1. Break Statement
    // ==========================================

    // An infinite while loop continues executing
    // until it is explicitly terminated using break.
    while (true) {

      // Ask the user to enter a number.
      // Entering 0 will terminate the loop.
      System.out.print("Enter number (0 to stop): ");

      // Read an integer entered by the user.
      int number = sc.nextInt();

      // Check whether the user entered 0.
      if (number == 0) {

        // The break statement immediately terminates the loop.
        // Execution continues with the first statement after the loop.
        break;
      }

      // Add the entered number to the running total.
      // Equivalent to: sum = sum + number;
      sum += number;
    }

    // Display the final sum after the loop terminates.
    System.out.println("Total: " + sum);

    // Close the Scanner object to release its resources.
    sc.close();
  }
}
