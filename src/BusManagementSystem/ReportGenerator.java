package BusManagementSystem;

import java.util.List;

public class ReportGenerator {
    public static void generateBookingReport(List<Booking> bookings) {
        System.out.println("\n========== DAILY BOOKING REPORT ==========");
        if (bookings.isEmpty()) {
            System.out.println("No bookings recorded today.");
        } else {
            for (Booking b : bookings) {
                System.out.println(b);
            }
        }
        System.out.println("==========================================");
    }

    public static void generateRevenueReport(List<Payment> payments) {
        double total = 0;
        System.out.println("\n========== REVENUE REPORT ==========");
        for (Payment p : payments) {
            if (p.getPaymentStatus().equalsIgnoreCase("Completed")) {
                total += p.getAmount();
            }
        }
        System.out.println("Total Revenue Processed: $" + total);
        System.out.println("====================================");
    }

    public static void generateBusUsageReport(List<BusManager> buses) {
        System.out.println("\n========== BUS USAGE REPORT ==========");
        for (BusManager b : buses) {
            System.out.println("Bus ID: " + b.getVehicleID() + " | Status: " + b.getStatus() + " | Driver: " + b.getDriverName());
        }
        System.out.println("======================================");
    }

    public static void generatePassengerStats(List<Passenger> passengers) {
        System.out.println("\n========== PASSENGER STATISTICS ==========");
        System.out.println("Total Registered Passengers: " + passengers.size());
        System.out.println("==========================================");
    }
}
