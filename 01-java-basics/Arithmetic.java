// Topic - 007 | Arithmetic and assignment operators
// What - Operators perform calculations and update values.
// Why - Programs use arithmetic to calculate quantities, prices, and measurements.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes Arithmetic.java
// Run - java -cp /tmp/learn-java-classes Arithmetic
// Create the output directory first. See JavaAndTools for Windows commands.

// Use +, -, *, /, and % for addition, subtraction, multiplication, division, and remainder.
// Integer division discards the fractional part toward zero. Use a decimal operand for
// decimal division.
// Multiplication, division, and remainder have higher precedence than addition and
// subtraction. Equal-precedence arithmetic operators evaluate left to right. Parentheses
// make the intended order clear.
// x += 2 updates x by adding 2. The operators -=, *=, /=, and %= update a value with the
// corresponding operation. These examples use matching operand types.
// ++ increases a value by one. -- decreases it by one. A prefix such as ++x updates first
// and supplies the new value. A postfix such as x++ supplies the old value and then updates.
// Use a separate update statement when possible.
// The = operator assigns a value. It does not compare values. Avoid integer division by
// zero.

public class Arithmetic {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        showArithmetic();
        calculateBill();
        packFullBoxes();
    }

    // Example 1
    static void showArithmetic() {
        // Simple example: arithmetic and evaluation order.
        System.out.println(7 + 2);
        System.out.println(7 - 2);
        System.out.println(7 * 2);
        System.out.println(7 / 2); // Both operands are integers.
        System.out.println(7 / 2.0);
        System.out.println(7 % 2);
        System.out.println(2 + 3 * 4);
        System.out.println((2 + 3) * 4);
        int value = 10;
        value += 2;
        value -= 3;
        value *= 2;
        value /= 3;
        value %= 4;
        System.out.println("After updates: " + value);
        int count = 3;
        System.out.println(count++); // Prints 3, then count becomes 4.
        System.out.println(++count); // Count becomes 5, then prints 5.
        count--;
        System.out.println(count);
    }
    // Output (JDK 25)
    // 9
    // 5
    // 14
    // 3
    // 3.5
    // 1
    // 14
    // 20
    // After updates: 2
    // 3
    // 5
    // 4

    // Example 2
    static void calculateBill() {
        // Real-life example: calculate a notebook bill.
        int quantity = 3;
        int unitPrice = 40;
        int bill = quantity * unitPrice;
        bill += 10; // Add a delivery charge.
        System.out.println("Bill: " + bill);
    }
    // Output (JDK 25)
    // Bill: 130

    // Example 3
    static void packFullBoxes() {
        // Division counts complete boxes. The remainder counts loose pencils.
        int pencils = 29;
        int perBox = 6;
        System.out.println("Full boxes = " + pencils / perBox);
        System.out.println("Loose pencils = " + pencils % perBox);
    }
    // Output (JDK 25)
    // Full boxes = 4
    // Loose pencils = 5
}

/*
Common mistakes
7 / 2 produces 3, not 3.5.
Use parentheses when joining a calculated sum with text.
Do not confuse prefix and postfix results.
A zero integer divisor causes an error.
*/
