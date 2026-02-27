
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.event.*;
import java.util.*;

public class AgentDashboard extends JFrame {
    public AgentDashboard(Agent agent, BookingSystem system, List<User> users) {
        setTitle("Agent Dashboard - " + agent.getName());
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(3, 1));

        JButton addFlightBtn = new JButton("Add New Flight");
        JButton createBookingBtn = new JButton("Create Booking for Customer");
        JButton logoutBtn = new JButton("Logout");

        // Add new flight
        addFlightBtn.addActionListener(e -> {
            try {
                String flightNum = JOptionPane.showInputDialog(this, "Flight Number:");
                String airline = JOptionPane.showInputDialog(this, "Airline:");
                String origin = JOptionPane.showInputDialog(this, "Origin:");
                String dest = JOptionPane.showInputDialog(this, "Destination:");
                String dep = JOptionPane.showInputDialog(this, "Departure Time:");
                String arr = JOptionPane.showInputDialog(this, "Arrival Time:");

                int econSeats = Integer.parseInt(JOptionPane.showInputDialog(this, "Economy Seats:"));
                int busSeats = Integer.parseInt(JOptionPane.showInputDialog(this, "Business Seats:"));
                int firstSeats = Integer.parseInt(JOptionPane.showInputDialog(this, "First Class Seats:"));

                double econPrice = Double.parseDouble(JOptionPane.showInputDialog(this, "Economy Price:"));
                double busPrice = Double.parseDouble(JOptionPane.showInputDialog(this, "Business Price:"));
                double firstPrice = Double.parseDouble(JOptionPane.showInputDialog(this, "First Class Price:"));

                HashMap<String, Integer> seats = new HashMap<>();
                seats.put("Economy", econSeats);
                seats.put("Business", busSeats);
                seats.put("First", firstSeats);

                HashMap<String, Double> prices = new HashMap<>();
                prices.put("Economy", econPrice);
                prices.put("Business", busPrice);
                prices.put("First", firstPrice);

                Flight f = new Flight(flightNum, airline, origin, dest, dep, arr, seats, prices);
                system.addFlight(f);
                JOptionPane.showMessageDialog(this, "Flight added successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding flight: " + ex.getMessage());
            }
        });

        // Create booking for customer
        createBookingBtn.addActionListener(e -> {
            String customerUsername = JOptionPane.showInputDialog(this, "Enter Customer Username:");
            User user = users.stream()
                    .filter(u -> u instanceof Customer && u.getUsername().equals(customerUsername))
                    .findFirst().orElse(null);

            if (user == null) {
                JOptionPane.showMessageDialog(this, "Customer not found.");
                return;
            }

            Customer customer = (Customer) user;

            String flightNum = JOptionPane.showInputDialog(this, "Enter Flight Number:");
            Flight flight = system.getFlights().stream()
                    .filter(f -> f.getFlightNumber().equalsIgnoreCase(flightNum))
                    .findFirst().orElse(null);

            if (flight == null) {
                JOptionPane.showMessageDialog(this, "Flight not found.");
                return;
            }

            String name = JOptionPane.showInputDialog(this, "Passenger Name:");
            String passport = JOptionPane.showInputDialog(this, "Passport Number:");
            String dob = JOptionPane.showInputDialog(this, "Date of Birth:");
            String seatClass = JOptionPane.showInputDialog(this, "Seat Class (Economy/Business/First):");

            Passenger p = new Passenger(UUID.randomUUID().toString(), name, passport, dob, "");
            List<Passenger> plist = new ArrayList<>();
            plist.add(p);
            List<String> seats = new ArrayList<>();
            seats.add(seatClass);

            Booking b = system.createBooking(customer, flight, plist, seats);
            Payment pay = new Payment(UUID.randomUUID().toString(), b.generateItinerary(), b.calculateTotalPrice(), "Card");

            if (system.processPayment(pay)) {
                b.confirmBooking();
                FileManager.saveBookings("data/bookings.txt", system.getBookings());
                JOptionPane.showMessageDialog(this, "Booking Confirmed:\n" + b.generateItinerary());
            } else {
                JOptionPane.showMessageDialog(this, "Payment failed.");
            }
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginWindow(users, system);
        });

        panel.add(addFlightBtn);
        panel.add(createBookingBtn);
        panel.add(logoutBtn);

        add(panel);
        setVisible(true);
    }
}


