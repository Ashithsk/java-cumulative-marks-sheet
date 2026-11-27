class Vehicle
{
    String registrationId;
    double baseFee;

    Vehicle(String registrationId, double baseFee)
    {
        this.registrationId = registrationId;
        this.baseFee = baseFee;
    }

    double calculateRental()
    {
        return baseFee;
    }

    void display()
    {
        System.out.println("Registration ID: " + registrationId);
        System.out.println("Base Rental Fee: " + baseFee);
    }
}

// Car class
class Car extends Vehicle
{
    Car(String registrationId, double baseFee)
    {
        super(registrationId, baseFee);
    }

    @Override
    double calculateRental()
    {
        return baseFee + (baseFee * 0.20);
    }
}

// Delivery Bike class
class DeliveryBike extends Vehicle
{
    DeliveryBike(String registrationId, double baseFee)
    {
        super(registrationId, baseFee);
    }

    @Override
    double calculateRental()
    {
        return baseFee + (baseFee * 0.10);
    }
}

// Main class
public class RentalAgency
{
    public static void main(String[] args)
    {
        Vehicle car = new Car("KA01AB1234", 1000);

        Vehicle bike = new DeliveryBike("KA02CD5678", 500);

        System.out.println("--- CAR DETAILS ---");
        car.display();

        System.out.println("Final Rental Fee: " + car.calculateRental());

        System.out.println();

        System.out.println("--- DELIVERY BIKE DETAILS ---");
        bike.display();

        System.out.println("Final Rental Fee: " + bike.calculateRental());
    }
}
