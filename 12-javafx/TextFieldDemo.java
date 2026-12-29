/*
Topic 132 - TextField
What: A TextField accepts one line of editable text.
Why: The program can read what the user typed and clear it for the next entry.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" TextFieldDemo.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" TextFieldDemo
In window output, | separates neighbors and [empty] marks a blank field.
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TextFieldDemo extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(nameEntry(), readCourse(), clearRoom());
        stage.setTitle("Study group");
        stage.setScene(new Scene(root, 490, 210));
        stage.show();
    }

    // Example 1 - Accept a name
    // Sample input: Type Mira in the first field.
    private HBox nameEntry() {
        TextField name = new TextField();  // Starts empty. Type in this box.
        HBox row = new HBox(10, new Label("Name"), name);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // Name | Mira

    // Example 2 - Read the current course code
    // Sample input: Type CSE110 in the second field and click Read.
    private HBox readCourse() {
        TextField course = new TextField();
        Button read = new Button("Read");
        Label result = new Label("No course");
        // This line runs on a click. EventHandling explains the handler.
        read.setOnAction(event -> result.setText(course.getText()));
        HBox row = new HBox(10, course, read, result);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // CSE110 | Read | CSE110

    // Example 3 - Clear a suggested room
    // Sample input: Start with 302 in the last field and click Clear room.
    private HBox clearRoom() {
        TextField room = new TextField("302");  // Editable initial text.
        Button clear = new Button("Clear room");
        clear.setOnAction(event -> room.clear());
        HBox row = new HBox(10, room, clear);
        row.setAlignment(Pos.CENTER);
        return row;
    }
    // Output (window)
    // [empty] | Clear room
}

/*
Common mistakes
Reading the field while creating it misses later typing. Read it on the click.
Calling clear before getText loses the input.
*/
