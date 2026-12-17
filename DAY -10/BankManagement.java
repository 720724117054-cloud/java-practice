
class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    static void calculateInterest(double balance) {
        double interest = balance * interestRate / 100;
        System.out.println("Interest: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        calculateInterest(balance);
    }
}

public class BankManagement {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 50000);
        BankAccount a2 = new BankAccount(1002, 30000);

        System.out.println("Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();

        BankAccount.setInterestRate(8.0);

        System.out.println("\nUpdated Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();

        BankAccount.calculateInterest(10000);
    }
}
