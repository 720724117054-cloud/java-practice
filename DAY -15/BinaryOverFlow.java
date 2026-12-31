
import java.util.Scanner;
class BinaryOverflow {
    static void add(String a, String b, int n) {
        int carry = 0;
        String sum = "";

        for(int i = n-1; i >= 0; i--) {
            int s = (a.charAt(i)-'0') +
                    (b.charAt(i)-'0') + carry;

            sum = (s%2) + sum;
            carry = s/2;
        }

        System.out.println("Sum = " + sum);

        if(carry == 1)
            System.out.println("Overflow occurred");
        else
            System.out.println("No overflow");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        System.out.print("Enter bit size: ");
        int n = sc.nextInt();

        add(a, b, n);
    }
}
