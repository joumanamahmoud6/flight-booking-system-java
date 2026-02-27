import java.util.*;

public class BookingSystem {
    private List<User> users;
    private List<Flight> flights;
    private List<Booking> bookings;

    public BookingSystem(List<User> users, List<Flight> flights, List<Booking> bookings) {
        this.users = users;
        this.flights = flights;
        this.bookings = bookings;
    }

    public List<Flight> searchFlights(String origin, String destination, String date) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : flights) {
            if (f.getFlightSummary().contains(origin) && f.getFlightSummary().contains(destination)) {
                result.add(f);
            }
        }
        return result;
    }

    public Booking createBooking(Customer customer, Flight flight, List<Passenger> passengers, List<String> seatClasses) {
        String ref = UUID.randomUUID().toString();
        Booking booking = new Booking(ref, customer, flight);
        for (int i = 0; i < passengers.size(); i++) {
            booking.addPassenger(passengers.get(i), seatClasses.get(i));
        }
        bookings.add(booking);
        customer.addBookingReference(ref);
        return booking;
    }

    public boolean processPayment(Payment payment) {
        if (payment.validatePaymentDetails()) {
            return payment.processPayment();
        }
        return false;
    }

    public void generateTicket(Booking booking) {
        System.out.println("=== E-TICKET ===");
        System.out.println(booking.generateItinerary());
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    public void addFlight(Flight flight) {
        flights.add(flight);
    }
}
