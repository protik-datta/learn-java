/*
Topic  035 | Defining a class
What   A class declaration gives a type a name and lists its fields and methods inside braces.
Why    One definition keeps the data and calculations for every object of that type in one place.
Run    In this folder, use JDK 25.
       javac T03_DefiningAClass.java
       java T03_DefiningAClass
*/

public class T03_DefiningAClass {
    public static void main(String[] args) {
        readAField();
        calculateArea();
        updateAnOrder();
    }

    // Example 1 - Name a class and declare a field
    static void readAField() {
        T03Badge badge = new T03Badge();
        System.out.println(badge.code);
    }
    // Output (JDK 25)
    // CSE110

    // Example 2 - Define a method that reads two fields
    static void calculateArea() {
        T03Rectangle page = new T03Rectangle();
        System.out.println("Area = " + page.area());
    }
    // Output (JDK 25)
    // Area = 24

    // Example 3 - Two methods use the same field
    static void updateAnOrder() {
        T03Order order = new T03Order();
        order.addItem();
        System.out.println("Bill = " + order.total());
    }
    // Output (JDK 25)
    // Bill = 80
}

class T03Badge { // The name after class becomes a type.
    String code = "CSE110"; // Field type, name and starting value
}

class T03Rectangle {
    int width = 4;
    int height = 6;

    int area() { // The result has type int.
        return width * height;
    }
}

class T03Order {
    int price = 40;
    int quantity = 1; // Both methods can reach this field.

    void addItem() {
        quantity++;
    }

    int total() {
        return price * quantity;
    }
}

/*
Common mistakes
A variable declared inside a method is local to that method. Put shared object state in
fields.
Writing a method inside another method causes a compile error. Check where each closing
brace belongs.
*/
