/*
Topic 130 - Label
What: A Label shows text that the user can read.
Why: A label can identify a value or show a changing result.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" LabelDemo.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" LabelDemo
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LabelDemo extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(heading(), openingHours(), remainingCopies());
        stage.setTitle("Library desk");
        stage.setScene(new Scene(root, 440, 205));
        stage.show();
    }

    // Example 1 - Display a heading
    private Label heading() {
        return new Label("Library desk");  // The outer VBox displays it.
    }
    // Output (window)
    // Library desk

    // Example 2 - Set text after creation
    private HBox openingHours() {
        Label time = new Label();
        time.setText("9 AM to 5 PM");
        HBox row = new HBox(10, new Label("Open"), time);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Open | 9 AM to 5 PM

    // Example 3 - Update a stock count after a loan
    private Label remainingCopies() {
        int copies = 4;
        Label stock = new Label("Copies left = " + copies);
        copies--;  // One book was borrowed.
        stock.setText("Copies left = " + copies);
        return stock;  // Only the final text appears when the window opens.
    }
    // Output (window)
    // Copies left = 3
}

/*
Common mistakes
Changing a number alone leaves the old label text in place. Call setText again.
Creating a label without adding it to the scene leaves it invisible.
*/
