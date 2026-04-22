package BusManagementSystem;

public class Driver {
    private String driverID;
    private String name;
    private String licenseNumber;
    private int experience; // years

    public Driver() {
        this.driverID = "";
        this.name = "";
        this.licenseNumber = "";
        this.experience = 0;
    }

    public Driver(String driverID, String name, String licenseNumber, int experience) {
        this.driverID = driverID;
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.experience = experience;
    }

    // Getters and Setters
    public String getDriverID() { return driverID; }
    public void setDriverID(String driverID) { this.driverID = driverID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    @Override
    public String toString() {
        return "Driver [ID=" + driverID + ", Name=" + name + ", License=" + licenseNumber + ", Experience=" + experience + " years]";
    }
}
