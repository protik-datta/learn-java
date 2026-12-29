/*
Topic  058 | Superclass constructors
What   A subclass constructor calls a superclass constructor to initialize the inherited part of an object.
Why    Shared setup runs before the subclass uses the state it depends on.
Run    In this folder, use JDK 25.
       javac T02_SuperclassConstructors.java
       java T02_SuperclassConstructors
*/

public class T02_SuperclassConstructors {
    public static void main(String[] args) {
        traceImplicitCall();
        traceExplicitCalls();
        issuePass();
    }

    // Example 1 - Trace an inserted super() call
    static void traceImplicitCall() {
        new T02Child(); // Watch which constructor prints first.
    }
    // Output (JDK 25)
    // Parent
    // Child

    // Example 2 - Follow explicit calls up a three-class chain
    static void traceExplicitCalls() {
        new T02Tablet(); // The top constructor body prints first.
    }
    // Output (JDK 25)
    // Device
    // Computer
    // Tablet

    // Example 3 - Pass an argument to the only parent constructor
    static void issuePass() {
        T02BusPass pass = new T02BusPass("Mina", 7);
        System.out.println(pass.owner + " rides route " + pass.route);
    }
    // Output (JDK 25)
    // Mina rides route 7
}

class T02Parent {
    T02Parent() { System.out.println("Parent"); }
}

// Constructors are not inherited. Each class has its own constructor.
class T02Child extends T02Parent {
    T02Child() {
        // Java inserts super() here.
        System.out.println("Child");
    }
}

class T02Device {
    T02Device() { System.out.println("Device"); }
}

class T02Computer extends T02Device {
    T02Computer() {
        super();
        System.out.println("Computer");
    }
}

class T02Tablet extends T02Computer {
    T02Tablet() {
        super();
        System.out.println("Tablet");
    }
}

class T02Pass {
    String owner;
    T02Pass(String owner) { this.owner = owner; }
}

class T02BusPass extends T02Pass {
    int route;

    T02BusPass(String owner, int route) {
        super(owner); // T02Pass needs an owner argument.
        this.route = route;
    }
}

/*
Common mistakes
An empty argument list needs an accessible no-argument constructor. Java does not supply
one if the parent declares only a constructor with arguments.
Before super(...), you cannot read instance fields of the object being built.
*/
