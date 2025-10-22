/**
 * Concrete Product - Bus
 * Implements bus-specific route calculation
 */
public class Bus implements Transport {
    private static final double BASE_RATE = 50.0; // Rs. 50 base + Rs. 25 per destination level
    private static final double RATE_PER_LEVEL = 25.0;
    
    @Override
    public void calculateRoute() {
        System.out.println("Calculating route with bus stops...");
    }

    @Override
    public void startRide() {
        System.out.println("Starting your bus ride [BUS]");
    }
    
    @Override
    public double calculateFare(int destinationIndex) {
        return BASE_RATE + (destinationIndex * RATE_PER_LEVEL);
    }
    
    @Override
    public String getTransportType() {
        return "Bus";
    }
}
