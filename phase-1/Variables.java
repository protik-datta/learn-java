public class Variables {
  public static void main(String[] args){
    int age = 25;
    final double price = 99.98;
    char grade = 'A';
    boolean isStudent = true;
    long population = 170000000L;
    String name = "Protik";

    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Price: " + price);
    System.out.println("Grade: " + grade);
    System.out.println("Student: " + isStudent);
    System.out.println("Population: " + population);

    age = 30;
    System.out.println("Age: " + age);
  }
}
