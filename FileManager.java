import java.io.*;
import java.util.*;

public class FileManager {

    public static List<User> loadUsers(String path) {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while((line = br.readLine()) != null) {
                System.out.println("loaded user line "+line);
                String[] parts = line.split(",");
                String role = parts[0];
                if (role.equals("Customer")) {
                    users.add(new Customer(parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7], parts[8]));
                } else if (role.equals("Agent")) {
                    users.add(new Agent(parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]));
                } else if (role.equals("Admin") ||role.equals("Administrator") ) {
                    users.add(new Administrator(parts[1], parts[2], parts[3], parts[4], parts[5], parts[6], parts[7]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
        return users;
    }
       public static List<Flight> loadFlights(String path) {
    List<Flight> flights = new ArrayList<>();
    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue; 
            String[] parts = line.split(",");
            if (parts.length < 12) {
                System.out.println("Invalid flight line skipped: " + line);
                continue; 
            }

            HashMap<String, Integer> seats = new HashMap<>();
            seats.put("Economy", Integer.parseInt(parts[6]));
            seats.put("Business", Integer.parseInt(parts[7]));
            seats.put("First", Integer.parseInt(parts[8]));

            HashMap<String, Double> prices = new HashMap<>();
            prices.put("Economy", Double.parseDouble(parts[9]));
            prices.put("Business", Double.parseDouble(parts[10]));
            prices.put("First", Double.parseDouble(parts[11]));

            Flight f = new Flight(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], seats, prices);
            flights.add(f);
        }
    } catch (IOException e) {
        System.out.println("Error loading flights: " + e.getMessage());
    }
    return flights;
}


    public static void saveBookings(String path, List<Booking> bookings) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
            for (Booking b : bookings) {
                pw.println(b.generateItinerary().replace("\n", " | "));
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public static void saveUsers(String path, List<User> users) {
    try (PrintWriter pw = new PrintWriter(new FileWriter(path))) {
        for (User u : users) {
            if (u instanceof Customer c) {
                pw.println("Customer," + c.getUserId() + "," + c.getUsername() + "," + c.getPassword() + ","
                        + c.getName() + "," + c.getEmail() + "," + c.getContactInfo() + "," + c.getCustomerId()  );
            } else if (u instanceof Agent a) {
                pw.println("Agent," + a.getUserId() + "," + a.getUsername() + "," + a.getPassword() + ","
                        + a.getName() + "," + a.getEmail() + "," + a.getContactInfo() + "," + a.getAgentId() );
            } else if (u instanceof Administrator a) {
                pw.println("Admin," + a.getUserId() + "," + a.getUsername() + "," + a.getPassword() + ","
                        + a.getName() + "," + a.getEmail() + "," + a.getContactInfo() + "," + a.getAdminId() );
            }
        }
    } catch (IOException e) {
        System.out.println("Error saving users: " + e.getMessage());
    }
}

}
