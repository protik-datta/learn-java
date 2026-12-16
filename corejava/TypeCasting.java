package corejava;

public class TypeCasting {
  public static void main(String[] args) {

    // ==========================================
    // 1. Widening Casting (Automatic Conversion)
    // ==========================================

    // Widening happens when a smaller data type is converted
    // into a larger data type.
    // Java performs this conversion automatically because
    // the larger data type can hold the smaller type's value.

    int num = 100;

    // Automatically converts int into double.
    // No explicit casting is required.
    double d = num;

    System.out.println("Widening: " + d);

    // ==========================================
    // 2. Narrowing Casting (Manual Conversion)
    // ==========================================

    // Narrowing happens when a larger data type is converted
    // into a smaller data type.
    // This conversion must be done manually because some data
    // or precision may be lost.

    double price = 99.99;

    // Explicitly converts double into int using (int).
    // The decimal part is removed, not rounded.
    int cut = (int) price;

    System.out.println("Narrowing: " + cut);

    // ==========================================
    // 3. Overflow
    // ==========================================

    // Overflow occurs when a value exceeds the storage range
    // of a data type.

    int big = 130;

    // A byte can store values from -128 to 127.
    // Converting 130 to byte causes overflow.
    // The resulting value wraps around to -126.
    byte small = (byte) big;

    System.out.println("Overflow: " + small);

    // ==========================================
    // 4. Integer Division
    // ==========================================

    // When two integers are divided, Java performs integer division.
    // The decimal portion of the result is discarded.

    int a = 5, b = 2;

    // Both operands are integers, so the result is 2 instead of 2.5.
    System.out.println("5/2 = " + (a / b));

    // Casting one operand to double converts the division
    // into floating-point division.
    // This preserves the decimal portion of the result.
    System.out.println("Cast first: " + ((double) a / b));

    // ==========================================
    // 5. Character and Integer Conversion
    // ==========================================

    // Java stores characters using Unicode values.
    // A char can be automatically converted into an int
    // to retrieve its numeric Unicode code point.

    char ch = 'A';

    // Converts the character 'A' into its Unicode numeric value.
    int code = ch;

    System.out.println("Code of A: " + code);

    // Adding 1 to the character moves to the next Unicode value.
    // Casting back to char converts the numeric value into a character.
    System.out.println("Next char: " + (char) (ch + 1));
  }
}
