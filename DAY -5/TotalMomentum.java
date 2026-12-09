//
import java.util.Scanner;

class TotalMomentum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of particles: ");
        int n = sc.nextInt();

        int total = 0;

        for (int i = 0; i < n; i++) {

            System.out.print("Enter mass and velocity: ");

            int mass = sc.nextInt();
            int velocity = sc.nextInt();

            total = total + (mass * velocity);
        }

        System.out.println("Total momentum: " + total);
    }
}
