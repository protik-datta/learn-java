/*
Topic  067 | Protected visibility
What   Protected fields and methods are accessible within their package and to subclasses under additional rules outside it.
Why    A parent can share an operation with subclasses while keeping it out of the general public API.
Run    In this folder, use JDK 25.
       javac T11_ProtectedVisibility.java
       java T11_ProtectedVisibility
*/

public class T11_ProtectedVisibility {
    public static void main(String[] args) {
        readProtectedField();
        usePackageAccess();
        applyLoyaltyBonus();
    }

    // Example 1 - Use an inherited field inside a subclass
    static void readProtectedField() {
        T11Player player = new T11Player();
        System.out.println("Score = " + player.score());
    }
    // Output (JDK 25)
    // Score = 10

    // Example 2 - Reach a protected member without inheritance
    static void usePackageAccess() {
        T11Board board = new T11Board();
        // These classes share the unnamed package. This caller is not a subclass.
        board.post("Room 5");
        System.out.println(board.notice);
    }
    // Output (JDK 25)
    // Room 5

    // Example 3 - Reuse a protected method that checks a change
    static void applyLoyaltyBonus() {
        T11GoldCard card = new T11GoldCard();
        card.reward(8);
        card.reward(-4); // The parent rejects negative points.
        System.out.println("Points = " + card.total());
    }
    // Output (JDK 25)
    // Points = 16
}

class T11Member {
    protected int points = 10;
}

class T11Player extends T11Member {
    int score() { return this.points; } // Accessible in the subclass.
}

// A package groups classes. With no package declaration, these share the unnamed package.
class T11Board {
    protected String notice;
    protected void post(String text) { notice = text; }
}

class T11Card {
    private int points;

    protected void credit(int amount) {
        if (amount > 0) {
            points += amount;
        }
    }

    public int total() { return points; }
}

class T11GoldCard extends T11Card {
    public void reward(int amount) {
        // If the parent were public in another package, super would still work.
        // There, another receiver must have type T11GoldCard or a subtype.
        super.credit(2 * amount);
    }
}

/*
Common mistakes
Protected also grants access to unrelated classes in the same package.
In a subclass in another package, an arbitrary Parent reference cannot be used to read
points.
*/
