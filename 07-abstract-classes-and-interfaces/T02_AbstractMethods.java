/*
Topic  071 | Abstract methods
What   An abstract method declares an operation without giving it a body.
Why    Require every concrete subclass to supply or inherit working code for the operation.
Run    In this folder, use JDK 25.
       javac T02_AbstractMethods.java
       java T02_AbstractMethods
*/

public class T02_AbstractMethods {
    public static void main(String[] args) {
        supplyABody();
        passOnARequirement();
        calculatePrintingBill();
    }

    // Example 1 - Replace a declaration with a working method
    static void supplyABody() {
        T02Bell bell = new T02Bell();
        System.out.println(bell.sound());
    }
    // Output (JDK 25)
    // Ring

    // Example 2 - Finish work left by an abstract subclass
    static void passOnARequirement() {
        T02Bike bike = new T02Bike();
        System.out.println(bike.power() + ", wheels = " + bike.wheels());
    }
    // Output (JDK 25)
    // Pedals, wheels = 2

    // Example 3 - Call an abstract method from shared code
    static void calculatePrintingBill() {
        T02ColorPrinter printer = new T02ColorPrinter();
        System.out.println("Bill = " + printer.bill(6));
    }
    // Output (JDK 25)
    // Bill = 30
}

abstract class T02Signal {
    abstract String sound(); // Only the signature and return type are given here.
    // abstract void stop() {} // An abstract method cannot have a body.
}

class T02Bell extends T02Signal {
    @Override
    String sound() { return "Ring"; }
}

abstract class T02Vehicle {
    abstract String power();
    abstract int wheels();
}

abstract class T02Cycle extends T02Vehicle {
    @Override
    String power() { return "Pedals"; }
    // This class stays abstract because wheels() is still missing.
}

class T02Bike extends T02Cycle {
    @Override
    int wheels() { return 2; } // power() already has a body in T02Cycle.
}

abstract class T02Printer {
    abstract int ratePerPage();

    int bill(int pages) {
        return pages * ratePerPage(); // Use the rate supplied by the actual printer.
    }
}

class T02ColorPrinter extends T02Printer {
    @Override
    int ratePerPage() { return 5; }
}

/*
Common mistakes
Empty braces give a method a body. They cannot replace the semicolon on an abstract
method.
A different parameter list creates another method and leaves the original requirement
open.
*/
