/*
 * Topic 123 - Static nested classes
 * What - A static nested class is a member class that needs no enclosing instance.
 * Why - It can group related code and work with any enclosing-class object you pass in.
 * Run from this folder with JDK 25.
 * javac T03_StaticNestedClasses.java
 * java T03_StaticNestedClasses
 */

public class T03_StaticNestedClasses {
    public static void main(String[] args) {
        makeLabel();
        readUnit();
        weighParcels();
    }

    // Example 1 - Create an independent label
    private static void makeLabel() {
        T03_Parcel.Label label = new T03_Parcel.Label();
        label.code = "A7"; // This code belongs to one label.
        System.out.println(label.code);
    }
    // Output (JDK 25)
    // A7

    // Example 2 - Read a shared unit
    private static void readUnit() {
        T03_Parcel.Label label = new T03_Parcel.Label();
        System.out.println("Unit " + label.unitName());
    }
    // Output (JDK 25)
    // Unit kg

    // Example 3 - Print weights for two parcels
    private static void weighParcels() {
        T03_Parcel.Label label = new T03_Parcel.Label();
        T03_Parcel box = new T03_Parcel(4);
        T03_Parcel bag = new T03_Parcel(2);
        System.out.println(label.describe(box));
        System.out.println(label.describe(bag));
    }
    // Output (JDK 25)
    // 4 kg
    // 2 kg
}

class T03_Parcel {
    private static String unit = "kg";
    private int weight;

    T03_Parcel(int weight) {
        this.weight = weight;
    }

    static class Label {
        String code;

        String unitName() {
            return unit; // All parcels use this static field.
        }

        String describe(T03_Parcel parcel) {
            // return weight + " " + unit; // Error - which parcel?
            return parcel.weight + " " + unit;
        }
    }
}

/*
Common mistakes
Using outer.new Nested() for a static nested class causes a compile error.
An unqualified enclosing instance field has no object to read from. Pass the object as a parameter.
*/
