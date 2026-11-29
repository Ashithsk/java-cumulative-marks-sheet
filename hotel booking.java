package pro5;

import java.util.Scanner;

interface Discountable {
    double applyDiscount(double baseTariff, double discountPercentage);
}

// Implement the RoomBooking class
class RoomBooking implements Discountable {

    private String roomType;
    private double baseNightlyTariff;

    // Constructor
    public RoomBooking(String roomType, double baseNightlyTariff) {
        this.roomType = roomType;
        this.baseNightlyTariff = baseNightlyTariff;
    }

    // Implementing the interface method
    @Override
    public double applyDiscount(double baseTariff, double discountPercentage) {
        double discountAmount = baseTariff * (discountPercentage / 100);
        return baseTariff - discountAmount;
    }

    // Display booking details
    public void displayBookingDetails(double discountPercentage) {

        double finalPayableRent = applyDiscount(baseNightlyTariff, discountPercentage);

        System.out.println("\n========== Hotel Booking Details ==========");
        System.out.println("Room Type : " + roomType);
        System.out.println("Base Nightly Tariff : " + baseNightlyTariff);
        System.out.println("Seasonal Discount : " + discountPercentage + "%");
        System.out.println("-------------------------------------------");
        System.out.println("Final Payable Rent : " + finalPayableRent);
        System.out.println("===========================================");
    }
}

// Main class
public class java5 {

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        // Accept input from keyboard
        System.out.print("Enter room type: ");
        String roomType = scn.nextLine();

        System.out.print("Enter base nightly tariff: ");
        double baseTariff = scn.nextDouble();

        System.out.print("Enter seasonal discount percentage: ");
        double discountPercentage = scn.nextDouble();

        // Create RoomBooking object
        RoomBooking booking1 = new RoomBooking(roomType, baseTariff);

        // Display booking details
        booking1.displayBookingDetails(discountPercentage);

        scn.close();
    }
}
