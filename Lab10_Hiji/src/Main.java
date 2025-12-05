// Import required JavaFX classes for building GUI applications
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Main class for launching the JavaFX Lotto Generator application.
 * This class is responsible for setting up the user interface and
 * linking UI components to the LottoController logic.
 */
public class Main extends Application {

    /**
     * The start() method is automatically called when the JavaFX application launches.
     * It is responsible for building the GUI and displaying the window.
     */
    @Override
    public void start(Stage stage) {

        // Create an instance of the controller that handles lotto generation & database saving
        LottoController controller = new LottoController();

        // Create a TextArea to display lotto results
        TextArea textArea = new TextArea();
        textArea.setPrefHeight(300); // Set the height of the result area
        controller.outputArea = textArea; // Link the TextArea to the controller

        // Create a button that triggers lotto number generation
        Button btn = new Button("Generate Lotto Numbers");

        // Set button action to call controller method that starts lotto threads
        btn.setOnAction(e -> controller.generateLotto());

        // Layout container that stacks the button and text area vertically
        VBox root = new VBox(10, btn, textArea);

        // Create the main scene window (stage) with defined width and height
        Scene scene = new Scene(root, 400, 400);

        // Attach the scene to the stage (window)
        stage.setScene(scene);

        // Set the title of the window
        stage.setTitle("Lotto Generator — Lab10");

        // Display the window to the user
        stage.show();
    }

    /**
     * Main method used as the entry point of the application.
     * It calls the JavaFX launch() method to start the UI.
     */
    public static void main(String[] args) {
        launch();  // Launch JavaFX application
    }
}
