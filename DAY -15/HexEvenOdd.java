
import java.util.Scanner;
class HexEvenOdd {
    static void check(String h) {
        char last = h.charAt(h.length()-1);

        if(last == '0' || last == '2' ||last == '4' || last == '6' ||last == '8' || last == 'A' ||last == 'C' || last == 'E' ||last == 'a' || last == 'c' ||last == 'e')
            System.out.println("Even number");
        else
            System.out.println("Odd number");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hexadecimal number: ");
        String h = sc.next();
        check(h);
    }
}
