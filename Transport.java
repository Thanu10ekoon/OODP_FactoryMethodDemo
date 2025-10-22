/**
 * Product Interface
 * All rides share common behavior
 */
public interface Transport {
    void calculateRoute();
    void startRide();
    double calculateFare(int destinationIndex);
    String getTransportType();
}
