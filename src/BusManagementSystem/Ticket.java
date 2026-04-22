package BusManagementSystem;

public class Ticket {
    private String ticketID;
    private Passenger passenger;
    private BusManager bus;
    private int seatNumber;
    private double price;

    public Ticket() {
        this.ticketID = "";
        this.passenger = new Passenger();
        this.bus = new BusManager();
        this.seatNumber = 0;
        this.price = 0.0;
    }

    public Ticket(String ticketID, Passenger passenger, BusManager bus, int seatNumber, double price) {
        this.ticketID = ticketID;
        this.passenger = passenger;
        this.bus = bus;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    // Getters and Setters
    public String getTicketID() { return ticketID; }
    public void setTicketID(String ticketID) { this.ticketID = ticketID; }

    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }

    public BusManager getBus() { return bus; }
    public void setBus(BusManager bus) { this.bus = bus; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double calculateTicketPrice() {
        return bus.calculateFare();
    }

    @Override
    public String toString() {
        return "Ticket [ID=" + ticketID + ", Passenger=" + passenger.getName() +
                ", Bus=" + bus.getBusNumber() + ", Seat=" + seatNumber + ", Price=" + price + "]";
    }
}
