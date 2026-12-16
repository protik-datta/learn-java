package corejava;
import java.util.Scanner;

public class Loops {
  public static void main(String[] args) {

    // ==========================================
    // 1. For Loop
    // ==========================================

    // A for loop is commonly used when the number of iterations is known.
    // Syntax: for (initialization; condition; update)

    // int i = 0: Initializes the loop counter.
    // i <= 5: The loop continues as long as i is less than or equal to 5.
    // i++: Increases the value of i by 1 after each iteration.
    for (int i = 0; i <= 5; i++) {

      // Prints the current value of i during each iteration.
      System.out.println("for: " + i);
    }

    // ==========================================
    // 2. While Loop
    // ==========================================

    // A while loop repeats a block of code as long as its condition is true.
    // It is useful when the number of iterations is not known in advance.

    // Initialize n to 1 and sum to 0.
    int n = 1;
    int sum = 0;

    // Continue the loop while n is less than or equal to 5.
    while (n <= 5) {

      // Add the current value of n to sum.
      // Equivalent to: sum = sum + n;
      sum += n;

      // Increase n by 1 to move to the next number.
      // This also ensures that the loop eventually terminates.
      n++;
    }

    // Display the final sum after the loop finishes.
    // Calculation: 1 + 2 + 3 + 4 + 5 = 15
    System.out.println("Sum: " + sum);

    // ==========================================
    // 3. Do-While Loop
    // ==========================================

    // A do-while loop executes its code block at least once
    // before checking the condition.
    // It is useful for input validation and menu-driven programs.

    // Create a Scanner object to read input from the keyboard.
    Scanner sc = new Scanner(System.in);

    // Declare an integer variable to store the user's input.
    int number;

    // The do block executes before the condition is checked.
    do {

      // Ask the user to enter a positive number.
      System.out.print("Enter a positive number: ");

      // Read an integer entered by the user.
      number = sc.nextInt();

      // Repeat the loop as long as the entered number is zero or negative.
    } while (number <= 0);

    // This statement executes only after a positive number is entered.
    System.out.print("You have entered: " + number);

    // Close the Scanner object after completing all input operations.
    sc.close();
  }
}
