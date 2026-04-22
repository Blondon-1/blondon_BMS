package BusManagementSystem;

public class ElectricBus extends BusManager {
    private int batteryCapacity; // In kWh

    public ElectricBus() {
        super();
        this.batteryCapacity = 300;
    }

    public ElectricBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                       String currentLocation, String status, String driverName,
                       String busNumber, String routeAssigned, int batteryCapacity) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() { return batteryCapacity; }
    public void setBatteryCapacity(int batteryCapacity) { this.batteryCapacity = batteryCapacity; }

    @Override
    public double calculateFuelConsumption() {
        return 0.0; // Electric buses don't use fuel
    }

    @Override
    public void performMaintenanceCheck() {
        super.performMaintenanceCheck();
        System.out.println("Checking battery health and charging ports.");
    }

    @Override
    public void startVehicle() {
        System.out.println("ElectricBus: Silent startup initiated.");
        setStatus("Running");
    }

    @Override
    public String toString() {
        return super.toString() + "\nElectricBus [BatteryCapacity=" + batteryCapacity + "kWh]";
    }
}
