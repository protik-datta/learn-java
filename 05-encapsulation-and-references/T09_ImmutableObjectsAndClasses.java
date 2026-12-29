/*
Topic  053 | Immutable objects and classes
What   A mutable object can change after construction. An immutable object's state stays fixed.
Why    Several callers can safely share an immutable result without one caller changing it for the others.
Run    In this folder, use JDK 25.
       javac T09_ImmutableObjectsAndClasses.java
       java T09_ImmutableObjectsAndClasses
*/

public class T09_ImmutableObjectsAndClasses {
    public static void main(String[] args) {
        editMutableDraft();
        reviseByReplacement();
        protectReport();
    }

    // Example 1 - Observe a change through a second reference
    static void editMutableDraft() {
        T09Draft first = new T09Draft();
        T09Draft second = first;
        second.setMark(85); // A mutable draft can be revised.
        System.out.println("First sees " + first.getMark());
    }
    // Output (JDK 25)
    // First sees 85

    // Example 2 - Create a new value while keeping the first one
    static void reviseByReplacement() {
        // An immutable grade has no operation that changes its stored mark.
        T09Grade original = new T09Grade(70);
        T09Grade revised = original.withBonus(5);
        System.out.println("Original = " + original.getMark());
        System.out.println("Revised = " + revised.getMark());
    }
    // Output (JDK 25)
    // Original = 70
    // Revised = 75

    // Example 3 - Copy a mutable array on input and output
    static void protectReport() {
        int[] marks = {72, 88};
        T09Report report = new T09Report(marks);
        marks[0] = 0; // Test the constructor's copy.
        int[] copy = report.getMarks();
        copy[1] = 0; // Test the getter's copy.
        int[] saved = report.getMarks();
        System.out.println("Saved marks = " + saved[0] + ", " + saved[1]);
    }
    // Output (JDK 25)
    // Saved marks = 72, 88
}

class T09Draft {
    private int mark = 70;

    public void setMark(int value) {
        mark = value;
    }

    public int getMark() {
        return mark;
    }
}

// A final class cannot be extended. A final field can be assigned only once.
final class T09Grade {
    private final int mark;

    T09Grade(int value) {
        mark = value;
    }

    public int getMark() {
        return mark;
    }

    public T09Grade withBonus(int bonus) {
        return new T09Grade(mark + bonus); // Leave this grade unchanged.
    }
}

final class T09Report {
    // final fixes the reference. The two copies protect the array contents.
    private final int[] marks;

    T09Report(int[] input) {
        marks = input.clone(); // Copy the int values into a separate array.
    }

    public int[] getMarks() {
        return marks.clone(); // Keep the stored array private.
    }
}

/*
Common mistakes
Removing setters is insufficient if a getter exposes the original array.
Copying only on the way out leaves the original input as another way to change the data.
*/
