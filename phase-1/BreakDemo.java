import java.util.Scanner;

public class BreakDemo {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int sum = 0;

    while (true) {
      System.out.print("Enter number (0 to stop): ");
      int number = sc.nextInt();
      if (number == 0) {
        break;
      }
      sum += number;
    }
    System.out.println("Total: " + sum);
    sc.close();
  }
}
