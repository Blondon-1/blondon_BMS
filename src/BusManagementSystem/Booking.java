package BusManagementSystem;

import java.util.Date;

public class Booking {
    private String bookingID;
    private Passenger passenger;
    private Ticket ticket;
    private Date bookingDate;
    private String status;

    public Booking() {
        this.bookingID = "";
        this.passenger = new Passenger();
        this.ticket = new Ticket();
        this.bookingDate = new Date();
        this.status = "Pending";
    }

    public Booking(String bookingID, Passenger passenger, Ticket ticket, Date bookingDate, String status) {
        this.bookingID = bookingID;
        this.passenger = passenger;
        this.ticket = ticket;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters and Setters
    public String getBookingID() { return bookingID; }
    public void setBookingID(String bookingID) { this.bookingID = bookingID; }

    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }

    public Ticket getTicket() { return ticket; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }

    public Date getBookingDate() { return bookingDate; }
    public void setBookingDate(Date bookingDate) { this.bookingDate = bookingDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void confirmBooking() {
        this.status = "Confirmed";
        System.out.println("Booking " + bookingID + " confirmed.");
    }

    public void cancelBooking() {
        this.status = "Cancelled";
        System.out.println("Booking " + bookingID + " cancelled.");
    }

    @Override
    public String toString() {
        return "Booking [ID=" + bookingID + ", Passenger=" + passenger.getName() +
                ", Status=" + status + ", Date=" + bookingDate + "]";
    }
}
