/*
05 Encapsulation and references | Practice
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
        question11();
        question12();
    }

    static void question1() {
        System.out.println("Question 1 - Protect a wallet (Easy)");
        System.out.println("Start a wallet with a private balance of 50. Add a public pay method");
        System.out.println("that accepts only positive amounts within the balance. Try 20, 40 and");
        System.out.println("-5. Print the remaining balance through a public method.");
    }

    static void question2() {
        System.out.println("Question 2 - Read a bus pass (Easy)");
        System.out.println("Create a pass with private fields route set to North and active set to");
        System.out.println("true. Write a String getter and a boolean getter. Use them to print");
        System.out.println("the route only if the pass is active.");
    }

    static void question3() {
        System.out.println("Question 3 - Validate a mark (Easy)");
        System.out.println("Use a private mark with a setter that accepts 0 through 100. Start at");
        System.out.println("60. Try 0, -1, 100 and 101 in order. Print the stored mark with a");
        System.out.println("getter after each attempt.");
    }

    static void question4() {
        System.out.println("Question 4 - Copy a reading (Easy)");
        System.out.println("Create a meter with reading 12. Save its reading in an int and copy");
        System.out.println("its reference to another variable. Raise the reading by 3 through the");
        System.out.println("second reference, then set that reference to null. Print the saved");
        System.out.println("number, the meter reading and whether the second reference is null.");
    }

    static void question5() {
        System.out.println("Question 5 - Trace two arguments (Medium)");
        System.out.println("Start with a local int and a counter field both equal to 6. Pass the");
        System.out.println("int and the counter to one method. Double the int parameter and the");
        System.out.println("counter field. Print both values inside and after the call. Explain");
        System.out.println("why they differ.");
    }

    static void question6() {
        System.out.println("Question 6 - Keep a replacement (Medium)");
        System.out.println("Start with a box containing 2 items. In a method, add 1 to that box,");
        System.out.println("reassign the parameter to a new box, set the new count to 10 and");
        System.out.println("return it. Keep both references in the caller. Print both counts.");
    }

    static void question7() {
        System.out.println("Question 7 - Fill alternate slots (Medium)");
        System.out.println("Allocate five locker slots. Create a separate locker at each even");
        System.out.println("index. Give it the number 100 plus its index. Print all five slots,");
        System.out.println("using Empty for a missing locker.");
    }

    static void question8() {
        System.out.println("Question 8 - Search and total a basket (Medium)");
        System.out.println("Use an array with item 7 at 12 each for 3 units, an empty slot and");
        System.out.println("item 9 at 5 each for 4 units. Give each item a cost method. Find the");
        System.out.println("cost for ID 9 and the total across filled slots. Print both.");
    }

    static void question9() {
        System.out.println("Question 9 - Protect daily totals (Medium)");
        System.out.println("Design an immutable record for an int array of daily totals. Start");
        System.out.println("with 25 and 30. Change the input's first value and the getter result's");
        System.out.println("second value to zero. Read the stored values again to prove that both");
        System.out.println("are protected.");
    }

    static void question10() {
        System.out.println("Question 10 - Name the fee in scope (Medium)");
        System.out.println("Use a static fee of 15 and an instance price of 80. Write a method");
        System.out.println("with parameter fee. Store price plus the parameter in a local total.");
        System.out.println("Call it with 4 and print the total and the unchanged class fee.");
        System.out.println("Identify the four variable kinds.");
    }

    static void question11() {
        System.out.println("Question 11 - Chain delivery constructors (Medium)");
        System.out.println("Create a delivery with fields city and days. Use a no-argument");
        System.out.println("constructor for Dhaka and 2 days. Have a second constructor call");
        System.out.println("this() and replace only the city using a parameter named city. Display");
        System.out.println("a standard delivery and one to Sylhet.");
    }

    static void question12() {
        System.out.println("Question 12 - Model two courses (Medium)");
        System.out.println("Make two courses, each with two students. Share one student between");
        System.out.println("them. Give each course its own private attendance register starting at");
        System.out.println("zero. Record one session for the first course only. Print the shared");
        System.out.println("student's name and the session count for each course. Explain the");
        System.out.println("relationships.");
    }
}

/*
Expected output (captured using JDK 25)
Question 1 - Protect a wallet (Easy)
Start a wallet with a private balance of 50. Add a public pay method
that accepts only positive amounts within the balance. Try 20, 40 and
-5. Print the remaining balance through a public method.
Question 2 - Read a bus pass (Easy)
Create a pass with private fields route set to North and active set to
true. Write a String getter and a boolean getter. Use them to print
the route only if the pass is active.
Question 3 - Validate a mark (Easy)
Use a private mark with a setter that accepts 0 through 100. Start at
60. Try 0, -1, 100 and 101 in order. Print the stored mark with a
getter after each attempt.
Question 4 - Copy a reading (Easy)
Create a meter with reading 12. Save its reading in an int and copy
its reference to another variable. Raise the reading by 3 through the
second reference, then set that reference to null. Print the saved
number, the meter reading and whether the second reference is null.
Question 5 - Trace two arguments (Medium)
Start with a local int and a counter field both equal to 6. Pass the
int and the counter to one method. Double the int parameter and the
counter field. Print both values inside and after the call. Explain
why they differ.
Question 6 - Keep a replacement (Medium)
Start with a box containing 2 items. In a method, add 1 to that box,
reassign the parameter to a new box, set the new count to 10 and
return it. Keep both references in the caller. Print both counts.
Question 7 - Fill alternate slots (Medium)
Allocate five locker slots. Create a separate locker at each even
index. Give it the number 100 plus its index. Print all five slots,
using Empty for a missing locker.
Question 8 - Search and total a basket (Medium)
Use an array with item 7 at 12 each for 3 units, an empty slot and
item 9 at 5 each for 4 units. Give each item a cost method. Find the
cost for ID 9 and the total across filled slots. Print both.
Question 9 - Protect daily totals (Medium)
Design an immutable record for an int array of daily totals. Start
with 25 and 30. Change the input's first value and the getter result's
second value to zero. Read the stored values again to prove that both
are protected.
Question 10 - Name the fee in scope (Medium)
Use a static fee of 15 and an instance price of 80. Write a method
with parameter fee. Store price plus the parameter in a local total.
Call it with 4 and print the total and the unchanged class fee.
Identify the four variable kinds.
Question 11 - Chain delivery constructors (Medium)
Create a delivery with fields city and days. Use a no-argument
constructor for Dhaka and 2 days. Have a second constructor call
this() and replace only the city using a parameter named city. Display
a standard delivery and one to Sylhet.
Question 12 - Model two courses (Medium)
Make two courses, each with two students. Share one student between
them. Give each course its own private attendance register starting at
zero. Record one session for the first course only. Print the shared
student's name and the session count for each course. Explain the
relationships.
*/
