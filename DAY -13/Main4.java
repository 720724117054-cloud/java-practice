abstract class Patient {
    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Treatment Charge: " + calculateCharge());
    }
}

class Inpatient extends Patient {
    Inpatient(int id, String name) {
        super(id, name);
    }

    double calculateCharge() {
        return 5000;
    }
}

class Outpatient extends Patient {
    Outpatient(int id, String name) {
        super(id, name);
    }

    double calculateCharge() {
        return 500;
    }
}

public class Main4{
    public static void main(String[] args) {
        Patient p1 = new Inpatient(101, "Ravi");
        Patient p2 = new Outpatient(102, "Meena");

        p1.displayRecord();
        p2.displayRecord();
    }
}