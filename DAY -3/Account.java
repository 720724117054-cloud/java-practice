//
class Account {
    String name;
    double balance;
    StringBuilder log = new StringBuilder();

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal transfer");
    }

    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to,
                notifyBySms ? "SMS notification enabled"
                            : "SMS notification disabled");
    }

    void transfer(Account to, double amount) {
        transfer(amount, to, "Reversed argument order");
    }

    void transfer(double amount, Account to, String remark) {

        if (amount <= 0 || balance < amount) {
            System.out.println("Invalid transfer");
            return;
        }

        balance -= amount;
        to.balance += amount;

        log.append(name).append(" transferred Rs.")
           .append(amount).append(" to ").append(to.name)
           .append(" - ").append(remark).append("\n");
    }

    void display() {
        System.out.println(name + " balance: " + balance);
    }

    public static void main(String[] args) {

        Account a = new Account("A", 1000);
        Account b = new Account("B", 200);

        a.transfer(100, b);
        a.transfer(75, b, "College fees");
        b.transfer(10, a, true);

        a.display();
        b.display();

        System.out.println("Transaction log:");
        System.out.println(a.log);
        System.out.println(b.log);
    }
}