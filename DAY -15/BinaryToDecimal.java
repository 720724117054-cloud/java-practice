
import java.util.Scanner;
class BinaryToDecimal {
    static void convert(String b) {
        int dec = 0, power = 1;

        for(int i = b.length()-1; i >= 0; i--) {
            int digit = b.charAt(i)-'0';
            dec = dec + digit * power;
            power = power * 2;
        }

        System.out.println("Decimal = " + dec);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        String b = sc.next();
        convert(b);
    }
}
