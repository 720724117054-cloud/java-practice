import java.util.Scanner;
class Calculator {

    int add(int a, int b) {
        System.out.println("Two int values");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("Two double values");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("Int and double");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("Three values");
        return a + b + c;
    }

    int add(int... numbers) {
        System.out.println("Varargs method");
        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        return sum;
    }

    double area(double radius) {
        return 3.14 * radius * radius;
    }

    double area(double length, double width) {
        return length * width;
    }

    double area(double base, double height, boolean triangle) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(5, 10));
        System.out.println(c.add(5.5, 10.5));
        System.out.println(c.add(5, 10.5));
        System.out.println(c.add(1, 2, 3));

        // Chooses add(int, double): long widens to double.
        System.out.println(c.add(5, 10L));

        // Chooses add(int, int): char widens to int.
        System.out.println(c.add('a', 1));

        // Chooses varargs because there are no arguments.
        System.out.println(c.add());

        System.out.println("Circle: " + c.area(5));
        System.out.println("Rectangle: " + c.area(5, 4));
        System.out.println("Triangle: " + c.area(5, 4, true));
    }
}