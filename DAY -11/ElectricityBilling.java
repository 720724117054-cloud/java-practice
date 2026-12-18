
class Consumer {
    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, double units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static void changeRate(double rate) {
        pricePerUnit = rate;
    }

    static void calculateBill(double units) {
        double bill = units * pricePerUnit;
        System.out.println("Bill Amount: Rs." + bill);
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        calculateBill(units);
    }
}

public class ElectricityBilling {
    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Old Rate: " + Consumer.pricePerUnit);

        c1.display();
        c2.display();

        Consumer.changeRate(6.50);

        System.out.println("\nUpdated Rate: " + Consumer.pricePerUnit);

        c1.display();
        c2.display();

        Consumer.calculateBill(150);
    }
}
