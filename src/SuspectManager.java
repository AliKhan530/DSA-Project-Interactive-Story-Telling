import java.util.HashMap;
import java.util.Map;

public class SuspectManager {
    private HashMap<String, String> suspects;

    public SuspectManager() {
        suspects = new HashMap<>();

        suspects.put("John", "Business Partner");
        suspects.put("Sarah", "Witness");
        suspects.put("David", "Former Employee");
        suspects.put("Mike", "Security Guard");
    }
    public void displaySuspects() {
        System.out.println("\n===== SUSPECTS =====");

        for (Map.Entry<String, String> entry : suspects.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
