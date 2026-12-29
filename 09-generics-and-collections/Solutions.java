/*
 * Solutions | Generics and collections
 * Run from this folder with JDK 25: javac Solutions.java && java Solutions
 * Uses T04_GenericBox.java from this folder.
 */
// Imports let us use these java.util types by their short names.
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// Question 4
class SolutionsLocker<T> {
    private T item;

    SolutionsLocker(T item) {
        this.item = item;
    }

    T get() {
        return item;
    }

    void set(T item) {
        this.item = item;
    }
}

// Question 5
interface SolutionsCheck<T> {
    boolean allowed(T value);
}

class SolutionsAgeCheck implements SolutionsCheck<Integer> {
    public boolean allowed(Integer age) {
        return age >= 18;
    }
}

// Question 13
class SolutionsBook {
    int id;
    String title;

    SolutionsBook(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

public class Solutions {
    public static void main(String[] args) {
        busFare();
        checkedText();
        assignSeat();
        useLocker();
        checkEntry();
        showFirst();
        sumBatches();
        repairWrite();
        transferScore();
        compareClasses();
        printBoxes();
        waitingRoom();
        updateLoans();
    }

    // Question 1 - Topic 099
    private static void busFare() {
        System.out.println("Question 1 - Bus fare");
        Double fare = 7.5;
        Integer trips = 4;
        double total = fare * trips; // Multiplication unboxes both operands.
        System.out.println("Total = " + total);
    }
    // Output (JDK 25)
    // Question 1 - Bus fare
    // Total = 30.0

    // Question 2 - Topic 100
    private static void checkedText() {
        System.out.println("Question 2 - Checked text");
        T04_GenericBox<String> course = new T04_GenericBox<>("CSE110");
        // course.set(110); // The setter requires a String.
        System.out.println("Length = " + course.get().length());
    }
    // Output (JDK 25)
    // Question 2 - Checked text
    // Length = 6

    // Question 3 - Topic 101
    private static void assignSeat() {
        System.out.println("Question 3 - Two type arguments");
        T04_GenericBox<String> room = new T04_GenericBox<>("B2");
        T04_GenericBox<Integer> seat = new T04_GenericBox<>(12);
        System.out.println(room.get() + " seat " + seat.get());
    }
    // Output (JDK 25)
    // Question 3 - Two type arguments
    // B2 seat 12

    // Question 4 - Topic 102
    private static void useLocker() {
        System.out.println("Question 4 - Locker");
        SolutionsLocker<String> locker = new SolutionsLocker<>("Bag");
        System.out.println(locker.get());
        locker.set("Book");
        System.out.println(locker.get());
    }
    // Output (JDK 25)
    // Question 4 - Locker
    // Bag
    // Book

    // Question 5 - Topic 103
    private static void checkEntry() {
        System.out.println("Question 5 - Entry check");
        SolutionsCheck<Integer> entry = new SolutionsAgeCheck();
        System.out.println(entry.allowed(17));
        System.out.println(entry.allowed(18));
    }
    // Output (JDK 25)
    // Question 5 - Entry check
    // false
    // true

    private static <T> T first(T[] items) {
        return items[0]; // The question guarantees a nonempty array.
    }

    // Question 6 - Topic 104
    private static void showFirst() {
        System.out.println("Question 6 - First item");
        String[] colors = {"Red", "Blue"};
        Integer[] sizes = {4, 8};
        System.out.println(first(colors));
        System.out.println(first(sizes));
    }
    // Output (JDK 25)
    // Question 6 - First item
    // Red
    // 4

    private static <T extends Number> double sum(T[] values) {
        double total = 0;
        for (T value : values) {
            total += value.doubleValue();
        }
        return total;
    }

    // Question 7 - Topic 105
    private static void sumBatches() {
        System.out.println("Question 7 - Numeric total");
        Integer[] counts = {4, 6};
        Double[] weights = {1.5, 2.25};
        System.out.println(sum(counts));
        System.out.println(sum(weights));
    }
    // Output (JDK 25)
    // Question 7 - Numeric total
    // 10.0
    // 3.75

    // Question 8 - Topic 106
    private static void repairWrite() {
        System.out.println("Question 8 - Repair a raw write");
        T04_GenericBox<String> code = new T04_GenericBox<>("A");
        // T04_GenericBox alias = code; // Raw alias loses the type check.
        // alias.set(9); // Unchecked write. A later String read could fail.
        T04_GenericBox<String> alias = code;
        alias.set("9");
        System.out.println("Code = " + code.get());
    }
    // Output (JDK 25)
    // Question 8 - Repair a raw write
    // Code = 9

    private static void copyScore(T04_GenericBox<? extends Integer> source,
                                  T04_GenericBox<? super Integer> destination) {
        destination.set(source.get()); // Read an Integer and write it to the destination.
    }

    // Question 9 - Topic 107
    private static void transferScore() {
        System.out.println("Question 9 - Copy a score");
        T04_GenericBox<Integer> score = new T04_GenericBox<>(91);
        T04_GenericBox<Number> report = new T04_GenericBox<>(0);
        copyScore(score, report);
        System.out.println("Report = " + report.get());
    }
    // Output (JDK 25)
    // Question 9 - Copy a score
    // Report = 91

    // Question 10 - Topic 108
    private static void compareClasses() {
        System.out.println("Question 10 - Runtime classes");
        T04_GenericBox<String> label = new T04_GenericBox<>("5");
        T04_GenericBox<Integer> number = new T04_GenericBox<>(5);
        // Erasure leaves one box class. The values keep their own classes.
        System.out.println(label.getClass() == number.getClass());
        System.out.println(label.get().getClass().getSimpleName());
        System.out.println(number.get().getClass().getSimpleName());
    }
    // Output (JDK 25)
    // Question 10 - Runtime classes
    // true
    // String
    // Integer

    private static void print(T04_GenericBox<?> box) {
        System.out.println(box.get());
    }

    // Question 11 - Topic 109
    private static void printBoxes() {
        System.out.println("Question 11 - One print method");
        // Both parameter types erase to T04_GenericBox. One method covers both.
        print(new T04_GenericBox<>("Desk"));
        print(new T04_GenericBox<>(6));
    }
    // Output (JDK 25)
    // Question 11 - One print method
    // Desk
    // 6

    private static void showCount(Collection<String> names) {
        System.out.println("Count = " + names.size()); // No index needed here.
    }

    // Question 12 - Topic 110
    private static void waitingRoom() {
        System.out.println("Question 12 - Waiting room");
        List<String> visitors = new ArrayList<>();
        visitors.add("Ria");
        visitors.add("Ria");
        showCount(visitors);
        System.out.println("First = " + visitors.get(0));
    }
    // Output (JDK 25)
    // Question 12 - Waiting room
    // Count = 2
    // First = Ria

    private static int findBook(ArrayList<SolutionsBook> books, int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                return i;
            }
        }
        return -1; // No matching index.
    }

    // Question 13 - Topic 111
    private static void updateLoans() {
        System.out.println("Question 13 - Book loans");
        ArrayList<SolutionsBook> loans = new ArrayList<>();
        loans.add(new SolutionsBook(11, "Rain"));
        loans.add(new SolutionsBook(15, "Sky"));
        int update = findBook(loans, 15);
        if (update >= 0) {
            System.out.println("Found " + loans.get(update).title);
            loans.set(update, new SolutionsBook(15, "Sun"));
        }
        int returned = findBook(loans, 11);
        if (returned >= 0) {
            loans.remove(returned);
        }
        for (SolutionsBook book : loans) {
            System.out.println(book.title);
        }
        System.out.println("Count = " + loans.size());
    }
    // Output (JDK 25)
    // Question 13 - Book loans
    // Found Sky
    // Sun
    // Count = 1
}
