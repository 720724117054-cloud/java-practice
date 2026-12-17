// Get 2 hexadecimal values,subtract them and print it as decimal
import java.util.Scanner;

class HexSubtract {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal value: ");
        String a = sc.next();

        System.out.print("Enter second hexadecimal value: ");
        String b = sc.next();

        int num1 = Integer.parseInt(a, 16);
        int num2 = Integer.parseInt(b, 16);

        int result = num1 - num2;

        System.out.println("Subtraction in decimal = " + result);
    }
}
