/*
 * TOPIC       : The eight primitive data types
 * DESCRIPTION : Sizes, ranges, suffixes and when to use each type.
 * PURPOSE     : The type decides what a variable can hold and which operations are legal.
 */

/*
 * TYPE     SIZE      RANGE / MEANING                        USE FOR
 * byte     8 bit     -128 to 127                            raw file data
 * short    16 bit    -32,768 to 32,767                      rarely needed
 * int      32 bit    about -2.1 to 2.1 billion              default whole number
 * long     64 bit    about -9.2e18 to 9.2e18 (suffix L)     very large counts
 * float    32 bit    about 6-7 decimal digits (suffix f)    memory-limited decimals
 * double   64 bit    about 15-16 decimal digits             default decimal
 * char     16 bit    0 to 65,535 (one UTF-16 code unit)     a character
 * boolean  JVM-dependent   true or false                    conditions
 *
 * String is NOT primitive; it is a class (reference type).
 *
 * COMMON MISTAKES
 *   - float f = 2.5;           2.5 is a double: write 2.5f
 *   - long big = 3000000000;   literal is an int: write 3000000000L
 *   - char c = "A";            char uses single quotes
 *   - boolean ok = 1;          Java does not treat numbers as booleans
 */

package java_fundamentals;

public class PrimitiveDataTypes {
  public static void main(String[] args) {
    byte level = 100;
    short year = 2026;
    int population = 170000000;
    long distanceKm = 9460730472580L;
    float temperature = 36.6f;
    double pi = 3.141592653589793;
    char grade = 'A';
    boolean passed = true;

    System.out.println("level=" + level + ", year=" + year + ", population=" + population);
    System.out.println("distanceKm=" + distanceKm + ", temperature=" + temperature + ", pi=" + pi);
    System.out.println("grade=" + grade + ", passed=" + passed);

    // Wrapper classes expose the limits, so never memorise the big numbers.
    System.out.println("byte: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
    System.out.println("short: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
    System.out.println("int: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
    System.out.println("long: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
    System.out.println("float: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
    System.out.println("double: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);

    /**
     * Practical: seconds in 100 years overflows int, so one operand must be
     * long.because it is a large number. The L suffix makes the literal a long.If
     * you put it in an int or short variable, it will overflow and give the wrong
     * answer or even a negative number.
     */
    long secondsIn100Years = 100L * 365 * 24 * 60 * 60;
    System.out.println("Seconds in 100 years: " + secondsIn100Years);
  }
}

/**
 * Expected output:
 * level=100, year=2026, population=170000000
 * distanceKm=9460730472580, temperature=36.6, pi=3.141592653589793
 * grade=A, passed=true
 * byte: -128 to 127
 * short: -32768 to 32767
 * int: -2147483648 to 2147483647
 * long: -9223372036854775808 to 9223372036854775807
 * float: 1.4E-45 to 3.4028235E38
 * double: 4.9E-324 to 1.7976931348623157E308
 * Seconds in 100 years: 3153600000
 */
