abstract class Employee {
    final String policyCode;
    int absentDays;

    Employee(String code) {
        policyCode = code;
    }

    void recordAttendance(int days) {
        absentDays = days;
        System.out.println("Absent Days: " + absentDays);
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Salary Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String code) {
        super(code);
    }

    double calculateDeduction() {
        return absentDays * 500;
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String code) {
        super(code);
    }

    double calculateDeduction() {
        return absentDays * 300;
    }
}

public class Main7 {
    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee("P101");
        Employee e2 = new ContractEmployee("C101");

        e1.recordAttendance(2);
        e1.generateReport();

        e2.recordAttendance(3);
        e2.generateReport();
    }
}