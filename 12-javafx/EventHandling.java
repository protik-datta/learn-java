/*
Topic 133 - Event handling
What: A handler is code that runs when an event occurs.
Why: A button click can change a label using the latest input.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" EventHandling.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" EventHandling
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventHandling extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(openDesk(), closeDesk(), issueTicket());
        stage.setTitle("Help desk");
        stage.setScene(new Scene(root, 480, 210));
        stage.show();
    }

    // Example 1 - Use an anonymous class
    // Sample input: Click Open desk 1.
    private HBox openDesk() {
        Label status = new Label("Closed");
        Button open = new Button("Open desk 1");
        open.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                status.setText("Open");  // Runs when the user clicks.
            }
        });
        HBox row = new HBox(12, open, status);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Open desk 1 | Open

    // Example 2 - Use a lambda on a separate row
    // Sample input: Click Close desk 2.
    private HBox closeDesk() {
        Label status = new Label("Open");
        Button close = new Button("Close desk 2");
        close.setOnAction(event -> status.setText("Closed"));
        HBox row = new HBox(12, close, status);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Close desk 2 | Closed

    // Example 3 - Issue a help ticket
    // Sample input: Type Mira and click Issue ticket.
    private HBox issueTicket() {
        TextField name = new TextField();
        Button issue = new Button("Issue ticket");
        Label result = new Label("Waiting");
        issue.setOnAction(event -> {
            String visitor = name.getText();
            result.setText("Ticket for " + visitor);
            name.clear();  // The label keeps the name we just read.
        });
        HBox row = new HBox(10, name, issue, result);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // [empty] | Issue ticket | Ticket for Mira
}

/*
Common mistakes
Register the handler on the button that should trigger it.
Update the label already on screen. A new label has no place in the row.
*/
