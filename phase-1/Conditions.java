import java.util.Scanner;

public class Conditions {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter your marks: ");
    int marks = sc.nextInt();

    if (marks < 0 || marks > 100) {
      System.out.println("Invalid marks");
    }
    else if (marks >= 80) {
      System.out.println("Grade: A+");
    }
    else if (marks >= 70) {
      System.out.println("Grade: A");
    }
    else if (marks >= 60) {
      System.out.println("Grade: B");
    }
    else if (marks >= 50) {
      System.out.println("Grade: C");
    }
    else if (marks >= 40) {
      System.out.println("Grade: D");
    }
    else {
      System.out.println("Grade: F");
    }

    System.out.println("Enter day number (1-7): ");
    int day = sc.nextInt();

    switch (day) {
      case 1,2,3,4,5 -> System.err.println("Weekday");
      case 6,7 -> System.err.println("Weekend");
      default -> System.err.println("Invalid day!!");
    }

    sc.close();
  }
}
