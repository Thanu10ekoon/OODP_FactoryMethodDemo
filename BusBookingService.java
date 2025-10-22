/**
 * Concrete Creator - Bus Booking
 * Implements the factory method to create Bus objects
 */
public class BusBookingService extends BookingService {
    @Override
    Transport createTransport() {
        return new Bus();
    }
}
