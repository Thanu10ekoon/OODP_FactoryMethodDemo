/**
 * Concrete Creator - Bike Booking
 * Implements the factory method to create Bike objects
 */
public class BikeBookingService extends BookingService {
    @Override
    Transport createTransport() {
        return new Bike();
    }
}
