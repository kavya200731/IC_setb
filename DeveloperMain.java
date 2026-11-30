
class Employee {

    int employeeId;
    String employeeName;
    double basicSalary;

    // Constructor
    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    // Calculate Basic Salary
    double calculateSalary() {
        return basicSalary;
    }
}

// Child Class
class Developer extends Employee {

    Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    // Method Overriding
    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 10 / 100);
    }
}

public class DeveloperMain {

    public static void main(String[] args) {

        Developer dev = new Developer(101, "Kavya", 30000);

        System.out.println("Employee ID: " + dev.employeeId);
        System.out.println("Employee Name: " + dev.employeeName);
        System.out.println("Basic Salary: " + dev.basicSalary);
        System.out.println("Final Salary: " + dev.calculateSalary());
    }
}
