// Topic - Solutions | Answers 01-16
// What - These answers match Practice.java question numbers.
// Why - Comparing actual runs helps you locate errors in your own solution.
// Run from this topic folder after the JDK 25 setup in JavaAndTools.
// Compile - javac -d /tmp/learn-java-classes Solutions.java
// Run - java -cp /tmp/learn-java-classes Solutions
// Create the output directory first. See JavaAndTools for Windows commands.

// Attempt Practice.java first. The answers below run in question order. Questions 11-13 read
// input; the other answers use fixed values. Each Q label matches the question in
// Practice.java.
// Sample input lines in order: age 19, full name Asha Rahman, marks 70 80 90, quantity and
// price 3 40.
// Q01-Q02 are explanations printed by the program. Q03-Q10 demonstrate elementary code.
// Q11-Q13 apply input to small real-life tasks. Q14 uses quotient and remainder. Q15
// corrects types. Q16 explains increment order in comments.

import java.util.Scanner; // Import makes Scanner available by its short name.

public class Solutions {
    public static void main(String[] args) {
        // Simple examples and answers appear in matching question order.
        System.out.println("Q01 Input: 2 pens at 10 taka; processing: multiply; output: 20 taka.");
        System.out.println("Q02 JDK has development tools; JRE has runtime libraries and JVM.");
        System.out.println("JVM runs bytecode.");
        System.out.println("javac -d /tmp/learn-java-classes FirstProgram.java");
        System.out.println("java -cp /tmp/learn-java-classes FirstProgram");
        System.out.println("Q03");
        System.out.println("Hello, Java!");
        System.out.println("Bring your student ID.");
        System.out.println("Q04");
        int age = 18;
        age = 19;
        final int MAX_SEATS = 30;
        System.out.println(age);
        System.out.println(MAX_SEATS);
        System.out.println("2age starts with a digit; class is a keyword.");
        System.out.println("Q05");
        byte level = 2;
        short year = 2026;
        int count = 50000;
        long distance = 3000000000L;
        float temperature = 36.5f;
        double price = 25.75;
        char grade = 'A';
        boolean present = true;
        System.out.println(level);
        System.out.println(year);
        System.out.println(count);
        System.out.println(distance);
        System.out.println(temperature);
        System.out.println(price);
        System.out.println(grade);
        System.out.println(present);
        System.out.println("L selects long; f selects float.");
        System.out.println("Q06");
        String firstName = new String("Asha");
        String secondName = new String("Asha");
        System.out.println(firstName.equals(secondName));
        System.out.println(firstName == secondName);
        System.out.println("The text matches, but these are separate objects.");
        System.out.println("She said \"Hi\".");
        System.out.println("Q07");
        System.out.println(7 / 2);
        System.out.println(7 / 2.0);
        System.out.println(7 % 2);
        System.out.println(2 + 3 * 4);
        System.out.println("Q08");
        boolean hasId = true;
        System.out.println((age >= 18) && hasId);
        System.out.println("Q09");
        System.out.println((int) 8.9);
        System.out.println((double) 5 / 2);
        System.out.println("Q10");
        System.out.printf(java.util.Locale.US, "Total: %.2f taka%n", 2 * 45.5);
        // Real-life input exercises use one reader for the rest of the program.
        Scanner input = new Scanner(System.in);
        input.useLocale(java.util.Locale.US);
        System.out.println("Q11 Enter an age, then a full name on the next line:");
        int enteredAge = input.nextInt();
        input.nextLine(); // Remove the line ending left by nextInt.
        String fullName = input.nextLine();
        System.out.println("Student: " + fullName + ", age: " + enteredAge);
        System.out.println("Q12 Enter three marks:");
        double first = input.nextDouble();
        double second = input.nextDouble();
        double third = input.nextDouble();
        double average = (first + second + third) / 3.0;
        System.out.printf(java.util.Locale.US, "Average: %.2f%n", average);
        System.out.println("Q13 Enter a quantity and unit price:");
        int quantity = input.nextInt();
        double unitPrice = input.nextDouble();
        double bill = quantity * unitPrice + 10;
        System.out.printf(java.util.Locale.US, "Bill: %.2f taka%n", bill);
        System.out.println("Q14");
        int minutes = 125;
        System.out.println("Hours: " + minutes / 60);
        System.out.println("Minutes: " + minutes % 60);
        System.out.println("Q15");
        float correctedPrice = 2.5f; // A float literal needs f.
        char correctedGrade = 'A'; // One char uses single quotes.
        boolean correctedPresent = true; // A boolean uses true or false.
        String correctedName = "Asha"; // A String uses double quotes.
        System.out.println(correctedPrice);
        System.out.println(correctedGrade);
        System.out.println(correctedPresent);
        System.out.println(correctedName);
        System.out.println("Q16");
        count = 3;
        System.out.println(count++); // Show 3, then update to 4.
        System.out.println(++count); // Update to 5, then show 5.
        count--; // Reduce 5 to 4.
        System.out.println(count);
        input.close();
    }
}

/*
 * Common mistakes
 * Do not skip the leftover newline before reading the full name.
 * Follow the input prompts in order.
 * Keep fractional division when calculating an average.
 *
 * Sample input (one value or line per prompt)
 * 19
 * Asha Rahman
 * 70 80 90
 * 3 40
 *
 * Expected output (captured from a JDK 25 run; typed input is not echoed)
 * Q01 Input: 2 pens at 10 taka; processing: multiply; output: 20 taka.
 * Q02 JDK has development tools; JRE has runtime libraries and JVM.
 * JVM runs bytecode.
 * javac -d /tmp/learn-java-classes FirstProgram.java
 * java -cp /tmp/learn-java-classes FirstProgram
 * Q03
 * Hello, Java!
 * Bring your student ID.
 * Q04
 * 19
 * 30
 * 2age starts with a digit; class is a keyword.
 * Q05
 * 2
 * 2026
 * 50000
 * 3000000000
 * 36.5
 * 25.75
 * A
 * true
 * L selects long; f selects float.
 * Q06
 * true
 * false
 * The text matches, but these are separate objects.
 * She said "Hi".
 * Q07
 * 3
 * 3.5
 * 1
 * 14
 * Q08
 * true
 * Q09
 * 8
 * 2.5
 * Q10
 * Total: 91.00 taka
 * Q11 Enter an age, then a full name on the next line:
 * Student: Asha Rahman, age: 19
 * Q12 Enter three marks:
 * Average: 80.00
 * Q13 Enter a quantity and unit price:
 * Bill: 130.00 taka
 * Q14
 * Hours: 2
 * Minutes: 5
 * Q15
 * 2.5
 * A
 * true
 * Asha
 * Q16
 * 3
 * 5
 * 4
 */
