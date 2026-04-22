package BusManagementSystem;

public class ExpressBus extends BusManager {
    private String wifiPassword;

    public ExpressBus() {
        super();
        this.wifiPassword = "ExpressFreeWiFi";
    }

    public ExpressBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                      String currentLocation, String status, String driverName,
                      String busNumber, String routeAssigned, String wifiPassword) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.wifiPassword = wifiPassword;
    }

    public String getWifiPassword() { return wifiPassword; }
    public void setWifiPassword(String wifiPassword) { this.wifiPassword = wifiPassword; }

    @Override
    public double calculateFare() {
        return 20.0; // Premium rate for speed
    }

    @Override
    public void performMaintenanceCheck() {
        super.performMaintenanceCheck();
        System.out.println("Checking high-speed tires and engine optimization.");
    }

    @Override
    public void stopVehicle() {
        super.stopVehicle();
        System.out.println("ExpressBus rapid cooling system engaged.");
    }

    @Override
    public String toString() {
        return super.toString() + "\nExpressBus [WiFiPassword=" + wifiPassword + "]";
    }
}
