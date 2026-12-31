
import java.util.Scanner;
class TwosComplement {
    static void find(String a) {
        String comp = "";

        for(int i = 0; i < a.length(); i++) {
            if(a.charAt(i) == '0')
                comp += "1";
            else
                comp += "0";
        }

        String twos = "";
        int carry = 1;

        for(int i = comp.length()-1; i >= 0; i--) {
            int s = (comp.charAt(i)-'0') + carry;
            twos = (s%2) + twos;
            carry = s/2;
        }

        System.out.println("2's Complement = " + twos);

        String result = "";
        carry = 0;

        for(int i = a.length()-1; i >= 0; i--) {
            int s = (a.charAt(i)-'0') +
                    (twos.charAt(i)-'0') + carry;
            result = (s%2) + result;
            carry = s/2;
        }

        System.out.println("Verification = " + result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        String a = sc.next();
        find(a);
    }
}
