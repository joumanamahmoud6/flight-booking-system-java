import java.time.LocalDateTime;

public class Payment {
    private String paymentId;
    private String bookingReference;
    private double amount;
    private String method;
    private String status;
    private LocalDateTime transactionDate;

    public Payment(String paymentId, String bookingReference, double amount, String method) {
        this.paymentId = paymentId;
        this.bookingReference = bookingReference;
        this.amount = amount;
        this.method = method;
        this.status = "Pending";
    }

    public boolean processPayment() {
        this.status = "Paid";
        this.transactionDate = LocalDateTime.now();
        return true;
    }

    public boolean validatePaymentDetails() {
        return amount > 0 && method != null && !method.isEmpty();
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    public String getPaymentInfo() {
        return "Payment ID: " + paymentId + ", Status: " + status + ", Method: " + method + ", Amount: " + amount;
    }
}
