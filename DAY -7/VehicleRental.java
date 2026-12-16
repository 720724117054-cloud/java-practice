
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle No-argument Constructor");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String registrationNumber, String brand,
            double rentPerDay) {
        System.out.println("Vehicle Parameterized Constructor");

        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");

        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car No-argument Constructor");
        seats = 0;
        ac = false;
    }

    Car(String reg, String brand, double rent,
        int seats, boolean ac) {

        super(reg, brand, rent);

        System.out.println("Car Parameterized Constructor");

        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);

        System.out.println("Car Copy Constructor");

        this.seats = c.seats;
        this.ac = c.ac;
    }

    double calculateRent(int days) {
        double rent = rentPerDay * days;

        if (ac) {
            rent = rent + (rent * 10 / 100);
        }

        return rent;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Car c1 = new Car(
            "TN01AB1234", "Toyota", 2000, 5, true
        );

        System.out.println("\nCar Details");
        c1.display();

        System.out.println("Rent for 3 Days: " +
                           c1.calculateRent(3));

        System.out.println("\nCreating Copy");
        Car c2 = new Car(c1);
        c2.display();
    }
}
