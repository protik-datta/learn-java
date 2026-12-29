/*
 * Practice | Generics and collections
 * Run from this folder with JDK 25: javac Practice.java && java Practice
 * Try questions 1-6 first. Then work through 7-13.
 * Use the box from Topic 102 where named. Compare your work with Solutions.java.
 */
public class Practice {
    public static void main(String[] args) {
        System.out.println("Question 1 - Bus fare");
        System.out.println("Box a fare of 7.5 as Double and a trip count of 4 as Integer.");
        System.out.println("Multiply them and identify where unboxing occurs.");
        System.out.println("Question 2 - Checked text");
        System.out.println("Use T04_GenericBox<String> to store \"CSE110\". Print its length");
        System.out.println("without a cast. Explain why setting 110 would fail.");
        System.out.println("Question 3 - Two type arguments");
        System.out.println("Create separate T04_GenericBox objects for room \"B2\" and seat 12.");
        System.out.println("Use the diamond operator. Print the room and seat.");
        System.out.println("Question 4 - Locker");
        System.out.println("Define a generic locker with a private field, constructor, getter and");
        System.out.println("setter. Store \"Bag\", replace it with \"Book\" and print both readings.");
        System.out.println("Question 5 - Entry check");
        System.out.println("Declare an interface with a boolean allowed(T value) method.");
        System.out.println("Implement it for Integer ages of at least 18. Test 17 and 18 through");
        System.out.println("the interface.");
        System.out.println("Question 6 - First item");
        System.out.println("Write a generic method to return the first element of a nonempty");
        System.out.println("reference array. Test it on {\"Red\", \"Blue\"} and {4, 8}.");
        System.out.println("Question 7 - Numeric total");
        System.out.println("Write a method bounded by Number that sums a T[] as a double. Test");
        System.out.println("{4, 6} and {1.5, 2.25}.");
        System.out.println("Question 8 - Repair a raw write");
        System.out.println("A raw alias of a String box writes the number 9. Explain the warning");
        System.out.println("and later failure. Fix the alias and store \"9\" safely.");
        System.out.println("Question 9 - Copy a score");
        System.out.println("Write a method that copies an Integer from a source box to a");
        System.out.println("destination box using extends and super. Test with 91 and a Number");
        System.out.println("box.");
        System.out.println("Question 10 - Runtime classes");
        System.out.println("Compare the runtime classes of boxes containing \"5\" and 5. Print the");
        System.out.println("class names of the two contents. Explain the difference.");
        System.out.println("Question 11 - One print method");
        System.out.println("Two print methods differ only in a box type argument, String or");
        System.out.println("Integer. Explain the clash. Write one wildcard method to print \"Desk\"");
        System.out.println("and 6.");
        System.out.println("Question 12 - Waiting room");
        System.out.println("Use a List backed by an ArrayList. Add \"Ria\" twice. Pass it to a");
        System.out.println("method accepting Collection<String> to print the count. Then print");
        System.out.println("the first name.");
        System.out.println("Question 13 - Book loans");
        System.out.println("Store books (11, \"Rain\") and (15, \"Sky\") in an ArrayList. Find ID 15");
        System.out.println("by traversal. Replace that book with (15, \"Sun\"), remove ID 11 and");
        System.out.println("print the remaining titles and count. Handle missing IDs safely.");
    }
    // Output (JDK 25)
    // Question 1 - Bus fare
    // Box a fare of 7.5 as Double and a trip count of 4 as Integer.
    // Multiply them and identify where unboxing occurs.
    // Question 2 - Checked text
    // Use T04_GenericBox<String> to store "CSE110". Print its length
    // without a cast. Explain why setting 110 would fail.
    // Question 3 - Two type arguments
    // Create separate T04_GenericBox objects for room "B2" and seat 12.
    // Use the diamond operator. Print the room and seat.
    // Question 4 - Locker
    // Define a generic locker with a private field, constructor, getter and
    // setter. Store "Bag", replace it with "Book" and print both readings.
    // Question 5 - Entry check
    // Declare an interface with a boolean allowed(T value) method.
    // Implement it for Integer ages of at least 18. Test 17 and 18 through
    // the interface.
    // Question 6 - First item
    // Write a generic method to return the first element of a nonempty
    // reference array. Test it on {"Red", "Blue"} and {4, 8}.
    // Question 7 - Numeric total
    // Write a method bounded by Number that sums a T[] as a double. Test
    // {4, 6} and {1.5, 2.25}.
    // Question 8 - Repair a raw write
    // A raw alias of a String box writes the number 9. Explain the warning
    // and later failure. Fix the alias and store "9" safely.
    // Question 9 - Copy a score
    // Write a method that copies an Integer from a source box to a
    // destination box using extends and super. Test with 91 and a Number
    // box.
    // Question 10 - Runtime classes
    // Compare the runtime classes of boxes containing "5" and 5. Print the
    // class names of the two contents. Explain the difference.
    // Question 11 - One print method
    // Two print methods differ only in a box type argument, String or
    // Integer. Explain the clash. Write one wildcard method to print "Desk"
    // and 6.
    // Question 12 - Waiting room
    // Use a List backed by an ArrayList. Add "Ria" twice. Pass it to a
    // method accepting Collection<String> to print the count. Then print
    // the first name.
    // Question 13 - Book loans
    // Store books (11, "Rain") and (15, "Sky") in an ArrayList. Find ID 15
    // by traversal. Replace that book with (15, "Sun"), remove ID 11 and
    // print the remaining titles and count. Handle missing IDs safely.
}
