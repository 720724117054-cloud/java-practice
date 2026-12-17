//smart banking and fund transfers with overloaded methods
import java.util.Scanner;

class FundTransfer {

    long accountNumber;
    String name;

    FundTransfer() {
        accountNumber = 123456789L;
        name = "Shopana";
        System.out.println("Default Constructor Called");
    }

    FundTransfer(long accNo, String n) {
        accountNumber = accNo;
        name = n;
        System.out.println("Parameterized Constructor Called");
    }

    void transfer(long accountNumber, double amount) {
        System.out.println("NEFT Transfer");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Amount Rs. " + amount);
        System.out.println("Transaction Fee: Rs.0");
    }

    void transfer(String upiId, double amount) {
        System.out.println("UPI Transfer");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount Rs. " + amount);

        if (amount <= 10000) {
            System.out.println("Transaction Fee: Rs.0");
            System.out.println("Transfer Successful");
        } else {
            System.out.println("Transfer Rejected");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FundTransfer f1 = new FundTransfer();

        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        f1.transfer(accNo, amount);

        sc.nextLine();

        System.out.print("\nEnter UPI ID: ");
        String upiId = sc.nextLine();

        System.out.print("Enter UPI Amount: ");
        amount = sc.nextDouble();

        f1.transfer(upiId, amount);

        sc.close();
    }
}