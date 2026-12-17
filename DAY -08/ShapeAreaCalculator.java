
import java.util.ArrayList;

abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(8, 6));

        double largestArea = 0;
        String largestShape = "";

        for (Shape s : shapes) {

            System.out.println(
                s.name + " Area: " + s.area()
            );

            if (s.area() > largestArea) {
                largestArea = s.area();
                largestShape = s.name;
            }
        }

        System.out.println("\nLargest Shape: " + largestShape);
        System.out.println("Largest Area: " + largestArea);
    }
}
