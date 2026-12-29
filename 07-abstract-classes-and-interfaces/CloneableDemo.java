/*
Topic  078 | Cloneable
What   Cloneable is a marker interface. It tells Object.clone() that a field-by-field copy is allowed.
Why    Make a separate object, then decide which mutable data must also be copied.
Run    In this folder, use JDK 25.
       javac CloneableDemo.java
       java CloneableDemo
*/

public class CloneableDemo {
    // throws CloneNotSupportedException passes a possible cloning failure to the caller.
    public static void main(String[] args) throws CloneNotSupportedException {
        copyPrimitiveField();
        observeSharedArray();
        protectOriginalMarks();
    }

    // Example 1 - Change a field on a separate object
    static void copyPrimitiveField() throws CloneNotSupportedException {
        T09Ticket original = new T09Ticket();
        T09Ticket copy = original.clone();
        copy.seat = 9;
        System.out.println("Different objects = " + (original != copy));
        System.out.println("Seats = " + original.seat + ", " + copy.seat);
    }
    // Output (JDK 25)
    // Different objects = true
    // Seats = 4, 9

    // Example 2 - See what a shallow copy shares
    static void observeSharedArray() throws CloneNotSupportedException {
        T09Scores original = new T09Scores();
        T09Scores copy = original.clone();
        copy.marks[0] = 95;
        System.out.println("Shared array = " + (original.marks == copy.marks));
        System.out.println("Original mark = " + original.marks[0]);
    }
    // Output (JDK 25)
    // Shared array = true
    // Original mark = 95

    // Example 3 - Copy the mutable data before editing a grade sheet
    static void protectOriginalMarks() throws CloneNotSupportedException {
        T09Sheet original = new T09Sheet();
        T09Sheet draft = original.clone();
        draft.marks[0] = 95;
        System.out.println("Original mark = " + original.marks[0]);
        System.out.println("Draft mark = " + draft.marks[0]);
    }
    // Output (JDK 25)
    // Original mark = 70
    // Draft mark = 95
}

// Cloneable has no methods. It permits Object.clone() to copy the fields.
class T09Ticket implements Cloneable {
    int seat = 4;

    @Override
    public T09Ticket clone() throws CloneNotSupportedException {
        return (T09Ticket) super.clone(); // Object.clone() returns Object.
    }
}

class T09Scores implements Cloneable {
    int[] marks = {70, 85};

    @Override
    public T09Scores clone() throws CloneNotSupportedException {
        return (T09Scores) super.clone(); // Copies the array reference.
    }
}

class T09Sheet implements Cloneable {
    int[] marks = {70, 85};

    @Override
    public T09Sheet clone() throws CloneNotSupportedException {
        T09Sheet copy = (T09Sheet) super.clone();
        copy.marks = marks.clone(); // Give the copy its own array of integers.
        return copy;
    }
}

/*
Common mistakes
Implementing Cloneable alone does not make clone() public. Calling Object.clone() on an
object without the marker can fail.
Assigning a reference copies no object. A shallow clone creates an object but shares
referenced data.
*/
