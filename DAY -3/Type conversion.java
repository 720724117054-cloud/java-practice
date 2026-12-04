import java.util.Scanner;
class TypePromotion {

    static void show(Object value) {
        System.out.println(value + " : " +
                value.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        show(a + b);

        char ch = 'A';
        int num = 5;

        show(ch + num);

        int x = 5;
        x *= 2.5;

        System.out.println("Compound assignment: " + x);

        System.out.println("Integer division: " + (10 / 3));
        System.out.println("Floating division: " + (10.0 / 3));

        int large = 16777217;
        float result = large;

        System.out.println("Original int: " + large);
        System.out.println("Converted float: " + result);
    }
}