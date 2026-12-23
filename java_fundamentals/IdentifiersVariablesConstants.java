/*
 * TOPIC       : Identifiers, keywords, naming conventions, variables, constants
 * DESCRIPTION : Naming things and storing values.
 * PURPOSE     : Programs need memory for data and readable names for that memory.
 */

/*
 * VARIABLE: a named, typed storage location.   Syntax:  type name = value;
 * CONSTANT: a variable that cannot be reassigned.  Syntax:  final type NAME = value;
 *
 * IDENTIFIER RULES (compiler enforces)
 *   letters, digits, _ and $ only; cannot start with a digit; no spaces;
 *   not a keyword; not true/false/null; case-sensitive.
 *
 * KEYWORDS (reserved): abstract assert boolean break byte case catch char class const
 *   continue default do double else enum extends final finally float for goto if
 *   implements import instanceof int interface long native new package private
 *   protected public return short static strictfp super switch synchronized this
 *   throw throws transient try void volatile while
 *   (const and goto are reserved but unused)
 *
 * CONVENTIONS (style, not enforced)
 *   Classes: StudentRecord   variables/methods: totalMarks   constants: MAX_MARKS
 *
 * COMMON MISTAKES
 *   - Using a local variable before giving it a value (compile error).
 *   - Declaring the same name twice in one block.
 *   - Reassigning a final variable.
 */

package java_fundamentals;

public class IdentifiersVariablesConstants {
  public static void main(String[] args) {
    // Declaration, then assignment, then reassignment.
    int age;          // declaration
    age = 20;         // assignment
    System.out.println("Age: " + age);
    age = age + 1;    // reassignment
    System.out.println("Age: " + age);

    // Several variables of one type in one statement.
    int width = 4, height = 5;
    System.out.println("Area: " + width * height);

    // Practical: a constant gives a meaning to a fixed number.
    final double VAT_RATE = 0.15;
    double price = 200.0;
    double total = price + price * VAT_RATE;
    System.out.println("Total with VAT: " + total);
    // VAT_RATE = 0.20; // compile error: cannot assign a value to final variable

    // Copying a primitive copies the VALUE; the two stay independent.
    int first = 10;
    int second = first;
    first = 99;
    System.out.println("first=" + first + ", second=" + second);
  }
}

/**
 * Expected output:
 * Age: 20
 * Age: 21
 * Area: 20
 * Total with VAT: 230.0
 * first=99, second=10
 */
