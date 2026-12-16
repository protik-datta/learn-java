package corejava;

public class PrimitiveVsReference {
  public static void main(String[] args) {

    // ==========================================
    // 1. Primitive Data Types
    // ==========================================

    // Primitive variables store their actual values directly.
    int a = 10;

    // Assigning one primitive variable to another
    // creates an independent copy of its value.
    int b = a;

    // Changing b does not affect a because
    // both variables hold separate copies of the value.
    b = 20;

    System.out.println("a = " + a);
    System.out.println("b = " + b);

    // ==========================================
    // 2. Reference Data Types
    // ==========================================

    // Arrays are reference types in Java.
    // The actual array object is created in memory,
    // and arr1 stores a reference to that object.
    int[] arr1 = { 1, 2, 3 };

    // Assigning arr1 to arr2 copies the reference,
    // not the entire array.
    // Both variables now refer to the same array object.
    int[] arr2 = arr1;

    // Changing the first element through arr2
    // also affects the same array accessed through arr1.
    arr2[0] = 99;

    System.out.println("arr1[0] = " + arr1[0]);
    System.out.println("arr2[0] = " + arr2[0]);

    // ==========================================
    // 3. == vs equals()
    // ==========================================

    // The 'new' keyword creates two separate String objects.
    // Both objects contain the same text: "Java".
    String s1 = new String("Java");
    String s2 = new String("Java");

    // The == operator compares references for objects.
    // Since s1 and s2 refer to different objects,
    // the result is false.
    System.out.println(s1 == s2);

    // The equals() method compares the actual content
    // of the String objects.
    // Since both contain "Java", the result is true.
    System.out.println(s1.equals(s2));

    // ==========================================
    // 4. Null Reference
    // ==========================================

    // null means that a reference variable does not
    // currently refer to any object.
    String text = null;

    // Printing a null reference displays the word "null".
    System.out.println(text);
  }
}
