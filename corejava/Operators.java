package corejava;

public class Operators {
  public static void main(String[] args) {

    // ==========================================
    // 1. Arithmetic Operators
    // ==========================================

    // Arithmetic operators are used to perform mathematical calculations.
    // Here, we declare two integer variables.
    int a = 17, b = 5;

    // Addition (+): Adds two numbers.
    System.out.println(a + b); // 22

    // Subtraction (-): Subtracts the second number from the first.
    System.out.println(a - b); // 12

    // Multiplication (*): Multiplies two numbers.
    System.out.println(a * b); // 85

    // Division (/): Divides the first number by the second.
    // Since both variables are integers, the decimal part is discarded.
    System.out.println(a / b); // 3

    // Modulus (%): Returns the remainder after division.
    System.out.println(a % b); // 2

    // ==========================================
    // 2. Increment Operators
    // ==========================================

    // Increment operators increase a variable's value by 1.
    int x = 5;

    // Post-increment (x++):
    // First uses the current value, then increases it by 1.
    System.out.println(x++); // 5

    // The value of x is now 6 because of the previous post-increment.
    System.out.println(x); // 6

    // Pre-increment (++x):
    // First increases the value by 1, then uses the updated value.
    System.out.println(++x); // 7

    // ==========================================
    // 3. Compound Assignment Operators
    // ==========================================

    // Compound assignment operators combine an operation
    // with assignment to update a variable's value.
    int score = 10;

    // Equivalent to: score = score + 5;
    score += 5; // score is now 15.

    // Equivalent to: score = score * 2;
    score *= 2; // score is now 30.

    // Print the final updated score.
    System.out.println(score); // 30

    // ==========================================
    // 4. Relational Operators
    // ==========================================

    // Relational operators compare two values.
    // They always return a boolean result: true or false.

    // Greater than (>): Checks whether a is greater than b.
    System.out.println(a > b); // true

    // Equal to (==): Checks whether both values are equal.
    System.out.println(a == b); // false

    // Not equal to (!=): Checks whether two values are different.
    System.out.println(a != b); // true

    // ==========================================
    // 5. Logical Operators
    // ==========================================

    // Logical operators combine or reverse boolean conditions.
    int age = 20;
    boolean hasId = true;

    // Logical AND (&&):
    // Returns true only when both conditions are true.
    System.out.println(age >= 18 && hasId); // true

    // Logical OR (||):
    // Returns true when at least one condition is true.
    System.out.println(age < 18 || hasId); // true

    // Logical NOT (!):
    // Reverses a boolean value.
    // true becomes false, and false becomes true.
    System.out.println(!hasId); // false

    // ==========================================
    // 6. Ternary Operator
    // ==========================================

    // The ternary operator is a shorter alternative to a simple if-else statement.
    // Syntax: condition ? valueIfTrue : valueIfFalse;

    // If age is 18 or above, status becomes "Adult".
    // Otherwise, status becomes "Minor".
    String status = (age >= 18) ? "Adult" : "Minor";

    // Display the resulting status.
    System.out.println(status); // Adult

    // ==========================================
    // 7. Operator Precedence
    // ==========================================

    // Operator precedence determines the order in which
    // Java evaluates an expression.
    // Multiplication (*) has higher precedence than addition (+).
    System.out.println(2 + 3 * 4); // 14

    // Parentheses () have higher precedence than multiplication.
    // Therefore, the addition is performed first.
    System.out.println((2 + 3) * 4); // 20
  }
}
