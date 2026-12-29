/*
 * Topic 125 - Functional interfaces
 * What - A functional interface has one abstract method.
 * Why - An interface type lets a method accept an operation chosen by its caller.
 * Run from this folder with JDK 25.
 * javac T06_FunctionalInterfaces.java
 * java T06_FunctionalInterfaces
 */

public class T06_FunctionalInterfaces {
    public static void main(String[] args) {
        applyBonus();
        switchRules();
        priceOrder();
    }

    // Example 1 - Represent one operation
    private static void applyBonus() {
        T06_Adjustment rule = new T06_Bonus();
        System.out.println(rule.apply(50)); // Call the operation through its interface.
    }
    // Output (JDK 25)
    // 55

    // Example 2 - Change the operation
    private static void switchRules() {
        T06_Adjustment rule = new T06_Bonus();
        System.out.println("Bonus " + rule.apply(40));
        rule = new T06_HalfPrice(); // Same input and result types, different calculation.
        System.out.println("Half price " + rule.apply(40));
    }
    // Output (JDK 25)
    // Bonus 45
    // Half price 20

    // Example 3 - Pass the pricing rule to checkout
    private static void priceOrder() {
        T06_Adjustment sale = new T06_HalfPrice();
        int total = T06_Checkout.bill(80, 3, sale);
        System.out.println("Total " + total);
    }
    // Output (JDK 25)
    // Total 120
}

@FunctionalInterface
interface T06_Adjustment {
    int apply(int amount); // The single abstract method.
    // void reset(); // Error with @FunctionalInterface - a second abstract method.
}

class T06_Bonus implements T06_Adjustment {
    @Override
    public int apply(int amount) {
        return amount + 5;
    }
}

class T06_HalfPrice implements T06_Adjustment {
    @Override
    public int apply(int amount) {
        return amount / 2; // Whole units only.
    }
}

class T06_Checkout {
    static int bill(int price, int quantity, T06_Adjustment rule) {
        return rule.apply(price) * quantity; // Adjust each unit before multiplying.
    }
}

/*
Common mistakes
The annotation checks the interface. It cannot supply a missing implementation.
An implementing method must be public. Reducing its visibility causes a compile error.
*/
