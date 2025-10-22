/**
 * Concrete Creator - Car Booking
 * Implements the factory method to create Car objects
 */
public class CarBookingService extends BookingService {
    @Override
    Transport createTransport() {
        return new Car();
    }
}
