package corejava;
import java.util.Scanner;

public class Conditions {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // ==========================================
    // 1. If-Else-If Ladder
    // ==========================================

    // Ask the user to enter their exam marks.
    System.out.print("Enter your marks: ");
    int marks = sc.nextInt();

    // Validate the marks to ensure they are between 0 and 100.
    if (marks < 0 || marks > 100) {
      System.out.println("Invalid marks");
    }

    // Assign grades based on the marks entered by the user.
    else if (marks >= 80) {
      System.out.println("Grade: A+");
    } else if (marks >= 70) {
      System.out.println("Grade: A");
    } else if (marks >= 60) {
      System.out.println("Grade: B");
    } else if (marks >= 50) {
      System.out.println("Grade: C");
    } else if (marks >= 40) {
      System.out.println("Grade: D");
    } else {
      System.out.println("Grade: F");
    }

    // ==========================================
    // 2. Switch Statement
    // ==========================================

    // Ask the user to enter a day number between 1 and 7.
    System.out.print("Enter day number (1-7): ");
    int day = sc.nextInt();

    // Check the day number and identify whether it is a weekday or weekend.
    switch (day) {
    case 1, 2, 3, 4, 5 -> System.out.println("Weekday");

    case 6, 7 -> System.out.println("Weekend");

    // Execute the default case if no case matches.
    default -> System.out.println("Invalid day!!");
    }

    // ==========================================
    // 3. Ternary Operator
    // ==========================================

    // The ternary operator is a shorter alternative to a simple if-else statement.
    // Syntax: condition ? valueIfTrue : valueIfFalse;

    // Ask the user to enter their age.
    System.out.print("Enter your age: ");
    int age = sc.nextInt();

    // Check whether the user is 18 or older.
    // If the condition is true, status becomes "Adult".
    // Otherwise, status becomes "Minor".
    String status = (age >= 18) ? "Adult" : "Minor";

    // Display the result.
    System.out.println("Status: " + status);

    // Close the Scanner object after all input operations.
    sc.close();
  }
}
