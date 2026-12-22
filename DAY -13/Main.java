abstract class Employee {
    final int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    TeachingStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 30000;
    }
}

class AdministrativeStaff extends Employee {
    AdministrativeStaff(int id, String name) {
        super(id, name);
    }

    double calculateSalary() {
        return 25000;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(101, "Arun");
        Employee e2 = new AdministrativeStaff(102, "Priya");

        e1.displayDetails();
        e2.displayDetails();
    }
}