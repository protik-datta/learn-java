/*
 * Topic 116 - JavaFX Application Thread
 * What - The JavaFX Application Thread handles UI events and changes to visible controls.
 * Why - A worker can do calculations while the UI stays responsive.
 * In the learn-java VS Code workspace, run "Topic 116 - JavaFX Application Thread".
 * This Mac uses JDK 25 and OpenJFX 25. From 10-multithreading in Terminal, run
 * fx="$HOME/Library/Java/openjfx-25.0.5.1"
 * classes=$(mktemp -d)
 * javac --module-path "$fx" --add-modules javafx.controls -d "$classes" T05_JavaFXApplicationThread.java
 * java --module-path "$fx" --add-modules javafx.controls --enable-native-access=javafx.graphics \
 *     -cp "$classes" T05_JavaFXApplicationThread
 * Both queued tasks run after start returns, in the order they were posted.
 * Close the window after the total appears. Add --test to close it automatically.
 */

// Each import lets us use a JavaFX class by its short name.
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class T05_JavaFXApplicationThread extends Application {
    public static void main(String[] args) {
        launch(args); // JavaFX starts its UI thread and calls start with a window.
    }

    @Override
    public void start(Stage window) {
        Label status = new Label("Adding scores...");
        window.setScene(new Scene(status, 240, 80)); // The scene holds the visible label.
        window.show();
        identifyUiThread();
        deferMessage();
        calculateTotal(status);
    }

    // Example 1 - Identify the thread that runs start
    private void identifyUiThread() {
        System.out.println("Start on UI = " + Platform.isFxApplicationThread());
    }
    // Output (JDK 25)
    // Start on UI = true

    // Example 2 - Queue a message from the UI thread
    private void deferMessage() {
        // () -> supplies a Runnable body. It runs after start returns.
        Platform.runLater(() -> System.out.println("Queued message"));
        System.out.println("Still in start");
    }
    // Output (JDK 25)
    // Still in start
    // Queued message

    // Example 3 - Send a result from a worker to the visible label
    private void calculateTotal(Label status) {
        Thread worker = new Thread(() -> {
            boolean onUi = Platform.isFxApplicationThread();
            int total = 17 + 19; // Stand-in for a longer calculation.
            Platform.runLater(() -> {
                status.setText("Total = " + total); // Only the UI thread touches the label.
                System.out.println("Worker on UI = " + onUi);
                System.out.println("Update on UI = " + Platform.isFxApplicationThread());
                System.out.println(status.getText());
                if (getParameters().getRaw().contains("--test")) {
                    Platform.exit(); // Close after the update in an automated run.
                }
            });
        });
        worker.start(); // Return to JavaFX without waiting for the worker.
    }
    // Output (JDK 25)
    // Worker on UI = false
    // Update on UI = true
    // Total = 36
}

/*
Common mistakes
If the javafx imports fail, check the OpenJFX library path in the workspace settings.
Do not change a visible label from a worker or queue the whole long job on the UI thread.
Calling runLater before JavaFX starts can throw IllegalStateException.
*/
