import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 2: Add Passenger Bogies to Train (ArrayList Operations)
 * Focus: Demonstrating add, remove, and search operations in a dynamic collection.
 * * @author Train Manager
 * @version 2.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // 1. Initialize the ArrayList for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // 2. Add Bogies (Create)
        // ArrayList maintains "Insertion Order" - the order bogies are attached.
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("\n[Action] Adding bogies: Sleeper, AC Chair, First Class...");
        System.out.println("Current Consist: " + passengerBogies);

        // 3. Remove a Bogie (Delete)
        // Shunting: Removing the AC Chair bogie from the middle of the train.
        System.out.println("\n[Action] Detaching 'AC Chair' bogie for maintenance...");
        passengerBogies.remove("AC Chair");

        System.out.println("Updated Consist: " + passengerBogies);

        // 4. Check Existence (Search/Read)
        // Verify if a specific type of bogie is currently part of the consist.
        System.out.println("\n[Action] Checking for 'Sleeper' bogie...");
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("Result: Sleeper bogie is attached to the engine.");
        } else {
            System.out.println("Result: Sleeper bogie not found in consist.");
        }

        // 5. Display Final State
        System.out.println("\nFinal Train State:");
        System.out.println("Total Bogies: " + passengerBogies.size());
        System.out.println("Final Consist: " + passengerBogies);
    }
}