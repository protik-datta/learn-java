/*
 * 103 | Generic interfaces
 * What: A generic interface uses a type parameter in a contract that classes implement.
 * Why: Different classes can follow one rule for calling a method while checking different kinds of data.
 * Run from this folder with JDK 25: javac T05_GenericInterfaces.java && java T05_GenericInterfaces
 */
interface T05Rule<T> {
    boolean accepts(T value); // Each implementation chooses the input type.
}

class T05PassingMark implements T05Rule<Integer> {
    public boolean accepts(Integer mark) {
        return mark >= 50;
    }
}

class T05RoomCode implements T05Rule<String> {
    public boolean accepts(String code) {
        return code.startsWith("LAB");
    }
}

public class T05_GenericInterfaces {
    public static void main(String[] args) {
        testPassingMark();
        validateRoomCode();
        printExamResult();
    }

    // Example 1 - Call the implementation through the interface
    private static void testPassingMark() {
        T05Rule<Integer> pass = new T05PassingMark();
        System.out.println(pass.accepts(49));
        System.out.println(pass.accepts(50)); // This mark reaches the limit.
    }
    // Output (JDK 25)
    // false
    // true

    // Example 2 - Choose text for another implementation
    private static void validateRoomCode() {
        T05Rule<String> lab = new T05RoomCode();
        System.out.println(lab.accepts("LAB3"));
        // lab.accepts(3); // Compile error. The method expects a String.
    }
    // Output (JDK 25)
    // true

    private static void printResult(T05Rule<Integer> rule, int score) {
        // The caller supplies the rule that decides the result.
        if (rule.accepts(score)) {
            System.out.println(score + " passed");
        } else {
            System.out.println(score + " needs review");
        }
    }

    // Example 3 - Pass a rule to the results desk
    private static void printExamResult() {
        T05Rule<Integer> pass = new T05PassingMark();
        printResult(pass, 67);
        printResult(pass, 42);
    }
    // Output (JDK 25)
    // 67 passed
    // 42 needs review

    /* Common mistakes
     * Use implements for a class that follows an interface. Do not omit public on the
     * method. An int parameter does not implement the Integer signature.
     */
}
