/*
 * Topic 126 - Lambda expressions
 * What - A lambda supplies the behavior of a functional interface in a short expression.
 * Why - The operation can be written where you choose it and called later.
 * Run from this folder with JDK 25.
 * javac T07_LambdaExpressions.java
 * java T07_LambdaExpressions
 */

public class T07_LambdaExpressions {
    public static void main(String[] args) {
        ringBell();
        doublePoints();
        capScore();
        calculateFee();
    }

    // Example 1 - Use no parameters
    private static void ringBell() {
        Runnable bell = () -> System.out.println("Class starts");
        bell.run(); // The call executes the body.
    }
    // Output (JDK 25)
    // Class starts

    // Example 2 - Return an expression for one input
    private static void doublePoints() {
        T07_Rule twice = points -> points * 2; // The interface gives points type int.
        System.out.println(twice.apply(7));
    }
    // Output (JDK 25)
    // 14

    // Example 3 - Use two inputs and a block
    private static void capScore() {
        T07_Pair score = (marks, bonus) -> {
            int total = marks + bonus;
            if (total > 100) {
                return 100;
            }
            return total; // The other path also returns a value.
        };
        System.out.println(score.apply(96, 7));
        System.out.println(score.apply(70, 4));
    }
    // Output (JDK 25)
    // 100
    // 74

    // Example 4 - Capture the hourly rate
    private static void calculateFee() {
        int rate = 2;
        T07_Rule fee = hours -> hours * rate; // Only hours is a parameter.
        // rate = 3; // Error - the lambda captures rate.
        System.out.println(fee.apply(3));
        System.out.println(fee.apply(5));
    }
    // Output (JDK 25)
    // 6
    // 10
}

@FunctionalInterface
interface T07_Rule {
    int apply(int value);
}

@FunctionalInterface
interface T07_Pair {
    int apply(int first, int second);
}

/*
Common mistakes
A lambda needs a target functional interface. Its parameter count must match the method.
A value-returning block needs an explicit return. A bare expression body omits the return keyword.
*/
