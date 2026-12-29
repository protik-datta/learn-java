/*
Topic  052 | Processing object arrays
What   Processing an object array means visiting its elements to read fields, call methods or find a result.
Why    A loop can handle every record, even when a few slots are still empty.
Run    In this folder, use JDK 25.
       javac T08_ProcessingObjectArrays.java
       java T08_ProcessingObjectArrays
*/

public class T08_ProcessingObjectArrays {
    public static void main(String[] args) {
        visitPlayers();
        findProducts();
        summarizeResults();
    }

    // Example 1 - Use an index and call an element's method
    static void visitPlayers() {
        T08Player[] team = {new T08Player("Rafi"), new T08Player("Mina")};
        for (int i = 0; i < team.length; i++) {
            System.out.println((i + 1) + ". " + team[i].label());
        }
    }
    // Output (JDK 25)
    // 1. Rafi ready
    // 2. Mina ready

    // Example 2 - Search by ID across an empty slot
    static void findProducts() {
        T08Product[] stock = {new T08Product(14), null, new T08Product(27)};
        System.out.println("Index of 27 = " + T08Product.find(stock, 27));
        System.out.println("Index of 19 = " + T08Product.find(stock, 19));
    }
    // Output (JDK 25)
    // Index of 27 = 2
    // Index of 19 = -1

    // Example 3 - Calculate an average from recorded marks
    static void summarizeResults() {
        T08Result[] results = {new T08Result(72), null, new T08Result(84)};
        int sum = 0;
        int count = 0;
        for (T08Result result : results) {
            if (result != null) {
                sum += result.mark;
                count++; // Count only recorded marks.
            }
        }
        System.out.println("Total = " + sum);
        if (count > 0) {
            System.out.println("Average = " + (double) sum / count);
        } else {
            System.out.println("No marks recorded");
        }
    }
    // Output (JDK 25)
    // Total = 156
    // Average = 78.0
}

class T08Player {
    String name;

    T08Player(String text) {
        name = text;
    }

    String label() {
        return name + " ready";
    }
}

class T08Product {
    int id;

    T08Product(int number) {
        id = number;
    }

    static int find(T08Product[] stock, int wanted) {
        for (int i = 0; i < stock.length; i++) {
            if (stock[i] != null && stock[i].id == wanted) {
                return i; // Stop at the first matching record.
            }
        }
        return -1; // All slots have been checked.
    }
}

class T08Result {
    int mark;

    T08Result(int score) {
        mark = score;
    }
}

/*
Common mistakes
Do not report a failed search after checking only the first record.
Dividing by the array length gives a misleading average if some slots are empty.
*/
