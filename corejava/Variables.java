package corejava;

public class Variables {
  public static void main(String[] args) {

    // An integer variable stores whole numbers without decimal points.
    // Here, we are storing the age as 25.
    int age = 25;

    // The 'final' keyword makes a variable constant.
    // Once assigned, its value cannot be changed.
    // A double data type stores numbers with decimal points.
    final double price = 99.98;

    // The char data type stores a single character.
    // Character values must be written inside single quotes.
    char grade = 'A';

    // The boolean data type stores only two possible values: true or false.
    // Here, isStudent indicates whether the person is a student.
    boolean isStudent = true;

    // The long data type stores large whole numbers.
    // The 'L' suffix indicates that this is a long value.
    long population = 170000000L;

    // String is used to store a sequence of characters (text).
    // String values must be written inside double quotes.
    String name = "Protik";

    // Printing the variable values to the console.
    // The '+' operator joins text with variable values.
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Price: " + price);
    System.out.println("Grade: " + grade);
    System.out.println("Student: " + isStudent);
    System.out.println("Population: " + population);

    // Variables declared with 'final' cannot be reassigned.
    // However, regular variables like 'age' can be updated.
    age = 30;

    // Printing the updated value of age.
    System.out.println("Age: " + age);
  }
}
