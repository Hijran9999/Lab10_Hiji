// SecureRandom for cryptographically strong random number generation
import java.security.SecureRandom;

// Hashtable ensures uniqueness and thread-safe access
import java.util.Hashtable;
import java.util.Set;

// LottoThread class runs as a separate thread for each lotto draw
public class LottoThread extends Thread {

    private int runId;                 // Stores which run this thread represents (1–5)
    private LottoController controller; // Reference to controller to save and display results

    // Constructor receives run ID and controller reference
    public LottoThread(int runId, LottoController controller) {
        this.runId = runId;
        this.controller = controller;
    }

    @Override
    public void run() {

        // SecureRandom generates unpredictable random numbers
        SecureRandom random = new SecureRandom();

        // Hashtable ensures unique lotto numbers (no duplicates)
        Hashtable<Integer, Boolean> used = new Hashtable<>();

        // StringBuilder stores resulting lotto numbers as text
        StringBuilder result = new StringBuilder();

        // Generate 6 unique random numbers between 0 and 100
        while (used.size() < 6) {
            int num = random.nextInt(101);   // Range: 0–100
            if (!used.containsKey(num)) {
                used.put(num, true);         // Add unique number
            }
        }

        // Convert unique numbers inside Hashtable into a readable string
        Set<Integer> keys = used.keySet();
        for (Integer n : keys) {
            result.append(n).append(" ");
        }

        // Save result to database
        controller.saveLottoResult(runId, result.toString().trim());

        // Display result in the UI
        controller.showResultOnUI(runId, result.toString().trim());
    }
}
