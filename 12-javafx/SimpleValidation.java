/*
Topic 134 - Simple validation
What: Validation checks whether input is present, readable and allowed.
Why: A lab organizer needs a whole number of seats from 1 to 4 for each request.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" SimpleValidation.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" SimpleValidation
main prints the first two examples. The last example shows a form.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SimpleValidation extends Application {
    public static void main(String[] args) {
        System.out.println(checkName("   "));
        System.out.println(checkSeats(""));
        System.out.println(checkSeats("two"));
        System.out.println(checkSeats("5"));
        System.out.println(checkSeats("2"));
        launch(args);  // JavaFX calls start to show the form.
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Lab seats");
        stage.setScene(new Scene(seatForm(), 440, 215));
        stage.show();
    }

    // Example 1 - Reject a blank name
    // Sample input: Three spaces.
    private static String checkName(String text) {
        if (text.isBlank()) {  // Empty or only spaces.
            return "Enter your name.";
        }
        return "";  // An empty message means this check passed.
    }
    // Output (console)
    // Enter your name.

    // Example 2 - Check a seat count in order
    // Sample input: In order, an empty string, two, 5 and 2.
    private static String checkSeats(String text) {
        String input = text.trim();
        if (input.isEmpty()) {
            return "Enter a seat count.";
        }
        try {
            int seats = Integer.parseInt(input);
            if (seats < 1 || seats > 4) {
                return "Choose 1 to 4 seats.";
            }
            return "Seats requested = " + seats;
        } catch (NumberFormatException error) {
            return "Enter a whole number from 1 to 4.";
        }
    }
    // Output (console)
    // Enter a seat count.
    // Enter a whole number from 1 to 4.
    // Choose 1 to 4 seats.
    // Seats requested = 2

    // Example 3 - Check a lab seat request
    // Sample input: Enter Mira and 2, then click Check request.
    private VBox seatForm() {
        TextField name = new TextField();
        TextField seats = new TextField();
        GridPane fields = new GridPane();
        fields.setHgap(14);
        fields.setVgap(10);
        fields.setAlignment(Pos.CENTER);
        fields.add(new Label("Name"), 0, 0);
        fields.add(name, 1, 0);
        fields.add(new Label("Seats (1 to 4)"), 0, 1);
        fields.add(seats, 1, 1);

        Button check = new Button("Check request");
        Label result = new Label("Enter a name and seat count.");
        check.setOnAction(event -> {
            String problem = checkName(name.getText());
            if (!problem.isEmpty()) {
                result.setText(problem);
                return;  // Keep the first error visible.
            }
            result.setText(checkSeats(seats.getText()));
        });
        VBox form = new VBox(14, fields, check, result);
        form.setAlignment(Pos.CENTER);
        return form;
    }
    // Output (result label)
    // Seats requested = 2
}

/*
Common mistakes
Parsing before checking for blank input hides the missing-value message.
A valid integer can still be outside the range. Check both limits.
*/
