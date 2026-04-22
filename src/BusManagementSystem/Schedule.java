package BusManagementSystem;

public class Schedule {
    private String scheduleID;
    private BusManager bus;
    private String departureTime;
    private String arrivalTime;
    private Route route;

    public Schedule() {
        this.scheduleID = "";
        this.bus = new BusManager();
        this.departureTime = "";
        this.arrivalTime = "";
        this.route = new Route();
    }

    public Schedule(String scheduleID, BusManager bus, String departureTime, String arrivalTime, Route route) {
        this.scheduleID = scheduleID;
        this.bus = bus;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.route = route;
    }

    // Getters and Setters
    public String getScheduleID() { return scheduleID; }
    public void setScheduleID(String scheduleID) { this.scheduleID = scheduleID; }

    public BusManager getBus() { return bus; }
    public void setBus(BusManager bus) { this.bus = bus; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }

    @Override
    public String toString() {
        return "Schedule [ID=" + scheduleID + ", Bus=" + bus.getBusNumber() +
                ", From=" + route.getStartLocation() + " (" + departureTime + ") To=" +
                route.getDestination() + " (" + arrivalTime + ")]";
    }
}
