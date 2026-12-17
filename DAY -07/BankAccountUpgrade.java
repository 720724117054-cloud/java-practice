
class BankAccount {
    String accountNumber;
    String holderName;
    double balance;

    BankAccount(String accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(String accountNumber, String holderName,
                   double balance, double interestRate,
                   double minimumBalance) {
        super(accountNumber, holderName, balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Copy constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {
        super(account.accountNumber, account.holderName,
              account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;

        System.out.println("Interest Added: " + interest);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccountUpgrade {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(
            "12345", "Priya", 10000
        );

        SavingsAccount s1 = new SavingsAccount(
            b1, 5, 2000
        );

        s1.display();

        System.out.println("\nFirst Withdrawal");
        s1.withdraw(3000);

        System.out.println("\nSecond Withdrawal");
        s1.withdraw(6000);

        s1.creditInterest();

        System.out.println("\nFinal Account Details");
        s1.display();
    }
}