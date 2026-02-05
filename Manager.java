package competitorapp;

import java.sql.*;
import java.util.Scanner;

/**
 * Manager class handles the main application flow
 * Manages database connections, user interaction, and report generation
 * 
 * @author Student
 * @version 1.0
 */
public class Manager {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/CompetitionDB";
    private static final String DB_USER = "root";  // Change as needed
    private static final String DB_PASSWORD = "";  // Change as needed
    
    private Connection connection;
    private CompetitorList competitorList;
    private Scanner scanner;
    
    /**
     * Constructor initializes the manager
     */
    public Manager() {
        competitorList = new CompetitorList();
        scanner = new Scanner(System.in);
    }
    
    /**
     * Connect to the database
     * @return true if connection successful, false otherwise
     */
    public boolean connectToDatabase() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establish connection
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("✓ Successfully connected to database");
            return true;
            
        } catch (ClassNotFoundException e) {
            System.err.println("✗ MySQL JDBC Driver not found");
            System.err.println("Please ensure mysql-connector-java is in your classpath");
            return false;
            
        } catch (SQLException e) {
            System.err.println("✗ Failed to connect to database");
            System.err.println("Error: " + e.getMessage());
            System.err.println("\nPlease check:");
            System.err.println("1. MySQL server is running");
            System.err.println("2. Database 'CompetitionDB' exists");
            System.err.println("3. Username and password are correct");
            return false;
        }
    }
    
    /**
     * Close database connection
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection: " + e.getMessage());
        }
    }
    
    /**
     * Initialize database with sample data
     */
    public void initializeDatabase() {
        try {
            // Create sample competitors
            Name name1 = new Name("Alice", "Green");
            int[] scores1 = {4, 3, 5, 2, 4};
            Competitor comp1 = new Competitor(200, name1, Competitor.BEGINNER, "USA", scores1);
            
            Name name2 = new Name("Bob", "Brown");
            int[] scores2 = {3, 4, 4, 5, 4};
            Competitor comp2 = new Competitor(201, name2, Competitor.INTERMEDIATE, "UK", scores2);
            
            Name name3 = new Name("Carol", "White");
            int[] scores3 = {5, 5, 4, 4, 5};
            Competitor comp3 = new Competitor(202, name3, Competitor.ADVANCED, "Canada", scores3);
            
            Name name4 = new Name("David", "Black");
            int[] scores4 = {4, 4, 5, 5, 4};
            Competitor comp4 = new Competitor(203, name4, Competitor.ADVANCED, "Australia", scores4);
            
            // Save to database
            comp1.saveToDatabase(connection);
            comp2.saveToDatabase(connection);
            comp3.saveToDatabase(connection);
            comp4.saveToDatabase(connection);
            
            System.out.println("✓ Sample data initialized successfully");
            
        } catch (SQLException e) {
            System.err.println("Error initializing data: " + e.getMessage());
        }
    }
    
    /**
     * Load all competitors from database
     */
    public void loadCompetitors() {
        try {
            competitorList.loadFromDatabase(connection);
            System.out.println("✓ Loaded " + competitorList.getCompetitorCount() + " competitors from database");
        } catch (SQLException e) {
            System.err.println("✗ Error loading competitors: " + e.getMessage());
        }
    }
    
    /**
     * Generate and display the full report
     */
    public void generateReport() {
        String report = competitorList.generateReport();
        System.out.println(report);
    }
    
    /**
     * Interactive menu for user to search competitor by ID
     */
    public void searchCompetitorMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("COMPETITOR SEARCH");
            System.out.println("=".repeat(50));
            System.out.print("Enter Competitor ID (or 0 to return to main menu): ");
            
            try {
                int id = Integer.parseInt(scanner.nextLine().trim());
                
                if (id == 0) {
                    break;
                }
                
                Competitor competitor = competitorList.findCompetitorByID(id);
                
                if (competitor != null) {
                    System.out.println("\n✓ Competitor found:");
                    System.out.println(competitor.getShortDetails());
                } else {
                    System.out.println("\n✗ No competitor found with ID: " + id);
                }
                
            } catch (NumberFormatException e) {
                System.out.println("\n✗ Invalid input. Please enter a valid number.");
            }
        }
    }
    
    /**
     * Display main menu and handle user choices
     */
    public void displayMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("COMPETITION MANAGEMENT SYSTEM");
            System.out.println("=".repeat(50));
            System.out.println("1. Load competitors from database");
            System.out.println("2. Generate full report");
            System.out.println("3. Search competitor by ID");
            System.out.println("4. View top performer");
            System.out.println("5. Initialize sample data");
            System.out.println("0. Exit");
            System.out.println("=".repeat(50));
            System.out.print("Enter your choice: ");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1:
                        loadCompetitors();
                        break;
                    case 2:
                        generateReport();
                        break;
                    case 3:
                        searchCompetitorMenu();
                        break;
                    case 4:
                        Competitor top = competitorList.getTopPerformer();
                        if (top != null) {
                            System.out.println("\nTop Performer:");
                            System.out.println(top.getFullDetails());
                        } else {
                            System.out.println("\nNo competitors loaded.");
                        }
                        break;
                    case 5:
                        initializeDatabase();
                        break;
                    case 0:
                        System.out.println("\nThank you for using Competition Management System!");
                        return;
                    default:
                        System.out.println("\n✗ Invalid choice. Please try again.");
                }
                
            } catch (NumberFormatException e) {
                System.out.println("\n✗ Invalid input. Please enter a number.");
            }
        }
    }
    
    /**
     * Main method to run the application
     */
    public static void main(String[] args) {
        Manager manager = new Manager();
        
        System.out.println("=".repeat(50));
        System.out.println("COMPETITION MANAGEMENT SYSTEM");
        System.out.println("=".repeat(50));
        
        if (manager.connectToDatabase()) {
            manager.displayMenu();
            manager.closeConnection();
        } else {
            System.out.println("\nCannot start application without database connection.");
        }
        
        manager.scanner.close();
    }
}
