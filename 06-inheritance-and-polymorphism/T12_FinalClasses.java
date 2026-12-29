/*
Topic  068 | Final classes
What   Declaring a class final prevents every other class from extending it.
Why    Use final when subclasses should not be able to redefine how a type behaves.
Run    In this folder, use JDK 25.
       javac T12_FinalClasses.java
       java T12_FinalClasses
*/

public class T12_FinalClasses {
    public static void main(String[] args) {
        createFinalObject();
        changeFinalClassState();
        calculateBill();
    }

    // Example 1 - Construct a final type normally
    static void createFinalObject() {
        T12Code code = new T12Code();
        System.out.println(code.value());
    }
    // Output (JDK 25)
    // CSE110

    // Example 2 - Inherit behavior and change state
    static void changeFinalClassState() {
        T12StepCounter steps = new T12StepCounter();
        steps.add();
        steps.add();
        System.out.println("Steps = " + steps.count);
    }
    // Output (JDK 25)
    // Steps = 2

    // Example 3 - Use a final calculator as a field
    static void calculateBill() {
        T12Checkout checkout = new T12Checkout();
        System.out.println("Bill = " + checkout.total(400));
    }
    // Output (JDK 25)
    // Bill = 420
}

final class T12Code {
    String value() { return "CSE110"; }
}

// class T12NewCode extends T12Code { } // Compile error. T12Code is final.

class T12Counter {
    int count;
    void add() { count++; }
}

final class T12StepCounter extends T12Counter {
    // The chain ends here. Inherited methods can still change the object.
}

final class T12Tax {
    int amount(int price) { return price * 5 / 100; }
}

class T12Checkout {
    private T12Tax tax = new T12Tax(); // A checkout has a calculator.

    int total(int price) { return price + tax.amount(price); }
}

/*
Common mistakes
A final class is not automatically immutable. Check whether its methods can change its
state.
Making one variable final restricts reassignment of that variable. It does not prevent
subclasses.
*/
