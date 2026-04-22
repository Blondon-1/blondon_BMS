package BusManagementSystem;

public class BusFactory {
    public static BusManager createBus(String type, String id, String name, int capacity,
                                       String fuel, String loc, String status,
                                       String driver, String number, String route) {
        switch (type.toLowerCase()) {
            case "city":
                return new CityBus(id, name, capacity, fuel, loc, status, driver, number, route, 20);
            case "express":
                return new ExpressBus(id, name, capacity, fuel, loc, status, driver, number, route, "ExpressWiFi");
            case "luxury":
                return new LuxuryBus(id, name, capacity, fuel, loc, status, driver, number, route, "Premium Entertainment");
            case "school":
                return new SchoolBus(id, name, capacity, fuel, loc, status, driver, number, route, "Local Schools");
            case "tourist":
                return new TouristBus(id, name, capacity, fuel, loc, status, driver, number, route, "Tour Guide A");
            case "electric":
                return new ElectricBus(id, name, capacity, fuel, loc, status, driver, number, route, 500);
            default:
                System.out.println("Unknown bus type. Creating a standard BusManager.");
                return new BusManager(id, name, capacity, fuel, loc, status, driver, number, route);
        }
    }
}
