class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int number, double balance) {
        accountNumber = number;
        this.balance = balance;
    }

    public double withdraw(double amount) {
        balance = balance - amount;
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Minimum balance of 5000 required");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int number, double balance) {
        super(number, balance);
    }

    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded");
            return balance;
        }
    }
}

class Main {
    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(5000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 10000);
        System.out.println("Senior Citizen Balance: " + b.withdraw(11000));
    }
}