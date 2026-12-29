/*
Topic  076 | Natural ordering with Comparable
What   A class's natural order is the default order it defines for its objects through Comparable.
Why    Choose a meaningful field so every caller can use the same ordering rule.
Run    In this folder, use JDK 25.
       javac T07_NaturalOrdering.java
       java T07_NaturalOrdering
*/

public class T07_NaturalOrdering {
    public static void main(String[] args) {
        useStringOrder();
        compareSeatNumbers();
        chooseEarlierFlight();
    }

    // In a.compareTo(b), a negative result means a comes before b.
    // Example 1 - Start with the natural order of strings
    static void useStringOrder() {
        String first = "Asha";
        String second = "Mina";
        // String already provides compareTo. These names start with A and M.
        System.out.println("Asha comes first = " + (first.compareTo(second) < 0));
    }
    // Output (JDK 25)
    // Asha comes first = true

    // Example 2 - Compare numbers as numbers
    static void compareSeatNumbers() {
        T07Seat two = new T07Seat(2);
        T07Seat ten = new T07Seat(10);
        System.out.println("Seat 2 before 10 = " + (two.compareTo(ten) < 0));
    }
    // Output (JDK 25)
    // Seat 2 before 10 = true

    // Example 3 - Select departure time instead of flight code
    static void chooseEarlierFlight() {
        T07Flight morning = new T07Flight("Z9", 480);
        T07Flight noon = new T07Flight("A2", 720);
        if (morning.compareTo(noon) < 0) {
            System.out.println("Earlier flight = " + morning.code());
        }
    }
    // Output (JDK 25)
    // Earlier flight = Z9
}

// <T07Seat> tells Java that compareTo accepts a T07Seat.
class T07Seat implements Comparable<T07Seat> {
    private int number;

    T07Seat(int number) { this.number = number; }

    @Override
    public int compareTo(T07Seat other) {
        return Integer.compare(number, other.number); // Smaller numbers come first.
    }
}

class T07Flight implements Comparable<T07Flight> {
    private String code;
    private int minutes; // Minutes after midnight on the same day.

    T07Flight(String code, int minutes) {
        this.code = code;
        this.minutes = minutes;
    }

    String code() { return code; }

    @Override
    public int compareTo(T07Flight other) {
        return Integer.compare(minutes, other.minutes); // Ignore the code.
    }
}

/*
Common mistakes
Do not use a field just because it is easy to compare. A flight number does not tell you
which flight departs first.
Match the parameter type to the type argument and keep compareTo public.
*/
