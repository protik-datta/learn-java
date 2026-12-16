public class TypeCasting {
  public static void main(String[] args) {
    // Widening (automatic)
    int num = 100;
    double d = num;
    System.out.println("Widening: " + d);

    // Narrowing (manual)
    double price = 99.99;
    int cut = (int) price;
    System.out.println("Narrowing: " + cut);

    // Overflow
    int big = 130;
    byte small = (byte) big;
    System.out.println("Overflow: " + small);

    // Integer division
    int a = 5, b = 2;
    System.out.println("5/2 = " + (a / b));
    System.out.println("Cast first: " + ((double) a / b));

    // char and int
    char ch = 'A';
    int code = ch;
    System.out.println("Code of A: " + code);
    System.out.println("Next char: " + (char) (ch + 1));
  }
}
