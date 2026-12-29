/*
Topic  024 | Void and value-returning methods
What   A void method performs an action. A value-returning method sends a result to its caller.
Why    Return a result when another calculation or decision needs it.
Run    In this folder, use JDK 25.
       javac T03_VoidAndReturnValues.java
       java T03_VoidAndReturnValues

Write void or the result type before the name. A void method can reach its closing brace
or use return; to finish early. It cannot return a value.
In a value-returning method, every path that finishes normally must supply a compatible
result using return expression;. The method stops at that return.
You can store a result, print it directly, use it in arithmetic, pass it to another
method or test a boolean result in an if. Printing a value alone does not send it to the
caller.
*/
public class T03_VoidAndReturnValues {
    public static void main(String[] args) {
        // Example 1 - Store a square and print another
        System.out.println("Example 1 - Store a square and print another");
        int area = square(4);
        System.out.println("Stored area = " + area);
        printSquare(5);
        // Output (JDK 25)
        // Example 1 - Store a square and print another
        // Stored area = 16
        // 25

        // Example 2 - Use a returned subtotal
        System.out.println("Example 2 - Use a returned subtotal");
        int books = subtotal(3, 80);
        int delivery = 30;
        System.out.println("Books = " + books);
        System.out.println("Due = " + (books + delivery));
        // Output (JDK 25)
        // Example 2 - Use a returned subtotal
        // Books = 240
        // Due = 270

        // Example 3 - Act on a yes or no result
        System.out.println("Example 3 - Act on a yes or no result");
        int score = 50;
        if (passed(score)) {
            System.out.println("Credit earned");
        }
        System.out.println("Passed at 49? " + passed(49));
        // Output (JDK 25)
        // Example 3 - Act on a yes or no result
        // Credit earned
        // Passed at 49? false

        // Example 4 - Leave a void method early
        System.out.println("Example 4 - Leave a void method early");
        printPickup(0);
        printPickup(2);
        // Output (JDK 25)
        // Example 4 - Leave a void method early
        // No items ready
        // Collect 2 items at desk 1.
    }

    // Example 1
    static int square(int n) {
        return n * n;
    }

    static void printSquare(int n) {
        System.out.println(square(n));
    }

    // Example 2
    static int subtotal(int copies, int price) {
        return copies * price;
    }

    // Example 3
    static boolean passed(int score) {
        return score >= 50;
    }

    // Example 4
    static void printPickup(int items) {
        if (items <= 0) {
            System.out.println("No items ready");
            return; // Skip the collection instructions for this call.
        }
        System.out.println("Collect " + items + " items at desk 1.");
    }
}

/*
Common mistakes
A void call has no result to assign. Do not write int x = printSquare(3).
Check every branch for a missing return. Avoid statements just after an unconditional return.
*/
