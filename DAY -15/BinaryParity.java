
import java.util.Scanner;

class BinaryParity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String binary = "";
        int count = 0;

        while (n > 0) {
            int rem = n % 2;

            binary = rem + binary;

            if (rem == 1)
                count++;

            n = n / 2;
        }

        System.out.println("Binary = " + binary);

        if (count % 2 == 0)
            System.out.println("Number of 1s is Even");
        else
            System.out.println("Number of 1s is Odd");
    }
}
