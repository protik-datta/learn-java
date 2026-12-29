/*
Topic  026 | Method overloading
What   Overloading gives several methods the same name and different parameter lists.
Why    Use one clear name for related operations that accept different inputs.
Run    In this folder, use JDK 25.
       javac T05_MethodOverloading.java
       java T05_MethodOverloading

For these methods, the signature contains the name and the parameter types in order.
Change the number of parameters, their types, or the order of different types to make a
new signature.
Changing a parameter name or the return type alone leaves the signature unchanged. For
example, int add(int, int) and double add(int, int) cannot both be declared.
Java chooses a matching method from the argument count and types at compile time. In the
numeric example, 2 matches int exactly and 2.0 matches double exactly. An int can widen
to double if needed.
*/
public class T05_MethodOverloading {
    public static void main(String[] args) {
        // Example 1 - Add two or three numbers
        System.out.println("Example 1 - Add two or three numbers");
        System.out.println("Two = " + add(4, 5));
        System.out.println("Three = " + add(4, 5, 6));
        // Output (JDK 25)
        // Example 1 - Add two or three numbers
        // Two = 9
        // Three = 15

        // Example 2 - Price whole and fractional quantities
        System.out.println("Example 2 - Price whole and fractional quantities");
        System.out.println("Four pens = " + cost(4, 3));
        System.out.println("Rice = " + cost(1.5, 60));
        System.out.println("Fruit = " + cost(4, 3.5));
        // Output (JDK 25)
        // Example 2 - Price whole and fractional quantities
        // Four pens = 12
        // Rice = 90.0
        // Fruit = 14.0

        // Example 3 - Print a desk label in two orders
        System.out.println("Example 3 - Print a desk label in two orders");
        printDesk("Mina", 12);
        printDesk(12, "Mina");
        // Output (JDK 25)
        // Example 3 - Print a desk label in two orders
        // Mina sits at desk 12
        // Desk 12 belongs to Mina

        // Example 4 - Use a default or custom delivery fee
        System.out.println("Example 4 - Use a default or custom delivery fee");
        System.out.println("Standard = " + invoice(300));
        System.out.println("Express = " + invoice(300, 80));
        // Output (JDK 25)
        // Example 4 - Use a default or custom delivery fee
        // Standard = 340
        // Express = 380
    }

    // Example 1
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return add(a, b) + c; // Calls the two-input version.
    }

    // Example 2
    static int cost(int units, int rate) {
        return units * rate;
    }

    static double cost(double weight, double rate) {
        return weight * rate;
    }

    // Example 3
    static void printDesk(String name, int desk) {
        System.out.println(name + " sits at desk " + desk);
    }

    static void printDesk(int desk, String name) {
        System.out.println("Desk " + desk + " belongs to " + name);
    }

    // Example 4
    static int invoice(int price) {
        return invoice(price, 40); // Supply the standard fee once.
    }

    static int invoice(int price, int fee) {
        return price + fee;
    }
}

/*
Common mistakes
Give each overload a distinct parameter list. Swapping two int names changes nothing.
Changing the variable that stores the result cannot select a different overload.
*/
