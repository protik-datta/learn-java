/*
06 Inheritance and polymorphism | Practice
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
        question13();
    }

    static void question1() {
        System.out.println("Question 1 - Library item (Easy)");
        System.out.println("Make Book extend Item. Give Item a title field and a method that");
        System.out.println("returns the title. Add a pages field to Book. Print the title Java and");
        System.out.println("the page count 120 using one Book.");
    }

    static void question2() {
        System.out.println("Question 2 - Opening a room (Easy)");
        System.out.println("A Room constructor takes a number and prints Room followed by that");
        System.out.println("number. A Lab constructor passes 8 to Room and prints Lab ready.");
        System.out.println("Predict the order, then create a Lab.");
    }

    static void question3() {
        System.out.println("Question 3 - Parcel fee (Easy)");
        System.out.println("Give Parcel a cost(int kg) method charging 30 per kg. In ExpressParcel");
        System.out.println("add total(int kg). Use super to add a flat 25 to the existing cost.");
        System.out.println("Print the total for 3 kg.");
    }

    static void question4() {
        System.out.println("Question 4 - Loan period (Easy)");
        System.out.println("A public int days() method in Loan returns 7. Override it in StaffLoan");
        System.out.println("to return 21. Use @Override and print both periods.");
    }

    static void question5() {
        System.out.println("Question 5 - Two ticket calls (Easy)");
        System.out.println("Ticket has price() returning 80 and price(int count) returning count");
        System.out.println("times price(). StudentTicket overrides only price() to return 50.");
        System.out.println("Through a Ticket reference to a StudentTicket, print the prices for");
        System.out.println("one and three. Identify both overloads and the override.");
    }

    static void question6() {
        System.out.println("Question 6 - Course listing (Medium)");
        System.out.println("Construct a Course with a code and credit count. Override toString()");
        System.out.println("so printing the object shows CSE110 (3 credits). Print it again with");
        System.out.println("the prefix Enrolled in and no direct call to toString().");
    }

    static void question7() {
        System.out.println("Question 7 - Weekly wages (Medium)");
        System.out.println("Design a Worker superclass with a pay() method. Make two subclasses");
        System.out.println("for a fixed wage of 900 and an hourly wage of 80 for 6 hours. Give an");
        System.out.println("array of both workers to a total method. Use a helper that accepts one");
        System.out.println("Worker and print the combined pay.");
    }

    static void question8() {
        System.out.println("Question 8 - Which rate runs? (Medium)");
        System.out.println("Plan.rate() returns 12 and Plan.bill(int units) multiplies units by");
        System.out.println("rate(). NightPlan overrides rate() to return 8. WeekendPlan extends");
        System.out.println("NightPlan unchanged. Predict and print bill(5) on a WeekendPlan held");
        System.out.println("in a Plan variable. Explain which rate runs.");
    }

    static void question9() {
        System.out.println("Question 9 - Shared balance (Medium)");
        System.out.println("Create a TravelCard that extends Card. Card has a balance of 100 and");
        System.out.println("TravelCard adds ride() to deduct 15. Upcast the card, take one ride");
        System.out.println("through the original variable and print the balance through the other.");
        System.out.println("Explain why only one variable can call ride().");
    }

    static void question10() {
        System.out.println("Question 10 - Find recordings (Medium)");
        System.out.println("Create a Lesson array with a plain lesson, a recorded lesson lasting");
        System.out.println("35 minutes, null and a recorded lesson lasting 20 minutes. Only");
        System.out.println("RecordedLesson has minutes(). Use instanceof and an explicit cast to");
        System.out.println("sum the minutes. Explain the risk of casting every entry.");
    }

    static void question11() {
        System.out.println("Question 11 - Rewards account (Medium)");
        System.out.println("Give Account a protected points field and a protected add(int n)");
        System.out.println("method that accepts only positive amounts. In GoldAccount, double");
        System.out.println("rewards with add and read the inherited field in a public total");
        System.out.println("method. Try 6 and -3. Could an unrelated class in the same package");
        System.out.println("call add?");
    }

    static void question12() {
        System.out.println("Question 12 - Seat numbers (Medium)");
        System.out.println("Create a final SeatCounter whose next() method returns a new number");
        System.out.println("starting at 1. Use it as a field in a BookingDesk. Print two");
        System.out.println("consecutive numbers. Explain why the number can change even though the");
        System.out.println("class is final.");
    }

    static void question13() {
        System.out.println("Question 13 - Printing cost (Medium)");
        System.out.println("Make a Printer superclass with a public final cost(int pages) method");
        System.out.println("that adds 5 to pages times rate(). Use a rate of 2 and override only");
        System.out.println("rate() in ColorPrinter to return 6. Loop through both printers and");
        System.out.println("print the cost of 10 pages each.");
    }
}

/*
Expected output (captured using JDK 25)
Question 1 - Library item (Easy)
Make Book extend Item. Give Item a title field and a method that
returns the title. Add a pages field to Book. Print the title Java and
the page count 120 using one Book.
Question 2 - Opening a room (Easy)
A Room constructor takes a number and prints Room followed by that
number. A Lab constructor passes 8 to Room and prints Lab ready.
Predict the order, then create a Lab.
Question 3 - Parcel fee (Easy)
Give Parcel a cost(int kg) method charging 30 per kg. In ExpressParcel
add total(int kg). Use super to add a flat 25 to the existing cost.
Print the total for 3 kg.
Question 4 - Loan period (Easy)
A public int days() method in Loan returns 7. Override it in StaffLoan
to return 21. Use @Override and print both periods.
Question 5 - Two ticket calls (Easy)
Ticket has price() returning 80 and price(int count) returning count
times price(). StudentTicket overrides only price() to return 50.
Through a Ticket reference to a StudentTicket, print the prices for
one and three. Identify both overloads and the override.
Question 6 - Course listing (Medium)
Construct a Course with a code and credit count. Override toString()
so printing the object shows CSE110 (3 credits). Print it again with
the prefix Enrolled in and no direct call to toString().
Question 7 - Weekly wages (Medium)
Design a Worker superclass with a pay() method. Make two subclasses
for a fixed wage of 900 and an hourly wage of 80 for 6 hours. Give an
array of both workers to a total method. Use a helper that accepts one
Worker and print the combined pay.
Question 8 - Which rate runs? (Medium)
Plan.rate() returns 12 and Plan.bill(int units) multiplies units by
rate(). NightPlan overrides rate() to return 8. WeekendPlan extends
NightPlan unchanged. Predict and print bill(5) on a WeekendPlan held
in a Plan variable. Explain which rate runs.
Question 9 - Shared balance (Medium)
Create a TravelCard that extends Card. Card has a balance of 100 and
TravelCard adds ride() to deduct 15. Upcast the card, take one ride
through the original variable and print the balance through the other.
Explain why only one variable can call ride().
Question 10 - Find recordings (Medium)
Create a Lesson array with a plain lesson, a recorded lesson lasting
35 minutes, null and a recorded lesson lasting 20 minutes. Only
RecordedLesson has minutes(). Use instanceof and an explicit cast to
sum the minutes. Explain the risk of casting every entry.
Question 11 - Rewards account (Medium)
Give Account a protected points field and a protected add(int n)
method that accepts only positive amounts. In GoldAccount, double
rewards with add and read the inherited field in a public total
method. Try 6 and -3. Could an unrelated class in the same package
call add?
Question 12 - Seat numbers (Medium)
Create a final SeatCounter whose next() method returns a new number
starting at 1. Use it as a field in a BookingDesk. Print two
consecutive numbers. Explain why the number can change even though the
class is final.
Question 13 - Printing cost (Medium)
Make a Printer superclass with a public final cost(int pages) method
that adds 5 to pages times rate(). Use a rate of 2 and override only
rate() in ColorPrinter to return 6. Loop through both printers and
print the cost of 10 pages each.
*/
