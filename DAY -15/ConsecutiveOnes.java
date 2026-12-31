
import java.util.Scanner;
class ConsecutiveOnes {
    static void count(int n) {
        String bin = "";

        if(n == 0)
            bin = "0";

        while(n > 0) {
            bin = (n%2) + bin;
            n = n/2;
        }

        int c = 0, max = 0;

        for(int i = 0; i < bin.length(); i++) {
            if(bin.charAt(i) == '1') {
                c++;
                if(c > max)
                    max = c;
            }
            else
                c = 0;
        }

        System.out.println("Binary = " + bin);
        System.out.println("Consecutive 1s = " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        count(n);
    }
}
