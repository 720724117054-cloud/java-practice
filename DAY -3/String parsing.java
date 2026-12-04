import java.util.Scanner;

class Billing {

    static long toPaise(String rupees) {

        boolean negative = rupees.startsWith("-");

        if (negative)
            rupees = rupees.substring(1);

        String[] parts = rupees.split("\\.", -1);

        long whole = Long.parseLong(parts[0]);

        String fraction = parts.length > 1 ? parts[1] : "0";

        if (fraction.length() > 2)
            throw new IllegalArgumentException("Maximum two decimal places");

        while (fraction.length() < 2)
            fraction += "0";

        long result = whole * 100 + Long.parseLong(fraction);

        return negative ? -result : result;
    }

    static long applyDiscount(long paise, int percent) {

        return (paise * (100L - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {

        return (paise * (100L + rate) + 50) / 100;
    }

    static String format(long paise) {

        return "Rs. " + (paise / 100) + "."
                + String.format("%02d", Math.abs(paise % 100));
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        long item1 = toPaise("199.99");
        long item2 = toPaise("250.00");
        long item3 = toPaise("100.50");

        long subtotal = item1 + item2 + item3;

        long discounted = applyDiscount(subtotal, 12);

        long total = addGst(discounted, 18);

        System.out.println("Subtotal: " + format(subtotal));
        System.out.println("After discount: " + format(discounted));
        System.out.println("Final bill: " + format(total));
    }
}
