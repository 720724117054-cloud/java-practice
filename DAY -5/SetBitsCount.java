
import java.util.Scanner;

class SetBitsCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        int count = 0;

        for (int i = 1; i < n; i++) {

            int num = i;
            int ones = 0;

            while (num > 0) {

                if ((num & 1) == 1) {
                    ones++;
                }

                num = num >> 1;
            }

            if (ones == k) {
                count++;
            }
        }

        System.out.println("Count: " + count);
    }
}
