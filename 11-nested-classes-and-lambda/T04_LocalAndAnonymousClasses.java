/*
 * Topic 123A - Local and anonymous classes
 * What - A local class has a name inside a block. An anonymous class has no declared name.
 * Why - Both keep a short implementation close to the code that uses it.
 * Run from this folder with JDK 25.
 * javac T04_LocalAndAnonymousClasses.java
 * java T04_LocalAndAnonymousClasses
 */

public class T04_LocalAndAnonymousClasses {
    public static void main(String[] args) {
        printSlips();
        announceRoom();
        shortenNotice();
    }

    // Example 1 - Reuse a class inside one method
    private static void printSlips() {
        String desk = "East"; // Effectively final because it is never reassigned.
        class Slip {
            int number;

            Slip(int number) {
                this.number = number;
            }

            void print() {
                System.out.println(desk + " " + number);
            }
        }
        new Slip(1).print();
        new Slip(2).print();
    }
    // Output (JDK 25)
    // East 1
    // East 2

    // Example 2 - Give one task an anonymous class
    private static void announceRoom() {
        String room = "Lab 3";
        Runnable notice = new Runnable() {
            @Override
            public void run() {
                System.out.println("Meet in " + room); // Capture the local variable.
            }
        };
        // room = "Lab 4"; // Error - room must stay effectively final.
        notice.run();
    }
    // Output (JDK 25)
    // Meet in Lab 3

    // Example 3 - Write the same task as a lambda
    private static void shortenNotice() {
        String room = "Lab 3";
        // The lambda supplies the body of Runnable's only abstract method, run().
        Runnable notice = () -> System.out.println("Meet in " + room);
        notice.run();
    }
    // Output (JDK 25)
    // Meet in Lab 3
}

/*
Common mistakes
Creating a Runnable does not call run(). Call it when the action should happen.
Reassigning a captured local anywhere after its initialization breaks the effectively final rule.
*/
