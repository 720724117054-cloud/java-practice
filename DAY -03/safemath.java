//Safe Money Calculator
//A shop's billing code uses double and produces totals like 0.30000000000000004.
//Implement Billing that:
//•	Stores all amounts as long paise (the smallest currency unit).
//•	Has long toPaise(String rupees) that parses "199.99" into 19999 without using double.
//•	Has long applyDiscount(long paise, int percent) that rounds to the nearest paisa using integer arithmetic only.
//•	Has long addGst(long paise, int rate).
//•	Has String format(long paise) that prints "Rs. 199.99".
//Show that your result is exact for 0.1 + 0.2, then compute the bill for three items with a 12% discount and 18% GST.//

import java.util.Scanner;

class SafeMath {

    static long add(int a, int b) {
        return (long) a + b;
    }

    static long multiply(int a, int b) {
        return (long) a * b;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException("Byte overflow: " + value);
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        System.out.println("Addition: " +
                add(Integer.MAX_VALUE, 1));

        System.out.println("Multiplication: " +
                multiply(100000, 100000));

        try {
            System.out.println(toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}