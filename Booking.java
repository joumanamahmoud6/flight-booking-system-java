import java.util.ArrayList;

public class Booking {
    private String bookingReference;
    private Customer customer;
    private Flight flight;
    private ArrayList<Passenger> passengers;
    private ArrayList<String> seatSelections;
    private String status; 
    private String paymentStatus; 

    public Booking(String bookingReference, Customer customer, Flight flight) {
        this.bookingReference = bookingReference;
        this.customer = customer;
        this.flight = flight;
        this.passengers = new ArrayList<>();
        this.seatSelections = new ArrayList<>();
        this.status = "Reserved";
        this.paymentStatus = "Pending";
    }

    public void addPassenger(Passenger p, String seatClass) {
        passengers.add(p);
        seatSelections.add(seatClass);
        flight.reserveSeat(seatClass);
    }
    
    public Customer getCustomer(){
        return customer;
     }
     
    public double calculateTotalPrice() {
        double total = 0.0;
        for (String seat : seatSelections) {
            total += flight.calculatePrice(seat);
        }
        return total;
    }

    public void confirmBooking() {
        this.status = "Confirmed";
        this.paymentStatus = "Paid";
    }

    public void cancelBooking() {
        this.status = "Cancelled";
    }

    public String generateItinerary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Booking Ref: ").append(bookingReference).append("\n");
        sb.append("Customer: ").append(customer.getName()).append("\n");
        sb.append("Flight: ").append(flight.getFlightSummary()).append("\n");
        sb.append("Passengers:\n");
        for (Passenger p : passengers) {
            sb.append("- ").append(p.getPassengerDetails()).append("\n");
        }
        sb.append("Total Price: ").append(calculateTotalPrice()).append("\n");
        sb.append("Status: ").append(status).append("\n");
        return sb.toString();
    }
}
