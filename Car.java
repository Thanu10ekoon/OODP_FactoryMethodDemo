/**
 * Concrete Product - Car
 * Implements car-specific route calculation
 */
public class Car implements Transport {
    private static final double BASE_RATE = 100.0; // Rs. 100 base + Rs. 50 per destination level
    private static final double RATE_PER_LEVEL = 50.0;
    
    @Override
    public void calculateRoute() {
        System.out.println("Calculating fastest car route via highways...");
    }

    @Override
    public void startRide() {
        System.out.println("Starting your car ride [CAR]");
    }
    
    @Override
    public double calculateFare(int destinationIndex) {
        return BASE_RATE + (destinationIndex * RATE_PER_LEVEL);
    }
    
    @Override
    public String getTransportType() {
        return "Car";
    }
}
