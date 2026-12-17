import java.util.Scanner;

class Booking {
    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    String[] getServices() {
        return services.clone();
    }

    void display() {
        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);

        for (String service : services) {
            System.out.println(service);
        }
    }

    public static void main(String[] args) {

        String[] list = {"Spa", "Breakfast"};

        Booking b1 = new Booking("Arun", 101, list);

        list[0] = "Changed";

        String[] returned = b1.getServices();
        returned[1] = "Changed";

        Booking b2 = new Booking(b1);

        System.out.println("Original booking:");
        b1.display();

        System.out.println("Copied booking:");
        b2.display();
    }
}