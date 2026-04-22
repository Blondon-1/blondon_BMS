package BusManagementSystem;

public class LuxuryBus extends BusManager {
    private String entertainmentSystem;

    public LuxuryBus() {
        super();
        this.entertainmentSystem = "LED Screens + Noise Cancelling Headphones";
    }

    public LuxuryBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status, String driverName,
                     String busNumber, String routeAssigned, String entertainmentSystem) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.entertainmentSystem = entertainmentSystem;
    }

    public String getEntertainmentSystem() { return entertainmentSystem; }
    public void setEntertainmentSystem(String entertainmentSystem) { this.entertainmentSystem = entertainmentSystem; }

    @Override
    public double calculateFare() {
        return 50.0; // Luxury pricing
    }

    @Override
    public void startVehicle() {
        System.out.println("LuxuryBus: Initializing climate control and ambient lighting.");
        super.startVehicle();
    }

    @Override
    public boolean checkAvailability() {
        // Luxury buses require 2 seats buffer for comfort
        return (getCapacity() - bookedSeats.size()) > 2;
    }

    @Override
    public String toString() {
        return super.toString() + "\nLuxuryBus [Entertainment=" + entertainmentSystem + "]";
    }
}
