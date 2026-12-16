import java.util.Scanner;

public class UserInput {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter your name: ");
    String name = sc.nextLine();

    System.out.print("Enter your age: ");
    int age = sc.nextInt();

    System.out.print("Enter your GPA: ");
    double gpa = sc.nextDouble();

    System.out.println("Hello, " + name + "!");
    System.out.println("Your age next year " + (age + 1));
    System.out.println("Your GPA: " + gpa);

    sc.close();
  }
}
