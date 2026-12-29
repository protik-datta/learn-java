/*
Topic  056 | Class associations
What   An association links objects. A HAS-A relationship uses a field or an array of references to represent that link.
Why    Counting the links and deciding who owns each part helps you choose a suitable class design.
Run    In this folder, use JDK 25.
       javac T12_ClassAssociations.java
       java T12_ClassAssociations
*/

public class T12_ClassAssociations {
    public static void main(String[] args) {
        pairWatchAndDial();
        releasePlayer();
        shareClubMembers();
        totalOrderLines();
    }

    // Example 1 - One-to-one composition
    static void pairWatchAndDial() {
        // HAS-A means a field links objects. A watch has a dial.
        T12Watch watch = new T12Watch();
        System.out.println("Watch shows " + watch.readHour());
    }
    // Output (JDK 25)
    // Watch shows 9

    // Example 2 - One-to-many aggregation
    static void releasePlayer() {
        T12Player captain = new T12Player("Rafi");
        T12Player keeper = new T12Player("Lina");
        T12Team team = new T12Team(captain, keeper);
        System.out.println("Keeper = " + team.players[1].name);
        team.players[1] = null; // End this link. The player exists independently.
        System.out.println("Available player = " + keeper.name);
    }
    // Output (JDK 25)
    // Keeper = Lina
    // Available player = Lina

    // Example 3 - Many-to-many membership
    static void shareClubMembers() {
        T12Student mina = new T12Student("Mina");
        T12Student joy = new T12Student("Joy");
        T12Student zara = new T12Student("Zara");
        T12Club art = new T12Club(new T12Student[] {mina, joy});
        T12Club chess = new T12Club(new T12Student[] {zara, mina});
        // Each club has several members. The same student can join several clubs.
        mina.name = "Mina Akter";
        System.out.println("Art member = " + art.members[0].name);
        System.out.println("Chess member = " + chess.members[1].name);
    }
    // Output (JDK 25)
    // Art member = Mina Akter
    // Chess member = Mina Akter

    // Example 4 - One-to-many composition
    static void totalOrderLines() {
        T12Order order = new T12Order(35, 60);
        // The caller supplies prices. Only the order manages its lines.
        System.out.println("Order total = " + order.total());
    }
    // Output (JDK 25)
    // Order total = 95
}

class T12Dial {
    int hour = 9;
}

class T12Watch {
    // Each watch owns one dial. No other watch receives this dial.
    private final T12Dial dial = new T12Dial();

    int readHour() {
        return dial.hour;
    }
}

class T12Player {
    String name;

    T12Player(String name) {
        this.name = name;
    }
}

class T12Team {
    T12Player[] players;

    T12Team(T12Player first, T12Player second) {
        players = new T12Player[] {first, second}; // Keep existing players.
    }
}

class T12Student {
    String name;

    T12Student(String name) {
        this.name = name;
    }
}

class T12Club {
    T12Student[] members;

    T12Club(T12Student[] members) {
        this.members = members;
    }
}

class T12Line {
    int price;

    T12Line(int price) {
        this.price = price;
    }
}

class T12Order {
    // Unlike a team's players, these lines exist only as parts of their order.
    private final T12Line[] lines;

    T12Order(int first, int second) {
        lines = new T12Line[] {new T12Line(first), new T12Line(second)};
    }

    int total() {
        int sum = 0;
        for (T12Line line : lines) {
            sum += line.price;
        }
        return sum;
    }
}

/*
Common mistakes
An array alone tells you nothing about ownership. Ask whether the part has a purpose
outside the whole.
Creating a new student for every club loses the link to the same student. Share the
existing reference.
*/
