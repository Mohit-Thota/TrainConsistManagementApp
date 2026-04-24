import java.util.HashMap;
import java.util.Map;

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 6: Map Bogie to Capacity (HashMap)
 * Focus: Associating attributes with entities using Key-Value pairs.
 * * @author Train Manager
 * @version 6.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Module: Bogie Capacity Mapping (HashMap)\n");

        // 1. Initialize a HashMap
        // Key (String): Bogie Name
        // Value (Integer): Seating or Load Capacity
        Map<String, Integer> bogieCapacityMap = new HashMap<>();

        // 2. Mapping bogies to their respective capacities (Create/Update)
        System.out.println("[Action] Mapping bogies to their seating/load capacities...");

        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair Car", 56);
        bogieCapacityMap.put("First Class", 24);
        bogieCapacityMap.put("General", 90);
        bogieCapacityMap.put("Cargo-Goods", 500); // 500 Tons

        // 3. Demonstrating Key-Value Association
        // If we "put" a key that already exists, it updates the value.
        bogieCapacityMap.put("General", 100); // Updated General bogie capacity

        // 4. Iterating through the Map using entrySet()
        // This allows us to see the "Key" and "Value" as a single unit.
        System.out.println("\n--- Current Bogie Capacity Inventory ---");
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println("Bogie Type: " + entry.getKey() + " | Capacity: " + entry.getValue());
        }

        // 5. Fast Lookup Demonstration
        String searchKey = "Sleeper";
        if (bogieCapacityMap.containsKey(searchKey)) {
            System.out.println("\n[Lookup] Capacity for " + searchKey + ": " + bogieCapacityMap.get(searchKey));
        }

        System.out.println("\n[System Check] Mapping complete. Operational data linked to consist.");
    }
}