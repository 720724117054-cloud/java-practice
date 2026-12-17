// Write a java program to print 1 + 1/x + 1/x^2 + 1/x^3 + 1/x^4 + ... + 1/x^n using parameterized constructors
import java.util.Scanner;
class Series {
    int x, n;


    Series(int a, int b) {
        x = a;
        n = b;
    }

    void display() {
        for (int i = 0; i <= n; i++) {
            if (i == 0) {
                System.out.print("1");
            } else {
                System.out.print(" + 1/" + x + "^" + i);
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Series obj = new Series(x, n);
        obj.display();
    }
}
