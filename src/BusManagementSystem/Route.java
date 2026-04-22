package BusManagementSystem;

public class Route {
    private String routeID;
    private String startLocation;
    private String destination;
    private double distance;
    private String estimatedTime;

    public Route() {
        this.routeID = "";
        this.startLocation = "";
        this.destination = "";
        this.distance = 0.0;
        this.estimatedTime = "";
    }

    public Route(String routeID, String startLocation, String destination, double distance, String estimatedTime) {
        this.routeID = routeID;
        this.startLocation = startLocation;
        this.destination = destination;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
    }

    // Getters and Setters
    public String getRouteID() { return routeID; }
    public void setRouteID(String routeID) { this.routeID = routeID; }

    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public String getEstimatedTime() { return estimatedTime; }
    public void setEstimatedTime(String estimatedTime) { this.estimatedTime = estimatedTime; }

    @Override
    public String toString() {
        return "Route [ID=" + routeID + ", From=" + startLocation + ", To=" + destination +
                ", Distance=" + distance + "km, Time=" + estimatedTime + "]";
    }
}
