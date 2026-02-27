import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = FileManager.loadUsers("data/users.txt");
        List<Flight> flights = FileManager.loadFlights("data/flights.txt");

        BookingSystem system = new BookingSystem(users, flights, new java.util.ArrayList<>());
        new LoginWindow(users, system);
    }
}
