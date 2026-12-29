/*
 * Topic 121 - Nested classes
 * What - A class declared inside another class is a nested class.
 * Why - Grouping related types shows where each one belongs.
 * Run from this folder with JDK 25.
 * javac T01_NestedClasses.java
 * java T01_NestedClasses
 */

public class T01_NestedClasses {
    public static void main(String[] args) {
        nameTheType();
        readMapDetails();
        planTrip();
    }

    // Example 1 - Read a nested type name
    private static void nameTheType() {
        T01_Map.Key key = new T01_Map.Key(); // Read the type as Key inside T01_Map.
        System.out.println(key.symbol);
    }
    // Output (JDK 25)
    // Star = capital

    // Example 2 - Group two related types
    private static void readMapDetails() {
        T01_Map.Key key = new T01_Map.Key();
        T01_Map.Scale scale = new T01_Map.Scale();
        // Both types belong to the same map vocabulary.
        System.out.println(key.symbol + ", 3 cm = " + scale.km(3) + " km");
    }
    // Output (JDK 25)
    // Star = capital, 3 cm = 15 km

    // Example 3 - Choose which object needs a route
    private static void planTrip() {
        T01_Bus bus = new T01_Bus();
        T01_Bus.Ticket ticket = bus.new Ticket(); // This ticket belongs to bus.
        T01_Bus.FareTable fares = new T01_Bus.FareTable(); // Shared design for any bus.
        System.out.println(ticket.destination() + " fare " + fares.basic);
    }
    // Output (JDK 25)
    // Campus fare 20
}

class T01_Map {
    static class Key {
        String symbol = "Star = capital";
    }

    static class Scale {
        int km(int cm) {
            return cm * 5; // Each centimetre represents five kilometres.
        }
    }
}

class T01_Bus {
    private String route = "Campus";

    class Ticket {
        String destination() {
            return route; // Read the route of the enclosing bus.
        }
    }

    static class FareTable {
        int basic = 20;
    }
}

/*
Common mistakes
Writing two classes side by side makes them separate top-level classes.
A dot in a type name tells you where the type is declared. Check for static to decide how to create it.
*/
