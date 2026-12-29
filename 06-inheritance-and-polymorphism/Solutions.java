/*
06 Inheritance and polymorphism | Solutions
Each method answers the same question number in Practice.java.
Read the comments for explanations and compare your output.
Run in this folder with JDK 25
    javac Solutions.java
    java Solutions
*/

public class Solutions {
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
        S01Book book = new S01Book();
        book.title = "Java";
        book.pages = 120;
        System.out.println(book.name() + " has " + book.pages + " pages");
    }
    // Output (JDK 25)
    // Question 1 - Library item (Easy)
    // Java has 120 pages

    static void question2() {
        System.out.println("Question 2 - Opening a room (Easy)");
        new S02Lab(); // The parent prints before the child continues.
    }
    // Output (JDK 25)
    // Question 2 - Opening a room (Easy)
    // Room 8
    // Lab ready

    static void question3() {
        System.out.println("Question 3 - Parcel fee (Easy)");
        S03ExpressParcel parcel = new S03ExpressParcel();
        System.out.println(parcel.total(3));
    }
    // Output (JDK 25)
    // Question 3 - Parcel fee (Easy)
    // 115

    static void question4() {
        System.out.println("Question 4 - Loan period (Easy)");
        System.out.println(new S04Loan().days());
        System.out.println(new S04StaffLoan().days());
    }
    // Output (JDK 25)
    // Question 4 - Loan period (Easy)
    // 7
    // 21

    static void question5() {
        System.out.println("Question 5 - Two ticket calls (Easy)");
        S05Ticket ticket = new S05StudentTicket();
        System.out.println(ticket.price());
        System.out.println(ticket.price(3)); // The compiler picks the one-argument overload.
    }
    // Output (JDK 25)
    // Question 5 - Two ticket calls (Easy)
    // 50
    // 150

    static void question6() {
        System.out.println("Question 6 - Course listing (Medium)");
        S06Course course = new S06Course("CSE110", 3);
        System.out.println(course);
        System.out.println("Enrolled in " + course);
    }
    // Output (JDK 25)
    // Question 6 - Course listing (Medium)
    // CSE110 (3 credits)
    // Enrolled in CSE110 (3 credits)

    static void question7() {
        System.out.println("Question 7 - Weekly wages (Medium)");
        S07Worker[] workers = {new S07Fixed(), new S07Hourly(6)};
        System.out.println(S07Payroll.total(workers));
    }
    // Output (JDK 25)
    // Question 7 - Weekly wages (Medium)
    // 1380

    static void question8() {
        System.out.println("Question 8 - Which rate runs? (Medium)");
        S08Plan plan = new S08WeekendPlan();
        // WeekendPlan inherits the nearest rate() from NightPlan.
        System.out.println(plan.bill(5));
    }
    // Output (JDK 25)
    // Question 8 - Which rate runs? (Medium)
    // 40

    static void question9() {
        System.out.println("Question 9 - Shared balance (Medium)");
        S09TravelCard travel = new S09TravelCard();
        S09Card card = travel;
        // card.ride(); // Compile error. S09Card does not declare ride().
        travel.ride();
        System.out.println(card.balance); // Both variables refer to one card.
    }
    // Output (JDK 25)
    // Question 9 - Shared balance (Medium)
    // 85

    static void question10() {
        System.out.println("Question 10 - Find recordings (Medium)");
        S10Lesson[] lessons = {new S10Lesson(), new S10RecordedLesson(35),
                null, new S10RecordedLesson(20)};
        int minutes = 0;
        for (S10Lesson lesson : lessons) {
            // A plain lesson would fail the cast. This check also skips null.
            if (lesson instanceof S10RecordedLesson) {
                S10RecordedLesson recording = (S10RecordedLesson) lesson;
                minutes += recording.minutes();
            }
        }
        System.out.println(minutes);
    }
    // Output (JDK 25)
    // Question 10 - Find recordings (Medium)
    // 55

    static void question11() {
        System.out.println("Question 11 - Rewards account (Medium)");
        S11GoldAccount gold = new S11GoldAccount();
        gold.reward(6);
        gold.reward(-3);
        System.out.println(gold.total());
        // Yes. Protected members are accessible throughout their package.
    }
    // Output (JDK 25)
    // Question 11 - Rewards account (Medium)
    // 12

    static void question12() {
        System.out.println("Question 12 - Seat numbers (Medium)");
        S12BookingDesk desk = new S12BookingDesk();
        System.out.println(desk.book());
        System.out.println(desk.book());
    }
    // Output (JDK 25)
    // Question 12 - Seat numbers (Medium)
    // 1
    // 2

    static void question13() {
        System.out.println("Question 13 - Printing cost (Medium)");
        S13Printer[] printers = {new S13Printer(), new S13ColorPrinter()};
        for (S13Printer printer : printers) {
            System.out.println(printer.cost(10));
        }
    }
    // Output (JDK 25)
    // Question 13 - Printing cost (Medium)
    // 25
    // 65
}

class S01Item {
    String title;
    String name() { return title; }
}

class S01Book extends S01Item {
    int pages; // The title and name() are inherited.
}

class S02Room {
    S02Room(int number) { System.out.println("Room " + number); }
}

class S02Lab extends S02Room {
    S02Lab() {
        super(8); // There is no Room constructor with zero arguments.
        System.out.println("Lab ready");
    }
}

class S03Parcel {
    int cost(int kg) { return 30 * kg; }
}

class S03ExpressParcel extends S03Parcel {
    int total(int kg) {
        return super.cost(kg) + 25; // Reuse the rate in the parent.
    }
}

class S04Loan {
    public int days() { return 7; }
}

class S04StaffLoan extends S04Loan {
    @Override
    public int days() { return 21; } // Keep public access and the int result.
}

class S05Ticket {
    int price() { return 80; }
    int price(int count) { return count * price(); } // Overload calls the override.
}

class S05StudentTicket extends S05Ticket {
    @Override
    int price() { return 50; }
}

class S06Course {
    private String code;
    private int credits;

    S06Course(String code, int credits) {
        this.code = code;
        this.credits = credits;
    }

    @Override
    public String toString() {
        return code + " (" + credits + " credits)"; // Let the caller print it.
    }
}

class S07Worker {
    int pay() { return 0; }
}

class S07Fixed extends S07Worker {
    @Override
    int pay() { return 900; }
}

class S07Hourly extends S07Worker {
    private int hours;
    S07Hourly(int hours) { this.hours = hours; }

    @Override
    int pay() { return 80 * hours; }
}

class S07Payroll {
    static int payFor(S07Worker worker) {
        return worker.pay(); // Both subclasses fit the parameter.
    }

    static int total(S07Worker[] workers) {
        int sum = 0;
        for (S07Worker worker : workers) {
            sum += payFor(worker);
        }
        return sum;
    }
}

class S08Plan {
    int rate() { return 12; }
    int bill(int units) { return units * rate(); }
}

class S08NightPlan extends S08Plan {
    @Override
    int rate() { return 8; }
}

class S08WeekendPlan extends S08NightPlan {
}

class S09Card {
    int balance = 100;
}

class S09TravelCard extends S09Card {
    void ride() { balance -= 15; }
}

class S10Lesson {
}

class S10RecordedLesson extends S10Lesson {
    private int length;
    S10RecordedLesson(int length) { this.length = length; }
    int minutes() { return length; }
}

class S11Account {
    protected int points;

    protected void add(int n) {
        if (n > 0) {
            points += n;
        }
    }
}

class S11GoldAccount extends S11Account {
    public void reward(int n) { add(2 * n); }
    public int total() { return points; }
}

final class S12SeatCounter {
    private int last;

    int next() {
        last++; // final blocks subclassing. This field can still change.
        return last;
    }
}

class S12BookingDesk {
    private S12SeatCounter counter = new S12SeatCounter();
    int book() { return counter.next(); }
}

class S13Printer {
    int rate() { return 2; }

    public final int cost(int pages) {
        return 5 + pages * rate(); // Every printer uses the same formula.
    }
}

class S13ColorPrinter extends S13Printer {
    @Override
    int rate() { return 6; }
}
