package BusManagementSystem;

import java.util.Date;

public class Maintenance {
    private String maintenanceID;
    private Vehicle vehicle;
    private Date maintenanceDate;
    private String description;

    public Maintenance() {
        this.maintenanceID = "";
        this.vehicle = new BusManager();
        this.maintenanceDate = new Date();
        this.description = "Routine Check";
    }

    public Maintenance(String maintenanceID, Vehicle vehicle, Date maintenanceDate, String description) {
        this.maintenanceID = maintenanceID;
        this.vehicle = vehicle;
        this.maintenanceDate = maintenanceDate;
        this.description = description;
    }

    // Getters and Setters
    public String getMaintenanceID() { return maintenanceID; }
    public void setMaintenanceID(String maintenanceID) { this.maintenanceID = maintenanceID; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public Date getMaintenanceDate() { return maintenanceDate; }
    public void setMaintenanceDate(Date maintenanceDate) { this.maintenanceDate = maintenanceDate; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public void scheduleMaintenance() {
        this.vehicle.setStatus("Maintenance");
        System.out.println("Maintenance " + maintenanceID + " scheduled for vehicle " + vehicle.getVehicleID());
    }

    @Override
    public String toString() {
        return "Maintenance [ID=" + maintenanceID + ", Vehicle=" + vehicle.getVehicleID() +
                ", Date=" + maintenanceDate + ", Note=" + description + "]";
    }
}
