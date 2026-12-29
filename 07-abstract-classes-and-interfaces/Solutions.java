/*
07 Abstract classes and interfaces | Solutions
Each method answers the same question number in Practice.java.
Read the comments for explanations and compare your output.
Run in this folder with JDK 25
    javac Solutions.java
    java Solutions
*/

// This import lets us use Arrays by its short name for sorting.
import java.util.Arrays;

public class Solutions {
    // throws CloneNotSupportedException passes a possible cloning failure to the caller.
    public static void main(String[] args) throws CloneNotSupportedException {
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
        S01Student student = new S01Student(27);
        System.out.println(student.id());
    }
    // Output (JDK 25)
    // Question 1 - Student ID (Easy)
    // 27

    static void question2() {
        System.out.println("Question 2 - Weekly hours (Easy)");
        System.out.println(new S02Lab().hours());
    }
    // Output (JDK 25)
    // Question 2 - Weekly hours (Easy)
    // 3

    static void question3() {
        System.out.println("Question 3 - Delivery fees (Easy)");
        S03Delivery delivery = new S03Bike();
        System.out.println(delivery.fee());
        delivery = new S03Van(); // The same call now runs the van's method.
        System.out.println(delivery.fee());
    }
    // Output (JDK 25)
    // Question 3 - Delivery fees (Easy)
    // 40
    // 90

    static void question4() {
        System.out.println("Question 4 - Upload limit (Easy)");
        System.out.println(S04Upload.MAX_MB);
    }
    // Output (JDK 25)
    // Question 4 - Upload limit (Easy)
    // 5

    static void question5() {
        System.out.println("Question 5 - Read and reset (Easy)");
        S05Meter meter = new S05Meter();
        System.out.println(meter.read());
        meter.reset();
        System.out.println(meter.read());
    }
    // Output (JDK 25)
    // Question 5 - Read and reset (Easy)
    // 8
    // 0

    static void question6() {
        System.out.println("Question 6 - Museum tickets (Medium)");
        S06Priced[] group = {new S06Adult(), new S06Adult(), new S06Child()};
        int total = 0;
        for (S06Priced ticket : group) {
            total += ticket.price(); // Only the common interface is needed.
        }
        System.out.println(total);
    }
    // Output (JDK 25)
    // Question 6 - Museum tickets (Medium)
    // 300

    static void question7() {
        System.out.println("Question 7 - Shorter talk (Medium)");
        S07Talk art = new S07Talk("Art", 30);
        S07Talk maps = new S07Talk("Maps", 15);
        if (art.compareTo(maps) < 0) {
            System.out.println(art.title);
        } else {
            System.out.println(maps.title);
        }
    }
    // Output (JDK 25)
    // Question 7 - Shorter talk (Medium)
    // Maps

    static void question8() {
        System.out.println("Question 8 - Locker order (Medium)");
        S08Locker a = new S08Locker(3);
        S08Locker b = new S08Locker(11);
        System.out.println(a.compareTo(b));
        System.out.println(a.compareTo(new S08Locker(3)));
        System.out.println(b.compareTo(a));
        S08Locker[] lockers = {b, a, new S08Locker(7)};
        Arrays.sort(lockers);
        for (S08Locker locker : lockers) {
            System.out.println(locker.number);
        }
    }
    // Output (JDK 25)
    // Question 8 - Locker order (Medium)
    // -1
    // 0
    // 1
    // 3
    // 7
    // 11

    static void question9() throws CloneNotSupportedException {
        System.out.println("Question 9 - Independent packing list (Medium)");
        S09PackingList first = new S09PackingList();
        S09PackingList second = first.clone();
        second.counts[0] = 9;
        System.out.println(first.counts[0]);
        System.out.println(second.counts[0]);
    }
    // Output (JDK 25)
    // Question 9 - Independent packing list (Medium)
    // 2
    // 9

    static void question10() {
        System.out.println("Question 10 - Campus payroll (Medium)");
        S10Printable worker = new S10Tutor("Mina", 4);
        System.out.println(worker.receipt());
    }
    // Output (JDK 25)
    // Question 10 - Campus payroll (Medium)
    // Mina earned 1000
}

// abstract prevents direct creation even when every method has a body.
abstract class S01Person {
    private int id;
    S01Person(int id) { this.id = id; }
    int id() { return id; }
}

class S01Student extends S01Person {
    S01Student(int id) { super(id); }
}

abstract class S02Course {
    abstract int hours();
}

class S02Lab extends S02Course {
    // Without this method, Lab must be abstract too.
    @Override
    int hours() { return 3; }
}

abstract class S03Delivery {
    abstract int fee();
}

class S03Bike extends S03Delivery {
    @Override
    int fee() { return 40; }
}

class S03Van extends S03Delivery {
    @Override
    int fee() { return 90; }
}

interface S04Upload {
    int MAX_MB = 5; // public static final
    boolean accepts(int mb); // public abstract
}

interface S05Readable {
    int read();
}

interface S05Resettable {
    void reset();
}

class S05Meter implements S05Readable, S05Resettable {
    private int reading = 8;

    @Override
    public int read() { return reading; } // Both methods need public access.

    @Override
    public void reset() { reading = 0; }
}

interface S06Priced {
    int price();
}

class S06Adult implements S06Priced {
    @Override
    public int price() { return 120; }
}

class S06Child implements S06Priced {
    @Override
    public int price() { return 60; }
}

// <S07Talk> means compareTo takes an S07Talk.
class S07Talk implements Comparable<S07Talk> {
    String title;
    int minutes;

    S07Talk(String title, int minutes) {
        this.title = title;
        this.minutes = minutes;
    }

    @Override
    public int compareTo(S07Talk other) {
        return Integer.compare(minutes, other.minutes);
    }
}

// <S08Locker> specifies the type accepted by compareTo.
class S08Locker implements Comparable<S08Locker> {
    int number;
    S08Locker(int number) { this.number = number; }

    @Override
    public int compareTo(S08Locker other) {
        return Integer.compare(number, other.number);
    }
}

class S09PackingList implements Cloneable {
    int[] counts = {2, 4};

    @Override
    public S09PackingList clone() throws CloneNotSupportedException {
        S09PackingList copy = (S09PackingList) super.clone();
        copy.counts = counts.clone(); // Without this line both lists would show 9.
        return copy;
    }
}

abstract class S10Worker {
    private String name;
    S10Worker(String name) { this.name = name; }
    String name() { return name; }
    abstract int pay();
}

interface S10Printable {
    String receipt();
}

// Only Tutor is concrete. It completes both method requirements.
class S10Tutor extends S10Worker implements S10Printable {
    private int hours;

    S10Tutor(String name, int hours) {
        super(name);
        this.hours = hours;
    }

    @Override
    int pay() { return 250 * hours; }

    @Override
    public String receipt() { return name() + " earned " + pay(); }
}
