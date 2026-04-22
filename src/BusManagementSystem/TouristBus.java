package BusManagementSystem;

public class TouristBus extends BusManager {
    private String guideName;

    public TouristBus() {
        super();
        this.guideName = "No Guide Assigned";
    }

    public TouristBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned, String guideName) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.guideName = guideName;
    }

    public String getGuideName() { return guideName; }
    public void setGuideName(String guideName) { this.guideName = guideName; }

    @Override
    public double calculateFare() {
        return 35.0; // Includes tour guide fee
    }

    @Override
    public void startVehicle() {
        super.startVehicle();
        System.out.println("Guide " + guideName + " is greeting the passengers.");
    }

    @Override
    public void generateVehicleReport() {
        super.generateVehicleReport();
        System.out.println("Tour Guide: " + guideName);
    }

    @Override
    public String toString() {
        return super.toString() + "\nTouristBus [Guide=" + guideName + "]";
    }
}
