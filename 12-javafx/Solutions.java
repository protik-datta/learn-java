/*
JavaFX practice solutions - one copy desk window
The numbered methods match Practice.java. Try each row independently.
The first four results describe the window at launch.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" Solutions.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" Solutions
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Imports let us use the short names of the JavaFX types below.
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Solutions extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    // 1. Build the window and stack the other answers.
    @Override
    public void start(Stage stage) {
        VBox desk = new VBox(18);
        desk.setAlignment(Pos.CENTER);
        desk.getChildren().addAll(status(), choices(), prices(), clearRow(),
                sendRow(), fileRow(), costRow());
        stage.setTitle("Copy desk");
        stage.setScene(new Scene(desk, 480, 450));
        stage.show();
    }
    // Output (window)
    // Copy desk | 480 x 450

    // 2. Update the label before show().
    private Label status() {
        Label state = new Label("Closed");
        state.setText("Ready");
        return state;
    }
    // Output (window)
    // Ready

    // 3. Set captions and spacing only.
    private HBox choices() {
        Button print = new Button("Print");
        Button stop = new Button("Stop");
        stop.setText("Cancel");
        HBox row = new HBox(12, print, stop);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Print | Cancel

    // 4. Put all prices in column 1.
    private GridPane prices() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(16);
        grid.setVgap(6);
        grid.add(new Label("A4"), 0, 0);
        grid.add(new Label("2 taka"), 1, 0);
        grid.add(new Label("A3"), 0, 1);
        grid.add(new Label("4 taka"), 1, 1);
        return grid;
    }
    // Output (window)
    // A4 | 2 taka
    // A3 | 4 taka

    // 5. Sample input: Type notes and click Clear.
    private HBox clearRow() {
        TextField text = new TextField();
        Button clear = new Button("Clear");
        clear.setOnAction(event -> text.clear());
        HBox row = new HBox(10, text, clear);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // [empty] | Clear

    // 6. Sample input: Click Send.
    private HBox sendRow() {
        Label state = new Label("Waiting");
        Button send = new Button("Send");
        send.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                state.setText("Sent");
            }
        });
        HBox row = new HBox(10, send, state);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Send | Sent

    // 7. Sample input: Type lab.pdf and click Show.
    private HBox fileRow() {
        TextField file = new TextField();
        Button show = new Button("Show");
        Label result = new Label("No file");
        show.setOnAction(event -> result.setText(file.getText()));
        HBox row = new HBox(10, file, show, result);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // lab.pdf | Show | lab.pdf

    // 8. Sample input: Click Cost with a blank field, then x, 21 and 3 in turn.
    private VBox costRow() {
        TextField count = new TextField();
        Button cost = new Button("Cost");
        Label result = new Label("Enter 1 to 20 copies.");
        cost.setOnAction(event -> {
            String input = count.getText().trim();
            if (input.isEmpty()) {
                result.setText("Enter a copy count.");
                return;
            }
            try {
                int copies = Integer.parseInt(input);
                if (copies < 1 || copies > 20) {
                    result.setText("Choose 1 to 20 copies.");
                } else {
                    result.setText("Cost = " + copies * 2 + " taka");
                }
            } catch (NumberFormatException error) {
                result.setText("Enter a whole number from 1 to 20.");
            }
        });
        HBox row = new HBox(10, new Label("Copies"), count, cost);
        row.setAlignment(Pos.CENTER);
        VBox section = new VBox(8, row, result);
        section.setAlignment(Pos.CENTER);
        return section;
    }
    // Output (result label)
    // Enter a copy count.
    // Enter a whole number from 1 to 20.
    // Choose 1 to 20 copies.
    // Cost = 6 taka
}
