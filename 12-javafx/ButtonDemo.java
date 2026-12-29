/*
Topic 131 - Button
What: A Button displays a caption and can be pressed.
Why: A short action word tells the user what a button is for.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" ButtonDemo.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" ButtonDemo
These buttons show captions only. Click actions begin in EventHandling.
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ButtonDemo extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(helpButton(), enrollmentButton(), decisionRow());
        stage.setTitle("Course choices");
        stage.setScene(new Scene(root, 440, 205));
        stage.show();
    }

    // Example 1 - Create a button with a caption
    private Button helpButton() {
        return new Button("Help");
    }
    // Output (window)
    // Help

    // Example 2 - Change a caption for a full class
    private Button enrollmentButton() {
        Button enroll = new Button("Enroll");
        int freeSeats = 0;
        if (freeSeats == 0) {
            enroll.setText("Join waiting list");
        }
        return enroll;
    }
    // Output (window)
    // Join waiting list

    // Example 3 - Add two choices to a row
    private HBox decisionRow() {
        Button accept = new Button("Accept");
        Button decline = new Button("Decline");
        HBox choices = new HBox(12);
        choices.setAlignment(Pos.CENTER);
        choices.getChildren().addAll(accept, decline);  // Left to right.
        return choices;
    }
    // Output (window)
    // Accept | Decline
}

/*
Common mistakes
Changing a caption does not add a click action.
Use a separate Button object for each position in the layout.
*/
