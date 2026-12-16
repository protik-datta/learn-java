public class Operators {
  public static void main(String[] args) {
    int a = 17, b = 5;

    // Arithmetic
    System.out.println(a + b);
    System.out.println(a - b);
    System.out.println(a * b);
    System.out.println(a / b);
    System.out.println(a % b);

    // Increment
    int x = 5;
    System.out.println(x++);
    System.out.println(x);
    System.out.println(++x);

    // Compound assignment
    int score = 10;
    score += 5;
    score *= 2;
    System.out.println(score);

    // Relational
    System.out.println(a > b);
    System.out.println(a == b);
    System.out.println(a != b);

    // Logical
    int age = 20;
    boolean hasId = true;
    System.out.println(age >= 18 && hasId);
    System.out.println(age < 18 || hasId);
    System.out.println(!hasId);

    // Ternary
    String status = (age >= 18) ? "Adult" : "Minor";
    System.out.println(status);

    // Precedence
    System.out.println(2 + 3 * 4);
    System.out.println((2 + 3) * 4);
  }
}
