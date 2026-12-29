/*
 * 111 | ArrayList operations
 * What: An ArrayList stores elements in order and lets us work with each one by index.
 * Why: We can edit a growing list, search for a value and visit all entries in order.
 * Run from this folder with JDK 25: javac T13_ArrayListOperations.java && java T13_ArrayListOperations
 */
// Imports let us use these java.util types by their short names.
import java.util.ArrayList;

class T13Student {
    int id;
    String name;

    T13Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class T13_ArrayListOperations {
    public static void main(String[] args) {
        editStops();
        findRoom();
        removeTicket();
        findStudent();
    }

    // Example 1 - Append, insert, read and replace
    private static void editStops() {
        ArrayList<String> stops = new ArrayList<>();
        stops.add("Park");
        stops.add("School");
        stops.add(1, "Bank"); // School shifts to index 2.
        String old = stops.set(2, "Market"); // The size stays the same.
        System.out.println("Replaced " + old + " with " + stops.get(2));
        System.out.println(stops + " has " + stops.size() + " stops");
    }
    // Output (JDK 25)
    // Replaced School with Market
    // [Park, Bank, Market] has 3 stops

    // Example 2 - Look up a room safely
    private static void findRoom() {
        ArrayList<String> rooms = new ArrayList<>();
        rooms.add("Lab");
        rooms.add("Hall");
        rooms.add("Lab");
        System.out.println("Has Hall = " + rooms.contains("Hall"));
        System.out.println("First Lab = " + rooms.indexOf("Lab"));
        int position = rooms.indexOf("Studio");
        if (position == -1) { // No valid index was found.
            System.out.println("Studio missing");
        }
    }
    // Output (JDK 25)
    // Has Hall = true
    // First Lab = 0
    // Studio missing

    // Example 3 - Remove by index and by value
    private static void removeTicket() {
        ArrayList<Integer> tickets = new ArrayList<>();
        tickets.add(1);
        tickets.add(40);
        tickets.add(52);
        int removed = tickets.remove(1); // Index 1 holds 40.
        boolean found = tickets.remove(Integer.valueOf(1)); // Remove the value 1.
        System.out.println("Removed at index 1 = " + removed);
        System.out.println("Removed ticket 1 = " + found);
        System.out.println("Remaining = " + tickets);
    }
    // Output (JDK 25)
    // Removed at index 1 = 40
    // Removed ticket 1 = true
    // Remaining = [52]

    // Example 4 - Visit student objects and match an ID
    private static void findStudent() {
        ArrayList<T13Student> students = new ArrayList<>();
        students.add(new T13Student(21, "Mina"));
        students.add(new T13Student(32, "Arif"));
        int wanted = 32;
        String result = "No match";
        for (T13Student student : students) { // Each step reads one student.
            if (student.id == wanted) {
                result = student.name;
                break;
            }
        }
        System.out.println("Student " + wanted + " = " + result);
    }
    // Output (JDK 25)
    // Student 32 = Arif

    /* Common mistakes
     * The last index is size() - 1. Never pass a missing index of -1 to get. With Integer
     * elements, remove(1) removes index 1. Use Integer.valueOf(1) to remove the value 1.
     */
}
