import java.util.Scanner;

class BitTricks {

    static void swap(int a, int b) {
        System.out.println("Before swap: " + a + " " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap: " + a + " " + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count += n & 1;
            n >>>= 1;
        }

        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        int n = 8;

        System.out.println("Power of two: " + isPowerOfTwo(n));
        System.out.println("Set bits: " + countSetBits(n));
        System.out.println("Is odd: " + isOdd(n));
        System.out.println("Multiply by 8: " + multiplyBy8(n));
        System.out.println("Divide by 4: " + divideBy4(n));

        int x = -8;

        System.out.println("Right shift: " + (x >> 1));
        System.out.println("Unsigned right shift: " + (x >>> 1));
    }
}