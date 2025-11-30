/**
 * PROG2004 Assessment 2 - Theme Park Management System
 * Student: Ziheng Huo
 * Project: Zhuo-A2
 *
 * This class demonstrates all parts of the assignment:
 * - Part 1: Class hierarchy and inheritance
 * - Part 2: Interface and abstraction
 * - Part 3: Queue management for waiting visitors
 * - Part 4: LinkedList for ride history with sorting
 * - Part 5: Running ride cycles
 * - Part 6: File output
 * - Part 7: File input
 */
public class AssignmentTwo {

    /**
     * Main method that runs all demonstration parts
     */
    public static void main(String[] args) {
        System.out.println("=== PROG2004 Assessment 2 - Theme Park Management System ===");
        System.out.println("Student: Ziheng Huo");
        System.out.println("Project: Zhuo-A2");
        System.out.println();

        // Execute all parts in sequence
        testBasicClasses();
        testInterfaceImplementation();
        partThree();
        partFourA();
        partFourB();
        partFive();
        partSix();
        partSeven();

        System.out.println("=== All Parts Completed Successfully! ===");
    }

    /**
     * Part 1: Demonstrates basic class creation and inheritance
     */
    public static void testBasicClasses() {
        System.out.println("=== Part 1: Basic Classes and Inheritance ===");

        // Create employee
        Employee emp1 = new Employee("John Smith", 28, "Male", "E001", "Ride Operations");
        System.out.println("Created Employee: " + emp1);

        // Create visitor
        Visitor vis1 = new Visitor("Alice Johnson", 25, "Female", "V001", true);
        System.out.println("Created Visitor: " + vis1);

        // Create ride
        Ride rollerCoaster = new Ride("Thunder Bolt", "Roller Coaster", emp1, 4);
        System.out.println("Created Ride: " + rollerCoaster);

        System.out.println("=== Part 1 Completed ===");
        System.out.println();
    }

    /**
     * Part 2: Demonstrates interface implementation
     */
    public static void testInterfaceImplementation() {
        System.out.println("=== Part 2: Interface Implementation ===");

        // Create employee and visitor
        Employee operator = new Employee("Sarah Wilson", 32, "Female", "E002", "Water Rides");
        Visitor visitor1 = new Visitor("Mike Brown", 30, "Male", "V002", false);

        // Create ride implementing the interface
        Ride waterRide = new Ride("Splash Mountain", "Water Ride", operator, 6);

        // Test interface implementation
        System.out.println("Ride object implements RideInterface: " + (waterRide instanceof RideInterface));
        System.out.println("Ride Details: " + waterRide);

        System.out.println("=== Part 2 Completed ===");
        System.out.println();
    }

    /**
     * Part 3: Demonstrates queue management for waiting visitors
     */
    public static void partThree() {
        System.out.println("=== Part 3: Queue Management ===");

        Employee operator = new Employee("David Chen", 29, "Male", "E003", "Roller Coaster Operations");
        Ride rollerCoaster = new Ride("Dragon Coaster", "Roller Coaster", operator, 4);
        System.out.println("Created Ride: " + rollerCoaster);

        // Create visitors
        Visitor[] visitors = {
                new Visitor("Alice Zhang", 22, "Female", "V101", true),
                new Visitor("Bob Wang", 25, "Male", "V102", false),
                new Visitor("Carol Li", 19, "Female", "V103", true),
                new Visitor("David Liu", 30, "Male", "V104", false),
                new Visitor("Eva Zhao", 27, "Female", "V105", true)
        };

        // Add visitors to queue
        System.out.println("Adding visitors to queue:");
        for (Visitor visitor : visitors) {
            rollerCoaster.addVisitorToQueue(visitor);
        }

        // Print queue
        System.out.println("\nCurrent waiting queue:");
        rollerCoaster.printQueue();

        // Remove one visitor
        System.out.println("\nRemoving one visitor from queue:");
        rollerCoaster.removeVisitorFromQueue();

        // Print queue after removal
        System.out.println("\nQueue after removal:");
        rollerCoaster.printQueue();

        System.out.println("=== Part 3 Completed ===");
        System.out.println();
    }

    /**
     * Part 4A: Demonstrates ride history management with LinkedList
     */
    public static void partFourA() {
        System.out.println("=== Part 4A: Ride History Management ===");

        Employee operator = new Employee("Lisa Wang", 31, "Female", "E004", "Historical Rides");
        Ride carousel = new Ride("Magic Carousel", "Carousel", operator, 8);
        System.out.println("Created Ride: " + carousel);

        // Create visitors
        Visitor[] visitors = {
                new Visitor("Tom Chen", 35, "Male", "V201", false),
                new Visitor("Grace Wu", 28, "Female", "V202", true),
                new Visitor("Henry Zhang", 42, "Male", "V203", false),
                new Visitor("Ivy Liu", 23, "Female", "V204", true),
                new Visitor("Jack Zhao", 19, "Male", "V205", false)
        };

        // Add visitors to history
        System.out.println("Adding visitors to ride history:");
        for (Visitor visitor : visitors) {
            carousel.addVisitorToHistory(visitor);
        }

        // Check visitor in history
        System.out.println("\nChecking visitor in history:");
        carousel.checkVisitorFromHistory(visitors[0]);
        carousel.checkVisitorFromHistory(new Visitor("Unknown", 0, "Unknown", "V999", false));

        // Get visitor count
        System.out.println("\nVisitor count in history:");
        carousel.numberOfVisitors();

        // Print ride history
        System.out.println("\nRide history:");
        carousel.printRideHistory();

        System.out.println("=== Part 4A Completed ===");
        System.out.println();
    }

    /**
     * Part 4B: Demonstrates sorting ride history using Comparator
     */
    public static void partFourB() {
        System.out.println("=== Part 4B: Sorting Ride History ===");

        Employee operator = new Employee("Mike Brown", 33, "Male", "E005", "All Rides");
        Ride ferrisWheel = new Ride("Sky Wheel", "Ferris Wheel", operator, 6);
        System.out.println("Created Ride: " + ferrisWheel);

        // Create visitors with duplicate names for sorting test
        Visitor[] visitors = {
                new Visitor("Alice Wang", 25, "Female", "V301", true),
                new Visitor("Charlie Li", 30, "Male", "V302", false),
                new Visitor("Bob Zhang", 22, "Male", "V303", true),
                new Visitor("Alice Wang", 20, "Female", "V304", false),
                new Visitor("David Liu", 35, "Male", "V305", false)
        };

        // Add visitors to history
        System.out.println("Adding visitors to ride history:");
        for (Visitor visitor : visitors) {
            ferrisWheel.addVisitorToHistory(visitor);
        }

        // Print unsorted history
        System.out.println("\nUnsorted ride history:");
        ferrisWheel.printRideHistory();

        // Sort history
        System.out.println("\nSorting ride history:");
        VisitorComparator comparator = new VisitorComparator();
        ferrisWheel.sortRideHistory(comparator);

        // Print sorted history
        System.out.println("\nSorted ride history:");
        ferrisWheel.printRideHistory();

        System.out.println("=== Part 4B Completed ===");
        System.out.println();
    }

    /**
     * Part 5: Demonstrates running ride cycles
     */
    public static void partFive() {
        System.out.println("=== Part 5: Running Ride Cycles ===");

        Employee operator = new Employee("Emma Davis", 26, "Female", "E006", "Adventure Rides");
        Ride adventureRide = new Ride("Jungle Adventure", "Adventure Ride", operator, 3);
        System.out.println("Created Ride: " + adventureRide);

        // Create visitors
        Visitor[] visitors = {
                new Visitor("Oliver Brown", 18, "Male", "V401", false),
                new Visitor("Sophia Wilson", 21, "Female", "V402", true),
                new Visitor("Liam Miller", 24, "Male", "V403", false),
                new Visitor("Emma Taylor", 19, "Female", "V404", true),
                new Visitor("Noah Anderson", 22, "Male", "V405", false),
                new Visitor("Ava Thomas", 20, "Female", "V406", true),
                new Visitor("William Martin", 25, "Male", "V407", false),
                new Visitor("Isabella White", 23, "Female", "V408", true),
                new Visitor("James Harris", 27, "Male", "V409", false),
                new Visitor("Mia Clark", 26, "Female", "V410", true)
        };

        // Add visitors to queue
        System.out.println("Adding 10 visitors to queue:");
        for (Visitor visitor : visitors) {
            adventureRide.addVisitorToQueue(visitor);
        }

        // Print initial queue
        System.out.println("\nInitial waiting queue:");
        adventureRide.printQueue();

        // Run first cycle
        System.out.println("\nRunning first ride cycle:");
        adventureRide.runOneCycle();

        // Print queue after first cycle
        System.out.println("\nQueue after first cycle:");
        adventureRide.printQueue();

        // Print history after first cycle
        System.out.println("\nHistory after first cycle:");
        adventureRide.printRideHistory();

        // Run second cycle
        System.out.println("\nRunning second ride cycle:");
        adventureRide.runOneCycle();

        // Print final queue
        System.out.println("\nFinal queue:");
        adventureRide.printQueue();

        System.out.println("=== Part 5 Completed ===");
        System.out.println();
    }

    /**
     * Part 6: Demonstrates file output
     */
    public static void partSix() {
        System.out.println("=== Part 6: File Output ===");

        Employee operator = new Employee("Robert Green", 34, "Male", "E007", "Data Management");
        Ride dataRide = new Ride("Data Express", "Simulation Ride", operator, 5);
        System.out.println("Created Ride: " + dataRide);

        // Create visitors
        Visitor[] visitors = {
                new Visitor("Daniel Kim", 29, "Male", "V501", true),
                new Visitor("Sarah Park", 26, "Female", "V502", false),
                new Visitor("Kevin Lee", 31, "Male", "V503", true),
                new Visitor("Jessica Yang", 24, "Female", "V504", false),
                new Visitor("Brian Wu", 27, "Male", "V505", true)
        };

        // Add visitors to history
        System.out.println("Adding visitors to ride history:");
        for (Visitor visitor : visitors) {
            dataRide.addVisitorToHistory(visitor);
        }

        // Export to file
        System.out.println("\nExporting ride history to file:");
        dataRide.exportRideHistory("ride_history.txt");

        System.out.println("=== Part 6 Completed ===");
        System.out.println();
    }

    /**
     * Part 7: Demonstrates file input
     */
    public static void partSeven() {
        System.out.println("=== Part 7: File Input ===");

        Employee operator = new Employee("Jennifer Blue", 30, "Female", "E008", "Import Operations");
        Ride importRide = new Ride("Import Adventure", "Virtual Ride", operator, 4);
        System.out.println("Created Ride: " + importRide);

        // Import from file
        System.out.println("Importing ride history from file:");
        importRide.importRideHistory("ride_history.txt");

        // Verify imported data
        System.out.println("\nVerifying imported data:");
        importRide.numberOfVisitors();

        // Print imported history
        System.out.println("\nImported ride history:");
        importRide.printRideHistory();

        System.out.println("=== Part 7 Completed ===");
        System.out.println();
    }
}