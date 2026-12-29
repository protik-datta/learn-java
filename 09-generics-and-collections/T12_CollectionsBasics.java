/*
 * 110 | Collections basics
 * What: A collection groups objects. A list is an ordered collection with numbered positions.
 * Why: A list can grow or shrink as entries change, even when we do not know the final count.
 * Run from this folder with JDK 25: javac T12_CollectionsBasics.java && java T12_CollectionsBasics
 */
// Imports let us use these java.util types by their short names.
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class T12_CollectionsBasics {
    public static void main(String[] args) {
        compareSizes();
        countSubmissions();
        readWaitingList();
    }

    // Example 1 - Compare fixed length with a changing size
    private static void compareSizes() {
        String[] fixed = new String[2];
        ArrayList<String> guests = new ArrayList<>();
        System.out.println("Array length = " + fixed.length);
        System.out.println("Guests initially = " + guests.size());
        guests.add("Ali");
        guests.add("Rima");
        guests.add("Nitu"); // The list can grow beyond two entries.
        System.out.println("Guests now = " + guests.size());
    }
    // Output (JDK 25)
    // Array length = 2
    // Guests initially = 0
    // Guests now = 3

    // Example 2 - Use the Collection interface
    private static void countSubmissions() {
        Collection<Integer> marks = new ArrayList<>();
        marks.add(75); // Integer is the element type.
        marks.add(82);
        // marks.get(0); // Compile error. Collection does not promise positions.
        System.out.println("Submissions = " + marks.size());
    }
    // Output (JDK 25)
    // Submissions = 2

    // Example 3 - Use List for positions and duplicates
    private static void readWaitingList() {
        List<String> waiting = new ArrayList<>();
        waiting.add("Rafi");
        waiting.add("Maya");
        waiting.add("Rafi"); // Two people can share a name.
        System.out.println("First = " + waiting.get(0));
        waiting.remove(0); // Later entries shift left.
        System.out.println("Next = " + waiting.get(0));
        System.out.println("Waiting = " + waiting.size());
    }
    // Output (JDK 25)
    // First = Rafi
    // Next = Maya
    // Waiting = 2

    /* Common mistakes
     * Use array.length and list.size(). A Collection reference does not provide
     * get(index). Create an ArrayList object to use with a List variable.
     */
}
