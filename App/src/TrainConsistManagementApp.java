import java.util.ArrayList;
import java.util.List;

/**
 * TrainConsistManagementApp - Railway Management System
 * Use Case 1: Initialize Train and Display Consist Summary
 * This class serves as the single entry point and demonstrates basic list initialization.
 * * @author Train Manager
 * @version 1.0
 */
public class TrainConsistManagementApp {

    /**
     * The main method is the entry point of the application.
     * It initializes the train consist and displays the startup message.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // 1. Print Welcome Message
        System.out.println("=== Train Consist Management App ===");
        System.out.println("System Initialized...\n");

        // 2. Initialize an empty List using ArrayList (Dynamic Collection)
        // We use the List interface to store our bogies (represented as Strings for now).
        List<String> trainConsist = new ArrayList<>();

        // 3. Display Initial Bogie Count
        // .size() is a method of the List interface used to get the number of elements.
        System.out.println("Initial Train State:");
        System.out.println("Total Bogies Attached: " + trainConsist.size());

        System.out.println("\nReady for consist composition...");
    }
}
