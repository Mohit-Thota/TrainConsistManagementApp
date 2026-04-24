import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Bogie Class - Represents a physical train car.
 * (Reused from UC7 with the addition of the capacity check logic)
 */
class Bogie {
    private String name;
    private int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return String.format("Bogie: %-15s | Capacity: %d", name, capacity);
    }
}

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 8: Filter Passenger Bogies Using Streams
 * Focus: Functional-style processing and conditional selection using Stream API.
 * * @author Train Manager
 * @version 8.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Module: Operational Filtering (Stream API)\n");

        // 1. Initialize a List of Bogie objects
        List<Bogie> allBogies = new ArrayList<>();
        allBogies.add(new Bogie("Sleeper", 72));
        allBogies.add(new Bogie("AC Chair Car", 56));
        allBogies.add(new Bogie("First Class", 24));
        allBogies.add(new Bogie("General", 90));
        allBogies.add(new Bogie("Double Decker", 120));

        System.out.println("--- All Available Bogies in Yard ---");
        allBogies.forEach(System.out::println);

        // 2. Define the Filtering Threshold
        int capacityThreshold = 60;
        System.out.println("\n[Action] Filtering bogies with capacity > " + capacityThreshold + "...");

        // 3. Apply Stream Pipeline: stream() -> filter() -> collect()
        // filter(): Takes a Lambda expression (predicate) to test each bogie.
        // collect(): Gathers the results back into a new List.
        List<Bogie> highCapacityBogies = allBogies.stream()
                .filter(b -> b.getCapacity() > capacityThreshold)
                .collect(Collectors.toList());

        // 4. Display the Filtered Results
        System.out.println("--- High Capacity Bogies Found ---");
        if (highCapacityBogies.isEmpty()) {
            System.out.println("No bogies match the specified criteria.");
        } else {
            highCapacityBogies.forEach(System.out::println);
        }

        // 5. Verification of Original List Integrity
        System.out.println("\n[System Check] Original list size: " + allBogies.size());
        System.out.println("[System Check] Filtered list size: " + highCapacityBogies.size());
        System.out.println("[System Check] Result: Only bogies exceeding " + capacityThreshold + " seats were selected.");
    }
}