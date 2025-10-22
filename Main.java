import java.util.Scanner;

/**
 * Transport Booking System - CLI Application
 * Demonstrates the Factory Method Design Pattern
 * 
 * Pattern Components:
 * - Product Interface: Transport
 * - Concrete Products: Car, Bus, Bike
 * - Creator (Abstract Factory): BookingService
 * - Concrete Creators: CarBookingService, BusBookingService, BikeBookingService
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("==========================================");
        System.out.println("   TRANSPORT BOOKING SYSTEM");
        System.out.println("   Factory Method Design Pattern Demo");
        System.out.println("==========================================");
        System.out.println();

        while (running) {
            System.out.println("\n------------------------------------------");
            System.out.println("Select a transport option:");
            System.out.println("------------------------------------------");
            System.out.println("1. [CAR] Book a Car");
            System.out.println("2. [BUS] Book a Bus");
            System.out.println("3. [BIKE] Book a Bike");
            System.out.println("4. [DEMO] Show All Options (Demo)");
            System.out.println("5. [EXIT] Exit");
            System.out.println("------------------------------------------");
            System.out.print("Enter your choice (1-5): ");

            String choice = scanner.nextLine().trim();

            System.out.println();

            switch (choice) {
                case "1":
                    System.out.println("[CAR] CAR BOOKING");
                    System.out.println("=========================================");
                    BookingService carBooking = new CarBookingService();
                    carBooking.bookRide();
                    break;

                case "2":
                    System.out.println("[BUS] BUS BOOKING");
                    System.out.println("=========================================");
                    BookingService busBooking = new BusBookingService();
                    busBooking.bookRide();
                    break;

                case "3":
                    System.out.println("[BIKE] BIKE BOOKING");
                    System.out.println("=========================================");
                    BookingService bikeBooking = new BikeBookingService();
                    bikeBooking.bookRide();
                    break;

                case "4":
                    System.out.println("[DEMO] DEMONSTRATING ALL TRANSPORT OPTIONS");
                    System.out.println("=========================================");
                    System.out.println("Demo Route: Colombo -> Kurunegala (10th destination)");
                    
                    System.out.println("\n[CAR] CAR BOOKING:");
                    System.out.println("-----------------------------------------");
                    BookingService carDemo = new CarBookingService();
                    carDemo.bookRideDemo(9); // Kurunegala is index 9

                    System.out.println("\n[BUS] BUS BOOKING:");
                    System.out.println("-----------------------------------------");
                    BookingService busDemo = new BusBookingService();
                    busDemo.bookRideDemo(9); // Kurunegala is index 9

                    System.out.println("\n[BIKE] BIKE BOOKING:");
                    System.out.println("-----------------------------------------");
                    BookingService bikeDemo = new BikeBookingService();
                    bikeDemo.bookRideDemo(9); // Kurunegala is index 9
                    break;

                case "5":
                    System.out.println("=========================================");
                    System.out.println("Thank you for using Transport Booking System!");
                    System.out.println("Goodbye!");
                    System.out.println("=========================================");
                    running = false;
                    break;

                default:
                    System.out.println("[ERROR] Invalid choice! Please enter a number between 1-5.");
                    break;
            }
        }

        scanner.close();
    }
}
