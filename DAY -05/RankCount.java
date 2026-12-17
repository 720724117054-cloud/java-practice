
import java.util.Scanner;

class RankCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of visits: ");
        int n = sc.nextInt();

        int[] rank = new int[n];

        System.out.println("Enter ranks:");

        for (int i = 0; i < n; i++) {
            rank[i] = sc.nextInt();
        }

        int count = 0;

        for (int i = 1; i < n; i++) {

            if (rank[i] < rank[i - 1]) {
                count++;
            }
        }

        System.out.println("Number of ranks cut: " + count);
    }
}
