import java.util.HashMap;

public class Flight {
    private String flightNumber;
    private String airline;
    private String origin;
    private String destination;
    private String departureTime;
    private String arrivalTime;

    // Seat class: Economy, Business, First
    private HashMap<String, Integer> availableSeats;
    private HashMap<String, Double> prices;

    public Flight(String flightNumber, String airline, String origin, String destination,
                  String departureTime, String arrivalTime,
                  HashMap<String, Integer> availableSeats,
                  HashMap<String, Double> prices) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.availableSeats = availableSeats;
        this.prices = prices;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public boolean checkAvailability(String seatClass) {
        return availableSeats.getOrDefault(seatClass, 0) > 0;
    }

    public void reserveSeat(String seatClass) {
        if (checkAvailability(seatClass)) {
            availableSeats.put(seatClass, availableSeats.get(seatClass) - 1);
        }
    }

    public double calculatePrice(String seatClass) {
        return prices.getOrDefault(seatClass, 0.0);
    }

    public String getFlightSummary() {
        return flightNumber + " | " + origin + " -> " + destination + " | " +
                departureTime + " - " + arrivalTime;
    }

    public void updateSchedule(String newDeparture, String newArrival) {
        this.departureTime = newDeparture;
        this.arrivalTime = newArrival;
    }
}
