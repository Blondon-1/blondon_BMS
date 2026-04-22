package BusManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class BusManager extends Vehicle implements Bookable, Trackable {
    private String driverName;
    private String busNumber;
    private String routeAssigned;
    protected List<Integer> bookedSeats;

    // Default Constructor
    public BusManager() {
        super();
        this.driverName = "Unknown";
        this.busNumber = "N/A";
        this.routeAssigned = "None";
        this.bookedSeats = new ArrayList<>();
    }

    // Parameterized Constructor
    public BusManager(String vehicleID, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status);
        this.driverName = driverName;
        this.busNumber = busNumber;
        this.routeAssigned = routeAssigned;
        this.bookedSeats = new ArrayList<>();
    }

    // Getters and Setters
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }

    public String getRouteAssigned() { return routeAssigned; }
    public void setRouteAssigned(String routeAssigned) { this.routeAssigned = routeAssigned; }

    // Implement Vehicle methods
    @Override
    public void startVehicle() {
        setStatus("Running");
        System.out.println("Bus " + busNumber + " is starting.");
    }

    @Override
    public void stopVehicle() {
        setStatus("Stopped");
        System.out.println("Bus " + busNumber + " has stopped.");
    }

    @Override
    public double calculateFuelConsumption() {
        // Simple logic for example
        return getCapacity() * 0.15;
    }

    @Override
    public boolean checkAvailability() {
        return bookedSeats.size() < getCapacity();
    }

    @Override
    public void assignRoute(String route) {
        this.routeAssigned = route;
        System.out.println("Route " + route + " assigned to bus " + busNumber);
    }

    @Override
    public void updateLocation(String newLocation) {
        setCurrentLocation(newLocation);
    }

    @Override
    public void performMaintenanceCheck() {
        System.out.println("Performing maintenance check for bus " + busNumber);
    }

    @Override
    public void generateVehicleReport() {
        System.out.println("--- Bus Report ---");
        System.out.println(this.toString());
        System.out.println("Booked Seats: " + bookedSeats.size());
    }

    // Implement Bookable methods
    @Override
    public void bookSeat(int seatNumber) {
        if (!bookedSeats.contains(seatNumber) && seatNumber <= getCapacity() && seatNumber > 0) {
            bookedSeats.add(seatNumber);
            System.out.println("Seat " + seatNumber + " booked successfully.");
        } else {
            System.out.println("Failed to book seat " + seatNumber + ". Already booked or invalid.");
        }
    }

    @Override
    public void cancelBooking(int seatNumber) {
        if (bookedSeats.remove(Integer.valueOf(seatNumber))) {
            System.out.println("Booking for seat " + seatNumber + " cancelled.");
        } else {
            System.out.println("Seat " + seatNumber + " was not booked.");
        }
    }

    @Override
    public double calculateFare() {
        return 10.0; // Base fare
    }

    // Implement Trackable methods
    @Override
    public String trackLocation() {
        return getCurrentLocation();
    }

    @Override
    public void updateStatus(String status) {
        setStatus(status);
    }

    @Override
    public String toString() {
        return super.toString() + "\nBusManager [Driver=" + driverName + ", BusNumber=" + busNumber +
                ", Route=" + routeAssigned + "]";
    }
}
