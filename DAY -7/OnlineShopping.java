
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        double originalPrice = super.finalPrice();
        return originalPrice + (originalPrice * 18 / 100);
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warranty, String brand, int ram,
               int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warranty, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {

        double priceAfterGST = super.finalPrice();

        return priceAfterGST - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyMonths);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final Price: " + finalPrice());
    }
}

public class OnlineShopping {
    public static void main(String[] args) {

        Smartphone s = new Smartphone(
            101, "Galaxy S", 50000,
            24, "Samsung", 8, 256, 5000, 5000
        );

        s.display();
    }
}
