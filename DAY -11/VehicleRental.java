
class Vehicle {
    String registrationNumber;
    String vehicleType;

    static int count = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        count++;
    }

    static boolean compareCategory(String type1, String type2) {
        return type1.equals(type2);
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        Vehicle.totalVehicles();

        System.out.println("Same Category: "
                + Vehicle.compareCategory("Car", "Car"));

        System.out.println("Same Category: "
                + Vehicle.compareCategory("Car", "Bike"));
    }
}
