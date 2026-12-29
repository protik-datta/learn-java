/*
Topic  051 | Creating object arrays
What   An object array holds references. Allocating the array creates slots that initially contain null.
Why    An array lets you organize a fixed number of objects and fill the slots as the objects become available.
Run    In this folder, use JDK 25.
       javac T07_CreatingObjectArrays.java
       java T07_CreatingObjectArrays
*/

public class T07_CreatingObjectArrays {
    public static void main(String[] args) {
        inspectNewArray();
        fillOneSlot();
        createStudentRecords();
    }

    // Example 1 - Declare and allocate two empty slots
    static void inspectNewArray() {
        T07Seat[] seats; // Only the array variable is declared here.
        seats = new T07Seat[2];
        System.out.println("Length = " + seats.length);
        System.out.println("First slot empty = " + (seats[0] == null));
        System.out.println("Second slot empty = " + (seats[1] == null));
    }
    // Output (JDK 25)
    // Length = 2
    // First slot empty = true
    // Second slot empty = true

    // Example 2 - Create an object at a chosen index
    static void fillOneSlot() {
        T07Book[] shelf = new T07Book[3];
        shelf[1] = new T07Book(); // Only the middle slot is filled.
        shelf[1].title = "River Tales";
        System.out.println(shelf[1].title);
        System.out.println("First slot empty = " + (shelf[0] == null));
    }
    // Output (JDK 25)
    // River Tales
    // First slot empty = true

    // Example 3 - Make an independent record for each student
    static void createStudentRecords() {
        T07Student[] roster = new T07Student[3];
        for (int i = 0; i < roster.length; i++) {
            roster[i] = new T07Student(101 + i); // One new student per iteration.
        }
        roster[0].present = true;
        System.out.println(roster[0].id + " present = " + roster[0].present);
        System.out.println(roster[1].id + " present = " + roster[1].present);
    }
    // Output (JDK 25)
    // 101 present = true
    // 102 present = false
}

class T07Seat {
    int row;
}

class T07Book {
    String title;
}

class T07Student {
    int id;
    boolean present;

    T07Student(int number) {
        id = number;
    }
}

/*
Common mistakes
The array length counts slots, including empty ones. It does not count created Book
objects.
Using books[1].title while slot 1 is null throws NullPointerException. Fill or check
that slot first.
*/
