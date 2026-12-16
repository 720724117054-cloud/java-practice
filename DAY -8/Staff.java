
import java.util.ArrayList;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {

        super(id, name, salary);

        this.specialization = specialization;
        consultationFee = fee;
        patientsSeen = patients;
    }

    @Override
    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 2000;
        }

        return salary;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String labName, int certifications) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        return salary + certifications * 1000;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Lab: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("Total Pay: " + calculatePay());
    }
}

public class HospitalStaffManagement {
    public static void main(String[] args) {

        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(
            101, "Arun", 50000, "Cardiology", 500, 20
        ));

        staffList.add(new Nurse(
            102, "Priya", 30000, "Night", 5
        ));

        staffList.add(new Technician(
            103, "Kumar", 25000, "Blood Lab", 3
        ));

        for (Staff s : staffList) {
            System.out.println("\nStaff Details");
            s.display();
        }
    }
}
