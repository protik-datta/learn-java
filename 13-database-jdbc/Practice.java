/*
Practice for topics 135-139
What - Print ten club database exercises.
Why - Work in number order and compare your results with Solutions.java.

Run from 13-database-jdbc with JDK 25 on macOS
build=/private/tmp/learn-java-build/jdbc13
mkdir -p "$build"
javac -d "$build" Practice.java
java -cp "$build" Practice
*/

public class Practice {
    public static void main(String[] args) {
        System.out.println("Use one H2 connection for Q2 to Q10. Close each statement and result after use.");
        System.out.println("Easy");
        System.out.println("1. A club keeps members (id, name, points). Identify the table, columns, row and key.");
        System.out.println("2. Write CREATE TABLE for members with an integer key, a 40-character name and integer points.");
        System.out.println("3. Open jdbc:h2:mem:club for Q2. Check it is still open after Q2. Close it after Q10.");
        System.out.println("4. Bind three values to insert (1, Rina, 8). Print the affected row count.");
        System.out.println("5. Use the same insert method for (2, O'Neil, 12). Keep the apostrophe. Print the count.");
        System.out.println("6. Display all three fields for every member in ascending id order.");
        System.out.println("Medium");
        System.out.println("7. Look up ids 2 and 9. Print each name and points or a message for a missing id.");
        System.out.println("8. Set member 1's points to 15. Check the count and read back the new value.");
        System.out.println("9. Delete member 2 twice. Print both counts. Explain why they differ.");
        System.out.println("10. Add (3, Arif, 0), read it, set points to 5, read again and delete it.");
        System.out.println("    Check each change. Confirm id 3 is gone and id 1 remains.");
    }
    // Output (JDK 25)
    // Use one H2 connection for Q2 to Q10. Close each statement and result after use.
    // Easy
    // 1. A club keeps members (id, name, points). Identify the table, columns, row and key.
    // 2. Write CREATE TABLE for members with an integer key, a 40-character name and integer points.
    // 3. Open jdbc:h2:mem:club for Q2. Check it is still open after Q2. Close it after Q10.
    // 4. Bind three values to insert (1, Rina, 8). Print the affected row count.
    // 5. Use the same insert method for (2, O'Neil, 12). Keep the apostrophe. Print the count.
    // 6. Display all three fields for every member in ascending id order.
    // Medium
    // 7. Look up ids 2 and 9. Print each name and points or a message for a missing id.
    // 8. Set member 1's points to 15. Check the count and read back the new value.
    // 9. Delete member 2 twice. Print both counts. Explain why they differ.
    // 10. Add (3, Arif, 0), read it, set points to 5, read again and delete it.
    //     Check each change. Confirm id 3 is gone and id 1 remains.
}
