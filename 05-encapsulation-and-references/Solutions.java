/*
05 Encapsulation and references | Solutions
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
    }

    static void question1() {
        System.out.println("Question 1 - Protect a wallet (Easy)");
        S01Wallet wallet = new S01Wallet();
        wallet.pay(20);
        wallet.pay(40); // Too much
        wallet.pay(-5); // A negative payment would increase the balance.
        System.out.println("Remaining = " + wallet.remaining());
    }
    // Output (JDK 25)
    // Question 1 - Protect a wallet (Easy)
    // Remaining = 30

    static void question2() {
        System.out.println("Question 2 - Read a bus pass (Easy)");
        S02Pass pass = new S02Pass();
        if (pass.isActive()) {
            System.out.println("Route = " + pass.getRoute());
        }
    }
    // Output (JDK 25)
    // Question 2 - Read a bus pass (Easy)
    // Route = North

    static void question3() {
        System.out.println("Question 3 - Validate a mark (Easy)");
        S03Exam exam = new S03Exam();
        int[] attempts = {0, -1, 100, 101};
        for (int value : attempts) {
            exam.setMark(value);
            System.out.println("Stored = " + exam.getMark());
        }
    }
    // Output (JDK 25)
    // Question 3 - Validate a mark (Easy)
    // Stored = 0
    // Stored = 0
    // Stored = 100
    // Stored = 100

    static void question4() {
        System.out.println("Question 4 - Copy a reading (Easy)");
        S04Meter meter = new S04Meter();
        int saved = meter.reading;
        S04Meter other = meter;
        other.reading += 3;
        other = null; // The meter variable still reaches the changed object.
        System.out.println("Saved = " + saved);
        System.out.println("Current = " + meter.reading);
        System.out.println("Cleared = " + (other == null));
    }
    // Output (JDK 25)
    // Question 4 - Copy a reading (Easy)
    // Saved = 12
    // Current = 15
    // Cleared = true

    static void question5() {
        System.out.println("Question 5 - Trace two arguments (Medium)");
        int number = 6;
        S05Counter counter = new S05Counter();
        S05Counter.doubleBoth(number, counter);
        System.out.println("After = " + number + ", " + counter.value);
    }
    // Output (JDK 25)
    // Question 5 - Trace two arguments (Medium)
    // Inside = 12, 12
    // After = 6, 12

    static void question6() {
        System.out.println("Question 6 - Keep a replacement (Medium)");
        S06Box original = new S06Box();
        S06Box replacement = S06Box.pack(original);
        System.out.println("Original = " + original.items);
        System.out.println("Replacement = " + replacement.items);
    }
    // Output (JDK 25)
    // Question 6 - Keep a replacement (Medium)
    // Original = 3
    // Replacement = 10

    static void question7() {
        System.out.println("Question 7 - Fill alternate slots (Medium)");
        S07Locker[] row = new S07Locker[5];
        for (int i = 0; i < row.length; i += 2) {
            row[i] = new S07Locker(100 + i);
        }
        for (S07Locker locker : row) {
            if (locker == null) {
                System.out.println("Empty");
            } else {
                System.out.println("Locker " + locker.number);
            }
        }
    }
    // Output (JDK 25)
    // Question 7 - Fill alternate slots (Medium)
    // Locker 100
    // Empty
    // Locker 102
    // Empty
    // Locker 104

    static void question8() {
        System.out.println("Question 8 - Search and total a basket (Medium)");
        S08Item[] basket = {new S08Item(7, 12, 3), null, new S08Item(9, 5, 4)};
        int total = 0;
        S08Item found = null;
        for (S08Item item : basket) {
            if (item != null) {
                total += item.cost();
                if (item.id == 9) {
                    found = item;
                }
            }
        }
        if (found != null) {
            System.out.println("Item 9 = " + found.cost());
        }
        System.out.println("Basket = " + total);
    }
    // Output (JDK 25)
    // Question 8 - Search and total a basket (Medium)
    // Item 9 = 20
    // Basket = 56

    static void question9() {
        System.out.println("Question 9 - Protect daily totals (Medium)");
        int[] input = {25, 30};
        S09Totals record = new S09Totals(input);
        input[0] = 0;
        int[] output = record.getValues();
        output[1] = 0;
        int[] saved = record.getValues();
        System.out.println("Stored = " + saved[0] + ", " + saved[1]);
    }
    // Output (JDK 25)
    // Question 9 - Protect daily totals (Medium)
    // Stored = 25, 30

    static void question10() {
        System.out.println("Question 10 - Name the fee in scope (Medium)");
        S10Sale sale = new S10Sale();
        sale.showBill(4);
        System.out.println("Class fee = " + S10Sale.fee);
    }
    // Output (JDK 25)
    // Question 10 - Name the fee in scope (Medium)
    // Total = 84
    // Class fee = 15

    static void question11() {
        System.out.println("Question 11 - Chain delivery constructors (Medium)");
        S11Delivery standard = new S11Delivery();
        S11Delivery custom = new S11Delivery("Sylhet");
        standard.show();
        custom.show();
    }
    // Output (JDK 25)
    // Question 11 - Chain delivery constructors (Medium)
    // Dhaka in 2 days
    // Sylhet in 2 days

    static void question12() {
        System.out.println("Question 12 - Model two courses (Medium)");
        S12Student shared = new S12Student("Mina");
        S12Course math = new S12Course(shared, new S12Student("Rafi"));
        S12Course art = new S12Course(new S12Student("Lina"), shared);
        math.recordSession();
        math.show(0);
        art.show(1);
    }
    // Output (JDK 25)
    // Question 12 - Model two courses (Medium)
    // Mina, course sessions = 1
    // Mina, course sessions = 0
}

class S01Wallet {
    private int balance = 50;

    public void pay(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }

    public int remaining() {
        return balance;
    }
}

class S02Pass {
    private String route = "North";
    private boolean active = true;

    public String getRoute() {
        return route;
    }

    public boolean isActive() {
        return active;
    }
}

class S03Exam {
    private int mark = 60;

    public void setMark(int value) {
        if (value >= 0 && value <= 100) {
            mark = value;
        }
    }

    public int getMark() {
        return mark;
    }
}

class S04Meter {
    int reading = 12;
}

class S05Counter {
    int value = 6;

    static void doubleBoth(int number, S05Counter counter) {
        number *= 2; // Only the copied int changes.
        counter.value *= 2; // The copied reference reaches the caller's object.
        System.out.println("Inside = " + number + ", " + counter.value);
    }
}

class S06Box {
    int items = 2;

    static S06Box pack(S06Box box) {
        box.items++;
        box = new S06Box();
        box.items = 10;
        return box; // Give the caller a way to keep the second box.
    }
}

class S07Locker {
    int number;

    S07Locker(int code) {
        number = code;
    }
}

class S08Item {
    int id;
    int price;
    int quantity;

    S08Item(int code, int unitPrice, int units) {
        id = code;
        price = unitPrice;
        quantity = units;
    }

    int cost() {
        return price * quantity;
    }
}

final class S09Totals {
    private final int[] values;

    S09Totals(int[] input) {
        values = input.clone(); // Avoid sharing the input.
    }

    public int[] getValues() {
        return values.clone(); // Avoid sharing the internal array.
    }
}

class S10Sale {
    static int fee = 15; // Static field
    int price = 80;      // Instance field

    void showBill(int fee) {    // Parameter hides the static field.
        int total = price + fee; // Local variable
        System.out.println("Total = " + total);
    }
}

class S11Delivery {
    private String city;
    private int days;

    S11Delivery() {
        city = "Dhaka";
        days = 2;
    }

    S11Delivery(String city) {
        this(); // Set both defaults first.
        this.city = city;
    }

    void show() {
        System.out.println(city + " in " + days + " days");
    }
}

class S12Student {
    String name;

    S12Student(String name) {
        this.name = name;
    }
}

class S12Register {
    int sessions;
}

class S12Course {
    // Aggregation. Independent students can join many courses, each with many students.
    private S12Student[] students;
    // One-to-one composition. Each course owns its own register.
    private final S12Register register = new S12Register();

    S12Course(S12Student first, S12Student second) {
        students = new S12Student[] {first, second};
    }

    void recordSession() {
        register.sessions++;
    }

    void show(int index) {
        System.out.println(students[index].name + ", course sessions = " + register.sessions);
    }
}
