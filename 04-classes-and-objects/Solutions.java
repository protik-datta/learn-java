/*
04 Classes and objects | Solutions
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
        System.out.println("Question 1 - Match four OOP principles (Easy)");
        System.out.println("Protected balance = encapsulation");
        System.out.println("Simple pay button = abstraction");
        System.out.println("Reused receipt method = inheritance");
        System.out.println("Different fee responses = polymorphism");
    }
    // Output (JDK 25)
    // Question 1 - Match four OOP principles (Easy)
    // Protected balance = encapsulation
    // Simple pay button = abstraction
    // Reused receipt method = inheritance
    // Different fee responses = polymorphism

    static void question2() {
        System.out.println("Question 2 - Model a door (Easy)");
        S02Door door = new S02Door();
        System.out.println(door.open);
        door.openDoor();
        System.out.println(door.open);
    }
    // Output (JDK 25)
    // Question 2 - Model a door (Easy)
    // false
    // true

    static void question3() {
        System.out.println("Question 3 - Define a square (Easy)");
        S03Square tile = new S03Square();
        System.out.println("Perimeter = " + tile.perimeter());
    }
    // Output (JDK 25)
    // Question 3 - Define a square (Easy)
    // Perimeter = 20

    static void question4() {
        System.out.println("Question 4 - Track two games (Easy)");
        S04Game first = new S04Game();
        S04Game second = new S04Game(); // A separate object keeps its own three lives.
        first.lives -= 2;
        System.out.println(first.lives + " and " + second.lives);
    }
    // Output (JDK 25)
    // Question 4 - Track two games (Easy)
    // 1 and 3

    static void question5() {
        System.out.println("Question 5 - Start a countdown (Easy)");
        S05Marker marker = new S05Marker(); // The compiler supplied this constructor.
        S05Timer timer = new S05Timer();
        System.out.println("Seconds = " + timer.seconds);
    }
    // Output (JDK 25)
    // Question 5 - Start a countdown (Easy)
    // Seconds = 90

    static void question6() {
        System.out.println("Question 6 - Offer two meal sizes (Medium)");
        S06Meal single = new S06Meal();
        S06Meal group = new S06Meal(4);
        System.out.println("Servings = " + (single.servings + group.servings));
    }
    // Output (JDK 25)
    // Question 6 - Offer two meal sizes (Medium)
    // Servings = 5

    static void question7() {
        System.out.println("Question 7 - Trace a shared draft (Medium)");
        S07Draft first = new S07Draft();
        S07Draft second = first;
        second.title = "Final"; // The original draft changes.
        second = new S07Draft(); // Only second now reaches the fresh draft.
        System.out.println(first.title + " and " + second.title);
    }
    // Output (JDK 25)
    // Question 7 - Trace a shared draft (Medium)
    // Final and First

    static void question8() {
        System.out.println("Question 8 - Transfer seats (Medium)");
        S08Section first = new S08Section();
        S08Section second = new S08Section();
        first.free = 8;
        second.free = 12;
        second.free -= 3;
        first.free += 3;
        System.out.println(first.free + " and " + second.free);
        System.out.println("Total = " + (first.free + second.free));
    }
    // Output (JDK 25)
    // Question 8 - Transfer seats (Medium)
    // 11 and 9
    // Total = 20

    static void question9() {
        System.out.println("Question 9 - Sell concert tickets (Medium)");
        S09Show show = new S09Show();
        System.out.println(show.book(3));
        System.out.println(show.book(4));
        System.out.println(show.book(0));
        System.out.println("Remaining = " + show.seats);
    }
    // Output (JDK 25)
    // Question 9 - Sell concert tickets (Medium)
    // true
    // false
    // false
    // Remaining = 2

    static void question10() {
        System.out.println("Question 10 - Read a new student record (Medium)");
        S10Record student = new S10Record();
        System.out.println(student.mark);
        System.out.println(student.graded);
        System.out.println((int) student.grade);
        System.out.println(student.name);
        String label;
        label = "Pending"; // A local variable needs an assignment before use.
        System.out.println(label);
    }
    // Output (JDK 25)
    // Question 10 - Read a new student record (Medium)
    // 0
    // false
    // 0
    // null
    // Pending

    static void question11() {
        System.out.println("Question 11 - Number library cards (Medium)");
        S11Card a = new S11Card();
        S11Card b = new S11Card();
        S11Card c = new S11Card();
        System.out.println(a.number + ", " + b.number + ", " + c.number);
        System.out.println("Issued = " + S11Card.count);
    }
    // Output (JDK 25)
    // Question 11 - Number library cards (Medium)
    // 1, 2, 3
    // Issued = 3

    static void question12() {
        System.out.println("Question 12 - Compare print jobs (Medium)");
        S12Job report = new S12Job(8);
        S12Job notes = new S12Job(12);
        System.out.println("Report = " + report.cost());
        System.out.println("Notes = " + notes.cost());
        System.out.println("Total = " + S12Job.combinedCost(report, notes));
    }
    // Output (JDK 25)
    // Question 12 - Compare print jobs (Medium)
    // Report = 16
    // Notes = 24
    // Total = 40
}

class S02Door {
    boolean open = false; // State

    void openDoor() { // Behavior
        open = true;
    }
}

class S03Square {
    int side = 5;

    int perimeter() {
        return 4 * side;
    }
}

class S04Game {
    int lives = 3;
}

class S05Marker {
    // No constructor is declared here.
}

class S05Timer {
    int seconds;

    S05Timer() {
        seconds = 90;
    }
}

class S06Meal {
    int servings;

    S06Meal() {
        servings = 1;
    }

    S06Meal(int count) {
        servings = count;
    }
}

class S07Draft {
    String title = "First";
}

class S08Section {
    int free;
}

class S09Show {
    int seats = 5;

    boolean book(int count) {
        if (count <= 0 || count > seats) {
            return false; // Failed requests leave the count alone.
        }
        seats -= count;
        return true;
    }
}

class S10Record {
    int mark;
    boolean graded;
    char grade;
    String name;
}

class S11Card {
    static int count = 0;
    int number;

    S11Card() {
        count++;
        number = count; // Later changes to count leave this number alone.
    }
}

class S12Job {
    int pages;

    S12Job(int count) {
        pages = count;
    }

    int cost() {
        return pages * 2;
    }

    static int combinedCost(S12Job first, S12Job second) {
        // The two parameters supply the objects for the instance calls.
        return first.cost() + second.cost();
    }
}
