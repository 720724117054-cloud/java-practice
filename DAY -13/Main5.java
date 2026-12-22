abstract class Payment {
    final int transactionId;
    double amount;

    Payment(int id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validateTransaction() {
        System.out.println("Transaction validated");
    }

    abstract void processPayment();
}

class CreditCard extends Payment {
    CreditCard(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Credit Card payment: " + amount);
    }
}

class UPI extends Payment {
    UPI(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("UPI payment: " + amount);
    }
}

class NetBanking extends Payment {
    NetBanking(int id, double amount) {
        super(id, amount);
    }

    void processPayment() {
        System.out.println("Net Banking payment: " + amount);
    }
}

public class Main5 {
    public static void main(String[] args) {
        Payment p1 = new CreditCard(101, 5000);
        Payment p2 = new UPI(102, 2000);
        Payment p3 = new NetBanking(103, 3000);

        p1.validateTransaction();
        p1.processPayment();

        p2.validateTransaction();
        p2.processPayment();

        p3.validateTransaction();
        p3.processPayment();
    }
}