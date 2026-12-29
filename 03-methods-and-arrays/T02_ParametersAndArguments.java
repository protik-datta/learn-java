/*
Topic  023 | Parameters and arguments
What   A parameter is an input variable in a declaration. An argument supplies its value in a call.
Why    Use one method for many sets of data, such as different quantities and prices.
Run    In this folder, use JDK 25.
       javac T02_ParametersAndArguments.java
       java T02_ParametersAndArguments

A formal parameter has a type and a name. In showDouble(int number), number is the
parameter. In showDouble(7), the actual argument is 7. You can also pass a variable or
an expression.
Supply one argument per parameter here. Java pairs them by position. Each value must fit
its parameter type. An int can widen to double. A double cannot be passed directly to an
int parameter.
Java copies each argument value into its parameter. Reassigning a primitive parameter
changes only the local copy. Swapping two arguments of the same type can compile and
still give a wrong answer.
*/
public class T02_ParametersAndArguments {
    public static void main(String[] args) {
        // Example 1 - Pass one number
        System.out.println("Example 1 - Pass one number");
        int value = 4;
        showDouble(value);
        showDouble(value + 3);
        // Output (JDK 25)
        // Example 1 - Pass one number
        // Double = 8
        // Double = 14

        // Example 2 - Calculate fares for two groups
        System.out.println("Example 2 - Calculate fares for two groups");
        printFare("Bus", 3, 12.5);
        printFare("Train", 2, 40); // Java widens 40 to 40.0.
        // Output (JDK 25)
        // Example 2 - Calculate fares for two groups
        // Bus fare = 37.5
        // Train fare = 80.0

        // Example 3 - Check the order of two amounts
        System.out.println("Example 3 - Check the order of two amounts");
        int deposit = 100;
        int cost = 35;
        showBalance(deposit, cost);
        showBalance(cost, deposit); // Legal, but reverses the meaning.
        // Output (JDK 25)
        // Example 3 - Check the order of two amounts
        // Balance = 65
        // Balance = -65

        // Example 4 - Try a bonus on a copy
        System.out.println("Example 4 - Try a bonus on a copy");
        int score = 72;
        System.out.println("Before = " + score);
        previewBonus(score, 5);
        System.out.println("After = " + score);
        // Output (JDK 25)
        // Example 4 - Try a bonus on a copy
        // Before = 72
        // Preview = 77
        // After = 72
    }

    // Example 1
    static void showDouble(int number) {
        System.out.println("Double = " + number * 2);
    }

    // Example 2
    static void printFare(String route, int riders, double rate) {
        double total = riders * rate;
        System.out.println(route + " fare = " + total);
    }

    // Example 3
    static void showBalance(int paid, int price) {
        int left = paid - price;
        System.out.println("Balance = " + left);
    }

    // Example 4
    static void previewBonus(int points, int bonus) {
        points += bonus; // Only this copy changes.
        System.out.println("Preview = " + points);
    }
}

/*
Common mistakes
Write types in the declaration and values in the call. Avoid showDouble(int 7).
Check argument order even when both inputs have the same type.
A change to a primitive parameter does not update the original variable.
*/
