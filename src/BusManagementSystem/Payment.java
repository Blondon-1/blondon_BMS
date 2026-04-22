package BusManagementSystem;

public class Payment {
    private String paymentID;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {
        this.paymentID = "";
        this.amount = 0.0;
        this.paymentMethod = "Cash";
        this.paymentStatus = "Pending";
    }

    public Payment(String paymentID, double amount, String paymentMethod, String paymentStatus) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    // Getters and Setters
    public String getPaymentID() { return paymentID; }
    public void setPaymentID(String paymentID) { this.paymentID = paymentID; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public void processPayment() {
        this.paymentStatus = "Completed";
        System.out.println("Payment of $" + amount + " processed via " + paymentMethod);
    }

    @Override
    public String toString() {
        return "Payment [ID=" + paymentID + ", Amount=" + amount + ", Method=" + paymentMethod + ", Status=" + paymentStatus + "]";
    }
}
