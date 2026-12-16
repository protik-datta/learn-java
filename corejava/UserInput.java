package corejava;
// Import Scanner class to take input from the user.
import java.util.Scanner;

public class UserInput {
  public static void main(String[] args) {

    // Create a Scanner object to read input from the keyboard.
    // System.in represents the standard input (keyboard).
    Scanner sc = new Scanner(System.in);

    // Ask the user to enter their name.
    System.out.print("Enter your name: ");

    // nextLine() reads the entire line of text entered by the user.
    // It can read names containing spaces as well.
    String name = sc.nextLine();

    // Ask the user to enter their age.
    System.out.print("Enter your age: ");

    // nextInt() reads an integer value from the user.
    int age = sc.nextInt();

    // Ask the user to enter their GPA.
    System.out.print("Enter your GPA: ");

    // nextDouble() reads a decimal number from the user.
    double gpa = sc.nextDouble();

    // Display a personalized greeting using the user's name.
    // The '+' operator joins strings and variable values.
    System.out.println("Hello, " + name + "!");

    // Perform a simple calculation to determine the user's age next year.
    // The expression (age + 1) is evaluated before printing.
    System.out.println("Your age next year " + (age + 1));

    // Display the GPA entered by the user.
    System.out.println("Your GPA: " + gpa);

    // Close the Scanner object after all input operations are completed.
    // This helps release the resources associated with the Scanner.
    sc.close();
  }
}
