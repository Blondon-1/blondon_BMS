package BusManagementSystem;

public abstract class Vehicle {
    private String vehicleID;
    private String vehicleName;
    private int capacity;
    private String fuelType;
    private String currentLocation;
    private String status;

    // Default Constructor
    public Vehicle() {
        this.vehicleID = "";
        this.vehicleName = "";
        this.capacity = 0;
        this.fuelType = "";
        this.currentLocation = "Garage";
        this.status = "Idle";
    }

    // Parameterized Constructor
    public Vehicle(String vehicleID, String vehicleName, int capacity, String fuelType, String currentLocation, String status) {
        this.vehicleID = vehicleID;
        this.vehicleName = vehicleName;
        this.capacity = capacity;
        this.fuelType = fuelType;
        this.currentLocation = currentLocation;
        this.status = status;
    }

    // Getters and Setters
    public String getVehicleID() { return vehicleID; }
    public void setVehicleID(String vehicleID) { this.vehicleID = vehicleID; }

    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public String getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(String currentLocation) { this.currentLocation = currentLocation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Vehicle [ID=" + vehicleID + ", Name=" + vehicleName + ", Capacity=" + capacity +
                ", Fuel=" + fuelType + ", Location=" + currentLocation + ", Status=" + status + "]";
    }

    // Abstract Methods
    public abstract void startVehicle();
    public abstract void stopVehicle();
    public abstract double calculateFuelConsumption();
    public abstract boolean checkAvailability();
    public abstract void assignRoute(String route);
    public abstract void updateLocation(String newLocation);
    public abstract void performMaintenanceCheck();
    public abstract void generateVehicleReport();
}
