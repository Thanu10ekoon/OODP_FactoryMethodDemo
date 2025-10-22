/**
 * Concrete Product - Bike
 * Implements bike-specific route calculation
 */
public class Bike implements Transport {
    private static final double BASE_RATE = 75.0; // Rs. 75 base + Rs. 35 per destination level
    private static final double RATE_PER_LEVEL = 35.0;
    
    @Override
    public void calculateRoute() {
        System.out.println("Calculating shortest bike-friendly route...");
    }

    @Override
    public void startRide() {
        System.out.println("Starting your bike ride [BIKE]");
    }
    
    @Override
    public double calculateFare(int destinationIndex) {
        return BASE_RATE + (destinationIndex * RATE_PER_LEVEL);
    }
    
    @Override
    public String getTransportType() {
        return "Bike";
    }
}
