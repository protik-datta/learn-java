// Topic - 005 | Primitive data types and literals
// What - A primitive type describes one basic kind of value. A literal writes a value
// directly in source code.
// Why - Choosing a suitable type prevents invalid assignments and stores the information you
// need.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes PrimitiveTypes.java
// Run - java -cp /tmp/learn-java-classes PrimitiveTypes
// Create the output directory first. See JavaAndTools for Windows commands.

// byte uses 8 bits and stores -128 to 127. short uses 16 bits and stores -32768 to 32767.
// int uses 32 bits and stores -2147483648 to 2147483647. long uses 64 bits and stores
// -9223372036854775808 to 9223372036854775807.
// float uses 32 bits and gives about 6-7 significant decimal digits. Its finite magnitude
// reaches about 3.4E38. double uses 64 bits and gives about 15-16 significant digits, with
// finite magnitude up to about 1.8E308. Decimal calculations can have rounding error.
// char uses 16 bits and stores one UTF-16 code unit, from 0 to 65535. Simple characters use
// single quotes. boolean stores true or false. Java does not specify a storage size for
// boolean values.
// Whole-number literals normally have type int. Use L for a long literal beyond the int
// range. Decimal literals normally have type double. Use f for float literals.
// A literal can be a whole number, decimal number, character, or boolean value. Negative
// numbers use the minus operator with a numeric literal.
// Choose int for ordinary whole counts, long for large whole counts, and double for ordinary
// decimal examples. Choose char for a simple character and boolean for a true/false fact.

public class PrimitiveTypes {
    public static void main(String[] args) {
        // Each call runs one example. Folder 03 explains how to define methods.
        showPrimitiveValues();
        showStudentRecord();
        chooseStockType();
    }

    // Example 1
    static void showPrimitiveValues() {
        // Simple example: declare a value of every primitive type.
        byte level = 2;
        short year = 2026;
        int count = 50000;
        long distance = 3000000000L; // L makes this large literal a long.
        float temperature = 36.5f; // f is needed for this float literal.
        double price = 25.75;
        char grade = 'A'; // A character uses single quotes.
        boolean present = true;
        System.out.println(level);
        System.out.println(year);
        System.out.println(count);
        System.out.println(distance);
        System.out.println(temperature);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(present);
    }
    // Output (JDK 25)
    // 2
    // 2026
    // 50000
    // 3000000000
    // 36.5
    // 25.75
    // A
    // true

    // Example 2
    static void showStudentRecord() {
        // Real-life example: store a student's age, mark, and attendance.
        int studentAge = 19;
        double mark = 87.5;
        boolean attended = true;
        System.out.println("Age: " + studentAge);
        System.out.println("Mark: " + mark);
        System.out.println("Attended: " + attended);
    }
    // Output (JDK 25)
    // Age: 19
    // Mark: 87.5
    // Attended: true

    // Example 3
    static void chooseStockType() {
        // A shelf holds up to 127 items. The full shop needs a wider range.
        byte shelfCount = 127;
        // byte shopCount = 128; // Outside the byte range.
        short shopCount = 128;
        System.out.println("Shelf stock = " + shelfCount);
        System.out.println("Shop stock = " + shopCount);
    }
    // Output (JDK 25)
    // Shelf stock = 127
    // Shop stock = 128
}

/*
Common mistakes
float value = 2.5 needs an f suffix or a different type.
Use single quotes for char and double quotes for text.
A boolean cannot hold 0 or 1.
A value outside an integer type range cannot be stored accurately.
*/
