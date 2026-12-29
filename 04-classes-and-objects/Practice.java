/*
04 Classes and objects | Practice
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
        System.out.println("Question 1 - Match four OOP principles (Easy)");
        System.out.println("Name the principle in each case. A wallet protects its balance. A pay");
        System.out.println("button hides the payment steps. A student wallet inherits a receipt");
        System.out.println("method. Different wallet types respond to the same fee() call with");
        System.out.println("different fees.");
    }

    static void question2() {
        System.out.println("Question 2 - Model a door (Easy)");
        System.out.println("Create a door with an open field that starts false. Add an openDoor()");
        System.out.println("method that sets it to true. Print the state before and after the");
        System.out.println("call. Identify the state and behavior.");
    }

    static void question3() {
        System.out.println("Question 3 - Define a square (Easy)");
        System.out.println("Write a class with an int field side set to 5 and an int perimeter()");
        System.out.println("method. Create one square and print its perimeter.");
    }

    static void question4() {
        System.out.println("Question 4 - Track two games (Easy)");
        System.out.println("Create two game objects with 3 lives each. Take two lives from the");
        System.out.println("first game. Print both life counts and explain the second value.");
    }

    static void question5() {
        System.out.println("Question 5 - Start a countdown (Easy)");
        System.out.println("Create a marker with no written constructor. Explain why new works.");
        System.out.println("Then write a timer with a no-argument constructor that sets seconds to");
        System.out.println("90. Print the timer value.");
    }

    static void question6() {
        System.out.println("Question 6 - Offer two meal sizes (Medium)");
        System.out.println("Overload a meal constructor. Use 1 serving for the no-argument version");
        System.out.println("and a supplied count for the other. Order a standard meal and one for");
        System.out.println("4. Print the combined serving count.");
    }

    static void question7() {
        System.out.println("Question 7 - Trace a shared draft (Medium)");
        System.out.println("Make a draft with title First. Assign its reference to a second");
        System.out.println("variable. Change the title to Final through the second variable. Then");
        System.out.println("give the second variable a new draft. Print the two titles and explain");
        System.out.println("the result.");
    }

    static void question8() {
        System.out.println("Question 8 - Transfer seats (Medium)");
        System.out.println("Set the free seats of two sections to 8 and 12. Move 3 free seats from");
        System.out.println("the second section to the first. Print the new counts and their sum.");
    }

    static void question9() {
        System.out.println("Question 9 - Sell concert tickets (Medium)");
        System.out.println("Start with 5 seats. Write boolean book(int count) to accept only a");
        System.out.println("positive count that fits. Subtract seats only on success. Try 3, 4 and");
        System.out.println("0 in order. Print each result and the final seat count.");
    }

    static void question10() {
        System.out.println("Question 10 - Read a new student record (Medium)");
        System.out.println("Declare fields for an int mark, a boolean graded, a char grade and a");
        System.out.println("String name. Print their defaults, using the numeric code for grade.");
        System.out.println("Assign a local String before printing it and explain why.");
    }

    static void question11() {
        System.out.println("Question 11 - Number library cards (Medium)");
        System.out.println("Use a shared count starting at zero. Each new card increases it and");
        System.out.println("keeps its own number. Create three cards, then print their numbers and");
        System.out.println("the shared count.");
    }

    static void question12() {
        System.out.println("Question 12 - Compare print jobs (Medium)");
        System.out.println("Each print job has a page count set by its constructor. Write an");
        System.out.println("instance method cost() at 2 per page. Write a static method");
        System.out.println("combinedCost that takes two jobs and calls cost() on each. Print both");
        System.out.println("costs and their sum for 8 and 12 pages.");
    }
}

/*
Expected output (captured using JDK 25)
Question 1 - Match four OOP principles (Easy)
Name the principle in each case. A wallet protects its balance. A pay
button hides the payment steps. A student wallet inherits a receipt
method. Different wallet types respond to the same fee() call with
different fees.
Question 2 - Model a door (Easy)
Create a door with an open field that starts false. Add an openDoor()
method that sets it to true. Print the state before and after the
call. Identify the state and behavior.
Question 3 - Define a square (Easy)
Write a class with an int field side set to 5 and an int perimeter()
method. Create one square and print its perimeter.
Question 4 - Track two games (Easy)
Create two game objects with 3 lives each. Take two lives from the
first game. Print both life counts and explain the second value.
Question 5 - Start a countdown (Easy)
Create a marker with no written constructor. Explain why new works.
Then write a timer with a no-argument constructor that sets seconds to
90. Print the timer value.
Question 6 - Offer two meal sizes (Medium)
Overload a meal constructor. Use 1 serving for the no-argument version
and a supplied count for the other. Order a standard meal and one for
4. Print the combined serving count.
Question 7 - Trace a shared draft (Medium)
Make a draft with title First. Assign its reference to a second
variable. Change the title to Final through the second variable. Then
give the second variable a new draft. Print the two titles and explain
the result.
Question 8 - Transfer seats (Medium)
Set the free seats of two sections to 8 and 12. Move 3 free seats from
the second section to the first. Print the new counts and their sum.
Question 9 - Sell concert tickets (Medium)
Start with 5 seats. Write boolean book(int count) to accept only a
positive count that fits. Subtract seats only on success. Try 3, 4 and
0 in order. Print each result and the final seat count.
Question 10 - Read a new student record (Medium)
Declare fields for an int mark, a boolean graded, a char grade and a
String name. Print their defaults, using the numeric code for grade.
Assign a local String before printing it and explain why.
Question 11 - Number library cards (Medium)
Use a shared count starting at zero. Each new card increases it and
keeps its own number. Create three cards, then print their numbers and
the shared count.
Question 12 - Compare print jobs (Medium)
Each print job has a page count set by its constructor. Write an
instance method cost() at 2 per page. Write a static method
combinedCost that takes two jobs and calls cost() on each. Print both
costs and their sum for 8 and 12 pages.
*/
