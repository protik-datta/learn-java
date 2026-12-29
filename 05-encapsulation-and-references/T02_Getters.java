/*
Topic  046 | Getters
What   A getter is a method that returns information about an object for other code to read.
Why    The class can let callers read a value while keeping control over what it reveals.
Run    In this folder, use JDK 25.
       javac T02_Getters.java
       java T02_Getters
*/

public class T02_Getters {
    public static void main(String[] args) {
        readPrice();
        checkLab();
        identifyCard();
    }

    // Example 1 - Use the returned value in a calculation
    static void readPrice() {
        // A getter normally takes no arguments. Use get plus the property name.
        T02Pen pen = new T02Pen();
        int cost = 3 * pen.getPrice(); // The getter returns a number.
        System.out.println("Three pens cost " + cost);
    }
    // Output (JDK 25)
    // Three pens cost 45

    // Example 2 - Use a boolean getter in a condition
    static void checkLab() {
        T02Lab lab = new T02Lab();
        if (lab.isOpen()) {
            System.out.println("Lab available");
        }
    }
    // Output (JDK 25)
    // Lab available

    // Example 3 - Return only the requested part of an ID
    static void identifyCard() {
        T02Card card = new T02Card();
        System.out.println("Card ending in " + card.getLastTwoDigits());
    }
    // Output (JDK 25)
    // Card ending in 72
}

class T02Pen {
    private int price = 15;

    public int getPrice() {
        return price;
    }
}

class T02Lab {
    private boolean open = true;

    public boolean isOpen() {
        return open;
    }
}

class T02Card {
    private String id = "310572";

    public String getLastTwoDigits() {
        // Start two positions from the end of this six-digit ID.
        return id.substring(id.length() - 2);
    }
}

/*
Common mistakes
Call a getter with parentheses. Printing a field inside a void method does not return a
value to the caller.
Avoid getters for data the caller should never see.
*/
