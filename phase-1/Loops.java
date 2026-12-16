import java.util.Scanner;

public class Loops {
  public static void main(String[] args) {
    // for loop
    for (int i = 0; i <= 5; i++) {
      System.out.println("for: " + i);
    }

    // while loop
    int n = 1;
    int sum = 0;
    while (n <= 5) {
      sum += n;
      n++;
    }
    System.out.println("Sum: " + sum);

    // do while
    Scanner sc = new Scanner(System.in);
    int number;

    do {
      System.out.print("Enter a positive number: ");
      number = sc.nextInt();
    } while (number <= 0);
    System.out.print("You have entered: " + number);

    sc.close();
  }
}
