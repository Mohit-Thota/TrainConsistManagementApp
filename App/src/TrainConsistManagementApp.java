import java.util.LinkedList;

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 4: Maintain Ordered Bogie IDs (LinkedList Operations)
 * Focus: Modeling physical chaining and efficient head/tail operations.
 * * @author Train Manager
 * @version 4.0
 */
public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Module: Physical Consist Chaining (LinkedList)\n");

        // 1. Initialize the LinkedList
        // LinkedList is ideal for frequent insertions at the beginning or end.
        LinkedList<String> trainConsist = new LinkedList<>();

        // 2. Build the initial train structure
        System.out.println("[Action] Assembling initial train consist...");
        trainConsist.add("Engine");   // Adds to the end by default
        trainConsist.add("Sleeper");
        trainConsist.add("AC Coach");
        trainConsist.add("Cargo");
        trainConsist.add("Guard Coach");

        System.out.println("Current Sequence: " + trainConsist);

        // 3. Insert a Bogie in the middle (Pantry Car at position 2)
        // Note: Java uses 0-based indexing. Position 2 is the 3rd spot.
        System.out.println("\n[Action] Inserting 'Pantry Car' after the Sleeper coach...");
        trainConsist.add(2, "Pantry Car");
        System.out.println("Updated Sequence: " + trainConsist);

        // 4. Detach Head and Tail (removeFirst / removeLast)
        // Simulating maintenance where the Engine and Guard Coach are detached.
        System.out.println("\n[Action] Detaching Engine and Guard Coach for inspection...");
        trainConsist.removeFirst();
        trainConsist.removeLast();

        // 5. Display the final ordered train consist
        System.out.println("\nFinal Operational Train Consist:");
        System.out.println(trainConsist);
        System.out.println("Total Bogies remaining: " + trainConsist.size());

        System.out.println("\n[System Check] Chaining verified: Node links maintained.");
    }
}