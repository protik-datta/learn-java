/*
Topic  060 | Method overriding
What   A subclass overrides an inherited instance method by giving it a new implementation with the same signature.
Why    Keep one familiar call while adapting its behavior for a more specific object.
Run    In this folder, use JDK 25.
       javac T04_MethodOverriding.java
       java T04_MethodOverriding
*/

public class T04_MethodOverriding {
    public static void main(String[] args) {
        replaceSound();
        returnSpecificCopy();
        discountTickets();
    }

    // Example 1 - Keep the signature and replace the behavior
    static void replaceSound() {
        System.out.println(new T04Animal().sound());
        System.out.println(new T04Cat().sound());
    }
    // Output (JDK 25)
    // Quiet
    // Meow

    // Example 2 - Return a more specific reference type
    static void returnSpecificCopy() {
        T04Photo copy = new T04Photo().copy();
        System.out.println(copy.format()); // The return type is T04Photo.
    }
    // Output (JDK 25)
    // JPEG

    // Example 3 - Widen access and reuse the original price
    static void discountTickets() {
        T04StudentTicket ticket = new T04StudentTicket();
        System.out.println("Two tickets = " + ticket.price(2));
    }
    // Output (JDK 25)
    // Two tickets = 150
}

class T04Animal {
    public String sound() { return "Quiet"; }
}

class T04Cat extends T04Animal {
    @Override // The compiler checks the name and parameters.
    public String sound() { return "Meow"; }
}

class T04File {
    T04File copy() { return new T04File(); }
}

class T04Photo extends T04File {
    @Override
    T04Photo copy() { return new T04Photo(); } // A photo is a file.

    String format() { return "JPEG"; }
}

class T04Ticket {
    int price(int count) { return count * 100; }
}

class T04StudentTicket extends T04Ticket {
    @Override
    public int price(int count) { // Package access can widen to public.
        return super.price(count) * 3 / 4;
    }
    // @Override public int price(long count) { return 0; } // Wrong parameter type.
}

/*
Common mistakes
A different parameter type can create a separate method. Add @Override to catch the
mismatch.
Changing int to double or reducing public access breaks the override.
*/
