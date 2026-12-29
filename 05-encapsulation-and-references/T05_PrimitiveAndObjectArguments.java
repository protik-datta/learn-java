/*
Topic  049 | Primitive and object arguments
What   Java uses pass-by-value. Each parameter receives a copy of the argument's value.
Why    The same rule explains why changing a local number is private to a call and why a field change can be visible outside it.
Run    In this folder, use JDK 25.
       javac T05_PrimitiveAndObjectArguments.java
       java T05_PrimitiveAndObjectArguments
*/

public class T05_PrimitiveAndObjectArguments {
    public static void main(String[] args) {
        copyPrimitiveArgument();
        copyReferenceArgument();
        passCountAndCart();
    }

    // Example 1 - Trace a primitive parameter
    static void copyPrimitiveArgument() {
        int score = 40;
        // Java uses pass-by-value for both numbers and object references.
        T05Bonus.preview(score);
        System.out.println("Caller score = " + score);
    }
    // Output (JDK 25)
    // Inside = 45
    // Caller score = 40

    // Example 2 - Read the same object through a parameter
    static void copyReferenceArgument() {
        T05Tag tag = new T05Tag();
        tag.code = 81;
        T05Desk.readTag(tag); // The parameter gets a copy of the reference.
        tag.code = 92;
        T05Desk.readTag(tag);
    }
    // Output (JDK 25)
    // Scanned = 81
    // Scanned = 92

    // Example 3 - Pass a number and a reference in the same call
    static void passCountAndCart() {
        T05Cart cart = new T05Cart();
        T05Cart.addItem(cart.count, cart);
        System.out.println("Caller count = " + cart.count);
    }
    // Output (JDK 25)
    // Copied count = 2
    // Caller count = 3
}

class T05Bonus {
    static void preview(int points) {
        points += 5; // Pass-by-value gives points its own copy.
        System.out.println("Inside = " + points);
    }
}

class T05Tag {
    int code;
}

class T05Desk {
    static void readTag(T05Tag received) {
        System.out.println("Scanned = " + received.code);
    }
}

class T05Cart {
    int count = 2;

    static void addItem(int before, T05Cart target) {
        target.count++; // The copied reference reaches the original cart.
        System.out.println("Copied count = " + before); // A separate int
    }
}

/*
Common mistakes
Changing a parameter alone cannot replace the caller's variable.
Seeing a field change does not mean Java used pass-by-reference. The method used a
copied reference to reach the object.
*/
