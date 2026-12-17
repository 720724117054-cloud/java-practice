
import java.util.Scanner;

class CoronaVirus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter number of spikes: ");
        int spikes = sc.nextInt();

        System.out.println("Final array:");

        for (int i = 0; i < n; i++) {
            int result = a[i] >> spikes;
            System.out.print(result + " ");
        }
    }
}
