// Allows updating JavaFX UI components from background threads
import javafx.application.Platform;
// Reference to TextArea displayed in UI
import javafx.scene.control.TextArea;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 * LottoController handles:
 * 1. Saving lotto numbers into the MySQL database
 * 2. Displaying generated numbers inside the JavaFX interface
 * 3. Launching lotto generation threads
 */
public class LottoController {

    // TextArea UI element where results will be printed
    public TextArea outputArea;

    /**
     * Saves a lotto result into the MySQL database.
     *
     * @param run     the run number (1–5)
     * @param numbers the generated lotto numbers as a string
     */
    public void saveLottoResult(int run, String numbers) {

        // Try-with-resources ensures connection closes automatically
        try (Connection conn = DBConnect.connect()) {

            // SQL statement to insert lotto results into the table
            String sql = "INSERT INTO lotto_results(run_number, numbers) VALUES (?, ?)";

            // Prepare the statement to prevent SQL injection
            PreparedStatement ps = conn.prepareStatement(sql);

            // Insert values into SQL placeholders
            ps.setInt(1, run);
            ps.setString(2, numbers);

            // Execute the insert command
            ps.executeUpdate();

        } catch (Exception e) {
            // Print exception if something fails (e.g., DB not connected)
            e.printStackTrace();
        }
    }

    /**
     * Display lotto results onto the JavaFX UI.
     * Platform.runLater ensures UI updates occur on the JavaFX Application Thread.
     *
     * @param run     the run number
     * @param numbers generated lotto numbers for that run
     */
    public void showResultOnUI(int run, String numbers) {
        Platform.runLater(() -> {
            // Append the result to the text area
            outputArea.appendText("Run " + run + ": " + numbers + "\n");
        });
    }

    /**
     * Starts 5 threads to generate lotto numbers asynchronously.
     * Each thread runs LottoThread which handles random number generation.
     */
    public void generateLotto() {
        for (int i = 1; i <= 5; i++) {

            // Create a lotto generation thread
            LottoThread t = new LottoThread(i, this);

            // Start the thread (runs in background)
            t.start();
        }
    }
}
