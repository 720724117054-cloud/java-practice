
class Customer {
    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
        cartProducts = 0;
    }

    void addProducts(int quantity) {
        cartProducts += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + cartProducts);
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Priya");
        Customer c3 = new Customer("Divya");

        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}
