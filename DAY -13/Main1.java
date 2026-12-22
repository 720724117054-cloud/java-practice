abstract class Account {
    final int accountNumber;
    final double MIN_BALANCE = 1000;
    double balance;

    Account(int number, double balance) {
        this.accountNumber = number;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    SavingsAccount(int n, double b) {
        super(n, b);
    }

    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends Account {
    CurrentAccount(int n, double b) {
        super(n, b);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Main1 {
    public static void main(String[] args) {
        Account a1 = new SavingsAccount(101, 5000);
        Account a2 = new CurrentAccount(102, 8000);

        a1.deposit(1000);
        a1.withdraw(2000);
        a1.displayBalance();

        a2.withdraw(3000);
        a2.displayBalance();
    }
}