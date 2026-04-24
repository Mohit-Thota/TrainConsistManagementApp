import java.util.HashSet;
import java.util.Set;

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 3: Track Unique Bogie IDs (Set – HashSet)
 * Focus: Enforcing business rules for unique data and understanding Hashing.
 * * @author Train Manager
 * @version 3.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Module: Unique Bogie ID Tracking\n");

        // 1. Initialize a HashSet for Bogie IDs
        // We use the Set interface to ensure no duplicate IDs can exist.
        Set<String> bogieIds = new HashSet<>();

        // 2. Add Bogie IDs (Including intentional duplicates)
        System.out.println("[Action] Attempting to register bogie IDs...");

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");

        // Intentional duplicate: The system should ignore this second BG101
        boolean isAdded = bogieIds.add("BG101");

        // 3. Inform the user about the duplicate attempt
        if (!isAdded) {
            System.out.println("Warning: Attempted to add duplicate ID 'BG101'. System rejected it.");
        }

        // 4. Print the final set of IDs
        System.out.println("\nFinal Unique Bogie IDs in System:");
        System.out.println(bogieIds);

        // 5. Check the total count
        System.out.println("Total Unique Bogies Registered: " + bogieIds.size());

        System.out.println("\n[System Check] Data Integrity Verified: No duplicate IDs present.");
    }
}