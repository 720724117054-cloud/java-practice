import java.util.Scanner;

class Printer {

    void print(int x) {
        System.out.println("int: " + x);
    }

    void print(long x) {
        System.out.println("long: " + x);
    }

    void print(double x) {
        System.out.println("double: " + x);
    }

    void print(char x) {
        System.out.println("char: " + x);
    }

    void print(String x) {
        System.out.println("String: " + x);
    }

    void print(int[] x) {
        System.out.println("Integer array");

        for (int n : x) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    void print(Object x) {
        System.out.println("Object: " + x);
    }

    void print(String... x) {
        System.out.println("String varargs");

        for (String s : x) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        short s = 10;
        byte b = 20;
        float f = 5.5f;

        p.print(s);
        p.print(b);
        p.print(f);

        Integer i = 100;
        Character ch = 'A';

        p.print(i);
        p.print(ch);

        p.print((String) null);

        p.print(new int[]{1, 2, 3});

        p.print("a", "b");

        p.print(new String[]{"a", "b"});
    }
}