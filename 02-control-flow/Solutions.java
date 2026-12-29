// Topic - Solutions | Answers 01-10
// What - These runnable answers match Practice.java.
// Why - Compare each result with your own work and explain any differences.
// Run from this folder with JDK 25. First create an output directory outside the repo.
// macOS/Linux - mkdir -p /tmp/learn-java-control-flow
// Compile - javac -d /tmp/learn-java-control-flow Solutions.java
// Run - java -cp /tmp/learn-java-control-flow Solutions
// Windows Command Prompt - mkdir "%TEMP%\learn-java-control-flow"
// On Windows replace /tmp/learn-java-control-flow in both commands with
// "%TEMP%\learn-java-control-flow".

// All examples use only topics already taught. Read the Q label before each answer.
// Comments explain boundary cases and loop control. No keyboard input is required.

public class Solutions {
    public static void main(String[] args) {
        // Simple examples follow the matching exercise numbers.
        System.out.println("Q01");
        int number = 5;
        if (number > 0) {
            System.out.println("Positive");
        }
        // For zero, the condition is false and nothing is printed by the if.
        System.out.println("Q02");
        int mark = 49;
        if (mark >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Retry");
        }
        String status = mark >= 50 ? "Pass" : "Retry";
        System.out.println(status);
        System.out.println("Q03");
        mark = 80;
        if (mark >= 80) {
            System.out.println("Strong");
        } else if (mark >= 50) {
            System.out.println("Satisfactory");
        } else {
            System.out.println("Practice");
        }
        // Real-life example: check a booking before checking an ID.
        System.out.println("Q04");
        boolean booked = false;
        boolean hasId = true;
        if (booked) {
            if (hasId) {
                System.out.println("Enter");
            } else {
                System.out.println("Show ID");
            }
        } else {
            System.out.println("Book first");
        }
        System.out.println("Q05");
        int choice = 0;
        switch (choice) {
            case 1:
                System.out.println("Tea");
                break; // Exit before reaching the next case.
            case 2:
                System.out.println("Water");
                break;
            default:
                System.out.println("Unknown");
        }
        System.out.println("Q06");
        int count = 1;
        while (count <= 3) {
            System.out.println(count);
            count++; // Without this update, count stays 1 and the loop never ends.
        }
        System.out.println("Q07");
        count = 5;
        do {
            System.out.println(count);
            count++;
        } while (count < 3); // Tested after the body, so 5 is printed once.
        System.out.println("Q08");
        int total = 0;
        for (int i = 1; i <= 5; i++) {
            total += i;
        }
        System.out.println("Sum: " + total);
        for (int i = 3; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Q09");
        for (int i = 1; i <= 5; i++) {
            if (i == 2) {
                continue; // Skip 2 but still update i.
            }
            if (i == 4) {
                break; // Do not print 4 or reach 5.
            }
            System.out.println(i);
        }
        System.out.println("Q10");
        for (int row = 1; row <= 3; row++) { // Outer loop controls rows.
            for (int column = 1; column <= 2; column++) {
                System.out.print(column);
            }
            System.out.println();
        }
        for (int row = 1; row <= 2; row++) {
            for (int column = 1; column <= 3; column++) {
                System.out.print('*');
            }
            System.out.println();
        }
    }
}

/*
Common mistakes
Do not confuse = with ==.
A loop needs an update that reaches its stopping condition.
Check the location of each newline in a pattern.

Expected output (captured using JDK 25; typed input is not echoed)
Q01
Positive
Q02
Retry
Retry
Q03
Strong
Q04
Book first
Q05
Unknown
Q06
1
2
3
Q07
5
Q08
Sum: 15
3
2
1
Q09
1
3
Q10
12
12
12
***
***
*/
