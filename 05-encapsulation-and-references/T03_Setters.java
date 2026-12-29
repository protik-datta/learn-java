/*
Topic  047 | Setters
What   A setter accepts a proposed value and updates a private field when the value is allowed.
Why    Every caller follows the same rules for changing an object.
Run    In this folder, use JDK 25.
       javac T03_Setters.java
       java T03_Setters
*/

public class T03_Setters {
    public static void main(String[] args) {
        changeLabel();
        testVolumeLimits();
        limitRegistration();
    }

    // Example 1 - Store a parameter in a private field
    static void changeLabel() {
        // A setter takes a proposed value and controls the field update.
        T03Label label = new T03Label();
        label.setText("Reserved");
        System.out.println(label.getText());
    }
    // Output (JDK 25)
    // Reserved

    // Example 2 - Accept both endpoints and reject out-of-range values
    static void testVolumeLimits() {
        T03Radio radio = new T03Radio();
        int[] requests = {0, -1, 10, 11};
        for (int value : requests) {
            radio.setVolume(value);
            System.out.println(value + " gives " + radio.getVolume());
        }
    }
    // Output (JDK 25)
    // 0 gives 0
    // -1 gives 0
    // 10 gives 10
    // 11 gives 10

    // Example 3 - Check a request against the room capacity
    static void limitRegistration() {
        T03Room lab = new T03Room(25);
        lab.setEnrollment(22);
        lab.setEnrollment(26); // Too many for this room.
        System.out.println("Enrolled = " + lab.getEnrollment());
    }
    // Output (JDK 25)
    // Enrolled = 22
}

class T03Label {
    private String text = "Free";

    public void setText(String value) {
        text = value; // The field keeps the value after the method returns.
    }

    public String getText() {
        return text;
    }
}

class T03Radio {
    private int volume = 4;

    public void setVolume(int value) {
        if (value >= 0 && value <= 10) {
            volume = value; // Invalid requests leave the old volume in place.
        }
    }

    public int getVolume() {
        return volume;
    }
}

class T03Room {
    private int capacity;
    private int enrollment;

    T03Room(int seats) {
        capacity = seats;
    }

    public void setEnrollment(int count) {
        if (count >= 0 && count <= capacity) {
            enrollment = count;
        }
    }

    public int getEnrollment() {
        return enrollment;
    }
}

/*
Common mistakes
Assigning the field to the parameter leaves the field unchanged.
For a closed range use both limits with &&. Test the endpoints and one value outside
each end.
*/
