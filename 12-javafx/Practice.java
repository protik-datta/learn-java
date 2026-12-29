/*
JavaFX practice - easy (1 to 4) and medium (5 to 8)
Run this list, then build the eight parts in one Application of your own.
Use the setup in ApplicationStageScene for your window. Compare each part with Solutions.

From 12-javafx with JDK 25
OUT=$(mktemp -d)
javac -d "$OUT" Practice.java
java -cp "$OUT" Practice
*/
public class Practice {
    public static void main(String[] args) {
        System.out.println("1. Open a 480 by 450 window titled Copy desk. Center the "
                + "examples in a VBox.");
        System.out.println("2. Create a Closed label. Change it to Ready before displaying "
                + "it.");
        System.out.println("3. Put a Print button and a button renamed from Stop to Cancel "
                + "in an HBox with gap 12.");
        System.out.println("4. Use a GridPane to show A4 and 2 taka above A3 and 4 taka in "
                + "two columns.");
        System.out.println("5. Add a TextField and a Clear button. Remove the typed text "
                + "on a click.");
        System.out.println("6. Use an anonymous handler to change a Waiting label to Sent "
                + "on a Send click.");
        System.out.println("7. Use a lambda to copy a typed file name into a label on a "
                + "Show click.");
        System.out.println("8. Check a copy count on a click. Explain blank, non-integer "
                + "and out-of-range input. Show the cost for 1 to 20 copies at 2 "
                + "taka each.");
    }
    // Output (console)
    // 1. Open a 480 by 450 window titled Copy desk. Center the examples in a VBox.
    // 2. Create a Closed label. Change it to Ready before displaying it.
    // 3. Put a Print button and a button renamed from Stop to Cancel in an HBox with gap 12.
    // 4. Use a GridPane to show A4 and 2 taka above A3 and 4 taka in two columns.
    // 5. Add a TextField and a Clear button. Remove the typed text on a click.
    // 6. Use an anonymous handler to change a Waiting label to Sent on a Send click.
    // 7. Use a lambda to copy a typed file name into a label on a Show click.
    // 8. Check a copy count on a click. Explain blank, non-integer and out-of-range input. Show the cost for 1 to 20 copies at 2 taka each.
}
