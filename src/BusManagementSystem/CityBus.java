package BusManagementSystem;

public class CityBus extends BusManager {
    private int standingCapacity;

    public CityBus() {
        super();
        this.standingCapacity = 20;
    }

    public CityBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                   String currentLocation, String status, String driverName,
                   String busNumber, String routeAssigned, int standingCapacity) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.standingCapacity = standingCapacity;
    }

    public int getStandingCapacity() { return standingCapacity; }
    public void setStandingCapacity(int standingCapacity) { this.standingCapacity = standingCapacity; }

    @Override
    public double calculateFare() {
        return 5.0; // Flat rate for city travel
    }

    @Override
    public void startVehicle() {
        super.startVehicle();
        System.out.println("CityBus specialized sensors activated.");
    }

    @Override
    public void generateVehicleReport() {
        super.generateVehicleReport();
        System.out.println("Standing Capacity: " + standingCapacity);
    }

    @Override
    public String toString() {
        return super.toString() + "\nCityBus [StandingCapacity=" + standingCapacity + "]";
    }
}
