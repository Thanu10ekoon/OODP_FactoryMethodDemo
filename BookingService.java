import java.util.Scanner;

/**
 * Creator Class (Abstract Factory)
 * Defines the common workflow: book → pay → confirm
 * Subclasses will implement the factory method to create specific transport types
 */
public abstract class BookingService {
    
    // Destinations from Colombo
    private static final String[] DESTINATIONS = {
        "Kelaniya", "Kiribathgoda", "Kadawatha", "Yakkala", "Nittambuwa", 
        "Pasyala", "Warakapola", "Alawwa", "Polgahawela", "Kurunegala", 
        "Ibbagamuwa", "Gokarella", "Malsiripura", "Galewela", "Dambulla"
    };
    
    /**
     * Factory Method - subclasses will override this
     * to create specific transport types
     */
    abstract Transport createTransport();

    /**
     * The common workflow for all transport bookings
     * This is the template that uses the factory method
     */
    public void bookRide() {
        Scanner scanner = new Scanner(System.in);
        Transport t = createTransport();
        
        System.out.println("\nStarting Point: Colombo");
        System.out.println("\nSelect your destination:");
        System.out.println("-----------------------------------------");
        
        for (int i = 0; i < DESTINATIONS.length; i++) {
            System.out.printf("%2d. %s\n", (i + 1), DESTINATIONS[i]);
        }
        System.out.println("-----------------------------------------");
        System.out.print("Enter destination number (1-" + DESTINATIONS.length + "): ");
        
        int choice = -1;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > DESTINATIONS.length) {
                System.out.println("[ERROR] Invalid destination! Defaulting to Kelaniya.");
                choice = 1;
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid input! Defaulting to Kelaniya.");
            choice = 1;
        }
        
        int destinationIndex = choice - 1;
        String destination = DESTINATIONS[destinationIndex];
        double fare = t.calculateFare(destinationIndex);
        
        System.out.println("\n-----------------------------------------");
        System.out.println("Route: Colombo -> " + destination);
        t.calculateRoute();
        System.out.println("\nFare Calculation:");
        System.out.println("  Transport Type: " + t.getTransportType());
        System.out.println("  Distance Level: " + (destinationIndex + 1));
        System.out.printf("  Total Fare: Rs. %.2f\n", fare);
        System.out.println("-----------------------------------------");
        System.out.printf("Payment successful [PAYMENT OK] - Rs. %.2f paid\n", fare);
        t.startRide();
        System.out.println("Booking confirmed [CONFIRMED]");
    }
    
    /**
     * Automated booking for demo purposes (without user input)
     */
    public void bookRideDemo(int destinationIndex) {
        Transport t = createTransport();
        
        if (destinationIndex < 0 || destinationIndex >= DESTINATIONS.length) {
            destinationIndex = 0;
        }
        
        String destination = DESTINATIONS[destinationIndex];
        double fare = t.calculateFare(destinationIndex);
        
        System.out.println("Route: Colombo -> " + destination);
        t.calculateRoute();
        System.out.printf("Total Fare: Rs. %.2f\n", fare);
        System.out.printf("Payment successful [PAYMENT OK] - Rs. %.2f paid\n", fare);
        t.startRide();
        System.out.println("Booking confirmed [CONFIRMED]");
    }
}
