import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Bogie Class - Represents a physical train car with attributes.
 * This introduces object-oriented modeling into our collections.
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
 * Use Case 7: Sort Bogies by Capacity (Comparator)
 * Focus: Custom object collections and business-logic-driven sorting.
 * * @author Train Manager
 * @version 7.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Module: Capacity-Based Planning (Comparator)\n");

        // 1. Initialize a List of Bogie objects
        List<Bogie> passengerBogies = new ArrayList<>();

        // 2. Create and add Bogie objects to the list
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair Car", 56));
        passengerBogies.add(new Bogie("First Class", 24));
        passengerBogies.add(new Bogie("General", 90));

        System.out.println("--- Original Consist (Before Sorting) ---");
        passengerBogies.forEach(System.out::println);

        // 3. Define and apply a Comparator
        // We use Comparator.comparingInt to sort bogies based on their capacity.
        // To see high-capacity first, we can use .reversed().
        System.out.println("\n[Action] Sorting bogies by capacity (Descending)...");
        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity).reversed());

        // 4. Display the sorted results
        System.out.println("--- Optimized Planning Order (High to Low Capacity) ---");
        for (Bogie b : passengerBogies) {
            System.out.println(b);
        }

        // 5. Verification
        System.out.println("\n[System Check] List reordered according to capacity logic.");
    }
}