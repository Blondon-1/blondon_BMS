package BusManagementSystem;

public class SchoolBus extends BusManager {
    private String schoolName;

    public SchoolBus() {
        super();
        this.schoolName = "General School District";
    }

    public SchoolBus(String vehicleID, String vehicleName, int capacity, String fuelType,
                     String currentLocation, String status, String driverName,
                     String busNumber, String routeAssigned, String schoolName) {
        super(vehicleID, vehicleName, capacity, fuelType, currentLocation, status, driverName, busNumber, routeAssigned);
        this.schoolName = schoolName;
    }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    @Override
    public double calculateFare() {
        return 2.0; // Subsidized rate for students
    }

    @Override
    public void assignRoute(String route) {
        System.out.println("Strict safety route verification for " + schoolName + "...");
        super.assignRoute(route);
    }

    @Override
    public void updateLocation(String newLocation) {
        super.updateLocation(newLocation);
        System.out.println("School notification sent: Bus is at " + newLocation);
    }

    @Override
    public String toString() {
        return super.toString() + "\nSchoolBus [School=" + schoolName + "]";
    }
}
