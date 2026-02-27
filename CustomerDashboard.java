

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CustomerDashboard extends JFrame {
    public CustomerDashboard(Customer customer, BookingSystem system, List<User> users) {
        setTitle("Customer Dashboard - " + customer.getName());
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1));

        JButton searchBtn = new JButton("Search Flights");
        JButton viewBtn = new JButton("View Bookings");
        JButton createBookingBtn = new JButton("Create Booking");
        JButton logoutBtn = new JButton("Logout");

        
        searchBtn.addActionListener(e -> {
            String message = "Available flights:\n";
            for (Flight f : system.getFlights()) {
                message += f.getFlightSummary() + "\n";
            }
            JOptionPane.showMessageDialog(this, message, "Flights", JOptionPane.INFORMATION_MESSAGE);
        });

        viewBtn.addActionListener(e -> {
            StringBuilder bookings = new StringBuilder("Your Bookings:\n");
            for (Booking b : system.getBookings()) {
                if (b.getCustomer().getUsername().equals(customer.getUsername())) {
                    bookings.append(b.generateItinerary()).append("\n\n");
                }
            }
            JOptionPane.showMessageDialog(this, bookings.length() > 15 ? bookings.toString() : "No bookings yet.");
        });

        createBookingBtn.addActionListener(e -> {
    String flightNum = JOptionPane.showInputDialog(this, "Enter Flight Number:");
    Flight selected = null;
    for (Flight f : system.getFlights()) {
        if (f.getFlightNumber().equalsIgnoreCase(flightNum)) {
            selected = f;
            break;
        }
    }

    if (selected == null) {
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

    Booking b = system.createBooking(customer, selected, plist, seats);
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

        panel.add(searchBtn);
        panel.add(viewBtn);
        panel.add(createBookingBtn);
        panel.add(logoutBtn);

        add(panel);
        setVisible(true);
    }
}


