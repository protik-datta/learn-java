/*
Topic 129 - Basic layouts
What: A layout places its children in a row, a column or a grid.
Why: Spacing separates controls. Alignment places the group in the available space.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" BasicLayouts.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" BasicLayouts
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BasicLayouts extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(timeRow(), dayColumn(), roomGrid());
        stage.setTitle("Lab schedule");
        stage.setScene(new Scene(root, 380, 245));
        stage.show();
    }

    // Example 1 - Place a time beside a day
    private HBox timeRow() {
        // The first argument leaves 12 pixels between neighbors.
        HBox row = new HBox(12, new Label("Sunday"), new Label("9 AM"));
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Sunday | 9 AM

    // Example 2 - Stack two days vertically
    private VBox dayColumn() {
        VBox days = new VBox(6);
        days.getChildren().addAll(new Label("Monday"), new Label("Tuesday"));
        days.setAlignment(Pos.CENTER);
        return days;
    }
    // Output (window)
    // Monday
    // Tuesday

    // Example 3 - Line up courses and rooms
    private GridPane roomGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);  // Space between columns.
        grid.setVgap(8);   // Space between rows.
        grid.setAlignment(Pos.CENTER);
        // add takes the child, column and row. Both indexes start at zero.
        grid.add(new Label("CSE110"), 0, 0);
        grid.add(new Label("Room 302"), 1, 0);
        grid.add(new Label("MAT101"), 0, 1);
        grid.add(new Label("Room 105"), 1, 1);
        return grid;
    }
    // Output (window)
    // CSE110 | Room 302
    // MAT101 | Room 105
}

/*
Common mistakes
Swapping row and column changes the grid. Give the column first.
Spacing changes gaps between children. It does not center the group.
*/
