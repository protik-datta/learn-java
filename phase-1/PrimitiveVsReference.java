public class PrimitiveVsReference {
  public static void main(String[] args) {
    // primitive: value is copies
    int a = 10;
    int b = a;
    b = 20;
    System.out.println("a = " + a);
    System.out.println("b = " + b);

    // Reference: address is copies
    int[] arr1 = { 1, 2, 3 };
    int[] arr2 = arr1;
    arr2[0] = 99;
    System.out.println("arr1[0] = " + arr1[0]);
    System.out.println("arr2[0] = " + arr2[0]);

    // == vs equals()
    String s1 = new String("Java");
    String s2 = new String("Java");
    System.out.println(s1 == s2);
    System.out.println(s1.equals(s2));

    // null
    String text = null;
    System.out.println(text);
  }
}
