abstract class Device {
    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    abstract void switchOn();
}

class Light extends Device {
    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light switched ON");
    }
}

class Fan extends Device {
    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan started rotating");
    }
}

class AirConditioner extends Device {
    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Air Conditioner started cooling");
    }
}

public class Main6 {
    public static void main(String[] args) {
        Device d1 = new Light(101);
        Device d2 = new Fan(102);
        Device d3 = new AirConditioner(103);

        d1.switchOn();
        d1.switchOff();

        d2.switchOn();
        d2.switchOff();

        d3.switchOn();
        d3.switchOff();
    }
}