import java.util.Scanner;


class Power {
    int x, n;


    Power() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();
    }

    void display() {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * x;
            System.out.println("x^" + i + " = " + result);
        }
    }
}

class Main {
    public static void main(String[] args) {
        Power obj = new Power();
        obj.display();
    }
}
