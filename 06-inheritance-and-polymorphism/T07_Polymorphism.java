/*
Topic  063 | Polymorphism
What   One superclass reference can refer to objects of different subclasses.
Why    One method or loop can handle several related types while each type supplies its own behavior.
Run    In this folder, use JDK 25.
       javac T07_Polymorphism.java
       java T07_Polymorphism
*/

public class T07_Polymorphism {
    public static void main(String[] args) {
        changeInstrument();
        sendReminders();
        totalFares();
    }

    // Example 1 - Use one variable for two objects
    static void changeInstrument() {
        T07Instrument instrument = new T07Drum();
        System.out.println(instrument.play());
        instrument = new T07Bell(); // Same variable, different object.
        System.out.println(instrument.play());
    }
    // Output (JDK 25)
    // Boom
    // Ring

    // Example 2 - Pass different subclasses to one parameter
    static void sendReminders() {
        T07Reminder.notifyUser(new T07Email());
        T07Reminder.notifyUser(new T07Sms());
    }
    // Output (JDK 25)
    // Email sent
    // SMS sent

    // Example 3 - Process a mixed array with one loop
    static void totalFares() {
        T07Ride[] trips = {new T07Bus(), new T07Train(), new T07Bus()};
        int total = 0;
        for (T07Ride trip : trips) {
            total += trip.fare(); // Each ride supplies its own fare.
        }
        System.out.println("Total fare = " + total);
    }
    // Output (JDK 25)
    // Total fare = 90
}

class T07Instrument {
    String play() { return "Note"; }
}

class T07Drum extends T07Instrument {
    @Override
    String play() { return "Boom"; }
}

class T07Bell extends T07Instrument {
    @Override
    String play() { return "Ring"; }
}

class T07Channel {
    String send() { return "Message sent"; }
}

class T07Email extends T07Channel {
    @Override
    String send() { return "Email sent"; }
}

class T07Sms extends T07Channel {
    @Override
    String send() { return "SMS sent"; }
}

class T07Reminder {
    static void notifyUser(T07Channel channel) {
        System.out.println(channel.send()); // Accepts either subclass.
    }
}

class T07Ride {
    int fare() { return 0; }
}

class T07Bus extends T07Ride {
    @Override
    int fare() { return 20; }
}

class T07Train extends T07Ride {
    @Override
    int fare() { return 50; }
}

/*
Common mistakes
A child-only operation is unavailable through the parent type.
Avoid writing a separate loop for each subclass when all of them support the same
operation.
*/
