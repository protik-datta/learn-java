/*
Topic  075 | Interface references
What   A variable of interface type can refer to an object whose class implements that interface.
Why    Call the same method on different kinds of objects without depending on their individual classes.
Run    In this folder, use JDK 25.
       javac T06_InterfaceReferences.java
       java T06_InterfaceReferences
*/

public class T06_InterfaceReferences {
    public static void main(String[] args) {
        declareAndAssign();
        changeDisplay();
        sendClassReminder();
    }

    // Example 1 - Separate the declaration from the assignment
    static void declareAndAssign() {
        T06Playable item;
        item = new T06Song(); // The song implements T06Playable.
        item.play();
        // item.rewind(); // T06Playable does not declare rewind().
    }
    // Output (JDK 25)
    // Playing song

    // Example 2 - Call the same method after reassignment
    static void changeDisplay() {
        T06Display display = new T06Screen();
        display.show(18);
        display = new T06Board(); // A different object now receives the call.
        display.show(18);
    }
    // Output (JDK 25)
    // Screen 18
    // Board 18

    // Example 3 - Accept any notification channel
    static void sendClassReminder() {
        T06Reminder.sendTo(new T06Email());
        T06Reminder.sendTo(new T06Text());
    }
    // Output (JDK 25)
    // Email - Lab at 9
    // Text - Lab at 9
}

interface T06Playable {
    void play();
}

class T06Song implements T06Playable {
    @Override
    public void play() { System.out.println("Playing song"); }

    public void rewind() { System.out.println("Back to start"); }
}

interface T06Display {
    void show(int number);
}

class T06Screen implements T06Display {
    @Override
    public void show(int number) { System.out.println("Screen " + number); }
}

class T06Board implements T06Display {
    @Override
    public void show(int number) { System.out.println("Board " + number); }
}

interface T06Channel {
    void send(String message);
}

class T06Email implements T06Channel {
    @Override
    public void send(String message) { System.out.println("Email - " + message); }
}

class T06Text implements T06Channel {
    @Override
    public void send(String message) { System.out.println("Text - " + message); }
}

class T06Reminder {
    static void sendTo(T06Channel channel) {
        channel.send("Lab at 9"); // The message stays the same for any channel.
    }
}

/*
Common mistakes
An interface cannot be created with new. Create an implementing object.
A method declared only in the implementing class is unavailable through the interface
type.
*/
