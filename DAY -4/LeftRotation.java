
import java.util.Scanner;

class LeftRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        System.out.print("Enter number of rotations: ");
        int d = sc.nextInt();

        int[] a = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        d = d % n;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = a[(i + d) % n];
        }

        System.out.println("Rotated array:");

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
