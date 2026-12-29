/*
07 Abstract classes and interfaces | Practice
Read the questions and try each one before opening Solutions.java.
Use a separate file for your answers.
Run in this folder with JDK 25
    javac Practice.java
    java Practice
*/

public class Practice {
    public static void main(String[] args) {
        question1();
        question2();
        question3();
        question4();
        question5();
        question6();
        question7();
        question8();
        question9();
        question10();
    }

    static void question1() {
        System.out.println("Question 1 - Student ID (Easy)");
        System.out.println("Give an abstract Person a private ID, a constructor and a concrete");
        System.out.println("id() method. Create a Student with ID 27 and print it. Explain why you");
        System.out.println("cannot create a Person directly.");
    }

    static void question2() {
        System.out.println("Question 2 - Weekly hours (Easy)");
        System.out.println("Declare an abstract hours() method in Course. Implement it in Lab to");
        System.out.println("return 3. Print the lab hours and explain what happens if you remove");
        System.out.println("the override.");
    }

    static void question3() {
        System.out.println("Question 3 - Delivery fees (Easy)");
        System.out.println("Declare abstract fee() in Delivery. Make Bike and Van return 40 and");
        System.out.println("90. Use one Delivery reference for both objects in turn and print each");
        System.out.println("fee.");
    }

    static void question4() {
        System.out.println("Question 4 - Upload limit (Easy)");
        System.out.println("Define an Upload interface with MAX_MB set to 5 and a boolean");
        System.out.println("accepts(int mb) signature. Print the limit using the interface name.");
        System.out.println("Which modifiers does Java supply for each member?");
    }

    static void question5() {
        System.out.println("Question 5 - Read and reset (Easy)");
        System.out.println("Define Readable with int read() and Resettable with void reset(). Make");
        System.out.println("a Meter implement both. Start at 8, print the reading, reset to zero");
        System.out.println("and print again.");
    }

    static void question6() {
        System.out.println("Question 6 - Museum tickets (Medium)");
        System.out.println("Define Priced with price(). Adult and Child tickets cost 120 and 60.");
        System.out.println("Use an array of Priced references and one loop to print the total for");
        System.out.println("two adults and one child.");
    }

    static void question7() {
        System.out.println("Question 7 - Shorter talk (Medium)");
        System.out.println("Give Talk a title and duration in minutes. Implement Comparable<Talk>");
        System.out.println("so shorter talks come first. Compare Art (30) and Maps (15) and print");
        System.out.println("the shorter title. The type argument Talk names the input type for");
        System.out.println("compareTo.");
    }

    static void question8() {
        System.out.println("Question 8 - Locker order (Medium)");
        System.out.println("Make Locker comparable by number. Compare 3 with 11, 3 with another 3,");
        System.out.println("and 11 with 3. Print the results. Sort an array with numbers 11, 3 and");
        System.out.println("7 using Arrays.sort and print them in order.");
    }

    static void question9() {
        System.out.println("Question 9 - Independent packing list (Medium)");
        System.out.println("Make a PackingList implement Cloneable with item counts {2, 4}.");
        System.out.println("Override clone() and copy the array too. Change the first count in the");
        System.out.println("copy to 9. Print both first counts. Use throws");
        System.out.println("CloneNotSupportedException to pass a possible cloning failure to the");
        System.out.println("caller.");
    }

    static void question10() {
        System.out.println("Question 10 - Campus payroll (Medium)");
        System.out.println("Create an abstract Worker with a name, constructor and abstract pay().");
        System.out.println("Define a Printable interface with receipt(). A Tutor extends Worker");
        System.out.println("and implements Printable. Pay is 250 per hour. For Mina working 4");
        System.out.println("hours, print the name and pay through a Printable reference. Explain");
        System.out.println("which type can be created directly.");
    }
}

/*
Expected output (captured using JDK 25)
Question 1 - Student ID (Easy)
Give an abstract Person a private ID, a constructor and a concrete
id() method. Create a Student with ID 27 and print it. Explain why you
cannot create a Person directly.
Question 2 - Weekly hours (Easy)
Declare an abstract hours() method in Course. Implement it in Lab to
return 3. Print the lab hours and explain what happens if you remove
the override.
Question 3 - Delivery fees (Easy)
Declare abstract fee() in Delivery. Make Bike and Van return 40 and
90. Use one Delivery reference for both objects in turn and print each
fee.
Question 4 - Upload limit (Easy)
Define an Upload interface with MAX_MB set to 5 and a boolean
accepts(int mb) signature. Print the limit using the interface name.
Which modifiers does Java supply for each member?
Question 5 - Read and reset (Easy)
Define Readable with int read() and Resettable with void reset(). Make
a Meter implement both. Start at 8, print the reading, reset to zero
and print again.
Question 6 - Museum tickets (Medium)
Define Priced with price(). Adult and Child tickets cost 120 and 60.
Use an array of Priced references and one loop to print the total for
two adults and one child.
Question 7 - Shorter talk (Medium)
Give Talk a title and duration in minutes. Implement Comparable<Talk>
so shorter talks come first. Compare Art (30) and Maps (15) and print
the shorter title. The type argument Talk names the input type for
compareTo.
Question 8 - Locker order (Medium)
Make Locker comparable by number. Compare 3 with 11, 3 with another 3,
and 11 with 3. Print the results. Sort an array with numbers 11, 3 and
7 using Arrays.sort and print them in order.
Question 9 - Independent packing list (Medium)
Make a PackingList implement Cloneable with item counts {2, 4}.
Override clone() and copy the array too. Change the first count in the
copy to 9. Print both first counts. Use throws
CloneNotSupportedException to pass a possible cloning failure to the
caller.
Question 10 - Campus payroll (Medium)
Create an abstract Worker with a name, constructor and abstract pay().
Define a Printable interface with receipt(). A Tutor extends Worker
and implements Printable. Pay is 250 per hour. For Mina working 4
hours, print the name and pay through a Printable reference. Explain
which type can be created directly.
*/
