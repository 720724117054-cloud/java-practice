import java.util.Scanner;

class Vehicle {

    static {
        System.out.println("Vehicle static block");
    }

    {
        System.out.println("Vehicle instance block");
    }

    Vehicle(String name) {
        System.out.println("Vehicle constructor");
        describe();
    }

    void describe() {
        System.out.println("Vehicle description");
    }
}

class Car extends Vehicle {

    static {
        System.out.println("Car static block");
    }

    int wheels;

    {
        wheels = 4;
        System.out.println("Car instance block");
    }

    Car() {
        this(4);
        System.out.println("Car no-argument constructor");
    }

    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;
        System.out.println("Car parameterized constructor");
    }

    @Override
    void describe() {
        System.out.println("Car wheels: " + wheels);
    }

    public static void main(String[] args) {
        System.out.println("First object");
        new Car();

        System.out.println("Second object");
        new Car();
    }
}