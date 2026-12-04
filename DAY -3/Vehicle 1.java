class Vehicle {
    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    static long rate(Vehicle v) {
        return v.type.equals("Bike") ? 20 :
               v.type.equals("EV") ? 40 : 30;
    }

    static long calculateFee(Vehicle v, int hours) {
        return calculateFee(v, (long) hours * 60);
    }

    static long calculateFee(Vehicle v, long minutes) {
        long hours = (minutes + 59) / 60;
        return hours * rate(v);
    }

    static long calculateFee(Vehicle v,
                             long entryTime, long exitTime) {
        long milliseconds = Math.max(0, exitTime - entryTime);
        long minutes = (milliseconds + 59999) / 60000;

        return calculateFee(v, minutes);
    }

    static long calculateFee(Vehicle v, long minutes,
                             String discountCode) {

        long fee = calculateFee(v, minutes);

        if (discountCode.equals("SAVE10")) {
            fee = (fee * 90 + 50) / 100;
        }

        return fee;
    }

    static long addExtras(long fee, int flags) {

        if ((flags & VALET) != 0) fee += 50;
        if ((flags & COVERED) != 0) fee += 20;
        if ((flags & EV_CHARGING) != 0) fee += 30;

        return fee;
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01", "Car", "Arun");
        Vehicle v2 = new Vehicle("TN02", "Bike", "Bala");
        Vehicle v3 = new Vehicle("TN03", "EV", "Charan");
        Vehicle v4 = new Vehicle("TN04");
        Vehicle v5 = new Vehicle(v3);

        System.out.println("Vehicle 1: " +
                calculateFee(v1, 2));

        System.out.println("Vehicle 2: " +
                calculateFee(v2, 90L));

        System.out.println("Vehicle 3: " +
                calculateFee(v3, 120L));

        System.out.println("Vehicle 4: " +
                calculateFee(v4, 1000L, 7210000L));

        System.out.println("Vehicle 5: " +
                calculateFee(v5, 120L, "SAVE10"));

        System.out.println("Extras: " +
                addExtras(100, VALET | COVERED));
    }
}