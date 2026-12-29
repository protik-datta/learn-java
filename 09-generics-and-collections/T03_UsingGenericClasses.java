/*
 * 101 | Using generic classes
 * What: A type argument selects a concrete type for a place in a generic class.
 * Why: One pair class can store two names or a name and a number.
 * Run from this folder with JDK 25: javac T03_UsingGenericClasses.java && java T03_UsingGenericClasses
 */
// Use this pair as given. A stands for the first type and B for the second.
class T03Pair<A, B> { A first; B second; }

public class T03_UsingGenericClasses {
    public static void main(String[] args) {
        pairTwoNames();
        readSeat();
        recordTemperature();
    }

    // Example 1 - Use the same type twice
    private static void pairTwoNames() {
        T03Pair<String, String> team = new T03Pair<String, String>();
        team.first = "Asha";
        team.second = "Nila";
        System.out.println(team.first + " and " + team.second);
    }
    // Output (JDK 25)
    // Asha and Nila

    // Example 2 - Let the compiler infer the two types
    private static void readSeat() {
        T03Pair<String, Integer> seat = new T03Pair<>(); // <> uses the left side.
        seat.first = "Row C";
        seat.second = 9; // The second type argument is Integer.
        int number = seat.second;
        System.out.println(seat.first + ", seat " + number);
    }
    // Output (JDK 25)
    // Row C, seat 9

    // Example 3 - Change the order and types for a reading
    private static void recordTemperature() {
        T03Pair<Double, String> reading = new T03Pair<>();
        reading.first = 37.5;
        reading.second = "C";
        // reading.first = "C"; // Compile error. The first value must be a Double.
        System.out.println(reading.first + " " + reading.second);
    }
    // Output (JDK 25)
    // 37.5 C

    /* Common mistakes
     * Give the right number of type arguments in the right order. Put the diamond <> on
     * the constructor call. A variable declaration alone creates no object.
     */
}
