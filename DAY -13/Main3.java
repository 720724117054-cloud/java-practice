abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String number, double rate) {
        registrationNumber = number;
        rentalRate = rate;
    }

    abstract double calculateRental(int days);

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Amount: " + calculateRental(3));
    }
}

class Car extends Vehicle {
    Car(String n, double r) {
        super(n, r);
    }

    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {
    Bike(String n, double r) {
        super(n, r);
    }

    double calculateRental(int days) {
        return rentalRate * days + 100;
    }
}

public class Main3 {
    public static void main(String[] args) {
        Vehicle v1 = new Car("TN01AB1234", 1000);
        Vehicle v2 = new Bike("TN02CD5678", 300);

        v1.display();
        v2.display();
    }
}