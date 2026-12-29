/*
 * Topic 124 - Shadowing
 * What - A nearer declaration can hide another variable with the same name.
 * Why - Choosing the correct name lets you read or update the intended field.
 * Run from this folder with JDK 25.
 * javac T05_Shadowing.java
 * java T05_Shadowing
 */

public class T05_Shadowing {
    public static void main(String[] args) {
        comparePrices();
        changePrice();
        showOffer();
    }

    // Example 1 - Read a local and a field
    private static void comparePrices() {
        T05_Shop shop = new T05_Shop();
        shop.compare();
    }
    // Output (JDK 25)
    // Local 90
    // Shop 100

    // Example 2 - Assign a parameter to a field
    private static void changePrice() {
        T05_Shop shop = new T05_Shop();
        shop.setPrice(120);
        System.out.println("New price " + shop.price);
    }
    // Output (JDK 25)
    // New price 120

    // Example 3 - Trace three prices in a shop
    private static void showOffer() {
        T05_Shop shop = new T05_Shop();
        T05_Shop.Offer offer = shop.new Offer();
        offer.print(65);
    }
    // Output (JDK 25)
    // Customer 65
    // Offer 80
    // Shop 100
}

class T05_Shop {
    int price = 100;

    void compare() {
        int price = 90; // The local hides the field for a bare use of price.
        System.out.println("Local " + price);
        System.out.println("Shop " + this.price);
    }

    void setPrice(int price) {
        this.price = price; // Field on the left, parameter on the right.
    }

    class Offer {
        int price = 80;

        void print(int price) {
            System.out.println("Customer " + price); // Parameter
            System.out.println("Offer " + this.price); // Inner field
            System.out.println("Shop " + T05_Shop.this.price); // Enclosing field
        }
    }
}

/*
Common mistakes
The assignment price = price leaves the field unchanged when price is a parameter.
Outer.this needs an enclosing instance. A static nested class has no such implicit link.
*/
