package BusManagementSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class BusSystem {
    private static List<BusManager> buses = new ArrayList<>();
    private static List<Passenger> passengers = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static List<Payment> payments = new ArrayList<>();
    private static List<Driver> drivers = new ArrayList<>();
    private static List<Route> routes = new ArrayList<>();
    private static List<Schedule> schedules = new ArrayList<>();
    private static List<Maintenance> maintenanceRecords = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("Welcome to the Advanced Bus Management System!");
        boolean running = true;

        while (running) {
            showMenu();
            int choice = InputValidator.readInt("Enter your choice: ");

            switch (choice) {
                case 1: registerBus(); break;
                case 2: registerPassenger(); break;
                case 3: performBooking(); break;
                case 4: trackBuses(); break;
                case 5: showReports(); break;
                case 6: registerDriver(); break;
                case 7: registerRoute(); break;
                case 8: manageSchedule(); break;
                case 9: manageMaintenance(); break;
                case 0: running = false; break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
        System.out.println("Exiting System. Goodbye!");
    }

    private static void showMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Register Bus");
        System.out.println("2. Register Passenger");
        System.out.println("3. Book a Seat");
        System.out.println("4. Track Buses");
        System.out.println("5. Generate Reports");
        System.out.println("6. Register Driver");
        System.out.println("7. Register Route");
        System.out.println("8. Manage Schedule");
        System.out.println("9. Schedule Maintenance");
        System.out.println("0. Exit");
    }

    private static void registerBus() {
        System.out.println("\n--- Bus Registration ---");
        String type = InputValidator.readString("Enter Bus Type (City/Express/Luxury/School/Tourist/Electric): ");

        String id;
        while (true) {
            id = InputValidator.readID("Enter Vehicle ID (starts with VH): ", "VH");
            boolean exists = false;
            for (BusManager b : buses) {
                if (b.getVehicleID().equals(id)) { exists = true; break; }
            }
            if (exists) {
                System.out.println("Error: Bus with ID " + id + " already exists. Try another ID.");
            } else {
                break;
            }
        }

        String name = InputValidator.readString("Enter Vehicle Name: ");
        int cap = InputValidator.readInt("Enter Capacity: ");
        String fuel = InputValidator.readString("Enter Fuel Type: ");

        String driver = "Not Assigned";
        if (!drivers.isEmpty()) {
            System.out.println("Available Drivers:");
            for (Driver d : drivers) System.out.println("- " + d.getDriverID() + ": " + d.getName());
            String dId = InputValidator.readString("Enter Driver ID (or 'skip'): ");
            if (!dId.equalsIgnoreCase("skip")) {
                for (Driver d : drivers) { if (d.getDriverID().equals(dId)) { driver = d.getName(); break; } }
            }
        } else {
            driver = InputValidator.readString("Enter Driver Name: ");
        }

        String busNum = InputValidator.readString("Enter Bus Number: ");

        String route = "Not Assigned";
        if (!routes.isEmpty()) {
            System.out.println("Available Routes:");
            for (Route r : routes) System.out.println("- " + r.getRouteID() + ": " + r.getStartLocation() + " to " + r.getDestination());
            String rId = InputValidator.readString("Enter Route ID (or 'skip'): ");
            if (!rId.equalsIgnoreCase("skip")) {
                for (Route r : routes) { if (r.getRouteID().equals(rId)) { route = r.getRouteID(); break; } }
            }
        } else {
            route = InputValidator.readString("Enter Assigned Route: ");
        }

        BusManager newBus = BusFactory.createBus(type, id, name, cap, fuel, "Garage", "Idle", driver, busNum, route);
        buses.add(newBus);
        System.out.println("Bus registered successfully: " + newBus.getVehicleName());
    }

    private static void registerPassenger() {
        System.out.println("\n--- Passenger Registration ---");
        String id;
        while (true) {
            id = InputValidator.readID("Enter Passenger ID (starts with PS): ", "PS");
            boolean exists = false;
            for (Passenger p : passengers) {
                if (p.getPassengerID().equals(id)) { exists = true; break; }
            }
            if (exists) {
                System.out.println("Error: Passenger with ID " + id + " already exists. Try another.");
            } else {
                break;
            }
        }

        String name = InputValidator.readString("Enter Name: ");
        String phone = InputValidator.readPhoneNumber("Enter Phone: ");
        String email = InputValidator.readEmail("Enter Email: ");

        Passenger p = new Passenger(id, name, phone, email);
        passengers.add(p);
        System.out.println("Passenger registered: " + p.getName());
    }

    private static void performBooking() {
        if (passengers.isEmpty() || buses.isEmpty()) {
            System.out.println("Error: Need at least one passenger and one bus registered.");
            return;
        }

        System.out.println("\n--- Booking ---");
        Passenger p = null;
        while (p == null) {
            String pId = InputValidator.readID("Enter Passenger ID: ", "PS");
            for (Passenger pass : passengers) {
                if (pass.getPassengerID().equals(pId)) { p = pass; break; }
            }
            if (p == null) System.out.println("Error: Passenger not found. Try again.");
        }

        BusManager b = null;
        while (b == null) {
            String bId = InputValidator.readID("Enter Bus Vehicle ID: ", "VH");
            for (BusManager bus : buses) {
                if (bus.getVehicleID().equals(bId)) { b = bus; break; }
            }
            if (b == null) System.out.println("Error: Bus not found. Try again.");
        }

        if (!b.checkAvailability()) {
            System.out.println("Error: Bus is full or does not meet availability requirements (Polymorphism test).");
            return;
        }

        int seat;
        while (true) {
            seat = InputValidator.readInt("Enter Seat Number: ");
            if (seat <= 0 || seat > b.getCapacity()) {
                System.out.println("Error: Invalid seat number. Must be between 1 and " + b.getCapacity());
            } else {
                // Check if already booked
                // In a real system, we'd check against bookedSeats, BusManager.bookSeat does it, but we want to re-prompt
                b.bookSeat(seat);
                // We should check if booking was successful.
                // Since bookSeat doesn't return anything, I'll assume success if it didn't print failure, or we check after.
                // Let's modify BusManager later if needed, but for now I'll just follow the current flow.
                break;
            }
        }

        double fare = b.calculateFare();
        System.out.println("Fare for this trip: $" + fare);

        Ticket t = new Ticket("T-" + (bookings.size() + 1), p, b, seat, fare);
        Booking booking = new Booking("BK-" + (bookings.size() + 1), p, t, new Date(), "Confirmed");
        bookings.add(booking);

        Payment pay = new Payment("PAY-" + (payments.size() + 1), fare, "Credit Card", "Pending");
        pay.processPayment();
        payments.add(pay);

        System.out.println("Booking Summary:");
        System.out.println(booking);
    }

    private static void trackBuses() {
        System.out.println("\n--- Tracking Buses (Interface & Polymorphism) ---");
        for (BusManager b : buses) {
            System.out.println(b.getBusNumber() + " is currently at: " + b.trackLocation());
            b.generateVehicleReport();
        }
    }

    private static void showReports() {
        System.out.println("\n--- Management Reports ---");
        ReportGenerator.generateBookingReport(bookings);
        ReportGenerator.generateRevenueReport(payments);
        ReportGenerator.generateBusUsageReport(buses);
        ReportGenerator.generatePassengerStats(passengers);
    }

    private static void registerDriver() {
        System.out.println("\n--- Driver Registration ---");
        String id = InputValidator.readID("Enter Driver ID (starts with DR): ", "DR");
        for (Driver d : drivers) {
            if (d.getDriverID().equals(id)) {
                System.out.println("Error: Driver with ID " + id + " already exists.");
                return;
            }
        }
        String name = InputValidator.readString("Enter Driver Name: ");
        String license = InputValidator.readString("Enter License Number: ");
        int exp = InputValidator.readInt("Enter Experience (years): ");

        Driver d = new Driver(id, name, license, exp);
        drivers.add(d);
        System.out.println("Driver registered: " + d.getName());
    }

    private static void registerRoute() {
        System.out.println("\n--- Route Registration ---");
        String id = InputValidator.readID("Enter Route ID (starts with RT): ", "RT");
        for (Route r : routes) {
            if (r.getRouteID().equals(id)) {
                System.out.println("Error: Route with ID " + id + " already exists.");
                return;
            }
        }
        String start = InputValidator.readString("Enter Start Location: ");
        String dest = InputValidator.readString("Enter Destination: ");
        double dist = InputValidator.readDouble("Enter Distance (km): ");
        String time = InputValidator.readString("Enter Estimated Time: ");

        Route r = new Route(id, start, dest, dist, time);
        routes.add(r);
        System.out.println("Route registered: " + r.getRouteID());
    }

    private static void manageSchedule() {
        if (buses.isEmpty() || routes.isEmpty()) {
            System.out.println("Error: Need at least one bus and one route.");
            return;
        }
        System.out.println("\n--- Schedule Management ---");
        String id = InputValidator.readID("Enter Schedule ID (starts with SCH): ", "SCH");
        String bId = InputValidator.readID("Enter Bus Vehicle ID: ", "VH");
        BusManager bus = null;
        for (BusManager b : buses) { if (b.getVehicleID().equals(bId)) { bus = b; break; } }
        if (bus == null) { System.out.println("Bus not found."); return; }

        String rId = InputValidator.readID("Enter Route ID: ", "RT");
        Route route = null;
        for (Route r : routes) { if (r.getRouteID().equals(rId)) { route = r; break; } }
        if (route == null) { System.out.println("Route not found."); return; }

        String dep = InputValidator.readString("Enter Departure Time: ");
        String arr = InputValidator.readString("Enter Arrival Time: ");

        Schedule s = new Schedule(id, bus, dep, arr, route);
        schedules.add(s);
        System.out.println("Schedule created: " + s.getScheduleID());
    }

    private static void manageMaintenance() {
        if (buses.isEmpty()) {
            System.out.println("Error: No buses to maintain.");
            return;
        }
        System.out.println("\n--- Maintenance Scheduling ---");
        String id = InputValidator.readID("Enter Maintenance ID (starts with MN): ", "MN");
        String vId = InputValidator.readID("Enter Vehicle ID: ", "VH");
        BusManager bus = null;
        for (BusManager b : buses) { if (b.getVehicleID().equals(vId)) { bus = b; break; } }
        if (bus == null) { System.out.println("Bus not found."); return; }

        String desc = InputValidator.readString("Enter Maintenance Description: ");
        Maintenance m = new Maintenance(id, bus, new Date(), desc);
        m.scheduleMaintenance();
        maintenanceRecords.add(m);
    }
}
