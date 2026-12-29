/*
Topic 128 - Application, Stage, and Scene
What: An Application builds a window (Stage) and gives it content (Scene).
Why: The window and its content can change independently.

Check java -version and javac -version. Both should report 25.
Use the OpenJFX 25 SDK for your operating system and CPU. Unzip it outside
the project and set FX below to its lib directory. The path shown here uses
the three matching macOS Intel module JARs with native libraries instead.
The module path locates the JARs. javafx.controls brings in graphics and base.
Native access lets graphics use the window system. Close the window to exit.

How to run
From 12-javafx in a macOS or Linux shell, use JDK 25 and OpenJFX 25.
Set FX to the directory with the base, graphics and controls JARs (see ApplicationStageScene).
FX="$HOME/Library/Java/openjfx-25.0.5.1"
OUT=$(mktemp -d)
javac --module-path "$FX" --add-modules javafx.controls -d "$OUT" ApplicationStageScene.java
java --module-path "$FX" --add-modules javafx.controls --enable-native-access=javafx.graphics -cp "$OUT" ApplicationStageScene
*/
// Each import lets us use a JavaFX class or interface by its short name.
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ApplicationStageScene extends Application {
    public static void main(String[] args) {
        launch(args);  // JavaFX calls start once to run the examples.
    }

    @Override
    public void start(Stage stage) {
        nameWindow(stage);
        Scene notice = makeNotice();
        showNotice(stage, notice);
    }

    // Example 1 - Give the primary window a title
    private void nameWindow(Stage stage) {
        // JavaFX supplies the primary stage to start().
        stage.setTitle("Campus notices");
        System.out.println(stage.getTitle());
    }
    // Output (console)
    // Campus notices

    // Example 2 - Choose the content and size
    private Scene makeNotice() {
        // A Label is a short piece of visible text. It is the root here.
        Label text = new Label("Lab 8 starts in room 302");
        text.setAlignment(Pos.CENTER);  // Center the notice in the window.
        Scene scene = new Scene(text, 360, 120);  // Width, then height.
        System.out.println(text.getText());
        return scene;
    }
    // Output (console)
    // Lab 8 starts in room 302

    // Example 3 - Display the lab notice
    private void showNotice(Stage stage, Scene notice) {
        stage.setScene(notice);  // Attach the content before showing it.
        stage.show();
        System.out.println("Window showing = " + stage.isShowing());
    }
    // Output (console)
    // Window showing = true
}

/*
Common mistakes
Calling launch twice fails. Call it once from main.
Setting a title or attaching a scene alone does not show the window.
*/
