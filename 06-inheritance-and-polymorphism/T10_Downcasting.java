/*
Topic  066 | Downcasting
What   Downcasting uses an explicit cast to treat a superclass reference as a more specific type.
Why    A checked cast lets you use a subclass-only member when the object really supports it.
Run    In this folder, use JDK 25.
       javac T10_Downcasting.java
       java T10_Downcasting
*/

public class T10_Downcasting {
    public static void main(String[] args) {
        recoverKnownType();
        rejectWrongType();
        printDownloads();
    }

    // Example 1 - Write the required narrowing conversion
    static void recoverKnownType() {
        T10Pet pet = new T10Cat();
        // T10Cat cat = pet; // Compile error. A T10Pet might be another kind of pet.
        T10Cat cat = (T10Cat) pet; // We know which object was created here.
        cat.purr();
        System.out.println("Same object = " + (cat == pet));
    }
    // Output (JDK 25)
    // Purr
    // Same object = true

    // Example 2 - Identify a cast that would fail at runtime
    static void rejectWrongType() {
        T10Vehicle vehicle = new T10Bus();
        // T10Car car = (T10Car) vehicle; // Compiles but would throw ClassCastException.
        if (!(vehicle instanceof T10Car)) {
            System.out.println("Cannot cast bus to car");
        }
    }
    // Output (JDK 25)
    // Cannot cast bus to car

    // Example 3 - Guard a subclass-only operation in a mixed array
    static void printDownloads() {
        T10Book[] books = {new T10Book(), new T10Ebook(), null};
        for (T10Book book : books) {
            if (book instanceof T10Ebook) { // Also skips null.
                T10Ebook ebook = (T10Ebook) book;
                System.out.println(ebook.download());
            }
        }
    }
    // Output (JDK 25)
    // Download ready
}

class T10Pet {
}

class T10Cat extends T10Pet {
    void purr() { System.out.println("Purr"); }
}

class T10Vehicle {
}

class T10Car extends T10Vehicle {
}

class T10Bus extends T10Vehicle {
}

class T10Book {
}

class T10Ebook extends T10Book {
    String download() { return "Download ready"; }
}

/*
Common mistakes
A cast cannot turn a dog into a cat. Test and cast the same reference.
The plain test x instanceof T checks the type. It leaves the declared type of x unchanged.
*/
