import java.util.ArrayList;

public class Customer extends User {
    private String customerId;
    private String address;
    private ArrayList<String> bookingHistory;

    public Customer(String userId, String username, String password, String name,
                    String email, String contactInfo, String customerId, String address) {
        super(userId, username, password, name, email, contactInfo);
        this.customerId = customerId;
        this.address = address;
        this.bookingHistory = new ArrayList<>();
    }

    public void addBookingReference(String ref) {
        bookingHistory.add(ref);
    }

    public ArrayList<String> getBookingHistory() {
        return bookingHistory;
    }

    public String getCustomerId() {
      return customerId;
    }


    public void showMenu() {
        System.out.println("=== Customer Menu ===");
        System.out.println("1. Search Flights");
        System.out.println("2. Create Booking");
        System.out.println("3. View My Bookings");
        System.out.println("4. Cancel Booking");
        System.out.println("5. Logout");
    }
}
